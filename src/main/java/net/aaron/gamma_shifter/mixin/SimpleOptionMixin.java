package net.aaron.gamma_shifter.mixin;

import com.mojang.serialization.Codec;
import net.minecraft.client.option.SimpleOption;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.text.Text;
import net.minecraft.text.TranslatableTextContent;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

/**
 * Spongepowered mixin that enables out-of-range gamma values to be set by bypassing range checks.
 */
@Mixin(SimpleOption.class)
public class SimpleOptionMixin {


    @Shadow @Final private Text text;

    private boolean gammaShifter$isGamma() {
        return text.getContent() instanceof TranslatableTextContent content
                && "options.gamma".equals(content.getKey());
    }

    @Inject(method = "getCodec", at = @At("HEAD"), cancellable = true)
    private void gammaShifter$codec(CallbackInfoReturnable<Codec<Double>> cir) {
        if (gammaShifter$isGamma()) cir.setReturnValue(Codec.DOUBLE);
    }

    @ModifyExpressionValue(method = "setValue", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/option/SimpleOption$Callbacks;validate(Ljava/lang/Object;)Ljava/util/Optional;"))
    private Optional<?> gammaShifter$validate(Optional<?> original, @Local(argsOnly = true) Object requested) {
        if (gammaShifter$isGamma() && requested instanceof Double value && Double.isFinite(value))
            return Optional.of(value);
        return original;
    }
}
