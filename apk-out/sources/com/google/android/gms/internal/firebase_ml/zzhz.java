package com.google.android.gms.internal.firebase_ml;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzhz implements zzjm {
    private final zzhx zzaeg;
    private final Set<String> zzaei;

    protected zzhz(zzic zzicVar) {
        this.zzaeg = zzicVar.zzaeg;
        this.zzaei = new HashSet(zzicVar.zzael);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzjm
    public final <T> T zza(InputStream inputStream, Charset charset, Class<T> cls) throws IOException {
        zzib zzibVarZza = this.zzaeg.zza(inputStream, charset);
        if (!this.zzaei.isEmpty()) {
            try {
                boolean z = (zzibVarZza.zza(this.zzaei) == null || zzibVarZza.zzhd() == zzih.END_OBJECT) ? false : true;
                Object[] objArr = {this.zzaei};
                if (!z) {
                    throw new IllegalArgumentException(zzms.zzb("wrapper key(s) not found: %s", objArr));
                }
            } catch (Throwable th) {
                zzibVarZza.close();
                throw th;
            }
        }
        return (T) zzibVarZza.zza(cls, true, null);
    }

    public final zzhx zzfp() {
        return this.zzaeg;
    }

    public final Set<String> zzgu() {
        return Collections.unmodifiableSet(this.zzaei);
    }
}
