package com.example.vc.mixin;

import com.example.vc.VCAddon;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(ClientPlayerEntity.class)
public abstract class MixinClientPlayerEntity {
    // 在这里注入鞘翅飞行、速度相关钩子
}
