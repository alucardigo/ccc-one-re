package com.google.android.gms.internal.gtm;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzwo<T> implements zzwx<T> {
    private final zzwk zza;
    private final zzxo<?, ?> zzb;
    private final boolean zzc;
    private final zzuk<?> zzd;

    private zzwo(zzxo<?, ?> zzxoVar, zzuk<?> zzukVar, zzwk zzwkVar) {
        this.zzb = zzxoVar;
        this.zzc = zzukVar.zzi(zzwkVar);
        this.zzd = zzukVar;
        this.zza = zzwkVar;
    }

    static <T> zzwo<T> zzc(zzxo<?, ?> zzxoVar, zzuk<?> zzukVar, zzwk zzwkVar) {
        return new zzwo<>(zzxoVar, zzukVar, zzwkVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final int zza(T t) {
        zzxo<?, ?> zzxoVar = this.zzb;
        int iZzb = zzxoVar.zzb(zzxoVar.zzd(t));
        return this.zzc ? iZzb + this.zzd.zzb(t).zzb() : iZzb;
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final int zzb(T t) {
        int iHashCode = this.zzb.zzd(t).hashCode();
        return this.zzc ? (iHashCode * 53) + this.zzd.zzb(t).zza.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final T zze() {
        return (T) this.zza.zzao().zzD();
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzf(T t) {
        this.zzb.zzm(t);
        this.zzd.zzf(t);
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzg(T t, T t2) {
        zzwz.zzF(this.zzb, t, t2);
        if (this.zzc) {
            zzwz.zzE(this.zzd, t, t2);
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzh(T t, zzww zzwwVar, zzuj zzujVar) throws IOException {
        boolean zZzT;
        zzxo<?, ?> zzxoVar = this.zzb;
        zzuk<?> zzukVar = this.zzd;
        Object objZzc = zzxoVar.zzc(t);
        zzuo<T> zzuoVarZzc = zzukVar.zzc(t);
        while (zzwwVar.zzc() != Integer.MAX_VALUE) {
            try {
                int iZzd = zzwwVar.zzd();
                if (iZzd != 11) {
                    if ((iZzd & 7) == 2) {
                        Object objZzd = zzukVar.zzd(zzujVar, this.zza, iZzd >>> 3);
                        if (objZzd != null) {
                            zzukVar.zzg(zzwwVar, objZzd, zzujVar, zzuoVarZzc);
                        } else {
                            zZzT = zzxoVar.zzp(objZzc, zzwwVar);
                        }
                    } else {
                        zZzT = zzwwVar.zzT();
                    }
                    if (!zZzT) {
                        zzxoVar.zzn(t, objZzc);
                        return;
                    }
                } else {
                    Object objZzd2 = null;
                    int iZzj = 0;
                    zztd zztdVarZzq = null;
                    while (zzwwVar.zzc() != Integer.MAX_VALUE) {
                        int iZzd2 = zzwwVar.zzd();
                        if (iZzd2 == 16) {
                            iZzj = zzwwVar.zzj();
                            objZzd2 = zzukVar.zzd(zzujVar, this.zza, iZzj);
                        } else if (iZzd2 == 26) {
                            if (objZzd2 != null) {
                                zzukVar.zzg(zzwwVar, objZzd2, zzujVar, zzuoVarZzc);
                            } else {
                                zztdVarZzq = zzwwVar.zzq();
                            }
                        } else if (!zzwwVar.zzT()) {
                            break;
                        }
                    }
                    if (zzwwVar.zzd() != 12) {
                        throw zzvk.zzb();
                    }
                    if (zztdVarZzq != null) {
                        if (objZzd2 != null) {
                            zzukVar.zzh(zztdVarZzq, objZzd2, zzujVar, zzuoVarZzc);
                        } else {
                            zzxoVar.zzk(objZzc, iZzj, zztdVarZzq);
                        }
                    }
                }
            } catch (Throwable th) {
                zzxoVar.zzn(t, objZzc);
                throw th;
            }
        }
        zzxoVar.zzn(t, objZzc);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c3 A[EDGE_INSN: B:61:0x00c3->B:33:0x00c3 BREAK  A[LOOP:1: B:17:0x0069->B:64:0x0069], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzi(T t, byte[] bArr, int i, int i2, zzsl zzslVar) throws IOException {
        int iZzj;
        zzuz zzuzVar = (zzuz) t;
        zzxp zzxpVarZze = zzuzVar.zzc;
        if (zzxpVarZze == zzxp.zzc()) {
            zzxpVarZze = zzxp.zze();
            zzuzVar.zzc = zzxpVarZze;
        }
        zzxp zzxpVar = zzxpVarZze;
        zzuo<zzuw> zzuoVarZzU = ((zzuv) t).zzU();
        Object objZzd = null;
        while (i < i2) {
            int iZzj2 = zzsm.zzj(bArr, i, zzslVar);
            int i3 = zzslVar.zza;
            if (i3 == 11) {
                int i4 = i2;
                zzsl zzslVar2 = zzslVar;
                int i5 = 0;
                zztd zztdVar = null;
                while (true) {
                    if (iZzj2 >= i4) {
                        iZzj = iZzj2;
                        break;
                    }
                    iZzj = zzsm.zzj(bArr, iZzj2, zzslVar2);
                    int i6 = zzslVar2.zza;
                    int i7 = i6 & 7;
                    int i8 = i6 >>> 3;
                    if (i8 == 2) {
                        if (i7 != 0) {
                            if (i6 != 12) {
                                break;
                                break;
                            }
                            iZzj2 = zzsm.zzn(i6, bArr, iZzj, i4, zzslVar2);
                        } else {
                            iZzj2 = zzsm.zzj(bArr, iZzj, zzslVar2);
                            i5 = zzslVar2.zza;
                            objZzd = this.zzd.zzd(zzslVar2.zzd, this.zza, i5);
                        }
                    } else {
                        if (i8 == 3) {
                            if (objZzd != null) {
                                zzux zzuxVar = (zzux) objZzd;
                                int iZzd = zzsm.zzd(zzwt.zza().zzb(zzuxVar.zzc.getClass()), bArr, iZzj, i4, zzslVar2);
                                zzuoVarZzU.zzi(zzuxVar.zzd, zzslVar2.zzc);
                                iZzj2 = iZzd;
                            } else if (i7 == 2) {
                                iZzj2 = zzsm.zza(bArr, iZzj, zzslVar2);
                                zztdVar = (zztd) zzslVar2.zzc;
                            }
                        }
                        if (i6 != 12) {
                            break;
                        } else {
                            iZzj2 = zzsm.zzn(i6, bArr, iZzj, i4, zzslVar2);
                        }
                    }
                }
                if (zztdVar != null) {
                    zzxpVar.zzh((i5 << 3) | 2, zztdVar);
                }
                i = iZzj;
                i2 = i4;
                zzslVar = zzslVar2;
            } else if ((i3 & 7) == 2) {
                objZzd = this.zzd.zzd(zzslVar.zzd, this.zza, i3 >>> 3);
                if (objZzd != null) {
                    zzux zzuxVar2 = (zzux) objZzd;
                    i = zzsm.zzd(zzwt.zza().zzb(zzuxVar2.zzc.getClass()), bArr, iZzj2, i2, zzslVar);
                    zzuoVarZzU.zzi(zzuxVar2.zzd, zzslVar.zzc);
                } else {
                    i = zzsm.zzi(i3, bArr, iZzj2, i2, zzxpVar, zzslVar);
                }
            } else {
                i = zzsm.zzn(i3, bArr, iZzj2, i2, zzslVar);
            }
        }
        if (i != i2) {
            throw zzvk.zzg();
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final boolean zzj(T t, T t2) {
        if (!this.zzb.zzd(t).equals(this.zzb.zzd(t2))) {
            return false;
        }
        if (this.zzc) {
            return this.zzd.zzb(t).equals(this.zzd.zzb(t2));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final boolean zzk(T t) {
        return this.zzd.zzb(t).zzk();
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzn(T t, zztp zztpVar) throws IOException {
        Iterator itZzf = this.zzd.zzb(t).zzf();
        while (itZzf.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzf.next();
            zzun zzunVar = (zzun) entry.getKey();
            if (zzunVar.zze() != zzyf.MESSAGE) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            zzunVar.zzg();
            zzunVar.zzf();
            if (entry instanceof zzvn) {
                zztpVar.zzw(zzunVar.zza(), ((zzvn) entry).zza().zzb());
            } else {
                zztpVar.zzw(zzunVar.zza(), entry.getValue());
            }
        }
        zzxo<?, ?> zzxoVar = this.zzb;
        zzxoVar.zzr(zzxoVar.zzd(t), zztpVar);
    }
}
