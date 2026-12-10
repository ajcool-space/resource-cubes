package space.ajcool.resourcecubes.forge;

import net.minecraft.core.registries.Registries;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.RegisterEvent;
import space.ajcool.resourcecubes.DebugCommands;
import space.ajcool.resourcecubes.ResourceCubes;

@Mod(ResourceCubes.MOD_ID)
public class ResourceCubesForge
{
    public ResourceCubesForge(FMLJavaModLoadingContext context)
    {
        ResourceCubes.init();

        RegisterCommandsEvent.BUS.addListener(
                event -> DebugCommands.register(event.getDispatcher())
        );

        RegisterEvent.getBus(context.getModBusGroup()).addListener(event ->
                event.register(
                        Registries.DEBUG_SUBSCRIPTION,
                        ResourceCubes.DROP_TIMER_ID,
                        () -> ResourceCubes.DROP_TIMER
                )
        );
    }
}