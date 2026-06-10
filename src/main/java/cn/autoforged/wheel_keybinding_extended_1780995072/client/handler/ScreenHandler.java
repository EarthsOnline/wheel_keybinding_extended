package cn.autoforged.wheel_keybinding_extended_1780995072.client.handler;

import cn.autoforged.wheel_keybinding_extended_1780995072.WheelKeybindingExtendedMod;
import cn.autoforged.wheel_keybinding_extended_1780995072.client.ModKeyMappings;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.options.controls.KeyBindsScreen;
import net.minecraft.network.chat.Component;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ScreenEvent;

@EventBusSubscriber(modid = WheelKeybindingExtendedMod.MODID, value = Dist.CLIENT)
public class ScreenHandler {

    @SubscribeEvent
    public static void onScreenInitPost(ScreenEvent.Init.Post event) {
        if (event.getScreen() instanceof PauseScreen) {
            int btnWidth = 150;
            int x = (event.getScreen().width - btnWidth) / 2;
            int y = (int) (event.getScreen().height * 0.60);
            event.addListener(Button.builder(
                    Component.translatable("gui." + WheelKeybindingExtendedMod.MODID + ".reset_wheel"),
                    btn -> resetAllWheelBindings()
            ).bounds(x, y, btnWidth, 20).build());
        }
    }

    private static void resetAllWheelBindings() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;
        for (KeyMapping km : mc.options.keyMappings) {
            if (km.getKey().equals(ModKeyMappings.WHEEL_FORWARD_KEY) || km.getKey().equals(ModKeyMappings.WHEEL_BACKWARD_KEY)) {
                km.setKeyModifierAndCode(net.neoforged.neoforge.client.settings.KeyModifier.NONE, InputConstants.UNKNOWN);
                mc.options.setKey(km, InputConstants.UNKNOWN);
            }
        }
    }

    @SubscribeEvent
    public static void onScreenMouseScrollPre(ScreenEvent.MouseScrolled.Pre event) {
        if (event.getScreen() instanceof KeyBindsScreen keyBindsScreen && keyBindsScreen.selectedKey != null) {
            KeyMapping selected = keyBindsScreen.selectedKey;
            double delta = event.getScrollDeltaY();

            if (selected != null) {
                InputConstants.Key targetKey = delta > 0
                        ? ModKeyMappings.WHEEL_FORWARD_KEY
                        : ModKeyMappings.WHEEL_BACKWARD_KEY;
                selected.setKeyModifierAndCode(net.neoforged.neoforge.client.settings.KeyModifier.NONE, targetKey);
                Minecraft.getInstance().options.setKey(selected, targetKey);
                keyBindsScreen.selectedKey = null;
                keyBindsScreen.lastKeySelection = net.minecraft.Util.getMillis();
                KeyMapping.resetMapping();
                event.setCanceled(true);
            }
        }
    }

    private static boolean isWheelMapping(KeyMapping mapping) {
        return mapping == ModKeyMappings.WHEEL_FORWARD.get() || mapping == ModKeyMappings.WHEEL_BACKWARD.get();
    }
}
