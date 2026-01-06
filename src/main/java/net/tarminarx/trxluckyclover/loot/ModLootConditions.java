package net.tarminarx.trxluckyclover.loot;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.tarminarx.trxluckyclover.LuckyClover;

import java.util.function.Supplier;

public class ModLootConditions {
    public static final DeferredRegister<LootItemConditionType> LOOT_CONDITIONS = DeferredRegister.create(Registries.LOOT_CONDITION_TYPE, LuckyClover.MOD_ID);

    public static final Supplier<LootItemConditionType> IS_CHEST_LOOT = LOOT_CONDITIONS.register("is_chest_loot", () -> new LootItemConditionType(ChestLootTableCondition.CODEC));

}
