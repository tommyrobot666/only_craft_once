package lommie.onlycraftonce;

import lommie.onlycraftonce.platform.Services;
import lommie.onlycraftonce.yacl.YACLScreen;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(Constants.MOD_ID)
public class OnlyCraftOnce {

    public OnlyCraftOnce(FMLJavaModLoadingContext loadingContext) {
        CommonClass.init();

        // had to look deep in forge source code to find this
        if (Services.PLATFORM.isModLoaded(Constants.YACL_MODID))
            loadingContext.getContainer().registerExtensionPoint(
                    ConfigScreenHandler.ConfigScreenFactory.class,
                    () -> new ConfigScreenHandler.ConfigScreenFactory(
                            YACLScreen::generateScreen
                    )
            );
    }
}
