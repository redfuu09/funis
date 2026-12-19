package com.redfu.funis;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.fabricmc.fabric.api.menu.v1.ExtendedMenuType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.Set;

public class FunisMod implements ModInitializer {
    public static final String MOD_ID = "funis";
    public static final Block[] HOPPERS = new Block[4];
    public static final Item[] HOPPER_ITEMS = new Item[4];
    public static BlockEntityType<FunilBlockEntity> HOPPER_TYPE;
    public static ExtendedMenuType<FunilMenu, BlockPos> HOPPER_MENU;

    @Override
    public void onInitialize() {
        String[] names = {"gold_hopper", "diamond_hopper", "netherite_hopper", "celestial_hopper"};
        for (int tier = 0; tier < 4; tier++) {
            ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK,
                    Identifier.fromNamespaceAndPath(MOD_ID, names[tier]));
            Block block = Registry.register(BuiltInRegistries.BLOCK, blockKey,
                    new FunilBlock(tier, BlockBehaviour.Properties.of()
                            .setId(blockKey)
                            .strength(3.0F + tier, 4.8F + tier * 2)
                            .requiresCorrectToolForDrops()
                            .noOcclusion()
                            .sound(SoundType.METAL)));
            HOPPERS[tier] = block;
            ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM,
                    Identifier.fromNamespaceAndPath(MOD_ID, names[tier]));
            HOPPER_ITEMS[tier] = Registry.register(BuiltInRegistries.ITEM, itemKey,
                    new BlockItem(block, new Item.Properties().setId(itemKey)));
        }
        ResourceKey<BlockEntityType<?>> typeKey = ResourceKey.create(Registries.BLOCK_ENTITY_TYPE,
                Identifier.fromNamespaceAndPath(MOD_ID, "funil"));
        HOPPER_TYPE = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, typeKey,
                new BlockEntityType<>(FunilBlockEntity::new, Set.of(HOPPERS)));

        ResourceKey<net.minecraft.world.inventory.MenuType<?>> menuKey = ResourceKey.create(
                Registries.MENU, Identifier.fromNamespaceAndPath(MOD_ID, "funil"));
        HOPPER_MENU = Registry.register(BuiltInRegistries.MENU, menuKey,
                new ExtendedMenuType<>(FunilMenu::new, BlockPos.STREAM_CODEC));

        ResourceKey<CreativeModeTab> tabKey = ResourceKey.create(Registries.CREATIVE_MODE_TAB,
                Identifier.fromNamespaceAndPath(MOD_ID, "funis"));
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, tabKey,
                FabricCreativeModeTab.builder()
                        .title(Component.translatable("itemGroup.funis"))
                        .icon(() -> new ItemStack(HOPPER_ITEMS[3]))
                        .build());
        CreativeModeTabEvents.modifyOutputEvent(tabKey).register(output -> {
            for (Item item : HOPPER_ITEMS) output.accept(item);
        });
    }
}
