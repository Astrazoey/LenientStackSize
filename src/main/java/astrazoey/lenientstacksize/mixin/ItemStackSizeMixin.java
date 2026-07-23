package astrazoey.lenientstacksize.mixin;

import astrazoey.lenientstacksize.LenientStackSize;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemInstance.class)
public interface ItemStackSizeMixin {
    
    @Inject(method = "getMaxStackSize", at = @At("RETURN"), cancellable = true)
    private void modifyMaxCount(CallbackInfoReturnable<Integer> cir) {
        if (LenientStackSize.getConfig() != null) {
            if (!((Object) this instanceof ItemStack thisItem)) {
                return;
            }

            Identifier itemId = BuiltInRegistries.ITEM.getKey(thisItem.getItem());
            if (itemId != null) {
                Integer customStackSize = LenientStackSize.getConfig().getStackSize(itemId.toString());
                if (customStackSize != null && customStackSize > 0) {
                    cir.setReturnValue(customStackSize);
                }
            }
        }
    }
}
