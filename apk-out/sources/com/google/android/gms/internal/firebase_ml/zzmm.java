package com.google.android.gms.internal.firebase_ml;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzmm {
    private final int limit;
    private final zzlw zzakc;
    private final boolean zzakd;
    private final zzmq zzake;

    private zzmm(zzmq zzmqVar) {
        this(zzmqVar, false, zzma.zzajw, Integer.MAX_VALUE);
    }

    private zzmm(zzmq zzmqVar, boolean z, zzlw zzlwVar, int i) {
        this.zzake = zzmqVar;
        this.zzakd = false;
        this.zzakc = zzlwVar;
        this.limit = Integer.MAX_VALUE;
    }

    public static zzmm zza(zzlw zzlwVar) {
        zzml.checkNotNull(zzlwVar);
        return new zzmm(new zzmp(zzlwVar));
    }

    public final List<String> zza(CharSequence charSequence) {
        zzml.checkNotNull(charSequence);
        Iterator<String> itZza = this.zzake.zza(this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (itZza.hasNext()) {
            arrayList.add(itZza.next());
        }
        return Collections.unmodifiableList(arrayList);
    }
}
