package com.cccis.framework.core.common.collections;

import com.squareup.otto.Bus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.events.IdentificationData;

/* JADX INFO: compiled from: CollectionExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u001f\n\u0002\b\u000b\n\u0002\u0010\u000f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a \u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0001\u001a8\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\b*\b\u0012\u0004\u0012\u0002H\u00030\t2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u0002H\u0003\u0012\u0006\u0012\u0004\u0018\u0001H\b0\u000b\u001a*\u0010\f\u001a\u00020\r\"\u0004\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\r0\u000b\u001a6\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0007\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u0011*\b\u0012\u0004\u0012\u0002H\u00030\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\u00110\u000b\u001a)\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0007\"\u0004\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00042\u0006\u0010\u0013\u001a\u0002H\u0003¢\u0006\u0002\u0010\u0014\u001a6\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0007\"\u0004\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00042\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\r0\u000bH\u0086\bø\u0001\u0000\u001a%\u0010\u0016\u001a\u0004\u0018\u0001H\u0003\"\u0004\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\t2\u0006\u0010\u0017\u001a\u00020\u0001¢\u0006\u0002\u0010\u0018\u001aB\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0007\"\u0004\b\u0000\u0010\u0003\"\u000e\b\u0001\u0010\u0011*\b\u0012\u0004\u0012\u0002H\u00110\u001a*\b\u0012\u0004\u0012\u0002H\u00030\t2\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u0002H\u0003\u0012\u0006\u0012\u0004\u0018\u0001H\u00110\u000b\u001a8\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0007\"\u0004\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\t2\u001a\u0010\u001d\u001a\u0016\u0012\u0006\b\u0000\u0012\u0002H\u00030\u001ej\n\u0012\u0006\b\u0000\u0012\u0002H\u0003`\u001f\u001a7\u0010 \u001a\u00020\r\"\u0004\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00072\u0006\u0010!\u001a\u0002H\u00032\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\u0010\"\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006#"}, d2 = {"DEFAULT_COLLECTION_SIZE", "", "collectionSizeOrDefault", "T", "", Bus.DEFAULT_IDENTIFIER, "compactMap", "", "U", "", "transform", "Lkotlin/Function1;", "removeFirst", "", "", IdentificationData.PREDICATE, "mapMutable", "R", "mutableMinus", "element", "(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;", "filterMutable", "itemAt", "pos", "(Ljava/util/List;I)Ljava/lang/Object;", "sortedByMutable", "", "selector", "sortedWithMutable", "comparator", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "replaceIf", "newElement", "(Ljava/util/List;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Z", "FrameworkCore"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CollectionExtensionsKt {
    public static final int DEFAULT_COLLECTION_SIZE = 10;

    public static final <T> int collectionSizeOrDefault(Iterable<? extends T> iterable, int i) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i;
    }

    public static /* synthetic */ int collectionSizeOrDefault$default(Iterable iterable, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 10;
        }
        return collectionSizeOrDefault(iterable, i);
    }

    public static final <T, U> List<U> compactMap(List<? extends T> list, Function1<? super T, ? extends U> transform) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<T> it = new ArrayList(list).iterator();
        while (it.hasNext()) {
            U uInvoke = transform.invoke(it.next());
            if (uInvoke != null) {
                arrayList.add(uInvoke);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    /* JADX WARN: Code duplicated, block: B:12:0x0030 A[RETURN] */
    public static final <T> boolean removeFirst(Collection<T> collection, Function1<? super T, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        for (Object obj : collection) {
            if (predicate.invoke(obj).booleanValue()) {
                if (obj != null) {
                    return collection.remove(obj);
                }
                return false;
            }
        }
        obj = null;
        if (obj != null) {
            return collection.remove(obj);
        }
        return false;
    }

    public static final <T, R> List<R> mapMutable(Iterable<? extends T> iterable, Function1<? super T, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault$default(iterable, 0, 1, null));
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(transform.invoke(it.next()));
        }
        return arrayList;
    }

    public static final <T> List<T> mutableMinus(Iterable<? extends T> iterable, T t) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault(iterable, 10));
        boolean z = false;
        for (T t2 : iterable) {
            boolean z2 = true;
            if (!z && Intrinsics.areEqual(t2, t)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                arrayList.add(t2);
            }
        }
        return arrayList;
    }

    public static final <T> List<T> filterMutable(Iterable<? extends T> iterable, Function1<? super T, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (T t : iterable) {
            if (predicate.invoke(t).booleanValue()) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    public static final <T> T itemAt(List<? extends T> list, int i) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (i < list.size()) {
            return list.get(i);
        }
        return null;
    }

    public static final <T, R extends Comparable<? super R>> List<T> sortedByMutable(List<? extends T> list, final Function1<? super T, ? extends R> selector) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(selector, "selector");
        Object[] array = list.toArray(new Object[0]);
        ArraysKt.sortWith(array, new Comparator() { // from class: com.cccis.framework.core.common.collections.CollectionExtensionsKt$sortedByMutable$lambda$0$$inlined$compareBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Function1 function1 = selector;
                return ComparisonsKt.compareValues((Comparable) function1.invoke(t), (Comparable) function1.invoke(t2));
            }
        });
        return ArraysKt.toMutableList(array);
    }

    public static final <T> List<T> sortedWithMutable(List<? extends T> list, Comparator<? super T> comparator) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        Object[] array = list.toArray(new Object[0]);
        ArraysKt.sortWith(array, comparator);
        return ArraysKt.toMutableList(array);
    }

    public static final <T> boolean replaceIf(List<T> list, T t, Function1<? super T, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            if (predicate.invoke(list.get(i)).booleanValue()) {
                break;
            }
            i++;
        }
        if (i == -1) {
            return false;
        }
        list.set(i, t);
        return true;
    }
}
