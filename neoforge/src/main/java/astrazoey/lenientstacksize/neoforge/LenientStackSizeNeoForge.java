package astrazoey.lenientstacksize.neoforge;

import astrazoey.lenientstacksize.CommonClass;
import astrazoey.lenientstacksize.Constants;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(Constants.MOD_ID)
public class LenientStackSizeNeoForge {

    public LenientStackSizeNeoForge(IEventBus modEventBus) {
        // Statically initialize in the register event, as per the project convention.
        // This mirrors how Fabric's ModInitializer#onInitialize triggers CommonClass.init().
        modEventBus.addListener(this::onRegister);
    }

    private void onRegister(RegisterEvent event) {
        CommonClass.init();
    }
}
