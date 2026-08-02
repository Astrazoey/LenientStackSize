package astrazoey.lenientstacksize;

import astrazoey.lenientstacksize.platform.Services;

/**
 * Common initialization logic shared across all loaders.
 */
public class CommonClass {

    private static StackSizeConfig config;

    /**
     * Runs the loader-agnostic initialization.
     * Each loader calls this from its own entrypoint.
     */
    public static void init() {
        Constants.LOG.info("Loading Lenient Stack Size configuration...");
        config = StackSizeConfig.load();
        Constants.LOG.info("Loaded {} item stack size overrides", config.getItemStackSizes().size());
    }

    public static StackSizeConfig getConfig() {
        return config;
    }
}
