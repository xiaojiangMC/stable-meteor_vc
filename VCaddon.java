package com.example.vc;

import com.example.vc.modules.*;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;

public class VCAddon extends MeteorAddon {
    public static final Category VC = new Category("VC");

    @Override
    public void onInitialize() {
        Modules.get().add(new ElytraAntiCrash());
        Modules.get().add(new SlimeElytraFly());
        Modules.get().add(new AimAssist());
        Modules.get().add(new FPSOptimizer());
        Modules.get().add(new TiggerTiger());
        Modules.get().add(new ElytraSpeedBoost());
        Modules.get().add(new SoundLocator());
        Modules.get().add(new ValuableItemESP());
    }

    @Override
    public String getPackage() {
        return "com.example.vc";
    }
}
