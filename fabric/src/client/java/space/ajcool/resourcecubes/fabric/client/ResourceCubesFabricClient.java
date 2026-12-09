package space.ajcool.resourcecubes.fabric.client;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import space.ajcool.resourcecubes.ResourceCubes;
import space.ajcool.resourcecubes.client.ResourceCubesClient;

public class ResourceCubesFabricClient implements ClientModInitializer
{
    @Override
    public void onInitializeClient()
    {
        ResourceCubesClient.initClient();
    }
}