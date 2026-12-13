package com.example.vc.modules;

import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.SettingGroup;

public class FPSOptimizer extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();
    public final BoolSetting reduceParticles = sgGeneral.add(new BoolSetting.Builder()
        .name("reduce-particles")
        .description("减少粒子提升帧率")
        .defaultValue(true)
        .build()
    );

    public FPSOptimizer() {
        super(VCAddon.VC, "FPSOptimizer", "优化渲染，降低延迟、提升FPS");
    }
}
