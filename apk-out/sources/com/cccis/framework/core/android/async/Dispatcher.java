package com.cccis.framework.core.android.async;

import com.squareup.otto.Bus;
import kotlin.Metadata;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: Dispatcher.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/cccis/framework/core/android/async/Dispatcher;", "", "io", "Lkotlinx/coroutines/CoroutineDispatcher;", "main", Bus.DEFAULT_IDENTIFIER, "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Dispatcher {

    /* JADX INFO: compiled from: Dispatcher.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static CoroutineDispatcher io(Dispatcher dispatcher) {
            return Dispatcher.super.io();
        }

        @Deprecated
        public static CoroutineDispatcher main(Dispatcher dispatcher) {
            return Dispatcher.super.main();
        }

        @Deprecated
        /* JADX INFO: renamed from: default, reason: not valid java name */
        public static CoroutineDispatcher m11514default(Dispatcher dispatcher) {
            return Dispatcher.super.mo11513default();
        }
    }

    default CoroutineDispatcher io() {
        return Dispatchers.getIO();
    }

    default CoroutineDispatcher main() {
        return Dispatchers.getMain();
    }

    /* JADX INFO: renamed from: default, reason: not valid java name */
    default CoroutineDispatcher mo11513default() {
        return Dispatchers.getDefault();
    }
}
