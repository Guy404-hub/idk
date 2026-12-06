package com.christmaslights;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.ArrayList;
import java.util.List;

public final class ModBlocks {
	private static final List<Item> ITEMS = new ArrayList<>();

	public static final Block PURPLE = register("christmas_lights_purple");
	public static final Block LIGHT_BLUE = register("christmas_lights_light_blue");
	public static final Block LIGHT_GREEN = register("christmas_lights_light_green");
	public static final Block RED = register("christmas_lights_red");
	public static final Block YELLOW = register("christmas_lights_yellow");

	private static Block register(String name) {
		Identifier id = ChristmasLights.id(name);

		ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, id);
		Block block = new WallLightsBlock(BlockBehaviour.Properties.of()
				.setId(blockKey)
				.noCollision()
				.noOcclusion()
				.instabreak()
				.lightLevel(state -> 10)
				.sound(SoundType.WOOL));
		Registry.register(BuiltInRegistries.BLOCK, blockKey, block);

		ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, id);
		BlockItem item = new BlockItem(block, new Item.Properties().setId(itemKey));
		Registry.register(BuiltInRegistries.ITEM, itemKey, item);
		ITEMS.add(item);
		return block;
	}

	public static void init() {
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS)
				.register(entries -> ITEMS.forEach(entries::accept));
	}

	private ModBlocks() {
	}
}
