package com.google.android.gms.internal.firebase_ml;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzly extends zzlv {
    private final char zzajv;

    zzly(char c) {
        this.zzajv = c;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzlw
    public final boolean zzb(char c) {
        return c == this.zzajv;
    }

    public final String toString() {
        String strZzc = zzlw.zzc(this.zzajv);
        StringBuilder sb = new StringBuilder(String.valueOf(strZzc).length() + 18);
        sb.append("CharMatcher.is('");
        sb.append(strZzc);
        sb.append("')");
        return sb.toString();
    }
}
