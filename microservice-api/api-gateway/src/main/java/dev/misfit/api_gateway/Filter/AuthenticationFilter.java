package dev.misfit.api_gateway.Filter;

import dev.misfit.api_gateway.exception.BadCredentialsException;
import dev.misfit.api_gateway.util.JwtUtils;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpHeaders;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
public class AuthenticationFilter implements GlobalFilter, Ordered {

    private final JwtUtils jwtUtils;

    List<String> pathToSkip = List.of(
            "/auth/login",
            "/auth/register",
            "/auth/refresh"
    );

    public AuthenticationFilter(JwtUtils jwtUtils) {
        this.jwtUtils = jwtUtils;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();

        if (pathToSkip.contains(request.getURI().getPath())) return chain.filter(exchange);
        if (!request.getHeaders().containsKey(HttpHeaders.AUTHORIZATION)) throw new BadCredentialsException("Missing Authorization header");

        String authHeader = request.getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
        if (authHeader == null || !authHeader.startsWith("Bearer ")) throw new BadCredentialsException("Invalid Authorization header format");

        String token = authHeader.substring(7);
        if (token.isEmpty()) throw new BadCredentialsException("Invalid Jwt Token");

        try {
            jwtUtils.validateToken(token);
            if (!jwtUtils.isAccessToken(token)) throw new BadCredentialsException("Token isn't a refresh token");
            if (jwtUtils.isExpired(token)) throw new BadCredentialsException("Token Expired");
            String email = jwtUtils.getEmail(token);
            List<String> roles = jwtUtils.getRoles(token);
            String uniqueName = jwtUtils.getUniqueName(token);
            request = exchange.getRequest().mutate().headers(httpHeaders -> {
                httpHeaders.add("userEmail", email);
                httpHeaders.add("userRoles", roles.toString());
                httpHeaders.add("uniqueName", uniqueName);
            }).build();
        } catch (RuntimeException e) {
            throw new BadCredentialsException("JWT token validation failed. Reason: " + e.getMessage());
        }
        return chain.filter(exchange.mutate().request(request).build());
    }

    @Override
    public int getOrder() {
        return -1;
    }
}
