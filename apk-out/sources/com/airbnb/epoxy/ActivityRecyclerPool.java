package com.airbnb.epoxy;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivityRecyclerPool.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u001e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0007J\u000e\u0010\u000f\u001a\u0004\u0018\u00010\u0010*\u00020\u000bH\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/airbnb/epoxy/ActivityRecyclerPool;", "", "()V", "pools", "Ljava/util/ArrayList;", "Lcom/airbnb/epoxy/PoolReference;", "clearIfDestroyed", "", "pool", "getPool", "context", "Landroid/content/Context;", "poolFactory", "Lkotlin/Function0;", "Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "epoxy-adapter_release"}, k = 1, mv = {1, 4, 2})
public final class ActivityRecyclerPool {
    private final ArrayList<PoolReference> pools = new ArrayList<>(5);

    public final PoolReference getPool(Context context, Function0<? extends RecyclerView.RecycledViewPool> poolFactory) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(poolFactory, "poolFactory");
        Iterator<PoolReference> it = this.pools.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "pools.iterator()");
        PoolReference poolReference = null;
        while (it.hasNext()) {
            PoolReference next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "iterator.next()");
            PoolReference poolReference2 = next;
            if (poolReference2.getContext() == context) {
                if (poolReference != null) {
                    throw new IllegalStateException("A pool was already found");
                }
                poolReference = poolReference2;
            } else if (ActivityRecyclerPoolKt.isActivityDestroyed(poolReference2.getContext())) {
                poolReference2.getViewPool().clear();
                it.remove();
            }
        }
        if (poolReference != null) {
            return poolReference;
        }
        PoolReference poolReference3 = new PoolReference(context, poolFactory.invoke(), this);
        Lifecycle lifecycle = lifecycle(context);
        if (lifecycle != null) {
            lifecycle.addObserver(poolReference3);
        }
        this.pools.add(poolReference3);
        return poolReference3;
    }

    public final void clearIfDestroyed(PoolReference pool) {
        Intrinsics.checkNotNullParameter(pool, "pool");
        if (ActivityRecyclerPoolKt.isActivityDestroyed(pool.getContext())) {
            pool.getViewPool().clear();
            this.pools.remove(pool);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Lifecycle lifecycle(Context context) {
        if (context instanceof LifecycleOwner) {
            return ((LifecycleOwner) context).getLifecycleRegistry();
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "baseContext");
        return lifecycle(baseContext);
    }
}
