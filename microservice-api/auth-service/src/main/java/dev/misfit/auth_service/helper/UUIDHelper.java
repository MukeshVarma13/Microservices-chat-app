package dev.misfit.auth_service.helper;

import java.util.UUID;

public class UUIDHelper {

    public UUIDHelper(){
    }

    public static UUID parse(String uuid) {
        return UUID.fromString(uuid);
    }

    public static String parse(UUID uuid) {
        return String.valueOf(uuid);
    }
}
