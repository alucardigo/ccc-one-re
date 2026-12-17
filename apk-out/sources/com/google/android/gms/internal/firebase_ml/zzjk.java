package com.google.android.gms.internal.firebase_ml;

import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzjk implements zzjq {
    private final Logger logger;
    private final zzjq zzabv;
    private final int zzacn;
    private final Level zzaie;

    public zzjk(zzjq zzjqVar, Logger logger, Level level, int i) {
        this.zzabv = zzjqVar;
        this.logger = logger;
        this.zzaie = level;
        this.zzacn = i;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzjq
    public final void writeTo(OutputStream outputStream) throws IOException {
        zzjl zzjlVar = new zzjl(outputStream, this.logger, this.zzaie, this.zzacn);
        try {
            this.zzabv.writeTo(zzjlVar);
            zzjlVar.zzif().close();
            outputStream.flush();
        } catch (Throwable th) {
            zzjlVar.zzif().close();
            throw th;
        }
    }
}
