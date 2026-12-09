package space.ajcool.resourcecubes.client.mixins;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientDebugSubscriber;
import net.minecraft.util.debug.DebugSubscription;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import space.ajcool.resourcecubes.ResourceCubes;
import space.ajcool.resourcecubes.client.ResourceCubesClient;

import java.util.Set;

@Mixin(ClientDebugSubscriber.class)
public abstract class ClientDebugSubscriberMixin
{
    @Inject(method = "requestedSubscriptions", at = @At("RETURN"))
    private void resourceCubes$requestDropTimers(CallbackInfoReturnable<Set<DebugSubscription<?>>> callback)
    {
        if (!Minecraft.getInstance().debugEntries.isCurrentlyEnabled(ResourceCubesClient.DROP_TIMER_ENTRY)) return;

        callback.getReturnValue().add(ResourceCubes.DROP_TIMER);
    }
}
