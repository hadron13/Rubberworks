package io.github.hadron13.rubberworks.compat.heat;

import com.simibubi.create.content.processing.basin.BasinBlockEntity;
import com.simibubi.create.content.processing.burner.BlazeBurnerBlock;
import io.github.hadron13.rubberworks.config.RubberworksConfig;
import io.github.hadron13.rubberworks.config.server.GBCompressor;
import net.minecraft.world.level.block.state.BlockState;

public class CompressorHeat {

    public static BlazeBurnerBlock.HeatLevel heatOf(BlockState source) {
        BlazeBurnerBlock.HeatLevel heat = BasinBlockEntity.getHeatLevelOf(source);
        GBCompressor config = config();
        if (heat == BlazeBurnerBlock.HeatLevel.FADING && (config == null || config.fadingAsSmouldering.get()))
            return BlazeBurnerBlock.HeatLevel.SMOULDERING;
        return heat;
    }

    public static float speedMultiplier(BlazeBurnerBlock.HeatLevel heat) {
        GBCompressor config = config();
        if (config == null)
            return 1f;
        return switch (heat) {
            case SEETHING -> config.seethingSpeed.getF();
            case KINDLED -> config.kindledSpeed.getF();
            case SMOULDERING, FADING -> config.smoulderingSpeed.getF();
            default -> 1f;
        };
    }

    private static GBCompressor config() {
        if (RubberworksConfig.server() == null || RubberworksConfig.server().specification == null || !RubberworksConfig.server().specification.isLoaded())
            return null;
        return RubberworksConfig.server().compressor;
    }
}
