package space.ajcool.resourcecubes.neoforge.client;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import space.ajcool.resourcecubes.ResourceCubes;
import space.ajcool.resourcecubes.client.ResourceCubesClient;

@Mod(value = ResourceCubes.MOD_ID, dist = Dist.CLIENT)
public class ResourceCubesNeoForgeClient
{
    public ResourceCubesNeoForgeClient(IEventBus eventBus)
    {
        ResourceCubesClient.initClient();
    }
}