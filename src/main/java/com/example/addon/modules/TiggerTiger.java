package com.example.vc.modules;

import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.SettingGroup;

public class TiggerTiger extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();
    public final DoubleSetting speed = sgGeneral.add(new DoubleSetting.Builder()
        .name("speed")
        .description("最大速度不超过65格/秒")
        .defaultValue(30.0)
        .min(1.0)
        .max(65.0)
        .build()
    );
    public final BoolSetting obstacleStop = sgGeneral.add(new BoolSetting.Builder()
        .name("obstacle-stop")
        .description("检测障碍物自动停下")
        .defaultValue(true)
        .build()
    );
    public final BoolSetting linkPathfind = sgGeneral.add(new BoolSetting.Builder()
        .name("link-pathfind")
        .description("联动自动寻路")
        .defaultValue(false)
        .build()
    );

    public TiggerTiger() {
        super(VCAddon.VC, "TiggerTiger", "模仿Rusher跳跳虎，可联动寻路");
    }
}
