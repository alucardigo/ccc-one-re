package com.google.android.gms.internal.firebase_ml;

import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzxy extends zzvp<Long> implements zzxl<Long>, zzyw, RandomAccess {
    private static final zzxy zzcnk;
    private int size;
    private long[] zzcnl;

    public static zzxy zzvr() {
        return zzcnk;
    }

    zzxy() {
        this(new long[10], 0);
    }

    private zzxy(long[] jArr, int i) {
        this.zzcnl = jArr;
        this.size = i;
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        zztn();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.zzcnl;
        System.arraycopy(jArr, i2, jArr, i, this.size - i2);
        this.size -= i2 - i;
        this.modCount++;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvp, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzxy)) {
            return super.equals(obj);
        }
        zzxy zzxyVar = (zzxy) obj;
        if (this.size != zzxyVar.size) {
            return false;
        }
        long[] jArr = zzxyVar.zzcnl;
        for (int i = 0; i < this.size; i++) {
            if (this.zzcnl[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvp, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iZzaf = 1;
        for (int i = 0; i < this.size; i++) {
            iZzaf = (iZzaf * 31) + zzxd.zzaf(this.zzcnl[i]);
        }
        return iZzaf;
    }

    public final long getLong(int i) {
        zzct(i);
        return this.zzcnl[i];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.zzcnl[i] == jLongValue) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.size;
    }

    public final void zzag(long j) {
        zztn();
        int i = this.size;
        long[] jArr = this.zzcnl;
        if (i == jArr.length) {
            long[] jArr2 = new long[((i * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            this.zzcnl = jArr2;
        }
        long[] jArr3 = this.zzcnl;
        int i2 = this.size;
        this.size = i2 + 1;
        jArr3[i2] = j;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        zztn();
        zzxd.checkNotNull(collection);
        if (!(collection instanceof zzxy)) {
            return super.addAll(collection);
        }
        zzxy zzxyVar = (zzxy) collection;
        int i = zzxyVar.size;
        if (i == 0) {
            return false;
        }
        int i2 = this.size;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        long[] jArr = this.zzcnl;
        if (i3 > jArr.length) {
            this.zzcnl = Arrays.copyOf(jArr, i3);
        }
        System.arraycopy(zzxyVar.zzcnl, 0, this.zzcnl, this.size, zzxyVar.size);
        this.size = i3;
        this.modCount++;
        return true;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        zztn();
        for (int i = 0; i < this.size; i++) {
            if (obj.equals(Long.valueOf(this.zzcnl[i]))) {
                long[] jArr = this.zzcnl;
                System.arraycopy(jArr, i + 1, jArr, i, (this.size - i) - 1);
                this.size--;
                this.modCount++;
                return true;
            }
        }
        return false;
    }

    private final void zzct(int i) {
        if (i < 0 || i >= this.size) {
            throw new IndexOutOfBoundsException(zzcu(i));
        }
    }

    private final String zzcu(int i) {
        int i2 = this.size;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        zztn();
        zzct(i);
        long[] jArr = this.zzcnl;
        long j = jArr[i];
        jArr[i] = jLongValue;
        return Long.valueOf(j);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        zztn();
        zzct(i);
        long[] jArr = this.zzcnl;
        long j = jArr[i];
        int i2 = this.size;
        if (i < i2 - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (i2 - i) - 1);
        }
        this.size--;
        this.modCount++;
        return Long.valueOf(j);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvp, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        long jLongValue = ((Long) obj).longValue();
        zztn();
        if (i < 0 || i > (i2 = this.size)) {
            throw new IndexOutOfBoundsException(zzcu(i));
        }
        long[] jArr = this.zzcnl;
        if (i2 < jArr.length) {
            System.arraycopy(jArr, i, jArr, i + 1, i2 - i);
        } else {
            long[] jArr2 = new long[((i2 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            System.arraycopy(this.zzcnl, i, jArr2, i + 1, this.size - i);
            this.zzcnl = jArr2;
        }
        this.zzcnl[i] = jLongValue;
        this.size++;
        this.modCount++;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvp, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        zzag(((Long) obj).longValue());
        return true;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzxl
    public final /* synthetic */ zzxl<Long> zzcv(int i) {
        if (i < this.size) {
            throw new IllegalArgumentException();
        }
        return new zzxy(Arrays.copyOf(this.zzcnl, i), this.size);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return Long.valueOf(getLong(i));
    }

    static {
        zzxy zzxyVar = new zzxy(new long[0], 0);
        zzcnk = zzxyVar;
        zzxyVar.zztm();
    }
}
