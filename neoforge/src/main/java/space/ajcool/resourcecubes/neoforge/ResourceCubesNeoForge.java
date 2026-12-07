package space.ajcool.resourcecubes.neoforge;

import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import space.ajcool.resourcecubes.DebugCommands;
import space.ajcool.resourcecubes.ResourceCubes;

@Mod(ResourceCubes.MOD_ID)
public class ResourceCubesNeoForge
{
    public ResourceCubesNeoForge()
    {
        boolean devMode = !FMLEnvironment.isProduction();

        ResourceCubes.init(devMode);

        if (!devMode) return;

        NeoForge.EVENT_BUS.addListener(RegisterCommandsEvent.class,
                                       event -> DebugCommands.register(event.getDispatcher()));
    }
}