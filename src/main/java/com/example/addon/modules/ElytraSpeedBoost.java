package com.example.vc.modules;

import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.SettingGroup;

public class ElytraSpeedBoost extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();
    public final DoubleSetting slowThreshold = sgGeneral.add(new DoubleSetting.Builder()
        .name("slow-threshold")
        .description("大于55格/秒自动减速滑行")
        .defaultValue(55.0)
        .min(10.0)
        .max(120.0)
        .build()
    );

    public ElytraSpeedBoost() {
        super(VCAddon.VC, "ElytraSpeedBoost", "鞘翅提速，节省烟花火箭，超速自动滑行");
    }
}
