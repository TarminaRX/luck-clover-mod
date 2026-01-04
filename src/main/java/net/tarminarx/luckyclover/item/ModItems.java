package net.tarminarx.luckyclover.item;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.tarminarx.luckyclover.LuckyClover;
import net.tarminarx.luckyclover.item.custom.FourLeafClover;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(LuckyClover.MOD_ID);

    public static final DeferredItem<Item> LEAFCLOVER = ITEMS.register("fleafclover", () -> new FourLeafClover(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
