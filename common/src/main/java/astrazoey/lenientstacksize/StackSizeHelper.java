package astrazoey.lenientstacksize;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;


public class StackSizeHelper {

    public static void modifyMaxStackSize(Object stack, CallbackInfoReturnable<Integer> cir) {
        if (CommonClass.getConfig() == null) {
            return;
        }
        if (!(stack instanceof ItemStack itemStack)) {
            return;
        }

        Identifier itemId = BuiltInRegistries.ITEM.getKey(itemStack.getItem());
        if (itemId == null) {
            return;
        }

        Integer customStackSize = CommonClass.getConfig().getStackSize(itemId.toString());
        if (customStackSize != null && customStackSize > 0) {
            cir.setReturnValue(customStackSize);
        }
    }
}
