package com.cccis.framework.core.android.videoCapture.camera;

import android.content.Context;
import android.hardware.Camera;
import android.os.AsyncTask;
import android.util.Log;
import com.cccis.framework.core.common.api.Tracer;
import com.squareup.otto.Bus;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.RejectedExecutionException;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: loaded from: classes7.dex */
final class AutoFocusManager implements Camera.AutoFocusCallback {
    private static final long AUTO_FOCUS_INTERVAL_MS = 2000;
    private static final Collection<String> FOCUS_MODES_CALLING_AF;
    private static final String TAG = "AutoFocusManager";
    private final Camera camera;
    final Bus eventBus;
    private boolean focusing;
    private AsyncTask<?, ?, ?> outstandingTask;
    private boolean stopped;
    private final boolean useAutoFocus;

    public static final class AutoFocusTaskInterrupted {
    }

    static {
        ArrayList arrayList = new ArrayList(2);
        FOCUS_MODES_CALLING_AF = arrayList;
        arrayList.add(DebugKt.DEBUG_PROPERTY_VALUE_AUTO);
        arrayList.add("macro");
    }

    AutoFocusManager(Context context, Camera camera, Bus bus) {
        this.camera = camera;
        this.eventBus = bus;
        String focusMode = camera.getParameters().getFocusMode();
        boolean zContains = FOCUS_MODES_CALLING_AF.contains(focusMode);
        this.useAutoFocus = zContains;
        Tracer.traceInfo("Current focus mode '" + focusMode + "'; use auto focus? " + zContains, new Object[0]);
        start();
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public synchronized void onAutoFocus(boolean z, Camera camera) {
        this.focusing = false;
        autoFocusAgainLater();
    }

    private synchronized void autoFocusAgainLater() {
        if (!this.stopped && this.outstandingTask == null) {
            AutoFocusTask autoFocusTask = new AutoFocusTask(this, this.eventBus);
            try {
                autoFocusTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Object[0]);
                this.outstandingTask = autoFocusTask;
            } catch (RejectedExecutionException e) {
                Log.w(TAG, "Could not request auto focus", e);
            }
        }
    }

    synchronized void reset() {
        this.stopped = false;
        this.focusing = false;
    }

    synchronized void start() {
        if (this.useAutoFocus) {
            this.outstandingTask = null;
            if (!this.stopped && !this.focusing) {
                try {
                    this.camera.autoFocus(this);
                    this.focusing = true;
                } catch (RuntimeException e) {
                    Log.w(TAG, "Unexpected exception while focusing", e);
                    autoFocusAgainLater();
                }
            }
        }
    }

    private synchronized void cancelOutstandingTask() {
        AsyncTask<?, ?, ?> asyncTask = this.outstandingTask;
        if (asyncTask != null) {
            if (asyncTask.getStatus() != AsyncTask.Status.FINISHED) {
                this.outstandingTask.cancel(true);
            }
            this.outstandingTask = null;
        }
    }

    synchronized void stop() {
        this.stopped = true;
        if (this.useAutoFocus) {
            cancelOutstandingTask();
            try {
                this.camera.cancelAutoFocus();
            } catch (RuntimeException e) {
                Log.w(TAG, "Unexpected exception while cancelling focusing", e);
            }
        }
    }

    private static final class AutoFocusTask extends AsyncTask<Object, Object, Object> {
        final Bus eventBus;
        final WeakReference<AutoFocusManager> managerRef;

        public AutoFocusTask(AutoFocusManager autoFocusManager, Bus bus) {
            this.managerRef = new WeakReference<>(autoFocusManager);
            this.eventBus = bus;
        }

        @Override // android.os.AsyncTask
        protected Object doInBackground(Object... objArr) {
            try {
                Thread.sleep(2000L);
            } catch (InterruptedException e) {
                Tracer.traceInfo("AutoFocusTask interrupted " + e, new Object[0]);
                this.eventBus.post(new AutoFocusTaskInterrupted());
            }
            AutoFocusManager autoFocusManager = this.managerRef.get();
            if (autoFocusManager == null) {
                return null;
            }
            autoFocusManager.start();
            return null;
        }
    }
}
