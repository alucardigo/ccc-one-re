package com.google.android.gms.internal.firebase_ml;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzzd extends zzvw {
    private final zzzf zzcpe;
    private zzwa zzcpf = zzwk();
    private final /* synthetic */ zzza zzcpg;

    zzzd(zzza zzzaVar) {
        this.zzcpg = zzzaVar;
        this.zzcpe = new zzzf(zzzaVar, null);
    }

    private final zzwa zzwk() {
        if (this.zzcpe.hasNext()) {
            return (zzwa) ((zzwc) this.zzcpe.next()).iterator();
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzcpf != null;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzwa
    public final byte nextByte() {
        zzwa zzwaVar = this.zzcpf;
        if (zzwaVar == null) {
            throw new NoSuchElementException();
        }
        byte bNextByte = zzwaVar.nextByte();
        if (!this.zzcpf.hasNext()) {
            this.zzcpf = zzwk();
        }
        return bNextByte;
    }
}
