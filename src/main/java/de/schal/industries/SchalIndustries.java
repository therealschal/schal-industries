package de.schal.industries;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class SchalIndustries implements ModInitializer {
    public static final String MOD_ID = "schal_industries";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Schal Industries is starting up!");
        // Common registries and systems will be initialized here.
    }
}
