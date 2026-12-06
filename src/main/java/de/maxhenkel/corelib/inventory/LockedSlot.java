package de.maxhenkel.corelib.inventory;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class LockedSlot extends Slot {

    protected boolean inputLocked;
    protected boolean outputLocked;

    public LockedSlot(Container inventoryIn, int index, int xPosition, int yPosition, Section section, boolean inputLocked, boolean outputLocked) {
        super(inventoryIn, index, xPosition, yPosition, section);
        this.inputLocked = inputLocked;
        this.outputLocked = outputLocked;
    }

    public LockedSlot(Container inventoryIn, int index, int xPosition, int yPosition, Section section) {
        this(inventoryIn, index, xPosition, yPosition, section, false, true);
    }

    @Override
    public boolean mayPickup(Player playerIn) {
        if (outputLocked) {
            return false;
        } else {
            return super.mayPickup(playerIn);
        }
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        if (inputLocked) {
            return false;
        } else {
            return super.mayPlace(stack);
        }
    }

}