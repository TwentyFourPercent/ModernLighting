package com.percent.modernlighting.mixins;

import net.minecraft.entity.monster.EntityMob;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.World;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import com.percent.modernlighting.Utils;

@Mixin(EntityMob.class)
public class MixinEntityMobSpawningLightLevelOverride {

    @Redirect(
        method = "isValidLightLevel",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;getBlockLightValue(III)I"))
    private int fakeLightLevel(World world, int x, int y, int z) {
        System.out.println("The World is " + world);
        System.out.println("EnumSkyBlock.Sky " + EnumSkyBlock.Sky);
        System.out.println("Getting Subtraction amount? " + world.skylightSubtracted);
        int sky = (world.getSavedLightValue(EnumSkyBlock.Sky, x, y, z) - world.skylightSubtracted);
        int block = world.getSavedLightValue(EnumSkyBlock.Block, x, y, z);

        return Math.max(sky, Utils.fakeLightLevel(block)); // Only when trueLightLevel = 0 will we drop below 8 limit
                                                           // for most hostile mobs

    }
}
