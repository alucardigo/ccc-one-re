package com.cccis.framework.core.common.imaging;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.cccis.framework.core.common.strings.MaskFormatter;

/* JADX INFO: loaded from: classes7.dex */
public class ColorUtil {
    public static Color interpolateColor(Color color, Color color2, float f) {
        int alpha = color.getAlpha();
        int red = color.getRed();
        int green = color.getGreen();
        int blue = color.getBlue();
        return new Color((int) (alpha + ((color2.getAlpha() - alpha) * f)), (int) (red + ((color2.getRed() - red) * f)), (int) (green + ((color2.getGreen() - green) * f)), (int) (blue + ((color2.getBlue() - blue) * f)));
    }

    public static String colorResToStr(Context context, int i) {
        return colorIntToStr(context, ContextCompat.getColor(context, i));
    }

    public static String colorIntToStr(Context context, int i) {
        return MaskFormatter.MaskEntities.DigitMask + Integer.toHexString(i);
    }
}
