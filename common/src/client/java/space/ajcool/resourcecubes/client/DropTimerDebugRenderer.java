package space.ajcool.resourcecubes.client;

import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.debug.DebugRenderer;
import net.minecraft.gizmos.GizmoProperties;
import net.minecraft.gizmos.TextGizmo;
import net.minecraft.util.StringUtil;
import net.minecraft.util.debug.DebugValueAccess;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import space.ajcool.resourcecubes.ResourceCubes;

import static net.minecraft.gizmos.Gizmos.billboardText;

public class DropTimerDebugRenderer implements DebugRenderer.SimpleDebugRenderer
{
    @Override
    public void emitGizmos(double camX, double camY, double camZ, DebugValueAccess debugValues, Frustum frustum, float partialTicks)
    {
        debugValues.forEachEntity(ResourceCubes.DROP_TIMER, ((entity, ticks) ->
                billboardTextOverMob(entity, partialTicks, StringUtil.formatTickDuration(ticks, 20f)))
        );
    }

    private static void billboardTextOverMob(Entity entity, float partialTicks, String text) {
        Vec3 currentPosition = entity.getPosition(partialTicks);

        GizmoProperties properties =
                billboardText(
                        text,
                        currentPosition.add(0, 1.5, 0),
                        TextGizmo.Style.whiteAndCentered()
                );

        properties.setAlwaysOnTop();
    }
}
