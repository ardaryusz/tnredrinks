package com.ardaryusz.tnredrinks;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.PotionItem;
import net.minecraft.world.World;

public class WaterCanItem extends PotionItem {
    public WaterCanItem(Settings settings) {
        super(settings);
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
        ItemStack result = super.finishUsing(stack, world, user);

        // If vanilla would directly return a glass bottle, return our empty can instead.
        if (result.isOf(Items.GLASS_BOTTLE)) {
            return new ItemStack(ModItems.EMPTY_CAN);
        }

        // If the stack wasn't fully consumed, vanilla usually inserts the bottle into the
        // player's inventory. Replace one inserted glass bottle with one empty can.
        if (user instanceof PlayerEntity player && !player.getAbilities().creativeMode) {
            for (int i = 0; i < player.getInventory().size(); i++) {
                ItemStack invStack = player.getInventory().getStack(i);
                if (invStack.isOf(Items.GLASS_BOTTLE)) {
                    invStack.decrement(1);

                    ItemStack emptyCan = new ItemStack(ModItems.EMPTY_CAN);
                    if (!player.getInventory().insertStack(emptyCan)) {
                        player.dropItem(emptyCan, false);
                    }
                    break;
                }
            }
        }

        return result;
    }
}