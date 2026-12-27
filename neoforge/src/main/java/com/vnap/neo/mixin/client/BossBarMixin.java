package com.vnap.neo.mixin.client;

import net.minecraft.client.gui.components.BossHealthOverlay;
import org.spongepowered.asm.mixin.Mixin;
//? if >=1.21.6 {
/*import com.vnap.neo.neoforge.client.event.CustomizeGuiOverlayEvent;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
*///?}

/**
 * A boss bar a listener draws itself (the Tocsin Golem's): from EventBus 7 (1.21.6) Forge's hook gives null for a
 * cancelled event, and the overlay asks that null how far down the next bar goes. The game stopped on the first frame
 * near the golem, and again each time the world was opened beside it.
 */
@SuppressWarnings("unused")
@Mixin(BossHealthOverlay.class)
public abstract class BossBarMixin {
	//? if >=26.1 {
	/*@Redirect(method = "extractRenderState", at = @At(value = "INVOKE", target = "Lnet/minecraftforge/client/event/CustomizeGuiOverlayEvent$BossEventProgress;getIncrement()I"))
	private int vnap$increment(net.minecraftforge.client.event.CustomizeGuiOverlayEvent.@Nullable BossEventProgress event) {
		return event != null ? event.getIncrement() : CustomizeGuiOverlayEvent.BossEventProgress.vnap$lastIncrement();
	}
	*///?} else if >=1.21.6 {
	/*@Redirect(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraftforge/client/event/CustomizeGuiOverlayEvent$BossEventProgress;getIncrement()I"))
	private int vnap$increment(net.minecraftforge.client.event.CustomizeGuiOverlayEvent.@Nullable BossEventProgress event) {
		return event != null ? event.getIncrement() : CustomizeGuiOverlayEvent.BossEventProgress.vnap$lastIncrement();
	}
	*///?}
}
