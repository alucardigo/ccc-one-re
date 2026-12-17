package com.google.android.gms.internal.firebase_ml;

import java.util.Comparator;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzvx implements Comparator<zzvv> {
    zzvx() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(zzvv zzvvVar, zzvv zzvvVar2) {
        zzvv zzvvVar3 = zzvvVar;
        zzvv zzvvVar4 = zzvvVar2;
        zzwa zzwaVar = (zzwa) zzvvVar3.iterator();
        zzwa zzwaVar2 = (zzwa) zzvvVar4.iterator();
        while (zzwaVar.hasNext() && zzwaVar2.hasNext()) {
            int iCompare = Integer.compare(zzvv.zzb(zzwaVar.nextByte()), zzvv.zzb(zzwaVar2.nextByte()));
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return Integer.compare(zzvvVar3.size(), zzvvVar4.size());
    }
}
