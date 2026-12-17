package com.cccis.framework.core.android.objectModel;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChangeResult.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BQ\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u00128\b\u0002\u0010\u0005\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0012\u001a\u00020\tJ\u000e\u0010\u0013\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\rJ\u000e\u0010\u0014\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\rJ9\u0010\u0015\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\t0\u0006HÆ\u0003Jb\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\b\b\u0002\u0010\u0004\u001a\u00028\u000028\b\u0002\u0010\u0005\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\t0\u0006HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0014\u0010\u0018\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0013\u0010\u0003\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rRA\u0010\u0005\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/cccis/framework/core/android/objectModel/ChangeResult;", "T", "", "last", "current", "changeCondition", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "getLast", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getCurrent", "getChangeCondition", "()Lkotlin/jvm/functions/Function2;", "hasChanged", "component1", "component2", "component3", "copy", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Lcom/cccis/framework/core/android/objectModel/ChangeResult;", "equals", "other", "hashCode", "", "toString", "", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ChangeResult<T> {
    private final Function2<T, T, Boolean> changeCondition;
    private final T current;
    private final T last;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChangeResult copy$default(ChangeResult changeResult, Object obj, Object obj2, Function2 function2, int i, Object obj3) {
        if ((i & 1) != 0) {
            obj = changeResult.last;
        }
        if ((i & 2) != 0) {
            obj2 = changeResult.current;
        }
        if ((i & 4) != 0) {
            function2 = changeResult.changeCondition;
        }
        return changeResult.copy(obj, obj2, function2);
    }

    public final T component1() {
        return this.last;
    }

    public final T component2() {
        return this.current;
    }

    public final Function2<T, T, Boolean> component3() {
        return this.changeCondition;
    }

    public final ChangeResult<T> copy(T last, T current, Function2<? super T, ? super T, Boolean> changeCondition) {
        Intrinsics.checkNotNullParameter(changeCondition, "changeCondition");
        return new ChangeResult<>(last, current, changeCondition);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChangeResult)) {
            return false;
        }
        ChangeResult changeResult = (ChangeResult) other;
        return Intrinsics.areEqual(this.last, changeResult.last) && Intrinsics.areEqual(this.current, changeResult.current) && Intrinsics.areEqual(this.changeCondition, changeResult.changeCondition);
    }

    public int hashCode() {
        T t = this.last;
        int iHashCode = (t == null ? 0 : t.hashCode()) * 31;
        T t2 = this.current;
        return ((iHashCode + (t2 != null ? t2.hashCode() : 0)) * 31) + this.changeCondition.hashCode();
    }

    public String toString() {
        return "ChangeResult(last=" + this.last + ", current=" + this.current + ", changeCondition=" + this.changeCondition + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChangeResult(T t, T t2, Function2<? super T, ? super T, Boolean> changeCondition) {
        Intrinsics.checkNotNullParameter(changeCondition, "changeCondition");
        this.last = t;
        this.current = t2;
        this.changeCondition = changeCondition;
    }

    public final T getLast() {
        return this.last;
    }

    public final T getCurrent() {
        return this.current;
    }

    public /* synthetic */ ChangeResult(Object obj, Object obj2, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, obj2, (i & 4) != 0 ? new Function2() { // from class: com.cccis.framework.core.android.objectModel.ChangeResult$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj3, Object obj4) {
                return Boolean.valueOf(ChangeResult._init_$lambda$0(obj3, obj4));
            }
        } : function2);
    }

    static final boolean _init_$lambda$0(Object obj, Object obj2) {
        return !Intrinsics.areEqual(obj, obj2);
    }

    public final Function2<T, T, Boolean> getChangeCondition() {
        return this.changeCondition;
    }

    public final boolean hasChanged() {
        return this.changeCondition.invoke(this.last, this.current).booleanValue();
    }
}
