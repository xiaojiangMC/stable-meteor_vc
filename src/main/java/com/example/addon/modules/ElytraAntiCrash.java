package com.example.vc.modules;

import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import net.minecraft.entity.player.PlayerEntity;

public class ElytraAntiCrash extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();
    public final DoubleSetting damageLimit = sgGeneral.add(new DoubleSetting.Builder()
        .name("max-crash-damage")
        .description("冲刺撞方块最多只扣5点")
        .defaultValue(5.0)
        .min(0.0)
        .build()
    );

    public ElytraAntiCrash() {
        super(VCAddon.VC, "ElytraAntiCrash", "鞘翅撞方块匀速滑行，限制撞击伤害");
    }

    public float modifyCrashDamage(PlayerEntity player, float originalDamage) {
        if (isActive() && player == mc.player) {
            return (float) Math.min(originalDamage, damageLimit.get());
        }
        return originalDamage;
    }
}
