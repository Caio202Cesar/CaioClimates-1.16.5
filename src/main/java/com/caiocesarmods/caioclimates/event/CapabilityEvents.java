package com.caiocesarmods.caioclimates.event;

import com.caiocesarmods.caioclimates.CaioClimates;
import com.caiocesarmods.caioclimates.Climate.Drought.DroughtPattern;
import com.caiocesarmods.caioclimates.Climate.Moisture.MoistureProvider;
import com.caiocesarmods.caioclimates.Climate.Moisture.VegetationMoistureManager;
import com.caiocesarmods.caioclimates.Seasons.ISeasonData;
import com.caiocesarmods.caioclimates.Seasons.SeasonCapability;
import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;
import com.caiocesarmods.caioclimates.Seasons.WorldSeasonData;
import net.minecraft.util.text.NBTTextComponent;
import net.minecraft.world.World;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = CaioClimates.MOD_ID)
public class CapabilityEvents {

    @CapabilityInject(ISeasonData.class)
    public static Capability<ISeasonData> SEASON_DATA = null;

    @SubscribeEvent
    public static void attachCapabilities(AttachCapabilitiesEvent<World> event) {

        if (!(event.getObject() instanceof ServerWorld)) {
            return;
        }

        ServerWorld world = (ServerWorld) event.getObject();

        if (world.getDimensionKey() != World.OVERWORLD) {
            return;
        }

        event.addCapability(
                MoistureProvider.ID,
                new MoistureProvider()
        );
    }

    @SubscribeEvent
    public static void onWorldLoad(net.minecraftforge.event.world.WorldEvent.Load event) {

        if (!(event.getWorld() instanceof ServerWorld))
            return;

        ServerWorld world = (ServerWorld) event.getWorld();

        world.getCapability(MoistureProvider.MOISTURE_CAPABILITY).ifPresent(data -> {

            System.out.println("===== Moisture Capability =====");

            for (DroughtPattern pattern : DroughtPattern.values()) {

                System.out.println(
                        pattern.name() + " = " +
                                data.getMoisture(pattern));
            }

            System.out.println("===============================");
        });

    }

    private static boolean queueWasRunning = false;

    @SubscribeEvent
    public static void onWorldTick(TickEvent.WorldTickEvent event) {

        if (event.phase != TickEvent.Phase.END)
            return;

        if (!(event.world instanceof ServerWorld))
            return;

        ServerWorld world = (ServerWorld) event.world;

        // Overworld only
        if (world.getDimensionKey() != World.OVERWORLD)
            return;

        if (world.getDayTime() % 24000L == 0L) {
            VegetationMoistureManager.tick(world);
        }

        world.getCapability(SeasonCapability.SEASON_DATA).ifPresent(data -> {

            SeasonalPhase before = data.getPhase();

            data.updateSeason(SeasonalPhase.getPhase(world.getDayTime()));

            if (before != data.getPhase()) {
                System.out.println(
                        "Season changed: " +
                                before + " -> " +
                                data.getPhase() +
                                " | revision = " +
                                data.getRevision()
                );
            }

            //SeasonalPhase current = SeasonalPhase.getPhase(world.getDayTime());
            //data.updateSeason(current);
        });

        /*
        if (SeasonState.hasChanged(world)) {
            SeasonChangeManager.onSeasonChanged(world);
        }

        if (!SeasonChunkQueue.isEmpty()) {
            queueWasRunning = true;
        }

        if (SeasonChunkQueue.isEmpty()) {

            if (queueWasRunning) {
                System.out.println("Season queue finished.");
                queueWasRunning = false;
            }

            return;
        }

        PendingChunk pending = SeasonChunkQueue.poll();*/

    }

}
