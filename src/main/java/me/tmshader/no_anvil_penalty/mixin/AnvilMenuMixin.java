package me.tmshader.no_anvil_penalty.mixin;

import net.minecraft.world.inventory.AnvilMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(AnvilMenu.class)
public class AnvilMenuMixin {
    //? if >=1.20.5 {
    @ModifyArg(
        method = "createResult",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/item/ItemStack;set(Lnet/minecraft/core/component/DataComponentType;Ljava/lang/Object;)Ljava/lang/Object;",
            ordinal = 1
        ),
        index = 1
    )
    private Object zeroRepairCost(Object value) {
        return 0;
    }
    //?} else {
    /*@ModifyArg(
        method = "createResult",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/item/ItemStack;setRepairCost(I)V"
        ),
        index = 0
    )
    private int zeroRepairCost(int cost) {
        return 0;
    }*/
    //?}
}