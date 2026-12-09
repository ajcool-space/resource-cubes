package space.ajcool.resourcecubes.client;

import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.resources.ResourceKey;
import space.ajcool.resourcecubes.ResourceCubes;

public class ResourceCubesClient
{
    public static final ResourceKey<DebugScreenEntry> DROP_TIMER_ENTRY = ResourceKey.create(ClientRegistries.DEBUG_SCREEN_ENTRY, ResourceCubes.DROP_TIMER_ID);

    public static void initClient()
    {
        ResourceCubes.LOGGER.info("ResourceCubes initialized on the client!");
    }
}
