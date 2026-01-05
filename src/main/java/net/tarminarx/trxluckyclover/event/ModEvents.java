package net.tarminarx.trxluckyclover.event;

import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.tarminarx.trxluckyclover.LuckyClover;
import net.tarminarx.trxluckyclover.item.custom.FourLeafClover;

@EventBusSubscriber(modid = LuckyClover.MOD_ID)
public class ModEvents {
    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();

        if (player.level().isClientSide());

        int cloverCount = 0;
        for (ItemStack itemStack : player.getInventory().items) {
            if (itemStack.getItem() instanceof FourLeafClover) {
                cloverCount += itemStack.getCount();
            }
        }
        AttributeInstance luckAttribute = player.getAttribute(Attributes.LUCK);
        if (luckAttribute != null) {
            AttributeModifier currentLuckMod = luckAttribute.getModifier(FourLeafClover.CLOVER_LUCK_ID);

            if (cloverCount > 0) {
                AttributeModifier updated = new AttributeModifier(
                        FourLeafClover.CLOVER_LUCK_ID,
                        cloverCount,
                        AttributeModifier.Operation.ADD_VALUE
                );
                if (currentLuckMod == null || currentLuckMod.amount() != cloverCount) {
                    luckAttribute.removeModifier(FourLeafClover.CLOVER_LUCK_ID);
                    luckAttribute.addOrReplacePermanentModifier(updated);
                }
            } else if (currentLuckMod != null) {
                luckAttribute.removeModifier(FourLeafClover.CLOVER_LUCK_ID);
            }


        }
    }
}
