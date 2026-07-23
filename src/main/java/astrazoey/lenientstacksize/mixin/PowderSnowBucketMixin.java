package astrazoey.lenientstacksize.mixin;

import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SolidBucketItem;
import net.minecraft.world.item.context.UseOnContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SolidBucketItem.class)
public class PowderSnowBucketMixin {
    
    @Inject(method = "useOn", at = @At(value = "INVOKE", 
            target = "Lnet/minecraft/world/entity/player/Player;setItemInHand(Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V"), 
            cancellable = true)
    private void fixStackedPowderSnowBucketUsage(UseOnContext context, CallbackInfoReturnable<InteractionResult> cir) {
        Player player = context.getPlayer();
        ItemStack stack = context.getItemInHand();
        
        // Only handle on server side and when stack has more than 1
        if (player != null && !context.getLevel().isClientSide() && stack.getCount() > 0) {
            // Manually handle the stack decrement and bucket return
            // stack.decrement(1);
            
            // Give player an empty bucket
            ItemStack emptyBucket = new ItemStack(Items.BUCKET);
            if (!player.getInventory().add(emptyBucket)) {
                player.drop(emptyBucket, false);
            }
            
            // Cancel the rest of the method (prevents vanilla's setStackInHand call)
            cir.setReturnValue(InteractionResult.SUCCESS);
        }
    }
}
