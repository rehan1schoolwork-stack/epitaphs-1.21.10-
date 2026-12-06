package dev.satherov.epitaphs;

import lombok.AccessLevel;
import lombok.extern.slf4j.Slf4j;

import dev.satherov.epitaphs.config.ConfigLoader;
import dev.satherov.epitaphs.core.EPRegistry;
import dev.satherov.epitaphs.core.event.GraveEvents;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.javafmlmod.FMLModContainer;
import net.neoforged.fml.loading.FMLLoader;
import net.minecraft.server.players.NameAndId;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.ExplosionEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;

@Slf4j(access = AccessLevel.PUBLIC)
@Mod(Epitaphs.MOD_ID)
public class Epitaphs {
    
    public static final String MOD_ID = "epitaphs";
    
    public Epitaphs(IEventBus bus, FMLModContainer container) {
        ConfigLoader.discover(container);
        EPRegistry.register(bus);

        // Register gameplay handlers directly on the NeoForge game bus.
        NeoForge.EVENT_BUS.addListener(GraveEvents.Common::onRegisterCommands);
        NeoForge.EVENT_BUS.addListener(EventPriority.LOWEST, true, LivingDeathEvent.class, GraveEvents.Common::onLivingDeath);
        NeoForge.EVENT_BUS.addListener(EventPriority.LOWEST, PlayerEvent.PlayerRespawnEvent.class, GraveEvents.Common::onPlayerRespawn);
        NeoForge.EVENT_BUS.addListener(ExplosionEvent.Detonate.class, GraveEvents.Common::onExplosionDetonate);
        NeoForge.EVENT_BUS.addListener(true, PlayerInteractEvent.RightClickBlock.class, GraveEvents.Common::onRightClickBlock);
        NeoForge.EVENT_BUS.addListener(ServerTickEvent.Post.class, GraveEvents.Common::scheduleBackup);
        
        NeoForge.EVENT_BUS.addListener(PlayerEvent.PlayerLoggedInEvent.class, event -> {
            if (FMLLoader.getCurrent().isProduction()) return;
            MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
            if (server == null) return;
            server.getPlayerList().op(new NameAndId(event.getEntity().getGameProfile().id(), event.getEntity().getGameProfile().name()));
        });
    }
    
    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(Epitaphs.MOD_ID, path);
    }
    
    public static ResourceLocation neo(String path) {
        return ResourceLocation.fromNamespaceAndPath("c", path);
    }
}
