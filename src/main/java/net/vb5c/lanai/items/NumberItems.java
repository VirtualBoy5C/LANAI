package net.vb5c.lanai.items;

import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.vb5c.lanai.LANAI;

public class NumberItems {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, LANAI.MOD_ID);


    public static final RegistryObject<Item> Number_0 = ITEMS.register("number_zero",
            () -> new Item( new Item.Properties() ) );

    public static final RegistryObject<Item> Number_1 = ITEMS.register("number_one",
            () -> new Item( new Item.Properties() ));

    public static final RegistryObject<Item> Number_2 = ITEMS.register("number_two",
            () -> new Item( new Item.Properties() ) );

    public static final RegistryObject<Item> Number_3 = ITEMS.register("number_three",
            () -> new Item( new Item.Properties() ) );

    public static final RegistryObject<Item> Number_4 = ITEMS.register("number_four",
            () -> new Item( new Item.Properties() ) );

    public static final RegistryObject<Item> Number_5 = ITEMS.register("number_five",
            () -> new Item( new Item.Properties() ) );

    public static final RegistryObject<Item> Number_6 = ITEMS.register("number_six",
            () -> new Item( new Item.Properties() ) );

    public static final RegistryObject<Item> Number_7 = ITEMS.register("number_seven",
            () -> new Item( new Item.Properties() ) );

    public static final RegistryObject<Item> Number_8 = ITEMS.register("number_eight",
            () -> new Item( new Item.Properties() ) );

    public static final RegistryObject<Item> Number_9 = ITEMS.register("number_nine",
            () -> new Item( new Item.Properties() ) );


    public static void registerItems(IEventBus eventBus) {

        ITEMS.register(eventBus);

    }

}
