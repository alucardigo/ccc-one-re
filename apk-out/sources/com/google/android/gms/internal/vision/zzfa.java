package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzfa {
    private static final Class<?> zzrs = zzv("libcore.io.Memory");
    private static final boolean zzrt;

    static boolean zzdr() {
        return (zzrs == null || zzrt) ? false : true;
    }

    static Class<?> zzds() {
        return zzrs;
    }

    private static <T> Class<T> zzv(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static {
        zzrt = zzv("org.robolectric.Robolectric") != null;
    }
}
