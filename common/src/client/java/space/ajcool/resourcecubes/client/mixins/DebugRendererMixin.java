package space.ajcool.resourcecubes.client.mixins;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.debug.DebugRenderer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import space.ajcool.resourcecubes.client.DropTimerDebugRenderer;
import space.ajcool.resourcecubes.client.ResourceCubesClient;

import java.util.List;

@Mixin(DebugRenderer.class)
public abstract class DebugRendererMixin
{
    @Shadow @Final private List<DebugRenderer.SimpleDebugRenderer> renderers;

    @Inject(method = "refreshRendererList", at = @At("TAIL"))
    private void resourceCubes$addDropTimerRenderer(CallbackInfo callbackInfo)
    {
        if (!Minecraft.getInstance().debugEntries.isCurrentlyEnabled(ResourceCubesClient.DROP_TIMER_ENTRY)) return;

        this.renderers.add(new DropTimerDebugRenderer());
    }
}
