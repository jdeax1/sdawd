package com.malzemeiadesi.mixin;

import com.malzemeiadesi.Refund;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Consumer;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {
    @Inject(method = "applyDamage", at = @At("HEAD"))
    private void malzemeiadesi$refund(int newDamage, ServerPlayer player, Consumer<Item> onBreak, CallbackInfo ci) {
        ItemStack stack = (ItemStack) (Object) this;
        if (player != null && !stack.isEmpty() && stack.isDamageableItem() && newDamage >= stack.getMaxDamage()) {
            Refund.give(stack, player);
        }
    }
}
