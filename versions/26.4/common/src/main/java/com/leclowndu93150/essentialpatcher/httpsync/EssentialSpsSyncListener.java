package com.leclowndu93150.essentialpatcher.httpsync;

import net.minecraft.client.Minecraft;

import java.util.UUID;

public final class EssentialSpsSyncListener {

    private static boolean registered;

    private EssentialSpsSyncListener() {
    }

    public static void register() {
        if (registered) {
            return;
        }
        registered = true;
        Minecraft.getInstance().execute(ModernSps::listenForHosting);
    }

    static UUID localHost() {
        return ModernSps.localHost();
    }
}
