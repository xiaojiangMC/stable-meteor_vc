package com.example.addon;

import com.example.addon.modules.*;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;

public class AddonTemplate extends MeteorAddon {
    public static final Category VC = new Category("VC");

    @Override
    public void onInitialize() {
        Modules.get().add(new ShieldDoor());
        Modules.get().add(new AutoKill());
        Modules.get().add(new AutoSand());
        Modules.get().add(new AutoXpRepair());
        Modules.get().add(new AutoTotem());
        Modules.get().add(new Velocity());
        Modules.get().add(new Sprint());
        Modules.get().add(new SimpleEsp());
    }

    @Override
    public String getPackage() {
        return "com.example.addon";
    }
}
