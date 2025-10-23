package astrazoey.lenientstacksize.mixin;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.item.Items;
import net.minecraft.item.PowderSnowBucketItem;
import net.minecraft.util.ActionResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PowderSnowBucketItem.class)
public class PowderSnowBucketMixin {
    
    @Inject(method = "useOnBlock", at = @At(value = "INVOKE", 
            target = "Lnet/minecraft/entity/player/PlayerEntity;setStackInHand(Lnet/minecraft/util/Hand;Lnet/minecraft/item/ItemStack;)V"), 
            cancellable = true)
    private void fixStackedPowderSnowBucketUsage(ItemUsageContext context, CallbackInfoReturnable<ActionResult> cir) {
        PlayerEntity player = context.getPlayer();
        ItemStack stack = context.getStack();
        
        // Only handle on server side and when stack has more than 1
        if (player != null && !context.getWorld().isClient() && stack.getCount() > 0) {
            // Manually handle the stack decrement and bucket return
            // stack.decrement(1);
            
            // Give player an empty bucket
            ItemStack emptyBucket = new ItemStack(Items.BUCKET);
            if (!player.getInventory().insertStack(emptyBucket)) {
                player.dropItem(emptyBucket, false);
            }
            
            // Cancel the rest of the method (prevents vanilla's setStackInHand call)
            cir.setReturnValue(ActionResult.SUCCESS);
        }
    }
}
