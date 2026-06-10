package cn.autoforged.wheel_keybinding_extended_1780995072.client;

import cn.autoforged.wheel_keybinding_extended_1780995072.WheelKeybindingExtendedMod;
import com.mojang.brigadier.Command;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;

@EventBusSubscriber(modid = WheelKeybindingExtendedMod.MODID, value = Dist.CLIENT)
public class ModCommands {

    @SubscribeEvent
    public static void onRegisterClientCommands(RegisterClientCommandsEvent event) {
        event.getDispatcher().register(
                Commands.literal("mDisableWheelBind")
                        .executes(ctx -> {
                            Minecraft mc = Minecraft.getInstance();
                            if (mc.player == null) {
                                ctx.getSource().sendFailure(
                                        Component.translatable("commands." + WheelKeybindingExtendedMod.MODID + ".mDisableWheelBind.fail")
                                );
                                return 0;
                            }
                            int count = 0;
                            for (KeyMapping km : mc.options.keyMappings) {
                                InputConstants.Key currentKey = km.getKey();
                                if (currentKey.equals(ModKeyMappings.WHEEL_FORWARD_KEY) || currentKey.equals(ModKeyMappings.WHEEL_BACKWARD_KEY)) {
                                    km.setToDefault();
                                    mc.options.setKey(km, km.getDefaultKey());
                                    count++;
                                }
                            }
                            int finalCount = count;
                            ctx.getSource().sendSuccess(
                                    () -> Component.translatable("commands." + WheelKeybindingExtendedMod.MODID + ".mDisableWheelBind.success", finalCount),
                                    false
                            );
                            return Command.SINGLE_SUCCESS;
                        })
        );
    }
}