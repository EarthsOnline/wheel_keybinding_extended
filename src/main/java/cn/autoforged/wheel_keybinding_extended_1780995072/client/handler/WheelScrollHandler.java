package cn.autoforged.wheel_keybinding_extended_1780995072.client.handler;

import cn.autoforged.wheel_keybinding_extended_1780995072.WheelKeybindingExtendedMod;
import cn.autoforged.wheel_keybinding_extended_1780995072.client.ModKeyMappings;
import net.minecraft.client.KeyMapping;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.InputEvent;

@EventBusSubscriber(modid = WheelKeybindingExtendedMod.MODID, value = Dist.CLIENT)
public class WheelScrollHandler {

    @SubscribeEvent
    public static void onMouseScroll(InputEvent.MouseScrollingEvent event) {
        double delta = event.getScrollDeltaY();
        if (delta > 0) {
            KeyMapping.click(ModKeyMappings.WHEEL_FORWARD_KEY);
        } else if (delta < 0) {
            KeyMapping.click(ModKeyMappings.WHEEL_BACKWARD_KEY);
        }
    }
}
