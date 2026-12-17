package com.cccis.framework.core.common.extensions;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Any+Optional.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aK\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\b\u0010\u0004\u001a\u0004\u0018\u0001H\u00022\b\u0010\u0005\u001a\u0004\u0018\u0001H\u00032\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\u00010\u0007H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\b\u001aa\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\t2\b\u0010\u0004\u001a\u0004\u0018\u0001H\u00022\b\u0010\u0005\u001a\u0004\u0018\u0001H\u00032\b\u0010\n\u001a\u0004\u0018\u0001H\t2\u001e\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\t\u0012\u0004\u0012\u00020\u00010\u000bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\f\u001aw\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\t\"\u0004\b\u0003\u0010\r2\b\u0010\u0004\u001a\u0004\u0018\u0001H\u00022\b\u0010\u0005\u001a\u0004\u0018\u0001H\u00032\b\u0010\n\u001a\u0004\u0018\u0001H\t2\b\u0010\u000e\u001a\u0004\u0018\u0001H\r2$\u0010\u0006\u001a \u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\t\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u00020\u00010\u000fH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0010\u001a\u008d\u0001\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\t\"\u0004\b\u0003\u0010\r\"\u0004\b\u0004\u0010\u00112\b\u0010\u0004\u001a\u0004\u0018\u0001H\u00022\b\u0010\u0005\u001a\u0004\u0018\u0001H\u00032\b\u0010\n\u001a\u0004\u0018\u0001H\t2\b\u0010\u000e\u001a\u0004\u0018\u0001H\r2\b\u0010\u0012\u001a\u0004\u0018\u0001H\u00112*\u0010\u0006\u001a&\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\t\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u0011\u0012\u0004\u0012\u00020\u00010\u0013H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001aU\u0010\u0015\u001a\u0004\u0018\u0001H\u0016\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u00162\b\u0010\u0004\u001a\u0004\u0018\u0001H\u00022\b\u0010\u0005\u001a\u0004\u0018\u0001H\u00032\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0003\u0012\u0006\u0012\u0004\u0018\u0001H\u00160\u0007H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0017\u001ak\u0010\u0015\u001a\u0004\u0018\u0001H\u0016\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\t\"\u0004\b\u0003\u0010\u00162\b\u0010\u0004\u001a\u0004\u0018\u0001H\u00022\b\u0010\u0005\u001a\u0004\u0018\u0001H\u00032\b\u0010\n\u001a\u0004\u0018\u0001H\t2 \u0010\u0006\u001a\u001c\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\t\u0012\u0006\u0012\u0004\u0018\u0001H\u00160\u000bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0018\u001a\u0081\u0001\u0010\u0015\u001a\u0004\u0018\u0001H\u0016\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\t\"\u0004\b\u0003\u0010\r\"\u0004\b\u0004\u0010\u00162\b\u0010\u0004\u001a\u0004\u0018\u0001H\u00022\b\u0010\u0005\u001a\u0004\u0018\u0001H\u00032\b\u0010\n\u001a\u0004\u0018\u0001H\t2\b\u0010\u000e\u001a\u0004\u0018\u0001H\r2&\u0010\u0006\u001a\"\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\t\u0012\u0004\u0012\u0002H\r\u0012\u0006\u0012\u0004\u0018\u0001H\u00160\u000fH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0019\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001a"}, d2 = {"unwrapAll", "", "T1", "T2", "opt1", "opt2", "fn", "Lkotlin/Function2;", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "T3", "opt3", "Lkotlin/Function3;", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V", "T4", "opt4", "Lkotlin/Function4;", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function4;)V", "T5", "opt5", "Lkotlin/Function5;", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function5;)V", "unwrapAllReturn", "R", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function4;)Ljava/lang/Object;", "FrameworkCore"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class Any_OptionalKt {
    public static final <T1, T2> void unwrapAll(T1 t1, T2 t2, Function2<? super T1, ? super T2, Unit> fn) {
        Intrinsics.checkNotNullParameter(fn, "fn");
        if (t1 == null || t2 == null) {
            return;
        }
        fn.invoke(t1, t2);
    }

    public static final <T1, T2, T3> void unwrapAll(T1 t1, T2 t2, T3 t3, Function3<? super T1, ? super T2, ? super T3, Unit> fn) {
        Intrinsics.checkNotNullParameter(fn, "fn");
        if (t1 == null || t2 == null || t3 == null) {
            return;
        }
        fn.invoke(t1, t2, t3);
    }

    public static final <T1, T2, T3, T4> void unwrapAll(T1 t1, T2 t2, T3 t3, T4 t4, Function4<? super T1, ? super T2, ? super T3, ? super T4, Unit> fn) {
        Intrinsics.checkNotNullParameter(fn, "fn");
        if (t1 == null || t2 == null || t3 == null || t4 == null) {
            return;
        }
        fn.invoke(t1, t2, t3, t4);
    }

    public static final <T1, T2, T3, T4, T5> void unwrapAll(T1 t1, T2 t2, T3 t3, T4 t4, T5 t5, Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, Unit> fn) {
        Intrinsics.checkNotNullParameter(fn, "fn");
        if (t1 == null || t2 == null || t3 == null || t4 == null || t5 == null) {
            return;
        }
        fn.invoke(t1, t2, t3, t4, t5);
    }

    public static final <T1, T2, R> R unwrapAllReturn(T1 t1, T2 t2, Function2<? super T1, ? super T2, ? extends R> fn) {
        Intrinsics.checkNotNullParameter(fn, "fn");
        if (t1 == null || t2 == null) {
            return null;
        }
        return fn.invoke(t1, t2);
    }

    public static final <T1, T2, T3, R> R unwrapAllReturn(T1 t1, T2 t2, T3 t3, Function3<? super T1, ? super T2, ? super T3, ? extends R> fn) {
        Intrinsics.checkNotNullParameter(fn, "fn");
        if (t1 == null || t2 == null || t3 == null) {
            return null;
        }
        return fn.invoke(t1, t2, t3);
    }

    public static final <T1, T2, T3, T4, R> R unwrapAllReturn(T1 t1, T2 t2, T3 t3, T4 t4, Function4<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> fn) {
        Intrinsics.checkNotNullParameter(fn, "fn");
        if (t1 == null || t2 == null || t3 == null || t4 == null) {
            return null;
        }
        return fn.invoke(t1, t2, t3, t4);
    }
}
