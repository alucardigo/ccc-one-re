package com.airbnb.epoxy;

/* JADX INFO: loaded from: classes5.dex */
class MainThreadExecutor extends HandlerExecutor {
    static final MainThreadExecutor INSTANCE = new MainThreadExecutor(false);
    static final MainThreadExecutor ASYNC_INSTANCE = new MainThreadExecutor(true);

    MainThreadExecutor(boolean z) {
        super(z ? EpoxyAsyncUtil.AYSNC_MAIN_THREAD_HANDLER : EpoxyAsyncUtil.MAIN_THREAD_HANDLER);
    }
}
