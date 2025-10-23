package astrazoey.lenientstacksize;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LenientStackSize implements ModInitializer {
	public static final String MOD_ID = "lenient-stack-size";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    private static StackSizeConfig config;

	@Override
	public void onInitialize() {


		LOGGER.info("Loading Lenient Stack Size configuration...");
		config = StackSizeConfig.load();
		LOGGER.info("Loaded {} item stack size overrides", config.getItemStackSizes().size());
	}
	
	public static StackSizeConfig getConfig() {
		return config;
	}
}