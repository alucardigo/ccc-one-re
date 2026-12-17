package com.google.android.gms.internal.firebase_ml;

import java.util.Collection;
import java.util.HashSet;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzic {
    final zzhx zzaeg;
    Collection<String> zzael = new HashSet();

    public zzic(zzhx zzhxVar) {
        this.zzaeg = (zzhx) zzml.checkNotNull(zzhxVar);
    }

    public final zzhz zzhp() {
        return new zzhz(this);
    }

    public final zzic zza(Collection<String> collection) {
        this.zzael = collection;
        return this;
    }
}
