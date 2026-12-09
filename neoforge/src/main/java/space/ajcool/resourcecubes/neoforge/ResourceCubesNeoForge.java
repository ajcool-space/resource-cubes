package space.ajcool.resourcecubes.neoforge;

import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.registries.RegisterEvent;
import space.ajcool.resourcecubes.DebugCommands;
import space.ajcool.resourcecubes.ResourceCubes;

@Mod(ResourceCubes.MOD_ID)
public class ResourceCubesNeoForge
{
    public ResourceCubesNeoForge(IEventBus eventBus)
    {
        ResourceCubes.init();

        eventBus.addListener(RegisterEvent.class, ResourceCubesNeoForge::registerDebugEvent);

        NeoForge.EVENT_BUS.addListener(RegisterCommandsEvent.class, ResourceCubesNeoForge::registerCommandEvent);
    }

    private static void registerDebugEvent(RegisterEvent event)
    {
        event.register(
                Registries.DEBUG_SUBSCRIPTION,
                ResourceCubes.DROP_TIMER_ID,
                () -> ResourceCubes.DROP_TIMER
        );
    }

    private static void registerCommandEvent(RegisterCommandsEvent event)
    {
        DebugCommands.register(event.getDispatcher());
    }
}