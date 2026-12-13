package com.example.vc.modules;

import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.SettingGroup;

public class SlimeElytraFly extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();
    public final BoolSetting consumeDurability = sgGeneral.add(new BoolSetting.Builder()
        .name("consume-durability")
        .description("飞行时消耗鞘翅耐久，模仿原版")
        .defaultValue(true)
        .build()
    );

    public SlimeElytraFly() {
        super(VCAddon.VC, "SlimeElytraFly", "高仿Slime甲飞，服务器判定为鞘翅飞行");
    }
}
