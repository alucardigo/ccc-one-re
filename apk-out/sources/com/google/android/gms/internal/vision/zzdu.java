package com.google.android.gms.internal.vision;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzdu {
    private final ConcurrentHashMap<zzdx, List<Throwable>> zzmi = new ConcurrentHashMap<>(16, 0.75f, 10);
    private final ReferenceQueue<Throwable> zzmj = new ReferenceQueue<>();

    zzdu() {
    }

    public final List<Throwable> zza(Throwable th, boolean z) {
        Reference<? extends Throwable> referencePoll = this.zzmj.poll();
        while (referencePoll != null) {
            this.zzmi.remove(referencePoll);
            referencePoll = this.zzmj.poll();
        }
        List<Throwable> list = this.zzmi.get(new zzdx(th, null));
        if (!z || list != null) {
            return list;
        }
        Vector vector = new Vector(2);
        List<Throwable> listPutIfAbsent = this.zzmi.putIfAbsent(new zzdx(th, this.zzmj), vector);
        return listPutIfAbsent == null ? vector : listPutIfAbsent;
    }
}
