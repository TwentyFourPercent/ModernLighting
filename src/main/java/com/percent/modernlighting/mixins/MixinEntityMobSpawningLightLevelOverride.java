package com.percent.modernlighting.mixins;

import net.minecraft.entity.monster.EntityMob;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import static java.lang.Math.min;

@Mixin(EntityMob.class)
public class MixinEntityMobSpawningLightLevelOverride {

    @Redirect(
        method = "isValidLightLevel",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;getBlockLightValue(III)I")
    )
    private int fakeLightLevel(World world, int x, int y, int z) {
        int trueLightLevel = world.getBlockLightValue(x, y, z);
        int sky = (world.getSavedLightValue(EnumSkyBlock.Sky, x, y, z) - world.skylightSubtracted);
        int block = world.getSavedLightValue(EnumSkyBlock.Block, x, y, z);
        System.out.println("Block: "+block + " Sky: "+ sky);

        int fakeLightLevel = Math.max(sky, block+7);
        fakeLightLevel = Math.min(fakeLightLevel, 15);


        System.out.println("Fake Light Level called true: "+trueLightLevel + " Fake level: " + (fakeLightLevel));
        return fakeLightLevel; //Only when trueLightLevel = 0 will we drop below 8 limit for most hostile mobs

    }
}

