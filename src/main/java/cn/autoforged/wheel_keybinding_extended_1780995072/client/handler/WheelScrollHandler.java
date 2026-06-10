package cn.autoforged.wheel_keybinding_extended_1780995072.client.handler;

import cn.autoforged.wheel_keybinding_extended_1780995072.WheelKeybindingExtendedMod;
import cn.autoforged.wheel_keybinding_extended_1780995072.client.ModKeyMappings;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.InputEvent;

@EventBusSubscriber(modid = WheelKeybindingExtendedMod.MODID, value = Dist.CLIENT)
public class WheelScrollHandler {

    @SubscribeEvent
    public static void onMouseScroll(InputEvent.MouseScrollingEvent event) {
        double delta = event.getScrollDeltaY();
        InputConstants.Key targetKey;
        if (delta > 0) {
            targetKey = ModKeyMappings.WHEEL_BACKWARD_KEY;
        } else if (delta < 0) {
            targetKey = ModKeyMappings.WHEEL_FORWARD_KEY;
        } else {
            return;
        }
        KeyMapping.click(targetKey);

        if (isAnyActionUsingWheelKey()) {
            event.setCanceled(true);
        }
    }

    private static boolean isAnyActionUsingWheelKey() {
        for (KeyMapping km : Minecraft.getInstance().options.keyMappings) {
            InputConstants.Key key = km.getKey();
            if ((key.equals(ModKeyMappings.WHEEL_FORWARD_KEY) || key.equals(ModKeyMappings.WHEEL_BACKWARD_KEY))
                    && km != ModKeyMappings.WHEEL_FORWARD.get() && km != ModKeyMappings.WHEEL_BACKWARD.get()) {
                return true;
            }
        }
        return false;
    }
}
