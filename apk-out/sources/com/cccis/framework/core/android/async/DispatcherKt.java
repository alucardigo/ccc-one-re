package com.cccis.framework.core.android.async;

import kotlin.Metadata;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: Dispatcher.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"DefaultDispatcher", "Lcom/cccis/framework/core/android/async/Dispatcher;", "getDefaultDispatcher", "()Lcom/cccis/framework/core/android/async/Dispatcher;", "FrameworkCore"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DispatcherKt {
    private static final Dispatcher DefaultDispatcher = new Dispatcher() { // from class: com.cccis.framework.core.android.async.DispatcherKt$DefaultDispatcher$1
        @Override // com.cccis.framework.core.android.async.Dispatcher
        /* JADX INFO: renamed from: default */
        public /* bridge */ CoroutineDispatcher mo11513default() {
            return super.mo11513default();
        }

        @Override // com.cccis.framework.core.android.async.Dispatcher
        public /* bridge */ CoroutineDispatcher io() {
            return super.io();
        }

        @Override // com.cccis.framework.core.android.async.Dispatcher
        public /* bridge */ CoroutineDispatcher main() {
            return super.main();
        }
    };

    public static final Dispatcher getDefaultDispatcher() {
        return DefaultDispatcher;
    }
}
