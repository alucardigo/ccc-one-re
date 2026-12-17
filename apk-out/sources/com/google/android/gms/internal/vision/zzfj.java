package com.google.android.gms.internal.vision;

import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzfj implements Comparator<zzfh> {
    zzfj() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(zzfh zzfhVar, zzfh zzfhVar2) {
        zzfh zzfhVar3 = zzfhVar;
        zzfh zzfhVar4 = zzfhVar2;
        zzfq zzfqVar = (zzfq) zzfhVar3.iterator();
        zzfq zzfqVar2 = (zzfq) zzfhVar4.iterator();
        while (zzfqVar.hasNext() && zzfqVar2.hasNext()) {
            int iCompare = Integer.compare(zzfh.zza(zzfqVar.nextByte()), zzfh.zza(zzfqVar2.nextByte()));
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return Integer.compare(zzfhVar3.size(), zzfhVar4.size());
    }
}
