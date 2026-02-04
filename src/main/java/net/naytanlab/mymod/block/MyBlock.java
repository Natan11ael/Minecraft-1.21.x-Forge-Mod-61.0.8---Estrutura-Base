package net.naytanlab.mymod.block;

import net.naytanlab.mymod.MyMod;
import net.naytanlab.mymod.item.MyItem;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.eventbus.api.bus.BusGroup;

import java.util.function.Supplier;

public class MyBlock {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MyMod.MOD_ID);

    public static final RegistryObject<Block> MY_BLOCK_DEF = registerBlock("my_block_def", 
        () -> new Block(BlockBehaviour.Properties.of().setId(BLOCKS.key("my_block_def")).mapColor(MapColor.STONE).strength(2.0f).requiresCorrectToolForDrops().sound(SoundType.STONE))
    );
    public static final RegistryObject<Block> MY_BLOCK = registerBlock("my_block", 
        () -> new Block(BlockBehaviour.Properties.of().setId(BLOCKS.key("my_block")).mapColor(MapColor.STONE).strength(3.0f).requiresCorrectToolForDrops().sound(SoundType.STONE))
    );

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> blockSupplier) {
        RegistryObject<T> block = BLOCKS.register(name, blockSupplier);
        registerBlockItem(name, block);
        return block;
    }

    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block) {
        MyItem.ITEMS.register(name, 
            () -> new BlockItem(block.get(), new Item.Properties().setId(MyItem.ITEMS.key(name)).stacksTo(name.equals("my_block_def") ? 16 : 64))
        );
    }

    public static void register(BusGroup eventBus) {
        BLOCKS.register(eventBus);
    }
}
