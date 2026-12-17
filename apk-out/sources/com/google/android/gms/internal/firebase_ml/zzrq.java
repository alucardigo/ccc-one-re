package com.google.android.gms.internal.firebase_ml;

import android.graphics.Rect;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzrq {
    public static String zzbv(int i) {
        if (i == 1) {
            return "builtin/stable";
        }
        if (i != 2) {
            return null;
        }
        return "builtin/latest";
    }

    public static float zza(Float f) {
        if (f == null) {
            return 0.0f;
        }
        return f.floatValue();
    }

    private static int zzc(Integer num) {
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static String zzcd(String str) {
        return str == null ? "" : str;
    }

    public static Rect zza(zzkp zzkpVar, float f) {
        if (zzkpVar == null || zzkpVar.zzio() == null || zzkpVar.zzio().size() != 4) {
            return null;
        }
        int iMax = 0;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = 0;
        for (zzlm zzlmVar : zzkpVar.zzio()) {
            iMin = Math.min(zzc(zzlmVar.zziv()), iMin);
            iMin2 = Math.min(zzc(zzlmVar.zziw()), iMin2);
            iMax = Math.max(zzc(zzlmVar.zziv()), iMax);
            iMax2 = Math.max(zzc(zzlmVar.zziw()), iMax2);
        }
        return new Rect(Math.round(iMin * f), Math.round(iMin2 * f), Math.round(iMax * f), Math.round(iMax2 * f));
    }
}
