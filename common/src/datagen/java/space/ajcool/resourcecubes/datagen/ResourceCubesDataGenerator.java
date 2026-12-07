package space.ajcool.resourcecubes.datagen;

import net.minecraft.SharedConstants;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.registries.VanillaRegistries;
import net.minecraft.util.Util;

import java.io.IOException;
import java.nio.file.Path;
import java.util.concurrent.CompletableFuture;

public final class ResourceCubesDataGenerator
{
    public static void main(String[] args) throws IOException
    {
        SharedConstants.tryDetectVersion();

        DataGenerator generator = new DataGenerator.Cached(Path.of(args[0]), SharedConstants.getCurrentVersion(), true);

        CompletableFuture<HolderLookup.Provider> world = CompletableFuture.supplyAsync(VanillaRegistries::createWorldLookup, Util.backgroundExecutor());
        CompletableFuture<HolderLookup.Provider> reloadable = world.thenApplyAsync(VanillaRegistries::createReloadableLookup, Util.backgroundExecutor());

        DataGenerator.PackGenerator pack = generator.getVanillaPack(true);
        pack.addProvider(output -> new ResourceCubesItemTagProvider(output, world));
        pack.addProvider(output -> ResourceCubesLootTables.provider(output, world, reloadable));

        generator.run();
        Util.shutdownExecutors();
    }
}
