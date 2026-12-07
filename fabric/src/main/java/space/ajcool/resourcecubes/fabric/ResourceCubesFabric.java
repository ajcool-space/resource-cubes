package space.ajcool.resourcecubes.fabric;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.loader.api.FabricLoader;
import space.ajcool.resourcecubes.DebugCommands;
import space.ajcool.resourcecubes.ResourceCubes;

public class ResourceCubesFabric implements ModInitializer
{
    @Override
    public void onInitialize()
    {
        boolean devMode = FabricLoader.getInstance().isDevelopmentEnvironment();

        ResourceCubes.init(devMode);

        if (!devMode) return;

        CommandRegistrationCallback.EVENT.register(((dispatcher, _, _) ->
                DebugCommands.register(dispatcher)));
    }
}