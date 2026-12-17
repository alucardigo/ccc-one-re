package com.google.android.gms.internal.firebase_ml;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public class zzxt {
    private static final zzwo zzche = zzwo.zzuc();
    private zzvv zzcne;
    private volatile zzyk zzcnf;
    private volatile zzvv zzcng;

    public int hashCode() {
        return 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzxt)) {
            return false;
        }
        zzxt zzxtVar = (zzxt) obj;
        zzyk zzykVar = this.zzcnf;
        zzyk zzykVar2 = zzxtVar.zzcnf;
        if (zzykVar == null && zzykVar2 == null) {
            return zztg().equals(zzxtVar.zztg());
        }
        if (zzykVar != null && zzykVar2 != null) {
            return zzykVar.equals(zzykVar2);
        }
        if (zzykVar != null) {
            return zzykVar.equals(zzxtVar.zzh(zzykVar.zzuv()));
        }
        return zzh(zzykVar2.zzuv()).equals(zzykVar2);
    }

    private final zzyk zzh(zzyk zzykVar) {
        if (this.zzcnf == null) {
            synchronized (this) {
                if (this.zzcnf == null) {
                    try {
                        this.zzcnf = zzykVar;
                        this.zzcng = zzvv.zzchp;
                    } catch (zzxk unused) {
                        this.zzcnf = zzykVar;
                        this.zzcng = zzvv.zzchp;
                    }
                }
            }
        }
        return this.zzcnf;
    }

    public final zzyk zzi(zzyk zzykVar) {
        zzyk zzykVar2 = this.zzcnf;
        this.zzcne = null;
        this.zzcng = null;
        this.zzcnf = zzykVar;
        return zzykVar2;
    }

    public final int zzuo() {
        if (this.zzcng != null) {
            return this.zzcng.size();
        }
        if (this.zzcnf != null) {
            return this.zzcnf.zzuo();
        }
        return 0;
    }

    public final zzvv zztg() {
        if (this.zzcng != null) {
            return this.zzcng;
        }
        synchronized (this) {
            if (this.zzcng != null) {
                return this.zzcng;
            }
            if (this.zzcnf == null) {
                this.zzcng = zzvv.zzchp;
            } else {
                this.zzcng = this.zzcnf.zztg();
            }
            return this.zzcng;
        }
    }
}
