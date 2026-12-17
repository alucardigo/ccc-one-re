package com.cccis.cccone.xrfmobile.core.tracing;

import androidx.webkit.Profile;
import com.cccis.cccone.xrfmobile.core.configuration.BuildConfigKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Tracer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016J$\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\rH\u0086\bø\u0001\u0000J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u000e\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0006J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/tracing/Tracer;", "Lcom/cccis/cccone/xrfmobile/core/tracing/ITracer;", "<init>", "()V", "listeners", "", "Lcom/cccis/cccone/xrfmobile/core/tracing/ITraceListener;", "traceInfo", "", "message", "", "traceDebug", "category", "Lkotlin/Function0;", "traceWarning", "traceError", "ex", "", "registerListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "removeListener", "", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Tracer implements ITracer {
    private final List<ITraceListener> listeners = new ArrayList();

    @Override // com.cccis.cccone.xrfmobile.core.tracing.ITracer
    public void traceInfo(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((ITraceListener) it.next()).onTraceInfo(message);
        }
    }

    @Override // com.cccis.cccone.xrfmobile.core.tracing.ITracer
    public void traceDebug(String message, String category) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(category, "category");
        if (BuildConfigKt.getBuildConfig().isProd()) {
            return;
        }
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((ITraceListener) it.next()).onTraceDebug(message, category);
        }
    }

    public static /* synthetic */ void traceDebug$default(Tracer tracer, String category, Function0 message, int i, Object obj) {
        if ((i & 1) != 0) {
            category = Profile.DEFAULT_PROFILE_NAME;
        }
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(message, "message");
        if (BuildConfigKt.getBuildConfig().isProd()) {
            return;
        }
        tracer.traceDebug((String) message.invoke(), category);
    }

    public final void traceDebug(String category, Function0<String> message) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(message, "message");
        if (BuildConfigKt.getBuildConfig().isProd()) {
            return;
        }
        traceDebug(message.invoke(), category);
    }

    @Override // com.cccis.cccone.xrfmobile.core.tracing.ITracer
    public void traceWarning(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (BuildConfigKt.getBuildConfig().isProd()) {
            return;
        }
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((ITraceListener) it.next()).onTraceWarning(message);
        }
    }

    @Override // com.cccis.cccone.xrfmobile.core.tracing.ITracer
    public void traceError(String message, Object ex) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(ex, "ex");
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((ITraceListener) it.next()).onTraceError(message, ex);
        }
    }

    public final void registerListener(ITraceListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.listeners.contains(listener)) {
            return;
        }
        this.listeners.add(listener);
    }

    public final boolean removeListener(ITraceListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return this.listeners.remove(listener);
    }
}
