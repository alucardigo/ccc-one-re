package com.google.android.gms.internal.firebase_ml;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzka extends ThreadLocal<char[]> {
    zzka() {
    }

    @Override // java.lang.ThreadLocal
    protected final /* synthetic */ char[] initialValue() {
        return new char[1024];
    }
}
