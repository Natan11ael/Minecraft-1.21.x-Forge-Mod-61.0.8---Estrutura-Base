package net.naytanlab.mymod.tab;

import net.naytanlab.mymod.MyMod;
import net.naytanlab.mymod.item.MyItem;
import net.naytanlab.mymod.block.MyBlock;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraftforge.registries.RegistryObject;
//import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.eventbus.api.bus.BusGroup;

public class MyCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MyMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> MY_ITEMS_TAB = CREATIVE_MODE_TABS.register("my_items_tab",
        () -> CreativeModeTab.builder().icon(() -> new ItemStack(MyItem.MY_ITEM.get()))
            .title(Component.translatable("mymod.tab.my_items_tab"))
            .displayItems((parameters, output) -> {
                output.accept(MyItem.MY_ITEM_DEF.get());
                output.accept(MyItem.MY_ITEM.get());
            })
            .build()
    );

     public static final RegistryObject<CreativeModeTab> MY_BLOCKS_TAB = CREATIVE_MODE_TABS.register("my_blocks_tab",
        () -> CreativeModeTab.builder().icon(() -> new ItemStack(MyBlock.MY_BLOCK.get()))
        .withTabsBefore(MY_ITEMS_TAB.getId())
            .title(Component.translatable("mymod.tab.my_blocks_tab"))
            .displayItems((parameters, output) -> {
                output.accept(MyBlock.MY_BLOCK_DEF.get());
                output.accept(MyBlock.MY_BLOCK.get());
            })
            .build()
    );

    public static void register(BusGroup modBusGroup) {
        CREATIVE_MODE_TABS.register(modBusGroup);
    }
}