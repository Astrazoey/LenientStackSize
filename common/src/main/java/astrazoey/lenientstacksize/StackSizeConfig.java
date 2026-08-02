package astrazoey.lenientstacksize;

import astrazoey.lenientstacksize.platform.Services;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class StackSizeConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private static Path getConfigPath() {
        return Services.PLATFORM.getConfigDirectory().resolve("lenient_stack_size.json");
    }

    private Map<String, Integer> itemStackSizes = new HashMap<>();

    public static StackSizeConfig load() {
        Path configPath = getConfigPath();
        if (Files.exists(configPath)) {
            try {
                String json = Files.readString(configPath);
                return GSON.fromJson(json, StackSizeConfig.class);
            } catch (IOException e) {
                Constants.LOG.error("Failed to load config, using defaults", e);
                return createDefault();
            }
        } else {
            return createDefault();
        }
    }

    private static StackSizeConfig createDefault() {
        StackSizeConfig config = new StackSizeConfig();

        // Misc
        config.itemStackSizes.put("minecraft:ender_pearl", 64);
        config.itemStackSizes.put("minecraft:snowball", 64);
        config.itemStackSizes.put("minecraft:honey_bottle", 16);
        config.itemStackSizes.put("minecraft:armor_stand", 64);
        config.itemStackSizes.put("minecraft:cake", 64);

        // Eggs
        config.itemStackSizes.put("minecraft:egg", 64);
        config.itemStackSizes.put("minecraft:brown_egg", 64);
        config.itemStackSizes.put("minecraft:blue_egg", 64);

        // Minecarts
        config.itemStackSizes.put("minecraft:minecart", 64);
        config.itemStackSizes.put("minecraft:furnace_minecart", 16);
        config.itemStackSizes.put("minecraft:chest_minecart", 16);
        config.itemStackSizes.put("minecraft:tnt_minecart", 16);
        config.itemStackSizes.put("minecraft:hopper_minecart", 16);

        // Buckets
        config.itemStackSizes.put("minecraft:bucket", 64);
        config.itemStackSizes.put("minecraft:water_bucket", 16);
        config.itemStackSizes.put("minecraft:lava_bucket", 16);
        config.itemStackSizes.put("minecraft:milk_bucket", 16);
        config.itemStackSizes.put("minecraft:powder_snow_bucket", 16);

        // Potions
        config.itemStackSizes.put("minecraft:potion", 16);
        config.itemStackSizes.put("minecraft:splash_potion", 1);
        config.itemStackSizes.put("minecraft:lingering_potion", 1);

        // Beds
        config.itemStackSizes.put("minecraft:white_bed", 64);
        config.itemStackSizes.put("minecraft:orange_bed", 64);
        config.itemStackSizes.put("minecraft:magenta_bed", 64);
        config.itemStackSizes.put("minecraft:light_blue_bed", 64);
        config.itemStackSizes.put("minecraft:yellow_bed", 64);
        config.itemStackSizes.put("minecraft:lime_bed", 64);
        config.itemStackSizes.put("minecraft:pink_bed", 64);
        config.itemStackSizes.put("minecraft:gray_bed", 64);
        config.itemStackSizes.put("minecraft:light_gray_bed", 64);
        config.itemStackSizes.put("minecraft:cyan_bed", 64);
        config.itemStackSizes.put("minecraft:purple_bed", 64);
        config.itemStackSizes.put("minecraft:blue_bed", 64);
        config.itemStackSizes.put("minecraft:brown_bed", 64);
        config.itemStackSizes.put("minecraft:green_bed", 64);
        config.itemStackSizes.put("minecraft:red_bed", 64);
        config.itemStackSizes.put("minecraft:black_bed", 64);

        // Signs
        config.itemStackSizes.put("minecraft:oak_sign", 64);
        config.itemStackSizes.put("minecraft:spruce_sign", 64);
        config.itemStackSizes.put("minecraft:birch_sign", 64);
        config.itemStackSizes.put("minecraft:jungle_sign", 64);
        config.itemStackSizes.put("minecraft:acacia_sign", 64);
        config.itemStackSizes.put("minecraft:dark_oak_sign", 64);
        config.itemStackSizes.put("minecraft:mangrove_sign", 64);
        config.itemStackSizes.put("minecraft:cherry_sign", 64);
        config.itemStackSizes.put("minecraft:bamboo_sign", 64);
        config.itemStackSizes.put("minecraft:crimson_sign", 64);
        config.itemStackSizes.put("minecraft:warped_sign", 64);
        config.itemStackSizes.put("minecraft:pale_oak_sign", 64);

        // Hanging Signs
        config.itemStackSizes.put("minecraft:oak_hanging_sign", 64);
        config.itemStackSizes.put("minecraft:spruce_hanging_sign", 64);
        config.itemStackSizes.put("minecraft:birch_hanging_sign", 64);
        config.itemStackSizes.put("minecraft:jungle_hanging_sign", 64);
        config.itemStackSizes.put("minecraft:acacia_hanging_sign", 64);
        config.itemStackSizes.put("minecraft:dark_oak_hanging_sign", 64);
        config.itemStackSizes.put("minecraft:mangrove_hanging_sign", 64);
        config.itemStackSizes.put("minecraft:cherry_hanging_sign", 64);
        config.itemStackSizes.put("minecraft:bamboo_hanging_sign", 64);
        config.itemStackSizes.put("minecraft:crimson_hanging_sign", 64);
        config.itemStackSizes.put("minecraft:warped_hanging_sign", 64);
        config.itemStackSizes.put("minecraft:pale_oak_hanging_sign", 64);

        // Boats
        config.itemStackSizes.put("minecraft:oak_boat", 64);
        config.itemStackSizes.put("minecraft:spruce_boat", 64);
        config.itemStackSizes.put("minecraft:birch_boat", 64);
        config.itemStackSizes.put("minecraft:jungle_boat", 64);
        config.itemStackSizes.put("minecraft:acacia_boat", 64);
        config.itemStackSizes.put("minecraft:dark_oak_boat", 64);
        config.itemStackSizes.put("minecraft:mangrove_boat", 64);
        config.itemStackSizes.put("minecraft:cherry_boat", 64);
        config.itemStackSizes.put("minecraft:pale_oak_boat", 64);
        config.itemStackSizes.put("minecraft:bamboo_raft", 64);

        // Chest Boats
        config.itemStackSizes.put("minecraft:oak_chest_boat", 64);
        config.itemStackSizes.put("minecraft:spruce_chest_boat", 64);
        config.itemStackSizes.put("minecraft:birch_chest_boat", 64);
        config.itemStackSizes.put("minecraft:jungle_chest_boat", 64);
        config.itemStackSizes.put("minecraft:acacia_chest_boat", 64);
        config.itemStackSizes.put("minecraft:dark_oak_chest_boat", 64);
        config.itemStackSizes.put("minecraft:mangrove_chest_boat", 64);
        config.itemStackSizes.put("minecraft:cherry_chest_boat", 64);
        config.itemStackSizes.put("minecraft:pale_oak_chest_boat", 64);
        config.itemStackSizes.put("minecraft:bamboo_chest_raft", 64);

        // Stews
        config.itemStackSizes.put("minecraft:mushroom_stew", 16);
        config.itemStackSizes.put("minecraft:rabbit_stew", 16);
        config.itemStackSizes.put("minecraft:beetroot_soup", 16);
        config.itemStackSizes.put("minecraft:suspicious_stew", 16);

        // Music Discs
        config.itemStackSizes.put("minecraft:music_disc_13", 64);
        config.itemStackSizes.put("minecraft:music_disc_cat", 64);
        config.itemStackSizes.put("minecraft:music_disc_blocks", 64);
        config.itemStackSizes.put("minecraft:music_disc_chirp", 64);
        config.itemStackSizes.put("minecraft:music_disc_far", 64);
        config.itemStackSizes.put("minecraft:music_disc_mall", 64);
        config.itemStackSizes.put("minecraft:music_disc_mellohi", 64);
        config.itemStackSizes.put("minecraft:music_disc_stal", 64);
        config.itemStackSizes.put("minecraft:music_disc_strad", 64);
        config.itemStackSizes.put("minecraft:music_disc_ward", 64);
        config.itemStackSizes.put("minecraft:music_disc_11", 64);
        config.itemStackSizes.put("minecraft:music_disc_wait", 64);
        config.itemStackSizes.put("minecraft:music_disc_otherside", 64);
        config.itemStackSizes.put("minecraft:music_disc_5", 64);
        config.itemStackSizes.put("minecraft:music_disc_pigstep", 64);
        config.itemStackSizes.put("minecraft:music_disc_relic", 64);
        config.itemStackSizes.put("minecraft:music_disc_creator", 64);
        config.itemStackSizes.put("minecraft:music_disc_creator_music_box", 64);
        config.itemStackSizes.put("minecraft:music_disc_precipice", 64);
        config.itemStackSizes.put("minecraft:music_disc_lava_chicken", 64);
        config.itemStackSizes.put("minecraft:music_disc_tears", 64);
        config.itemStackSizes.put("minecraft:music_disc_bounce", 64);

        // Banners
        config.itemStackSizes.put("minecraft:white_banner", 64);
        config.itemStackSizes.put("minecraft:orange_banner", 64);
        config.itemStackSizes.put("minecraft:magenta_banner", 64);
        config.itemStackSizes.put("minecraft:light_blue_banner", 64);
        config.itemStackSizes.put("minecraft:yellow_banner", 64);
        config.itemStackSizes.put("minecraft:lime_banner", 64);
        config.itemStackSizes.put("minecraft:pink_banner", 64);
        config.itemStackSizes.put("minecraft:gray_banner", 64);
        config.itemStackSizes.put("minecraft:light_gray_banner", 64);
        config.itemStackSizes.put("minecraft:cyan_banner", 64);
        config.itemStackSizes.put("minecraft:purple_banner", 64);
        config.itemStackSizes.put("minecraft:blue_banner", 64);
        config.itemStackSizes.put("minecraft:brown_banner", 64);
        config.itemStackSizes.put("minecraft:green_banner", 64);
        config.itemStackSizes.put("minecraft:red_banner", 64);
        config.itemStackSizes.put("minecraft:black_banner", 64);

        // Save the default config
        config.save();
        return config;
    }

    public void save() {
        Path configPath = getConfigPath();
        try {
            Files.createDirectories(configPath.getParent());
            Files.writeString(configPath, GSON.toJson(this));
            Constants.LOG.info("Config saved to {}", configPath);
        } catch (IOException e) {
            Constants.LOG.error("Failed to save config", e);
        }
    }

    public Integer getStackSize(String itemId) {
        return itemStackSizes.get(itemId);
    }

    public Map<String, Integer> getItemStackSizes() {
        return itemStackSizes;
    }
}
