package space.ajcool.resourcecubes;

import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.Identifier;
import net.minecraft.util.debug.DebugSubscription;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ResourceCubes
{
    public static final String MOD_ID = "resourcecubes";
    public static final String MOD_NAME = "Resource Cubes";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final Identifier DROP_TIMER_ID = Identifier.fromNamespaceAndPath(ResourceCubes.MOD_ID, "drop_timer");
    public static final DebugSubscription<Integer> DROP_TIMER = new DebugSubscription<>(ByteBufCodecs.VAR_INT);

    public static void init()
    {
        LOGGER.info("Resource Cubes Initialized");
    }
}
