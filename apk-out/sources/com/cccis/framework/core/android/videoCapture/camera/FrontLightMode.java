package com.cccis.framework.core.android.videoCapture.camera;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes7.dex */
public enum FrontLightMode {
    ON,
    AUTO,
    OFF;

    private static FrontLightMode parse(String str) {
        return str == null ? OFF : valueOf(str);
    }

    public static FrontLightMode readPref(SharedPreferences sharedPreferences) {
        return parse(OFF.toString());
    }
}
