package net.naytanlab.mymod.item;

import net.naytanlab.mymod.MyMod;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.eventbus.api.bus.BusGroup;

public class MyItem {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MyMod.MOD_ID);
    
    public static final RegistryObject<Item> MY_ITEM_DEF = ITEMS.register("my_item_def", 
        () -> new Item(new Item.Properties().setId(ITEMS.key("my_item_def")))
    );

    public static final RegistryObject<Item> MY_ITEM = ITEMS.register("my_item", 
        () -> new Item(new Item.Properties().setId(ITEMS.key("my_item")).stacksTo(16))
    );

    public static void register(BusGroup eventBus) {
        ITEMS.register(eventBus);
    }
}
