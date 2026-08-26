package net.vb5c.lanai;

import com.mojang.logging.LogUtils;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.vb5c.lanai.items.ModCreativeModeTabs;
import net.vb5c.lanai.items.ModItems;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(LANAI.MOD_ID)
public class LANAI {

    public static final String MOD_ID = "lanai";

    private static final Logger LOGGER = LogUtils.getLogger();


    public LANAI(FMLJavaModLoadingContext context) {

        IEventBus modEventBus = context.getModEventBus();

        ModItems.registerItems(modEventBus);
        ModCreativeModeTabs.registerTabs(modEventBus);

        modEventBus.addListener(this::commonSetup);
        MinecraftForge.EVENT_BUS.register(this);
        modEventBus.addListener(this::addCreative);

    }

    private void commonSetup(final FMLCommonSetupEvent event) {

    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {

        if ( event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {

            event.accept(ModItems.Number_0);
            event.accept(ModItems.Number_1);
            event.accept(ModItems.Number_2);
            event.accept(ModItems.Number_3);
            event.accept(ModItems.Number_4);
            event.accept(ModItems.Number_5);
            event.accept(ModItems.Number_6);
            event.accept(ModItems.Number_7);
            event.accept(ModItems.Number_8);
            event.accept(ModItems.Number_9);

        }

    }


    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }


    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {

        }
    }
}
