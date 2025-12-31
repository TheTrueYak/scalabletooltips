package net.yak.scalabletooltips.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.tooltip.TooltipComponent;
import net.minecraft.client.gui.tooltip.TooltipPositioner;
import net.minecraft.client.util.math.MatrixStack;
import net.yak.scalabletooltips.ScalableTooltipsConfig;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import java.util.List;

@Mixin(DrawContext.class)
public abstract class DrawContextMixin {

    @Shadow @Final private MatrixStack matrices;

    @WrapMethod(method = "drawTooltip(Lnet/minecraft/client/font/TextRenderer;Ljava/util/List;IILnet/minecraft/client/gui/tooltip/TooltipPositioner;)V")
    private void scalableTooltips$scaleTooltip(TextRenderer textRenderer, List<TooltipComponent> components, int x, int y, TooltipPositioner positioner, Operation<Void> original) {
        this.matrices.push();
        this.matrices.scale(ScalableTooltipsConfig.scale, ScalableTooltipsConfig.scale, 1);
        this.matrices.translate((x * (float) 1 / ScalableTooltipsConfig.scale) - x, (y * (float) 1 / ScalableTooltipsConfig.scale) - y, 0);
        original.call(textRenderer, components, x, y, positioner);
        this.matrices.pop();
    }

}
