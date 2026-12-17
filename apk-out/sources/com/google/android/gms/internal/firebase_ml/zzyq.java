package com.google.android.gms.internal.firebase_ml;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzyq<T> implements zzze<T> {
    private final zzyk zzcoe;
    private final boolean zzcof;
    private final zzzw<?, ?> zzcoo;
    private final zzwq<?> zzcop;

    private zzyq(zzzw<?, ?> zzzwVar, zzwq<?> zzwqVar, zzyk zzykVar) {
        this.zzcoo = zzzwVar;
        this.zzcof = zzwqVar.zze(zzykVar);
        this.zzcop = zzwqVar;
        this.zzcoe = zzykVar;
    }

    static <T> zzyq<T> zza(zzzw<?, ?> zzzwVar, zzwq<?> zzwqVar, zzyk zzykVar) {
        return new zzyq<>(zzzwVar, zzwqVar, zzykVar);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzze
    public final T newInstance() {
        return (T) this.zzcoe.zzuu().zzva();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzze
    public final boolean equals(T t, T t2) {
        if (!this.zzcoo.zzae(t).equals(this.zzcoo.zzae(t2))) {
            return false;
        }
        if (this.zzcof) {
            return this.zzcop.zzo(t).equals(this.zzcop.zzo(t2));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzze
    public final int hashCode(T t) {
        int iHashCode = this.zzcoo.zzae(t).hashCode();
        return this.zzcof ? (iHashCode * 53) + this.zzcop.zzo(t).hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzze
    public final void zze(T t, T t2) {
        zzzg.zza(this.zzcoo, t, t2);
        if (this.zzcof) {
            zzzg.zza(this.zzcop, t, t2);
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzze
    public final void zza(T t, zzaat zzaatVar) throws IOException {
        for (T t2 : this.zzcop.zzo(t)) {
            zzwt zzwtVar = (zzwt) t2.getKey();
            if (zzwtVar.zzuj() != zzaaq.MESSAGE || zzwtVar.zzuk() || zzwtVar.zzul()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (t2 instanceof zzxr) {
                zzaatVar.zza(zzwtVar.zzd(), (Object) ((zzxr) t2).zzvm().zztg());
            } else {
                zzaatVar.zza(zzwtVar.zzd(), t2.getValue());
            }
        }
        zzzw<?, ?> zzzwVar = this.zzcoo;
        zzzwVar.zzc(zzzwVar.zzae(t), zzaatVar);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1 A[EDGE_INSN: B:58:0x00a1->B:35:0x00a1 BREAK  A[LOOP:1: B:18:0x0059->B:63:0x0059], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.firebase_ml.zzze
    public final void zza(T t, byte[] bArr, int i, int i2, zzvq zzvqVar) throws IOException {
        int iZza;
        zzwz zzwzVar = (zzwz) t;
        zzzz zzzzVarZzxa = zzwzVar.zzclj;
        if (zzzzVarZzxa == zzzz.zzwz()) {
            zzzzVarZzxa = zzzz.zzxa();
            zzwzVar.zzclj = zzzzVarZzxa;
        }
        zzzz zzzzVar = zzzzVarZzxa;
        ((zzwz.zzc) t).zzvc();
        zzwz.zze zzeVar = null;
        while (i < i2) {
            int iZza2 = zzvr.zza(bArr, i, zzvqVar);
            int i3 = zzvqVar.zzchj;
            if (i3 == 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                zzvq zzvqVar2 = zzvqVar;
                int i5 = 0;
                zzvv zzvvVar = null;
                while (true) {
                    if (iZza2 >= i4) {
                        iZza = iZza2;
                        break;
                    }
                    iZza = zzvr.zza(bArr2, iZza2, zzvqVar2);
                    int i6 = zzvqVar2.zzchj;
                    int i7 = i6 >>> 3;
                    int i8 = i6 & 7;
                    if (i7 == 2) {
                        if (i8 != 0) {
                            if (i6 != 12) {
                                break;
                                break;
                            }
                            iZza2 = zzvr.zza(i6, bArr2, iZza, i4, zzvqVar2);
                        } else {
                            iZza2 = zzvr.zza(bArr2, iZza, zzvqVar2);
                            i5 = zzvqVar2.zzchj;
                            zzeVar = (zzwz.zze) this.zzcop.zza(zzvqVar2.zzit, this.zzcoe, i5);
                        }
                    } else {
                        if (i7 == 3) {
                            if (zzeVar != null) {
                                zzyz.zzwh();
                                throw new NoSuchMethodError();
                            }
                            if (i8 == 2) {
                                iZza2 = zzvr.zze(bArr2, iZza, zzvqVar2);
                                zzvvVar = (zzvv) zzvqVar2.zzchl;
                            }
                        }
                        if (i6 != 12) {
                            break;
                        } else {
                            iZza2 = zzvr.zza(i6, bArr2, iZza, i4, zzvqVar2);
                        }
                    }
                }
                if (zzvvVar != null) {
                    zzzzVar.zzb((i5 << 3) | 2, zzvvVar);
                }
                i = iZza;
                bArr = bArr2;
                i2 = i4;
                zzvqVar = zzvqVar2;
            } else if ((i3 & 7) == 2) {
                zzeVar = (zzwz.zze) this.zzcop.zza(zzvqVar.zzit, this.zzcoe, i3 >>> 3);
                if (zzeVar != null) {
                    zzyz.zzwh();
                    throw new NoSuchMethodError();
                }
                i = zzvr.zza(i3, bArr, iZza2, i2, zzzzVar, zzvqVar);
            } else {
                i = zzvr.zza(i3, bArr, iZza2, i2, zzvqVar);
            }
        }
        if (i != i2) {
            throw zzxk.zzvi();
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzze
    public final void zzq(T t) {
        this.zzcoo.zzq(t);
        this.zzcop.zzq(t);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzze
    public final boolean zzac(T t) {
        return this.zzcop.zzo(t).isInitialized();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzze
    public final int zzaa(T t) {
        zzzw<?, ?> zzzwVar = this.zzcoo;
        int iZzaf = zzzwVar.zzaf(zzzwVar.zzae(t));
        return this.zzcof ? iZzaf + this.zzcop.zzo(t).zzue() : iZzaf;
    }
}
