package com.google.android.gms.internal.firebase_ml;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzjc implements Iterator<Map.Entry<String, Object>> {
    private final /* synthetic */ zzja zzahg;
    private int zzahh = -1;
    private zzjd zzahi;
    private Object zzahj;
    private boolean zzahk;
    private boolean zzahl;
    private zzjd zzahm;

    zzjc(zzja zzjaVar) {
        this.zzahg = zzjaVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.zzahl) {
            this.zzahl = true;
            this.zzahj = null;
            while (this.zzahj == null) {
                int i = this.zzahh + 1;
                this.zzahh = i;
                if (i >= this.zzahg.zzacg.zzagq.size()) {
                    break;
                }
                zzjd zzjdVarZzao = this.zzahg.zzacg.zzao(this.zzahg.zzacg.zzagq.get(this.zzahh));
                this.zzahi = zzjdVarZzao;
                this.zzahj = zzjdVarZzao.zzh(this.zzahg.object);
            }
        }
        return this.zzahj != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        zzml.checkState((this.zzahm == null || this.zzahk) ? false : true);
        this.zzahk = true;
        this.zzahm.zzb(this.zzahg.object, null);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Map.Entry<String, Object> next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.zzahm = this.zzahi;
        Object obj = this.zzahj;
        this.zzahl = false;
        this.zzahk = false;
        this.zzahi = null;
        this.zzahj = null;
        return new zziz(this.zzahg, this.zzahm, obj);
    }
}
