package com.google.android.gms.internal.firebase_ml;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.ml.common.FirebaseMLException;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzpx implements Handler.Callback {
    private static final Object lock = new Object();
    private static zzpx zzbis;
    private Handler handler;

    public static Executor zzoe() {
        return zzpz.zzbit;
    }

    public static zzpx zzof() {
        zzpx zzpxVar;
        synchronized (lock) {
            if (zzbis == null) {
                HandlerThread handlerThread = new HandlerThread("FirebaseMLHandler", 9);
                handlerThread.start();
                zzbis = new zzpx(handlerThread.getLooper());
            }
            zzpxVar = zzbis;
        }
        return zzpxVar;
    }

    private zzpx(Looper looper) {
        this.handler = new zze(looper, this);
    }

    public final <ResultT> Task<ResultT> zza(final Callable<ResultT> callable) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.handler.post(new Runnable(callable, taskCompletionSource) { // from class: com.google.android.gms.internal.firebase_ml.zzpw
            private final Callable zzbiq;
            private final TaskCompletionSource zzbir;

            {
                this.zzbiq = callable;
                this.zzbir = taskCompletionSource;
            }

            @Override // java.lang.Runnable
            public final void run() {
                zzpx.zza(this.zzbiq, this.zzbir);
            }
        });
        return taskCompletionSource.getTask();
    }

    public final <ResultT> void zza(Callable<ResultT> callable, long j) {
        Handler handler = this.handler;
        handler.sendMessageDelayed(handler.obtainMessage(1, callable), j);
    }

    public final <ResultT> void zzb(Callable<ResultT> callable) {
        this.handler.removeMessages(1, callable);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            try {
                ((Callable) message.obj).call();
            } catch (Exception unused) {
                Log.e("MLTaskExecutor", "Exception when executing the delayed Callable");
            }
        }
        return true;
    }

    public final Handler getHandler() {
        return this.handler;
    }

    static final /* synthetic */ void zza(Callable callable, TaskCompletionSource taskCompletionSource) {
        try {
            taskCompletionSource.setResult(callable.call());
        } catch (FirebaseMLException e) {
            taskCompletionSource.setException(e);
        } catch (Exception e2) {
            taskCompletionSource.setException(new FirebaseMLException("Internal error has occurred when executing Firebase ML tasks", 13, e2));
        }
    }
}
