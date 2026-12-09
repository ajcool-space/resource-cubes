package space.ajcool.resourcecubes.fabric;

import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import space.ajcool.resourcecubes.DebugCommands;
import space.ajcool.resourcecubes.ResourceCubes;

public class ResourceCubesFabric implements ModInitializer
{
    @Override
    public void onInitialize()
    {
        ResourceCubes.init();

        Registry.register(BuiltInRegistries.DEBUG_SUBSCRIPTION, ResourceCubes.DROP_TIMER_ID, ResourceCubes.DROP_TIMER);

        CommandRegistrationCallback.EVENT.register(ResourceCubesFabric::registerCommandEvent);
    }

    public static void registerCommandEvent(CommandDispatcher<CommandSourceStack> dispatcher,
                                            CommandBuildContext buildContext,
                                            Commands.CommandSelection selection)
    {
        DebugCommands.register(dispatcher);
    }
}