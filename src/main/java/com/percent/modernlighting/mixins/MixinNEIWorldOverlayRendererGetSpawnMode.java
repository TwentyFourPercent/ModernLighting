package com.percent.modernlighting.mixins;

import codechicken.nei.WorldOverlayRenderer;
import com.percent.modernlighting.Utils;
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
        int fakeLightlevel;
        ExtendedBlockStorage extendedblockstorage = chunk.getBlockStorageArray()[y >> 4];
        int originalFakeLightLevel = extendedblockstorage == null ? (chunk.canBlockSeeTheSky(x, y, z) ? enumSkyBlock.defaultLightValue : 0) : (enumSkyBlock == EnumSkyBlock.Sky ? (chunk.worldObj.provider.hasNoSky ? 0 : extendedblockstorage.getExtSkylightValue(x, y & 15, z)) : (enumSkyBlock == EnumSkyBlock.Block ? Utils.fakeLightLevel(extendedblockstorage.getExtBlocklightValue(x, y & 15, z)) : enumSkyBlock.defaultLightValue));
        if(extendedblockstorage == null){ //If not a block
            if(chunk.canBlockSeeTheSky(x, y, z))
                fakeLightlevel = enumSkyBlock.defaultLightValue;
            else
                fakeLightlevel = 0;
        }// if a block
        else if(enumSkyBlock == EnumSkyBlock.Sky){//If we are checking for sky value
            if(chunk.worldObj.provider.hasNoSky)//No sky? then sky light level 0
                fakeLightlevel = 0;
            else//Else we do have access to sky
                fakeLightlevel = extendedblockstorage.getExtSkylightValue(x, y & 15, z);
        }//is block but not looking for sky level
        else if(enumSkyBlock == EnumSkyBlock.Block){//Looking for block light level on block
            fakeLightlevel = Utils.fakeLightLevel(extendedblockstorage.getExtBlocklightValue(x, y & 15, z));
        }
        else{
            fakeLightlevel = enumSkyBlock.defaultLightValue;
        }

        if(fakeLightlevel != originalFakeLightLevel){
            System.out.println("Original "+originalFakeLightLevel + " Fake: "+fakeLightlevel);
        }


        return originalFakeLightLevel;



    }
}

