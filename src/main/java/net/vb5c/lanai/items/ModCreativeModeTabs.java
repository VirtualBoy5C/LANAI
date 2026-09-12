package net.vb5c.lanai.items;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.vb5c.lanai.LANAI;

public class ModCreativeModeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MOD_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, LANAI.MOD_ID);

    public static final RegistryObject<CreativeModeTab> Numbers_Tab = CREATIVE_MOD_TAB.register("mod_tab",
            () -> CreativeModeTab.builder()
                    .icon( () -> new ItemStack( NumberItems.Number_0.get() ) )
                    .title( Component.translatable("creativetab.mod_tab") )
                    .displayItems( (pParameters, pOutput) -> {

                        for( RegistryObject<Item> item : NumberItems.ITEMS.getEntries() ) {

                            pOutput.accept( item.get() );

                        }

                        for( RegistryObject<Item> item : LetterItems.ITEMS.getEntries() ) {

                            pOutput.accept( item.get() );

                        }

                    })
                    .build()
    );


    public static void registerTabs(IEventBus eventBus) {

        CREATIVE_MOD_TAB.register(eventBus);

    }
}
