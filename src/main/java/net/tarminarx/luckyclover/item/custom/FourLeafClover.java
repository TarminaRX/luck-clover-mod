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
    public static final ResourceLocation CLOVER_LUCK_ID = ResourceLocation.fromNamespaceAndPath(LuckyClover.MOD_ID, "clover_luck");

    public FourLeafClover(Properties properties) {
        super(properties);
    }
}
