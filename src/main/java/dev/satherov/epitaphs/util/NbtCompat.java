package dev.satherov.epitaphs.util;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.item.ItemStack;

import java.util.UUID;

/** Compatibility helpers for Minecraft 1.21.5+ NBT APIs. */
public final class NbtCompat {
    private NbtCompat() {}

    public static ItemStack readItemStack(HolderLookup.Provider provider, CompoundTag tag) {
        return TagValueInput.create(ProblemReporter.DISCARDING, provider, tag).read(ItemStack.MAP_CODEC).orElse(ItemStack.EMPTY);
    }

    public static CompoundTag saveItemStack(HolderLookup.Provider provider, ItemStack stack, CompoundTag target) {
        TagValueOutput output = TagValueOutput.createWithContext(ProblemReporter.DISCARDING, provider);
        output.store(ItemStack.MAP_CODEC, stack);
        target.merge(output.buildResult());
        return target;
    }

    /** Writes a UUID using vanilla's four-int NBT representation. */
    public static void putUUID(CompoundTag tag, String key, UUID uuid) {
        long most = uuid.getMostSignificantBits();
        long least = uuid.getLeastSignificantBits();
        tag.putIntArray(key, new int[] {
                (int) (most >>> 32), (int) most,
                (int) (least >>> 32), (int) least
        });
    }

    /** Reads the vanilla four-int UUID representation from a compound. */
    public static UUID getUUID(CompoundTag tag, String key) {
        int[] values = tag.getIntArray(key).orElseThrow(() -> new IllegalStateException("Missing UUID NBT field: " + key));
        if (values.length != 4) throw new IllegalStateException("Invalid UUID NBT field: " + key);
        long most = ((long) values[0] << 32) | (values[1] & 0xffffffffL);
        long least = ((long) values[2] << 32) | (values[3] & 0xffffffffL);
        return new UUID(most, least);
    }
}
