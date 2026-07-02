package dev.misfit.groupsservice.helper;

import java.util.UUID;

public class UUIDHelper {
    private UUIDHelper() {
        /* This utility class should not be instantiated */
    }

    public static UUID parseUUID(String id){
        return UUID.fromString(id);
    }
}
