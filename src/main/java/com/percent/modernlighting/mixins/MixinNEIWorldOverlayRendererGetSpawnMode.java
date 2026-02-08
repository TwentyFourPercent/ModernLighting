package com.percent.modernlighting.mixins;

import codechicken.nei.WorldOverlayRenderer;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(WorldOverlayRenderer.class)
public abstract class MixinNEIWorldOverlayRendererGetSpawnMode {

    @Redirect(
        method = "getSpawnMode",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/world/chunk/Chunk;getSavedLightValue(Lnet/minecraft/world/EnumSkyBlock;III)I")
    )
    private static int fakeGetSavedLightValue(Chunk chunk, EnumSkyBlock enumSkyBlock, int x, int y, int z) {

        ExtendedBlockStorage extendedblockstorage = chunk.getBlockStorageArray()[y >> 4];
        return extendedblockstorage == null ? (chunk.canBlockSeeTheSky(x, y, z) ? enumSkyBlock.defaultLightValue : 0) : (enumSkyBlock == EnumSkyBlock.Sky ? (chunk.worldObj.provider.hasNoSky ? 0 : extendedblockstorage.getExtSkylightValue(x, y & 15, z)) : (enumSkyBlock == EnumSkyBlock.Block ? extendedblockstorage.getExtBlocklightValue(x, y & 15, z) +7 : enumSkyBlock.defaultLightValue));



    }
}

