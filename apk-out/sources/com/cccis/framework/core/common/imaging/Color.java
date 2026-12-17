package com.cccis.framework.core.common.imaging;

/* JADX INFO: loaded from: classes7.dex */
public class Color {
    final int alpha;
    final int blue;
    final int green;
    final int red;

    public static Color fromArgb(int i, int i2, int i3, int i4) {
        return new Color(i, i2, i3, i4);
    }

    public Color(int i, int i2, int i3, int i4) {
        this.alpha = i;
        this.red = i2;
        this.green = i3;
        this.blue = i4;
    }

    public int getAlpha() {
        return this.alpha;
    }

    public int getRed() {
        return this.red;
    }

    public int getBlue() {
        return this.blue;
    }

    public int getGreen() {
        return this.green;
    }
}
