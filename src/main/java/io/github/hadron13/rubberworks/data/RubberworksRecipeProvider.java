package io.github.hadron13.rubberworks.data;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.titammods.titamlib.datagen.DataJson;
import com.titammods.titamlib.datagen.JsonProvider;
import io.github.hadron13.rubberworks.Rubberworks;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class RubberworksRecipeProvider extends JsonProvider {

    private static final String BOP = "biomesoplenty";

    public RubberworksRecipeProvider(PackOutput output) {
        super(output, Rubberworks.MODID, "Rubberworks Recipes");
    }

    @Override
    protected void gather() {
        createOverrides();
        crafting();
        processing();
        sapping();
    }

    private void createOverrides() {
        String sheet = ref("rubber_sheet");
        String block = ref("rubber_block");

        create("kinetics/belt_connector", DataJson.shaped(List.of("DDD"),
                Map.of("D", sheet),
                DataJson.item("create:belt_connector", 1)));
        create("kinetics/elevator_pulley", DataJson.shaped(List.of("B", "C", "I"),
                Map.of("B", "create:brass_casing", "C", block, "I", "#c:plates/iron"),
                DataJson.item("create:elevator_pulley", 1)));
        create("kinetics/hose_pulley", DataJson.shaped(List.of("B", "C", "I"),
                Map.of("B", "create:copper_casing", "C", block, "I", "#c:plates/copper"),
                DataJson.item("create:hose_pulley", 1)));
        create("kinetics/spout", DataJson.shaped(List.of("T", "P"),
                Map.of("P", sheet, "T", "create:copper_casing"),
                DataJson.item("create:spout", 1)));
        create("logistics/andesite_funnel", DataJson.shaped(List.of("A", "K"),
                Map.of("A", "create:andesite_alloy", "K", sheet),
                DataJson.item("create:andesite_funnel", 4)));
        create("logistics/andesite_tunnel", DataJson.shaped(List.of("AA", "KK"),
                Map.of("A", "create:andesite_alloy", "K", sheet),
                DataJson.item("create:andesite_tunnel", 4)));
        create("logistics/brass_funnel", DataJson.shaped(List.of("E", "A", "K"),
                Map.of("A", "#c:ingots/brass", "E", "create:electron_tube", "K", sheet),
                DataJson.item("create:brass_funnel", 3)));
        create("logistics/brass_tunnel", DataJson.shaped(List.of("E ", "AA", "KK"),
                Map.of("A", "#c:ingots/brass", "E", "create:electron_tube", "K", sheet),
                DataJson.item("create:brass_tunnel", 3)));
    }

    private void crafting() {
        recipe("crafting/compressor", DataJson.shaped(List.of("S", "R", "C"),
                Map.of("C", "create:industrial_iron_block", "R", "create:andesite_alloy_block", "S", "create:shaft"),
                DataJson.item(ref("compressor"), 1)));
        recipe("crafting/plunger", DataJson.shaped(List.of(" R ", " RR", "S  "),
                Map.of("R", ref("rubber_sheet"), "S", "minecraft:stick"),
                DataJson.item(ref("plunger"), 1)));
        recipe("crafting/rubber", DataJson.shaped(List.of("C"),
                Map.of("C", ref("rubber_block")),
                DataJson.item(ref("rubber"), 9)));
        recipe("crafting/rubber_block", DataJson.shaped(List.of("CCC", "CCC", "CCC"),
                Map.of("C", ref("rubber")),
                DataJson.item(ref("rubber_block"), 1)));
        recipe("crafting/rubber_sheet", DataJson.shaped(List.of("C"),
                Map.of("C", ref("rubber_sheet_block")),
                DataJson.item(ref("rubber_sheet"), 9)));
        recipe("crafting/rubber_sheet_block", DataJson.shaped(List.of("CCC", "CCC", "CCC"),
                Map.of("C", ref("rubber_sheet")),
                DataJson.item(ref("rubber_sheet_block"), 1)));
        recipe("crafting/sapper", DataJson.shaped(List.of(" S ", "CIS", " S "),
                Map.of("C", "create:andesite_casing", "I", "create:cogwheel", "S", "create:copper_sheet"),
                DataJson.item(ref("sapper"), 1)));
    }

    private void processing() {
        String flowers = "#minecraft:small_flowers";
        recipe("compacting/rubber", processing("create:compacting",
                array(DataJson.ingredient(flowers), DataJson.ingredient(flowers), DataJson.ingredient(flowers),
                        DataJson.ingredient(flowers), fluidIngredient("minecraft:water", 1000)),
                array(result(ref("rubber"), 1))));

        recipe("pressing/rubber_sheet", processing("create:pressing",
                array(DataJson.ingredient(ref("rubber"))),
                array(result(ref("rubber_sheet"), 1))));

        recipe("compressing/obsidian", heated(processing(ref("compressing"),
                array(fluidIngredient("minecraft:lava", 1000)),
                array(result("minecraft:obsidian", 1)))));
        recipe("compressing/rubber", heated(processing(ref("compressing"),
                array(fluidIngredient(ref("resin"), 500)),
                array(result(ref("rubber"), 2)))));
        recipe("compressing/rubber_warm", processing(ref("compressing"),
                array(fluidIngredient(ref("resin"), 500)),
                array(result(ref("rubber"), 1))));
    }

    private void sapping() {
        String resin = ref("resin");
        String lava = "minecraft:lava";
        String water = "minecraft:water";

        sap("acacia", "minecraft:acacia_log", "minecraft:acacia_leaves", resin, 40);
        sap("birch", "minecraft:birch_log", "minecraft:birch_leaves", resin, 40);
        sap("cherry", "minecraft:cherry_log", "minecraft:cherry_leaves", resin, 60);
        sap("crimson", "minecraft:crimson_stem", "minecraft:nether_wart_block", lava, 25);
        sap("dark_oak", "minecraft:dark_oak_log", "minecraft:dark_oak_leaves", resin, 50);
        sap("jungle", "minecraft:jungle_log", "minecraft:jungle_leaves", resin, 100);
        sap("oak", "minecraft:oak_log", "minecraft:oak_leaves", resin, 25);
        sap("spruce", "minecraft:spruce_log", "minecraft:spruce_leaves", resin, 50);
        sap("warped", "minecraft:warped_stem", "minecraft:warped_wart_block", lava, 25);

        sap("fir", "biomesoplenty:fir_log", "biomesoplenty:fir_leaves", resin, 25, BOP);
        sap("hellbark", "biomesoplenty:hellbark_log", "biomesoplenty:hellbark_leaves", lava, 150, BOP);
        sap("magic", "biomesoplenty:magic_log", "biomesoplenty:magic_leaves", "create:chocolate", 25, BOP);
        sap("mahogany", "biomesoplenty:mahogany_log", "biomesoplenty:mahogany_leaves", resin, 120, BOP);
        sap("orange_maple", "biomesoplenty:maple_log", "biomesoplenty:orange_maple_leaves", resin, 150, BOP);
        sap("palm", "biomesoplenty:palm_log", "biomesoplenty:palm_leaves", water, 500, BOP);
        sap("pine", "biomesoplenty:pine_log", "biomesoplenty:pine_leaves", resin, 40, BOP);
        sap("red_maple", "biomesoplenty:maple_log", "biomesoplenty:red_maple_leaves", resin, 150, BOP);
        sap("willow", "biomesoplenty:willow_log", "biomesoplenty:willow_leaves", water, 500, BOP);
        sap("yellow_maple", "biomesoplenty:maple_log", "biomesoplenty:yellow_maple_leaves", resin, 150, BOP);
    }

    private void sap(String name, String log, String leaves, String fluid, int amount, String... mods) {
        JsonObject json = processing(ref("sapping"),
                array(DataJson.ingredient(log), DataJson.ingredient(leaves)),
                array(DataJson.fluid(fluid, amount)));
        recipe("sapping/" + name, DataJson.withConditions(json, Arrays.stream(mods).map(DataJson::modLoaded).toList()));
    }

    private void recipe(String path, JsonObject json) {
        data("recipe", path, json);
    }

    private void create(String path, JsonObject json) {
        data("recipe", ResourceLocation.fromNamespaceAndPath("create", "crafting/" + path), json);
    }

    private static JsonObject processing(String type, JsonArray ingredients, JsonArray results) {
        JsonObject json = new JsonObject();
        json.addProperty("type", type);
        json.add("ingredients", ingredients);
        json.add("results", results);
        return json;
    }

    private static JsonObject heated(JsonObject json) {
        json.addProperty("heat_requirement", "heated");
        return json;
    }

    private static JsonObject fluidIngredient(String fluid, int amount) {
        JsonObject json = new JsonObject();
        json.addProperty("type", "neoforge:single");
        json.addProperty("amount", amount);
        json.addProperty("fluid", fluid);
        return json;
    }

    private static JsonObject result(String id, int count) {
        if (count != 1)
            return DataJson.item(id, count);
        JsonObject json = new JsonObject();
        json.addProperty("id", id);
        return json;
    }

    private static JsonArray array(JsonElement... values) {
        JsonArray array = new JsonArray();
        for (JsonElement value : values)
            array.add(value);
        return array;
    }
}
