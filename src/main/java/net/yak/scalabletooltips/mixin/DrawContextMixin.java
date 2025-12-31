package net.yak.scalabletooltips.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.tooltip.TooltipComponent;
import net.minecraft.client.gui.tooltip.TooltipPositioner;
import net.minecraft.util.Identifier;
import net.yak.scalabletooltips.ScalableTooltipsConfig;
import org.joml.Matrix3x2fStack;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import java.util.List;

@Mixin(DrawContext.class)
public abstract class DrawContextMixin {

    @Shadow @Final private Matrix3x2fStack matrices;

    @WrapMethod(method = "drawTooltipImmediately")
    private void scalableTooltips$scaleTooltip(TextRenderer textRenderer, List<TooltipComponent> components, int x, int y, TooltipPositioner positioner, @Nullable Identifier texture, Operation<Void> original) {
        this.matrices.pushMatrix();
        this.matrices.scale(ScalableTooltipsConfig.scale);
        this.matrices.translate((x * (float) 1 / ScalableTooltipsConfig.scale) - x, (y * (float) 1 / ScalableTooltipsConfig.scale) - y);
        original.call(textRenderer, components, x, y, positioner, texture);
        this.matrices.popMatrix();
    }

}
