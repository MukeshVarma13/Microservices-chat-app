package dev.misfit.member_service.helper;

import java.util.UUID;

public class UUIDHelper {
    private UUIDHelper() {
        /* This utility class should not be instantiated */
    }

    public static UUID parseUUID(String id) {
        return UUID.fromString(id);
    }

    public static String parseUUID(UUID id) {
        return String.valueOf(id);
    }
}
