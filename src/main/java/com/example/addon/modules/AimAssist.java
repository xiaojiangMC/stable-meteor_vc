package com.example.vc.modules;

import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import net.minecraft.entity.Entity;

public class AimAssist extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();
    public final DoubleSetting range = sgGeneral.add(new DoubleSetting.Builder()
        .name("range")
        .description("检测实体范围")
        .defaultValue(60.0)
        .min(10.0)
        .max(120.0)
        .build()
    );

    public AimAssist() {
        super(VCAddon.VC, "AimAssist", "弓箭瞄准辅助，检测视线内玩家、怪物");
    }

    public boolean isValidTarget(Entity entity) {
        if (!isActive() || mc.world == null) return false;
        return entity.isAlive() && entity != mc.player && entity.squaredDistanceTo(mc.player) < range.get() * range.get();
    }
}
