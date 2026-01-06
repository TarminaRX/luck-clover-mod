package net.tarminarx.trxluckyclover.loot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;
import net.tarminarx.trxluckyclover.Config;
import net.tarminarx.trxluckyclover.LuckyClover;

public class AddItemModifier extends LootModifier {
    public static final MapCodec<AddItemModifier> CODEC = RecordCodecBuilder.mapCodec(instance -> codecStart(instance).and(
            BuiltInRegistries.ITEM.byNameCodec()
            .fieldOf("item")
            .forGetter(e -> e.item))
            .apply(instance, AddItemModifier::new));
    private final Item item;

    protected AddItemModifier(LootItemCondition[] conditionsIn, Item item) {
        super(conditionsIn);
        this.item = item;
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        if (Config.ENABLE_LOOT_TABLE_DROPS.get()) {
            double randNumber = context.getRandom().nextDouble();

            double baseChance = Config.CLOVER_CHANCE.get();
            double finalChance = baseChance;

            Entity entity = context.getParamOrNull(LootContextParams.THIS_ENTITY);
            if (entity instanceof Player player) {
                double luck = player.getAttributeValue(Attributes.LUCK);
                if (luck > 0) {
                    finalChance = Math.min(finalChance + (luck * 0.05), 1.0);
                }
            }

            LuckyClover.LOGGER.info("Generated clover with chance {}", randNumber);
            if (randNumber <= finalChance) {
                int count = context.getRandom().nextInt(3) + 1;
                boolean found = false;
                for (ItemStack stack : generatedLoot) {
                    if (stack.is(item)) {
                        found = true;
                        stack.grow(count);
                        break;
                    }
                }

                if (!found) {
                    generatedLoot.add(new ItemStack(item, count));
                }
                // generatedLoot.add(new ItemStack(item, count));
            }
        }
        return generatedLoot;
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}
