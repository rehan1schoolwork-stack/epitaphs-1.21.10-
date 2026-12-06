package dev.satherov.epitaphs.util;

import net.minecraft.nbt.CompoundTag;

import java.util.UUID;

/** Compatibility helpers for Minecraft 1.21.5+ NBT APIs. */
public final class NbtCompat {
    private NbtCompat() {}

    /** Reads the vanilla four-int UUID representation from a compound. */
    public static UUID getUUID(CompoundTag tag, String key) {
        int[] values = tag.getIntArray(key).orElseThrow(() -> new IllegalStateException("Missing UUID NBT field: " + key));
        if (values.length != 4) throw new IllegalStateException("Invalid UUID NBT field: " + key);
        long most = ((long) values[0] << 32) | (values[1] & 0xffffffffL);
        long least = ((long) values[2] << 32) | (values[3] & 0xffffffffL);
        return new UUID(most, least);
    }
}
