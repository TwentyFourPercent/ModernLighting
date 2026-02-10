package com.percent.modernlighting.mixins;

import net.minecraft.world.World;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(World.class) // target the class that actually defines the field
public abstract class MixinWorld {

    // The name you write here must match the de‑obfuscated name.
    // `remap = true` (default) tells Mixin to look up the SRG/obfuscated name
    @Shadow
    public int skylightSubtracted;

}
