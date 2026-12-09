package space.ajcool.resourcecubes.client.mixins;

import net.minecraft.client.gui.components.debug.DebugEntryNoop;
import net.minecraft.client.gui.components.debug.DebugScreenEntries;
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import space.ajcool.resourcecubes.client.ResourceCubesClient;

@Mixin(DebugScreenEntries.class)
public abstract class DebugScreenEntriesMixin
{
    @Inject(method = "bootstrap", at = @At("TAIL"))
    private static void resourceCubes$registerDropTimerEntry(WritableRegistry<DebugScreenEntry> registry, CallbackInfo ci)
    {
        Registry.register(registry, ResourceCubesClient.DROP_TIMER_ENTRY, new DebugEntryNoop());
    }
}
