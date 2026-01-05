package net.tarminarx.trxluckyclover.item.custom;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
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

    @Override
    public void appendHoverText(@NotNull ItemStack stack, Item.@NotNull TooltipContext context, List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
        tooltipComponents.add(Component.translatable("tooltip." + LuckyClover.MOD_ID + ".fleafclover.description"));
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
}
