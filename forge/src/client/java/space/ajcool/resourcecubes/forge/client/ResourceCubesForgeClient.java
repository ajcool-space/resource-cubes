package space.ajcool.resourcecubes.forge.client;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import space.ajcool.resourcecubes.ResourceCubes;
import space.ajcool.resourcecubes.client.ResourceCubesClient;

@Mod.EventBusSubscriber(modid = ResourceCubes.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class ResourceCubesForgeClient
{
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event)
    {
        ResourceCubesClient.initClient();
    }
}