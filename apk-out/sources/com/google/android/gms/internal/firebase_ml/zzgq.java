package com.google.android.gms.internal.firebase_ml;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class zzgq implements zzgt {
    private zzgz zzabo;
    private long zzabp;

    protected zzgq(String str) {
        this(str == null ? null : new zzgz(str));
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzgt
    public final boolean zzfr() {
        return true;
    }

    private zzgq(zzgz zzgzVar) {
        this.zzabp = -1L;
        this.zzabo = zzgzVar;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzgt
    public final long getLength() throws IOException {
        if (this.zzabp == -1) {
            this.zzabp = zzjh.zzb(this);
        }
        return this.zzabp;
    }

    protected final Charset zzfs() {
        zzgz zzgzVar = this.zzabo;
        if (zzgzVar == null || zzgzVar.zzfu() == null) {
            return zziw.UTF_8;
        }
        return this.zzabo.zzfu();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzgt
    public final String getType() {
        zzgz zzgzVar = this.zzabo;
        if (zzgzVar == null) {
            return null;
        }
        return zzgzVar.zzft();
    }
}
