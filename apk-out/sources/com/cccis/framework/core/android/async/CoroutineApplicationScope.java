package com.cccis.framework.core.android.async;

import kotlin.Metadata;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CoroutineApplicationScope.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/cccis/framework/core/android/async/CoroutineApplicationScope;", "", "<init>", "()V", "handler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "getHandler", "()Lkotlinx/coroutines/CoroutineExceptionHandler;", "uiThreadScope", "Lkotlinx/coroutines/CoroutineScope;", "getUiThreadScope", "()Lkotlinx/coroutines/CoroutineScope;", "defaultThreadScope", "getDefaultThreadScope", "ioThreadScope", "getIoThreadScope", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CoroutineApplicationScope {
    public static final CoroutineApplicationScope INSTANCE = new CoroutineApplicationScope();
    private static final CoroutineExceptionHandler handler = new CoroutineApplicationScope$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.INSTANCE);
    private static final CoroutineScope uiThreadScope = new CoroutineApplicationScope$uiThreadScope$1();
    private static final CoroutineScope defaultThreadScope = new CoroutineApplicationScope$defaultThreadScope$1();
    private static final CoroutineScope ioThreadScope = new CoroutineApplicationScope$ioThreadScope$1();

    private CoroutineApplicationScope() {
    }

    public final CoroutineExceptionHandler getHandler() {
        return handler;
    }

    public final CoroutineScope getUiThreadScope() {
        return uiThreadScope;
    }

    public final CoroutineScope getDefaultThreadScope() {
        return defaultThreadScope;
    }

    public final CoroutineScope getIoThreadScope() {
        return ioThreadScope;
    }
}
