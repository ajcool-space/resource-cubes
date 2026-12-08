package space.ajcool.resourcecubes.forge;

import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLEnvironment;
import space.ajcool.resourcecubes.DebugCommands;
import space.ajcool.resourcecubes.ResourceCubes;

@Mod(ResourceCubes.MOD_ID)
public class ResourceCubesForge
{
    public ResourceCubesForge()
    {
        boolean devMode = !FMLEnvironment.production;

        ResourceCubes.init(devMode);

        RegisterCommandsEvent.BUS.addListener(
                event -> DebugCommands.register(event.getDispatcher())
        );
    }
}