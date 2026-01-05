package net.tarminarx.trxluckyclover.item.custom;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.tarminarx.trxluckyclover.LuckyClover;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class FourLeafClover extends Item {
    public static final ResourceLocation CLOVER_LUCK_ID = ResourceLocation.fromNamespaceAndPath(LuckyClover.MOD_ID, "clover_luck");

    public FourLeafClover(Properties properties) {
        super(properties);
    }

    /*@Override
    public void appendHoverText(@NotNull ItemStack stack, Item.@NotNull TooltipContext context, List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
        if (context.level() != null && context.level().isClientSide) {
            Player player = net.minecraft.client.Minecraft.getInstance().player;
            if (player != null) {
                AttributeInstance luck = player.getAttribute(Attributes.LUCK);
                double cloverLuck = 0.0;

                if (luck != null) {
                    AttributeModifier mod = luck.getModifier(FourLeafClover.CLOVER_LUCK_ID);
                    if (mod != null) {
                        cloverLuck = mod.amount();
                    }
                }

                tooltipComponents.add(Component.translatable("tooltip." + LuckyClover.MOD_ID + ".fleafclover.currentluck", cloverLuck));
            }
        }
        tooltipComponents.add(Component.translatable("tooltip." + LuckyClover.MOD_ID + ".fleafclover.description"));
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }*/
}
