package de.schal.industries.client;

import net.fabricmc.api.ClientModInitializer;
import de.schal.industries.SchalIndustries;

public final class SchalIndustriesClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        SchalIndustries.LOGGER.info("Schal Industries client initialized.");
        // Client-only screens, renderers and effects will be initialized here.
    }
}
