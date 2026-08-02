package astrazoey.lenientstacksize.mixin;

import astrazoey.lenientstacksize.StackSizeHelper;
import net.minecraft.world.item.ItemInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemInstance.class)
public interface ItemInstanceMixin {

    @Inject(method = "getMaxStackSize", at = @At("RETURN"), cancellable = true)
    private void modifyMaxCount(CallbackInfoReturnable<Integer> cir) {
        StackSizeHelper.modifyMaxStackSize(this, cir);
    }
}
