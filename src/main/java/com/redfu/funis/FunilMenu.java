package com.redfu.funis;

import net.minecraft.core.BlockPos;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class FunilMenu extends AbstractContainerMenu {
    public FunilMenu(int id, Inventory inventory, BlockPos pos) {
        this(id, inventory, new SimpleContainer(5));
    }

    public FunilMenu(int id, Inventory inventory, Container container) {
        super(FunisMod.HOPPER_MENU, id);
        for (int i = 0; i < 5; i++) addSlot(new Slot(container, i, 44 + i * 18, 20));
        addStandardInventorySlots(inventory, 8, 51);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack result = ItemStack.EMPTY;
        Slot slot = slots.get(index);
        if (slot != null && slot.hasItem()) {
            ItemStack stack = slot.getItem();
            result = stack.copy();
            if (index < 5) {
                if (!moveItemStackTo(stack, 5, 41, true)) return ItemStack.EMPTY;
            } else {
                if (!moveItemStackTo(stack, 0, 5, false)) return ItemStack.EMPTY;
            }
            if (stack.isEmpty()) slot.setByPlayer(ItemStack.EMPTY);
            else slot.setChanged();
        }
        return result;
    }

    @Override
    public boolean stillValid(Player player) { return true; }
}
