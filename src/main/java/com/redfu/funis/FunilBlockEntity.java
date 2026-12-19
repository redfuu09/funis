package com.redfu.funis;

import net.fabricmc.fabric.api.menu.v1.ExtendedMenuProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;

import java.util.List;

public class FunilBlockEntity extends BlockEntity implements WorldlyContainer, ExtendedMenuProvider<BlockPos> {
    private final ItemStack[] items = new ItemStack[5];
    private int cooldown = 0;

    public FunilBlockEntity(BlockPos pos, BlockState state) {
        super(FunisMod.HOPPER_TYPE, pos, state);
        for (int i = 0; i < 5; i++) items[i] = ItemStack.EMPTY;
    }

    public int tier() {
        return getBlockState().getBlock() instanceof FunilBlock funil ? funil.tier : 0;
    }

    public void tick(Level level, BlockPos pos, BlockState state) {
        if (level.hasNeighborSignal(pos)) return;
        if (cooldown > 0) { cooldown--; return; }
        int tier = tier();
        boolean moved = push(level, pos, state, FunilBlock.AMOUNT[tier]);
        moved |= pull(level, pos, FunilBlock.AMOUNT[tier]);
        if (moved) {
            cooldown = FunilBlock.COOLDOWN[tier];
            setChanged();
        }
    }

    private boolean push(Level level, BlockPos pos, BlockState state, int amount) {
        Direction facing = state.getValue(FunilBlock.FACING);
        BlockPos targetPos = pos.relative(facing);
        if (level.getBlockEntity(targetPos) instanceof Container target) {
            boolean any = false;
            int remaining = amount;
            for (int slot = 0; slot < 5 && remaining > 0; slot++) {
                if (items[slot].isEmpty()) continue;
                int moved = transfer(items, slot, target, facing.getOpposite(), remaining);
                remaining -= moved;
                any |= moved > 0;
            }
            return any;
        }
        return false;
    }

    private boolean pull(Level level, BlockPos pos, int amount) {
        boolean any = false;
        int remaining = amount;
        if (level.getBlockEntity(pos.above()) instanceof Container source) {
            int[] slots = source instanceof WorldlyContainer worldly
                    ? worldly.getSlotsForFace(Direction.DOWN)
                    : allSlots(source);
            for (int slot : slots) {
                if (remaining <= 0) break;
                if (source.getItem(slot).isEmpty()) continue;
                if (source instanceof WorldlyContainer worldly
                        && !worldly.canTakeItemThroughFace(slot, source.getItem(slot), Direction.DOWN)) continue;
                int moved = transferFrom(source, slot, remaining);
                remaining -= moved;
                any |= moved > 0;
            }
            if (any) source.setChanged();
            return any;
        }
        // suck dropped items above
        List<ItemEntity> entities = level.getEntitiesOfClass(ItemEntity.class,
                new AABB(pos.above()));
        for (ItemEntity entity : entities) {
            if (remaining <= 0) break;
            ItemStack stack = entity.getItem();
            int moved = insert(stack, remaining);
            if (moved > 0) {
                remaining -= moved;
                any = true;
                if (stack.isEmpty()) entity.discard();
                else entity.setItem(stack);
            }
        }
        return any;
    }

    private int[] allSlots(Container container) {
        int[] slots = new int[container.getContainerSize()];
        for (int i = 0; i < slots.length; i++) slots[i] = i;
        return slots;
    }

    private int transferFrom(Container source, int slot, int max) {
        ItemStack stack = source.getItem(slot);
        int moved = insert(stack.copy(), max);
        if (moved > 0) source.removeItem(slot, moved);
        return moved;
    }

    private int insert(ItemStack stack, int max) {
        int moved = 0;
        for (int i = 0; i < 5 && moved < max && !stack.isEmpty(); i++) {
            if (items[i].isEmpty()) {
                int take = Math.min(Math.min(stack.getCount(), max - moved), stack.getMaxStackSize());
                items[i] = stack.split(take);
                moved += take;
            } else if (ItemStack.isSameItemSameComponents(items[i], stack)) {
                int take = Math.min(Math.min(stack.getCount(), max - moved),
                        items[i].getMaxStackSize() - items[i].getCount());
                if (take > 0) {
                    items[i].grow(take);
                    stack.shrink(take);
                    moved += take;
                }
            }
        }
        return moved;
    }

    private int transfer(ItemStack[] from, int slot, Container target, Direction face, int max) {
        ItemStack stack = from[slot];
        int moved = 0;
        int[] slots = target instanceof WorldlyContainer worldly
                ? worldly.getSlotsForFace(face) : allSlots(target);
        for (int targetSlot : slots) {
            if (moved >= max || stack.isEmpty()) break;
            if (!target.canPlaceItem(targetSlot, stack)) continue;
            if (target instanceof WorldlyContainer worldly
                    && !worldly.canPlaceItemThroughFace(targetSlot, stack, face)) continue;
            ItemStack existing = target.getItem(targetSlot);
            if (existing.isEmpty()) {
                int take = Math.min(Math.min(stack.getCount(), max - moved), stack.getMaxStackSize());
                target.setItem(targetSlot, stack.split(take));
                moved += take;
            } else if (ItemStack.isSameItemSameComponents(existing, stack)) {
                int take = Math.min(Math.min(stack.getCount(), max - moved),
                        existing.getMaxStackSize() - existing.getCount());
                if (take > 0) {
                    existing.grow(take);
                    stack.shrink(take);
                    moved += take;
                }
            }
        }
        if (stack.isEmpty()) from[slot] = ItemStack.EMPTY;
        if (moved > 0) target.setChanged();
        return moved;
    }

    @Override public int getContainerSize() { return 5; }
    @Override public boolean isEmpty() {
        for (ItemStack stack : items) if (!stack.isEmpty()) return false;
        return true;
    }
    @Override public ItemStack getItem(int slot) { return items[slot]; }
    @Override public ItemStack removeItem(int slot, int amount) {
        ItemStack result = items[slot].split(amount);
        if (items[slot].isEmpty()) items[slot] = ItemStack.EMPTY;
        setChanged();
        return result;
    }
    @Override public ItemStack removeItemNoUpdate(int slot) {
        ItemStack result = items[slot];
        items[slot] = ItemStack.EMPTY;
        return result;
    }
    @Override public void setItem(int slot, ItemStack stack) {
        items[slot] = stack;
        setChanged();
    }
    @Override public boolean stillValid(Player player) {
        return Container.stillValidBlockEntity(this, player);
    }
    @Override public void clearContent() {
        for (int i = 0; i < 5; i++) items[i] = ItemStack.EMPTY;
    }
    @Override public int[] getSlotsForFace(Direction face) { return new int[]{0, 1, 2, 3, 4}; }
    @Override public boolean canPlaceItemThroughFace(int slot, ItemStack stack, Direction face) { return true; }
    @Override public boolean canTakeItemThroughFace(int slot, ItemStack stack, Direction face) { return true; }

    @Override public BlockPos getScreenOpeningData(ServerPlayer player) { return worldPosition; }
    @Override public Component getDisplayName() { return getBlockState().getBlock().getName(); }
    @Override public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
        return new FunilMenu(id, inventory, this);
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        for (int i = 0; i < 5; i++) out.store("item" + i, ItemStack.OPTIONAL_CODEC, items[i]);
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        for (int i = 0; i < 5; i++) {
            items[i] = in.read("item" + i, ItemStack.OPTIONAL_CODEC).orElse(ItemStack.EMPTY);
        }
    }
}
