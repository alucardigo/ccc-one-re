package com.cccis.framework.core.common.tools;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;

/* JADX INFO: compiled from: ConcurrencyUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u001a\u000e\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"singleThreadDispatcher", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "fixedThreadDispatcher", "threads", "", "FrameworkCore"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ConcurrencyUtilKt {
    public static final ExecutorCoroutineDispatcher singleThreadDispatcher() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        return ExecutorsKt.from(executorServiceNewSingleThreadExecutor);
    }

    public static final ExecutorCoroutineDispatcher fixedThreadDispatcher(int i) {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(i);
        Intrinsics.checkNotNullExpressionValue(executorServiceNewFixedThreadPool, "newFixedThreadPool(...)");
        return ExecutorsKt.from(executorServiceNewFixedThreadPool);
    }
}
