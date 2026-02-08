package com.percent.modernlighting;

public class Utils {

    public static int fakeLightLevel(int realLightLevel) {
        int fakeLightLevel = Math.min(realLightLevel + 7, 15);
        if (realLightLevel == 0) // If the real light level is 0 we should simply return 0 to make sure we cover all
                                 // cases
            return 0;
        return fakeLightLevel;
    }
}
