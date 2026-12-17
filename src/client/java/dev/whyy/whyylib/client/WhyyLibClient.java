package dev.whyy.whyylib.client;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WhyyLibClient implements ClientModInitializer {
    public static final String MOD_ID = "whyylib";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {}
}