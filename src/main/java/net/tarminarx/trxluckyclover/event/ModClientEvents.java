package net.tarminarx.trxluckyclover.event;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.tarminarx.trxluckyclover.Config;
import net.tarminarx.trxluckyclover.LuckyClover;
import net.tarminarx.trxluckyclover.item.custom.FourLeafClover;

@EventBusSubscriber(modid = LuckyClover.MOD_ID, value = Dist.CLIENT)
public class ModClientEvents {
    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        if (!(stack.getItem() instanceof FourLeafClover)) return;

        Player player = event.getEntity();
        if (player == null) return;

        AttributeInstance luckAttr = player.getAttribute(Attributes.LUCK);
        if (luckAttr == null) return;

        AttributeModifier cloverMod = luckAttr.getModifier(FourLeafClover.CLOVER_LUCK_ID);
        double cloverLuck = (cloverMod != null) ? cloverMod.amount() : 0.0;

        if (cloverLuck > 0.0) {
            event.getToolTip().add(Component.translatable(
                    "tooltip." + LuckyClover.MOD_ID + ".fleafclover.currentluck", cloverLuck
            )
                            .withStyle(ChatFormatting.GREEN)
            );
        }
        event.getToolTip().add(Component.translatable("tooltip." + LuckyClover.MOD_ID + ".fleafclover.description", Config.LUCK_MULTIPLIER_CLOVER.get()));
    }
}
