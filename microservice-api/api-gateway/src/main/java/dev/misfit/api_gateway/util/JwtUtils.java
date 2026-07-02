package dev.misfit.api_gateway.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.List;

@Service
public class JwtUtils {

    @Value("${jwt.secret.key}")
    private String SECRET_KEY;
    @Value("${jwt.secret.access-ttl-seconds}")
    private Long ACCESS_TTL_SECONDS;

    private SecretKey getKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));
    }

    private Jws<Claims> parse(String token) {
        return Jwts.parser()
                .verifyWith(getKey())
                .build()
                .parseSignedClaims(token);
    }

    public void validateToken(String token) {
        parse(token);
    }

    public boolean isAccessToken(String token) {
        Claims c = parse(token).getPayload();
        return "access".equals(c.get("typ"));
    }

    public boolean isExpired(String token) {
        Date expiresIn = parse(token).getPayload().getExpiration();
        return !expiresIn.before(Date.from(Instant.now().plusSeconds(ACCESS_TTL_SECONDS)));
    }

    public List<String> getRoles(String token) {
        Claims c = parse(token).getPayload();
        return (List<String>) c.get("roles");
    }

    public String getEmail(String token) {
        Claims c = parse(token).getPayload();
        return (String) c.get("email");
    }

    public String getUniqueName(String token) {
        Claims c = parse(token).getPayload();
        return (String) c.get("uniqueName");
    }
}
