package com.google.android.gms.internal.vision;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzii<T> implements zzir<T> {
    private final zzic zzze;
    private final boolean zzzf;
    private final zzjj<?, ?> zzzo;
    private final zzgf<?> zzzp;

    private zzii(zzjj<?, ?> zzjjVar, zzgf<?> zzgfVar, zzic zzicVar) {
        this.zzzo = zzjjVar;
        this.zzzf = zzgfVar.zze(zzicVar);
        this.zzzp = zzgfVar;
        this.zzze = zzicVar;
    }

    static <T> zzii<T> zza(zzjj<?, ?> zzjjVar, zzgf<?> zzgfVar, zzic zzicVar) {
        return new zzii<>(zzjjVar, zzgfVar, zzicVar);
    }

    @Override // com.google.android.gms.internal.vision.zzir
    public final T newInstance() {
        return (T) this.zzze.zzgj().zzgb();
    }

    @Override // com.google.android.gms.internal.vision.zzir
    public final boolean equals(T t, T t2) {
        if (!this.zzzo.zzw(t).equals(this.zzzo.zzw(t2))) {
            return false;
        }
        if (this.zzzf) {
            return this.zzzp.zzf(t).equals(this.zzzp.zzf(t2));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.vision.zzir
    public final int hashCode(T t) {
        int iHashCode = this.zzzo.zzw(t).hashCode();
        return this.zzzf ? (iHashCode * 53) + this.zzzp.zzf(t).hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.vision.zzir
    public final void zzd(T t, T t2) {
        zzit.zza(this.zzzo, t, t2);
        if (this.zzzf) {
            zzit.zza(this.zzzp, t, t2);
        }
    }

    @Override // com.google.android.gms.internal.vision.zzir
    public final void zza(T t, zzkg zzkgVar) throws IOException {
        for (T t2 : this.zzzp.zzf(t)) {
            zzgk zzgkVar = (zzgk) t2.getKey();
            if (zzgkVar.zzft() != zzkd.MESSAGE || zzgkVar.zzfu() || zzgkVar.zzfv()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (t2 instanceof zzhf) {
                zzkgVar.zza(zzgkVar.zzag(), (Object) ((zzhf) t2).zzgw().zzdk());
            } else {
                zzkgVar.zza(zzgkVar.zzag(), t2.getValue());
            }
        }
        zzjj<?, ?> zzjjVar = this.zzzo;
        zzjjVar.zzc(zzjjVar.zzw(t), zzkgVar);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c2 A[EDGE_INSN: B:61:0x00c2->B:33:0x00c2 BREAK  A[LOOP:1: B:17:0x0069->B:64:0x0069], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.vision.zzir
    public final void zza(T t, byte[] bArr, int i, int i2, zzfb zzfbVar) throws IOException {
        int iZza;
        zzgs zzgsVar = (zzgs) t;
        zzjm zzjmVarZzih = zzgsVar.zzwj;
        if (zzjmVarZzih == zzjm.zzig()) {
            zzjmVarZzih = zzjm.zzih();
            zzgsVar.zzwj = zzjmVarZzih;
        }
        zzjm zzjmVar = zzjmVarZzih;
        zzgi<zzgs.zzd> zzgiVarZzgk = ((zzgs.zze) t).zzgk();
        zzgs.zzg zzgVar = null;
        while (i < i2) {
            int iZza2 = zzez.zza(bArr, i, zzfbVar);
            int i3 = zzfbVar.zzru;
            if (i3 == 11) {
                int i4 = i2;
                zzfb zzfbVar2 = zzfbVar;
                int i5 = 0;
                zzfh zzfhVar = null;
                while (true) {
                    if (iZza2 >= i4) {
                        iZza = iZza2;
                        break;
                    }
                    iZza = zzez.zza(bArr, iZza2, zzfbVar2);
                    int i6 = zzfbVar2.zzru;
                    int i7 = i6 >>> 3;
                    int i8 = i6 & 7;
                    if (i7 == 2) {
                        if (i8 != 0) {
                            if (i6 != 12) {
                                break;
                                break;
                            }
                            iZza2 = zzez.zza(i6, bArr, iZza, i4, zzfbVar2);
                        } else {
                            iZza2 = zzez.zza(bArr, iZza, zzfbVar2);
                            i5 = zzfbVar2.zzru;
                            zzgVar = (zzgs.zzg) this.zzzp.zza(zzfbVar2.zzcn, this.zzze, i5);
                        }
                    } else {
                        if (i7 == 3) {
                            if (zzgVar != null) {
                                iZza2 = zzez.zza(zzin.zzho().zzf(zzgVar.zzxg.getClass()), bArr, iZza, i4, zzfbVar2);
                                zzgiVarZzgk.zza(zzgVar.zzxh, zzfbVar2.zzrw);
                            } else if (i8 == 2) {
                                iZza2 = zzez.zze(bArr, iZza, zzfbVar2);
                                zzfhVar = (zzfh) zzfbVar2.zzrw;
                            }
                        }
                        if (i6 != 12) {
                            break;
                        } else {
                            iZza2 = zzez.zza(i6, bArr, iZza, i4, zzfbVar2);
                        }
                    }
                }
                if (zzfhVar != null) {
                    zzjmVar.zzb((i5 << 3) | 2, zzfhVar);
                }
                i = iZza;
                i2 = i4;
                zzfbVar = zzfbVar2;
            } else if ((i3 & 7) == 2) {
                zzgVar = (zzgs.zzg) this.zzzp.zza(zzfbVar.zzcn, this.zzze, i3 >>> 3);
                if (zzgVar != null) {
                    i = zzez.zza(zzin.zzho().zzf(zzgVar.zzxg.getClass()), bArr, iZza2, i2, zzfbVar);
                    zzgiVarZzgk.zza(zzgVar.zzxh, zzfbVar.zzrw);
                } else {
                    i = zzez.zza(i3, bArr, iZza2, i2, zzjmVar, zzfbVar);
                }
            } else {
                i = zzez.zza(i3, bArr, iZza2, i2, zzfbVar);
            }
        }
        if (i != i2) {
            throw zzhc.zzgs();
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:? A[LOOP:0: B:45:0x000c->B:53:?, LOOP_END, SYNTHETIC] */
    @Override // com.google.android.gms.internal.vision.zzir
    public final void zza(T t, zzis zzisVar, zzgd zzgdVar) throws IOException {
        boolean zZzdv;
        zzjj<?, ?> zzjjVar = this.zzzo;
        zzgf<?> zzgfVar = this.zzzp;
        Object objZzx = zzjjVar.zzx(t);
        zzgi<T> zzgiVarZzg = zzgfVar.zzg(t);
        while (zzisVar.zzdu() != Integer.MAX_VALUE) {
            try {
                int tag = zzisVar.getTag();
                if (tag != 11) {
                    if ((tag & 7) == 2) {
                        Object objZza = zzgfVar.zza(zzgdVar, this.zzze, tag >>> 3);
                        if (objZza != null) {
                            zzgfVar.zza(zzisVar, objZza, zzgdVar, zzgiVarZzg);
                        } else {
                            zZzdv = zzjjVar.zza(objZzx, zzisVar);
                        }
                    } else {
                        zZzdv = zzisVar.zzdv();
                    }
                    if (!zZzdv) {
                        zzjjVar.zzg(t, objZzx);
                        return;
                    }
                } else {
                    Object objZza2 = null;
                    int iZzee = 0;
                    zzfh zzfhVarZzed = null;
                    while (zzisVar.zzdu() != Integer.MAX_VALUE) {
                        int tag2 = zzisVar.getTag();
                        if (tag2 == 16) {
                            iZzee = zzisVar.zzee();
                            objZza2 = zzgfVar.zza(zzgdVar, this.zzze, iZzee);
                        } else if (tag2 == 26) {
                            if (objZza2 != null) {
                                zzgfVar.zza(zzisVar, objZza2, zzgdVar, zzgiVarZzg);
                            } else {
                                zzfhVarZzed = zzisVar.zzed();
                            }
                        } else if (!zzisVar.zzdv()) {
                            break;
                        }
                    }
                    if (zzisVar.getTag() != 12) {
                        throw zzhc.zzgq();
                    }
                    if (zzfhVarZzed != null) {
                        if (objZza2 != null) {
                            zzgfVar.zza(zzfhVarZzed, objZza2, zzgdVar, zzgiVarZzg);
                        } else {
                            zzjjVar.zza(objZzx, iZzee, zzfhVarZzed);
                        }
                    }
                }
                zZzdv = true;
                if (!zZzdv) {
                    zzjjVar.zzg(t, objZzx);
                    return;
                }
            } catch (Throwable th) {
                zzjjVar.zzg(t, objZzx);
                throw th;
            }
        }
        zzjjVar.zzg(t, objZzx);
    }

    @Override // com.google.android.gms.internal.vision.zzir
    public final void zzh(T t) {
        this.zzzo.zzh(t);
        this.zzzp.zzh(t);
    }

    @Override // com.google.android.gms.internal.vision.zzir
    public final boolean zzu(T t) {
        return this.zzzp.zzf(t).isInitialized();
    }

    @Override // com.google.android.gms.internal.vision.zzir
    public final int zzs(T t) {
        zzjj<?, ?> zzjjVar = this.zzzo;
        int iZzy = zzjjVar.zzy(zzjjVar.zzw(t));
        return this.zzzf ? iZzy + this.zzzp.zzf(t).zzfo() : iZzy;
    }
}
