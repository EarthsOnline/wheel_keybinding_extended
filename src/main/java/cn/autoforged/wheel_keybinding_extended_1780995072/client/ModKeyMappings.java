package cn.autoforged.wheel_keybinding_extended_1780995072.client;

import cn.autoforged.wheel_keybinding_extended_1780995072.WheelKeybindingExtendedMod;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.settings.KeyConflictContext;
import net.neoforged.neoforge.common.util.Lazy;

@EventBusSubscriber(modid = WheelKeybindingExtendedMod.MODID, value = Dist.CLIENT)
public class ModKeyMappings {
    public static final String KEY_CATEGORY = "key.categories." + WheelKeybindingExtendedMod.MODID;

    public static final InputConstants.Key WHEEL_FORWARD_KEY = InputConstants.Type.MOUSE.getOrCreate(1000);
    public static final InputConstants.Key WHEEL_BACKWARD_KEY = InputConstants.Type.MOUSE.getOrCreate(1001);

    public static final Lazy<KeyMapping> WHEEL_FORWARD = Lazy.of(() -> new KeyMapping(
            "key." + WheelKeybindingExtendedMod.MODID + ".wheel_forward",
            KeyConflictContext.IN_GAME,
            InputConstants.Type.MOUSE,
            1000,
            KEY_CATEGORY
    ));

    public static final Lazy<KeyMapping> WHEEL_BACKWARD = Lazy.of(() -> new KeyMapping(
            "key." + WheelKeybindingExtendedMod.MODID + ".wheel_backward",
            KeyConflictContext.IN_GAME,
            InputConstants.Type.MOUSE,
            1001,
            KEY_CATEGORY
    ));

    @SubscribeEvent
    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(WHEEL_FORWARD.get());
        event.register(WHEEL_BACKWARD.get());
    }
}
