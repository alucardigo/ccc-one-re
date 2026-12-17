package com.google.android.gms.internal.vision;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzas extends ContentObserver {
    private final /* synthetic */ zzaq zzfr;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzas(zzaq zzaqVar, Handler handler) {
        super(null);
        this.zzfr = zzaqVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.zzfr.zzv();
    }
}
