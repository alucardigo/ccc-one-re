package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzde<E> extends zzdb<E> {
    private final zzdf<E> zzlq;

    zzde(zzdf<E> zzdfVar, int i) {
        super(zzdfVar.size(), i);
        this.zzlq = zzdfVar;
    }

    @Override // com.google.android.gms.internal.vision.zzdb
    protected final E get(int i) {
        return this.zzlq.get(i);
    }
}
