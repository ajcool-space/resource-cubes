package space.ajcool.resourcecubes;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ResourceCubes
{
    public static final String MOD_ID = "resourcecubes";
    public static final String MOD_NAME = "Resource Cubes";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static boolean debugMode;


    public static void init(boolean debugMode)
    {
        ResourceCubes.debugMode = debugMode;

        LOGGER.info("Resource Cubes Initialized");
    }
}
