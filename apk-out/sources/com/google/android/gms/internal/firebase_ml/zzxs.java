package com.google.android.gms.internal.firebase_ml;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzxs extends zzvp<String> implements zzxv, RandomAccess {
    private static final zzxs zzcnb;
    private static final zzxv zzcnc;
    private final List<Object> zzcnd;

    public zzxs() {
        this(10);
    }

    public zzxs(int i) {
        this((ArrayList<Object>) new ArrayList(i));
    }

    private zzxs(ArrayList<Object> arrayList) {
        this.zzcnd = arrayList;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzcnd.size();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvp, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection<? extends String> collection) {
        zztn();
        if (collection instanceof zzxv) {
            collection = ((zzxv) collection).zzvn();
        }
        boolean zAddAll = this.zzcnd.addAll(i, collection);
        this.modCount++;
        return zAddAll;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvp, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        zztn();
        this.zzcnd.clear();
        this.modCount++;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzxv
    public final void zze(zzvv zzvvVar) {
        zztn();
        this.zzcnd.add(zzvvVar);
        this.modCount++;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzxv
    public final Object getRaw(int i) {
        return this.zzcnd.get(i);
    }

    private static String zzs(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof zzvv) {
            return ((zzvv) obj).zztp();
        }
        return zzxd.zzj((byte[]) obj);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzxv
    public final List<?> zzvn() {
        return Collections.unmodifiableList(this.zzcnd);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzxv
    public final zzxv zzvo() {
        return zztl() ? new zzaab(this) : this;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        zztn();
        return zzs(this.zzcnd.set(i, (String) obj));
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        zztn();
        Object objRemove = this.zzcnd.remove(i);
        this.modCount++;
        return zzs(objRemove);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvp, com.google.android.gms.internal.firebase_ml.zzxl
    public final /* bridge */ /* synthetic */ boolean zztl() {
        return super.zztl();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvp, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        zztn();
        this.zzcnd.add(i, (String) obj);
        this.modCount++;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvp, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        return super.add(obj);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvp, java.util.AbstractList, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvp, java.util.AbstractList, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzxl
    public final /* synthetic */ zzxl zzcv(int i) {
        if (i < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.zzcnd);
        return new zzxs((ArrayList<Object>) arrayList);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        Object obj = this.zzcnd.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof zzvv) {
            zzvv zzvvVar = (zzvv) obj;
            String strZztp = zzvvVar.zztp();
            if (zzvvVar.zztq()) {
                this.zzcnd.set(i, strZztp);
            }
            return strZztp;
        }
        byte[] bArr = (byte[]) obj;
        String strZzj = zzxd.zzj(bArr);
        if (zzxd.zzi(bArr)) {
            this.zzcnd.set(i, strZzj);
        }
        return strZzj;
    }

    static {
        zzxs zzxsVar = new zzxs();
        zzcnb = zzxsVar;
        zzxsVar.zztm();
        zzcnc = zzxsVar;
    }
}
