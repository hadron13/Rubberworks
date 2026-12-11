package io.github.hadron13.rubberworks.config.server;

import net.createmod.catnip.config.ConfigBase;

public class GBCompressor extends ConfigBase {

    public final ConfigBool fadingAsSmouldering =
            b(true, "fadingAsSmouldering", Comments.fading);
    public final ConfigFloat smoulderingSpeed =
            f(1.0f, 0.1f, 8.0f, "smoulderingSpeedMultiplier", Comments.smouldering);
    public final ConfigFloat kindledSpeed =
            f(1.0f, 0.1f, 8.0f, "kindledSpeedMultiplier", Comments.kindled);
    public final ConfigFloat seethingSpeed =
            f(1.5f, 0.1f, 8.0f, "seethingSpeedMultiplier", Comments.seething);

    @Override
    public String getName() {
        return "compressor";
    }

    private static class Comments {
        static String fading = "Treat FADING heat as SMOULDERING so the Compressor does not stall between heat levels";
        static String smouldering = "Compressor processing speed multiplier with SMOULDERING heat below it";
        static String kindled = "Compressor processing speed multiplier with KINDLED heat below it";
        static String seething = "Compressor processing speed multiplier with SEETHING heat below it";
    }
}
