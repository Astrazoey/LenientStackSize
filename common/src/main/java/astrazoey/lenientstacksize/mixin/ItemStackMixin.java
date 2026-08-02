package astrazoey.lenientstacksize.mixin;

import astrazoey.lenientstacksize.StackSizeHelper;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public class ItemStackMixin {

    @Inject(method = "getMaxStackSize", at = @At("RETURN"), cancellable = true, require = 0)
    private void modifyMaxCount(CallbackInfoReturnable<Integer> cir) {
        StackSizeHelper.modifyMaxStackSize(this, cir);
    }
}
