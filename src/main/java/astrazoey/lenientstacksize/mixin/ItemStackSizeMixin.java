package astrazoey.lenientstacksize.mixin;

import astrazoey.lenientstacksize.LenientStackSize;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public class ItemStackSizeMixin {
    
    @Inject(method = "getMaxCount", at = @At("RETURN"), cancellable = true)
    private void modifyMaxCount(CallbackInfoReturnable<Integer> cir) {
        if (LenientStackSize.getConfig() != null) {
            ItemStack thisItem = (ItemStack) (Object) this;
            Identifier itemId = Registries.ITEM.getId(thisItem.getItem());
            if (itemId != null) {
                Integer customStackSize = LenientStackSize.getConfig().getStackSize(itemId.toString());
                if (customStackSize != null && customStackSize > 0) {
                    cir.setReturnValue(customStackSize);
                }
            }
        }
    }
}