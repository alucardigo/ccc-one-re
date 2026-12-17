package com.google.android.gms.internal.firebase_ml;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzgc {
    public static final String VERSION;
    public static final Integer zzaaj = 1;
    public static final Integer zzaak = 26;
    private static final Integer zzaal = 0;

    static {
        String strValueOf = String.valueOf((Object) 1);
        String strValueOf2 = String.valueOf((Object) 26);
        String strValueOf3 = String.valueOf((Object) 0);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 11 + String.valueOf(strValueOf2).length() + String.valueOf(strValueOf3).length());
        sb.append(strValueOf);
        sb.append(".");
        sb.append(strValueOf2);
        sb.append(".");
        sb.append(strValueOf3);
        sb.append("-SNAPSHOT");
        VERSION = sb.toString().toString();
    }
}
