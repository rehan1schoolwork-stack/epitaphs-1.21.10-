package dev.satherov.epitaphs.common.block;

import dev.satherov.epitaphs.core.EPRegistry;

import dev.satherov.epitaphs.Epitaphs;
import dev.satherov.epitaphs.common.component.GraveData;
import dev.satherov.epitaphs.common.data.BackupType;
import dev.satherov.epitaphs.common.data.DataHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class GraveBlockEntity extends BlockEntity {
    
    public GraveBlockEntity(BlockPos pos, BlockState state) {
        super(EPRegistry.GRAVE_BLOCK_ENTITY.get(), pos, state);
    }

    @Override
    public void preRemoveSideEffects(BlockPos pos, BlockState state) {
        super.preRemoveSideEffects(pos, state);
        Level currentLevel = this.getLevel();
        if (!(currentLevel instanceof ServerLevel level)) return;

        MinecraftServer server = level.getServer();
        GraveData data = this.getData(EPRegistry.GRAVE_DATA);
        java.util.UUID uuid = data.owner();
        java.time.Instant timestamp = data.timestamp();
        java.util.List<ItemStack> items = DataHandler.gather(server, uuid, timestamp, BackupType.DEATH);
        if (!items.isEmpty()) {
            Epitaphs.log.info("Grave at {} for {} was broken, dropping {} items", pos, uuid, items.size());
            items.forEach(stack -> net.minecraft.world.level.block.Block.popResource(level, pos, stack));
        }
        DataHandler.invalidate(server, uuid, timestamp);
    }
}
