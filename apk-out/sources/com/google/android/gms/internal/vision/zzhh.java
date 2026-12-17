package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
public class zzhh {
    private static final zzgd zzrr = zzgd.zzfl();
    private zzfh zzyd;
    private volatile zzic zzye;
    private volatile zzfh zzyf;

    public int hashCode() {
        return 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzhh)) {
            return false;
        }
        zzhh zzhhVar = (zzhh) obj;
        zzic zzicVar = this.zzye;
        zzic zzicVar2 = zzhhVar.zzye;
        if (zzicVar == null && zzicVar2 == null) {
            return zzdk().equals(zzhhVar.zzdk());
        }
        if (zzicVar != null && zzicVar2 != null) {
            return zzicVar.equals(zzicVar2);
        }
        if (zzicVar != null) {
            return zzicVar.equals(zzhhVar.zzh(zzicVar.zzgd()));
        }
        return zzh(zzicVar2.zzgd()).equals(zzicVar2);
    }

    private final zzic zzh(zzic zzicVar) {
        if (this.zzye == null) {
            synchronized (this) {
                if (this.zzye == null) {
                    try {
                        this.zzye = zzicVar;
                        this.zzyf = zzfh.zzsd;
                    } catch (zzhc unused) {
                        this.zzye = zzicVar;
                        this.zzyf = zzfh.zzsd;
                    }
                }
            }
        }
        return this.zzye;
    }

    public final zzic zzi(zzic zzicVar) {
        zzic zzicVar2 = this.zzye;
        this.zzyd = null;
        this.zzyf = null;
        this.zzye = zzicVar;
        return zzicVar2;
    }

    public final int zzgf() {
        if (this.zzyf != null) {
            return this.zzyf.size();
        }
        if (this.zzye != null) {
            return this.zzye.zzgf();
        }
        return 0;
    }

    public final zzfh zzdk() {
        if (this.zzyf != null) {
            return this.zzyf;
        }
        synchronized (this) {
            if (this.zzyf != null) {
                return this.zzyf;
            }
            if (this.zzye == null) {
                this.zzyf = zzfh.zzsd;
            } else {
                this.zzyf = this.zzye.zzdk();
            }
            return this.zzyf;
        }
    }
}
