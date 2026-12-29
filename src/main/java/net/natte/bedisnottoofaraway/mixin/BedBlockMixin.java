package net.natte.bedisnottoofaraway.mixin;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerPlayer.class)
public class BedBlockMixin {
	@Inject(method = "bedInRange(Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;)Z", at = @At("HEAD"), cancellable = true)
	public void isBedCloseEnough(BlockPos pos, Direction direction, CallbackInfoReturnable<Boolean> cir) {
		cir.setReturnValue(true);
	}
}
