package com.google.android.gms.internal.firebase_ml;

import java.util.ArrayDeque;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzzc {
    private final ArrayDeque<zzvv> zzcpd;

    private zzzc() {
        this.zzcpd = new ArrayDeque<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzvv zzc(zzvv zzvvVar, zzvv zzvvVar2) {
        zzf(zzvvVar);
        zzf(zzvvVar2);
        zzvv zzvvVarPop = this.zzcpd.pop();
        while (!this.zzcpd.isEmpty()) {
            zzvvVarPop = new zzza(this.zzcpd.pop(), zzvvVarPop, null);
        }
        return zzvvVarPop;
    }

    private final void zzf(zzvv zzvvVar) {
        zzzd zzzdVar;
        while (!zzvvVar.zzts()) {
            if (zzvvVar instanceof zzza) {
                zzza zzzaVar = (zzza) zzvvVar;
                zzf(zzzaVar.zzcoz);
                zzvvVar = zzzaVar.zzcpa;
            } else {
                String strValueOf = String.valueOf(zzvvVar.getClass());
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 49);
                sb.append("Has a new type of ByteString been created? Found ");
                sb.append(strValueOf);
                throw new IllegalArgumentException(sb.toString());
            }
        }
        int iZzea = zzea(zzvvVar.size());
        int iZzdz = zzza.zzdz(iZzea + 1);
        if (this.zzcpd.isEmpty() || this.zzcpd.peek().size() >= iZzdz) {
            this.zzcpd.push(zzvvVar);
            return;
        }
        int iZzdz2 = zzza.zzdz(iZzea);
        zzvv zzvvVarPop = this.zzcpd.pop();
        while (true) {
            zzzdVar = null;
            if (this.zzcpd.isEmpty() || this.zzcpd.peek().size() >= iZzdz2) {
                break;
            } else {
                zzvvVarPop = new zzza(this.zzcpd.pop(), zzvvVarPop, zzzdVar);
            }
        }
        zzza zzzaVar2 = new zzza(zzvvVarPop, zzvvVar, zzzdVar);
        while (!this.zzcpd.isEmpty()) {
            if (this.zzcpd.peek().size() >= zzza.zzdz(zzea(zzzaVar2.size()) + 1)) {
                break;
            } else {
                zzzaVar2 = new zzza(this.zzcpd.pop(), zzzaVar2, zzzdVar);
            }
        }
        this.zzcpd.push(zzzaVar2);
    }

    private static int zzea(int i) {
        int iBinarySearch = Arrays.binarySearch(zzza.zzcox, i);
        return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
    }

    /* synthetic */ zzzc(zzzd zzzdVar) {
        this();
    }
}
