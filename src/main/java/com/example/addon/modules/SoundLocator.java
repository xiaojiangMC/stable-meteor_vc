package com.example.vc.modules;

import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import net.minecraft.sound.SoundEvent;

public class SoundLocator extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();
    public final DoubleSetting maxDist = sgGeneral.add(new DoubleSetting.Builder()
        .name("max-distance")
        .description("声音检测最大距离")
        .defaultValue(64.0)
        .min(10.0)
        .max(128.0)
        .build()
    );

    public SoundLocator() {
        super(VCAddon.VC, "SoundLocator", "检测声源，显示距离");
    }

    public boolean shouldTrack(SoundEvent sound, double dist) {
        return isActive() && dist < maxDist.get();
    }
}
