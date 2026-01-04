package net.tarminarx.luckyclover.item.custom;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.tarminarx.luckyclover.LuckyClover;

public class FourLeafClover extends Item {
    private static final ResourceLocation CLOVER_LUCK_ID = ResourceLocation.fromNamespaceAndPath(LuckyClover.MOD_ID, "clover_luck");

    public FourLeafClover(Properties properties) {
        super(properties);
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
        if (entity instanceof Player player) {
            /*boolean isFirstStack = false;
            for (ItemStack itemStack : player.getInventory().items) {
                if (itemStack.getItem() instanceof FourLeafClover) {
                    if ItemStack == stack
                }
            }*/
            int cloverCount = 0;
            for (ItemStack itemStack : player.getInventory().items) {
                if (itemStack.getItem() instanceof FourLeafClover) {
                   cloverCount += itemStack.getCount();
                }
            }
            AttributeInstance luckAttribute = player.getAttribute(Attributes.LUCK);
            if (luckAttribute != null) {
                AttributeModifier currentLuckMod = luckAttribute.getModifier(CLOVER_LUCK_ID);

                if (cloverCount > 0) {
                    AttributeModifier updated = new AttributeModifier(
                            CLOVER_LUCK_ID,
                            cloverCount,
                            AttributeModifier.Operation.ADD_VALUE
                    );
                    if (currentLuckMod == null || currentLuckMod.amount() != cloverCount) {
                        luckAttribute.removeModifier(CLOVER_LUCK_ID);
                        luckAttribute.addOrReplacePermanentModifier(updated);
                    }
                } else if (currentLuckMod != null) {
                    luckAttribute.removeModifier(CLOVER_LUCK_ID);
                }


            }
        }
    }
}
