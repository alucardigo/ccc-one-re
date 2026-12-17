package com.cccis.cccone.xrfmobile.app.tracing;

import android.util.Log;
import androidx.webkit.Profile;
import com.cccis.cccone.xrfmobile.core.tracing.ITraceListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConsoleTraceListener.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/xrfmobile/app/tracing/ConsoleTraceListener;", "Lcom/cccis/cccone/xrfmobile/core/tracing/ITraceListener;", "<init>", "()V", "onTraceInfo", "", "message", "", "onTraceDebug", "category", "onTraceWarning", "onTraceError", "ex", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ConsoleTraceListener implements ITraceListener {
    public static final int $stable = 0;

    @Override // com.cccis.cccone.xrfmobile.core.tracing.ITraceListener
    public void onTraceInfo(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Log.i(Profile.DEFAULT_PROFILE_NAME, "[INFO] " + message);
    }

    @Override // com.cccis.cccone.xrfmobile.core.tracing.ITraceListener
    public void onTraceDebug(String message, String category) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(category, "category");
        Log.d(category, "[DEBUG] " + message);
    }

    @Override // com.cccis.cccone.xrfmobile.core.tracing.ITraceListener
    public void onTraceWarning(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Log.w(Profile.DEFAULT_PROFILE_NAME, "[WARN] " + message);
    }

    @Override // com.cccis.cccone.xrfmobile.core.tracing.ITraceListener
    public void onTraceError(String message, Object ex) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(ex, "ex");
        Log.e(Profile.DEFAULT_PROFILE_NAME, "[ERROR] " + message + ".  Exception: " + ((Throwable) ex));
    }
}
