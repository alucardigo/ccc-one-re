package com.cccis.framework.core.android.async;

import com.cccis.framework.core.common.async.AsyncFunction;

/* JADX INFO: loaded from: classes7.dex */
public final class AsyncFuncExecutor {
    public static final <TInput, TOutput> void invoke(TInput tinput, AsyncFunction<TInput, TOutput> asyncFunction) {
        BackgroundThreadExecutor.executeAsync(new AsyncFuncRunnable(tinput, asyncFunction));
    }

    public static final <TInput, TOutput> void invokeDelayed(TInput tinput, AsyncFunction<TInput, TOutput> asyncFunction, long j) {
        BackgroundThreadExecutor.executeDelayed(new AsyncFuncRunnable(tinput, asyncFunction), j);
    }

    protected static final class AsyncFuncRunnable<IN, OUT> implements Runnable {
        final AsyncFunction<IN, OUT> asyncFunction;
        final IN input;

        AsyncFuncRunnable(IN in, AsyncFunction<IN, OUT> asyncFunction) {
            this.input = in;
            this.asyncFunction = asyncFunction;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                final OUT outOnExecute = this.asyncFunction.onExecute(this.input);
                UIThreadExecutor.execute(new Runnable() { // from class: com.cccis.framework.core.android.async.AsyncFuncExecutor$AsyncFuncRunnable$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$run$0(outOnExecute);
                    }
                });
            } catch (Throwable th) {
                UIThreadExecutor.execute(new Runnable() { // from class: com.cccis.framework.core.android.async.AsyncFuncExecutor$AsyncFuncRunnable$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$run$1(th);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$run$0(Object obj) {
            this.asyncFunction.onSuccess(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$run$1(Throwable th) {
            this.asyncFunction.onError(th);
        }
    }
}
