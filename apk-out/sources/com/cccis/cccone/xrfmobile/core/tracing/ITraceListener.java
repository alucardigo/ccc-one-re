package com.cccis.cccone.xrfmobile.core.tracing;

import androidx.webkit.Profile;
import kotlin.Metadata;

/* JADX INFO: compiled from: ITracer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001a\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0001H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/tracing/ITraceListener;", "", "onTraceInfo", "", "message", "", "onTraceDebug", "category", "onTraceWarning", "onTraceError", "ex", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ITraceListener {
    void onTraceDebug(String message, String category);

    void onTraceError(String message, Object ex);

    void onTraceInfo(String message);

    void onTraceWarning(String message);

    /* JADX INFO: compiled from: ITracer.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void onTraceDebug$default(ITraceListener iTraceListener, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onTraceDebug");
        }
        if ((i & 2) != 0) {
            str2 = Profile.DEFAULT_PROFILE_NAME;
        }
        iTraceListener.onTraceDebug(str, str2);
    }
}
