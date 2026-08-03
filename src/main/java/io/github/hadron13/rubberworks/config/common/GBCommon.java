package io.github.hadron13.rubberworks.config.common;

import net.createmod.catnip.config.ConfigBase;

public class GBCommon extends ConfigBase {

    public final ConfigBool sapperRequiresNatural =
            b(true, "requireNaturalLeaves", Comments.natural);


    public static class Comments{
        static String natural = "Enable the sapper to require tree leaves to be natural, by worldgen or sapling (applies for leaf blocks that decay)";
    }


    @Override
    public String getName() {
        return "common";
    }
}
