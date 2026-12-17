package com.cccis.cccone.tools;

import com.cccis.cccone.app.error.Exception_ExtKt;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModelKt;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.hildan.krossbow.stomp.headers.HeaderNames;

/* JADX INFO: compiled from: ErrorAnalytics.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u00060\u0007j\u0002`\bH\u0007J\u0012\u0010\t\u001a\u00020\n2\n\u0010\u0006\u001a\u00060\u0007j\u0002`\b¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/tools/ErrorAnalytics;", "", "<init>", "()V", "analyticsLabelFor", "", "ex", "Ljava/lang/Exception;", "Lkotlin/Exception;", "isServerError", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ErrorAnalytics {
    public static final int $stable = 0;
    public static final ErrorAnalytics INSTANCE = new ErrorAnalytics();

    private ErrorAnalytics() {
    }

    @JvmStatic
    public static final String analyticsLabelFor(Exception ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        if (ExceptionUtilExtensions.INSTANCE.isNetworkError(ex)) {
            return "network";
        }
        if (Exception_ExtKt.isTimeout(ex)) {
            return "timeout";
        }
        return INSTANCE.isServerError(ex) ? HeaderNames.SERVER : "other";
    }

    public final boolean isServerError(Exception ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        return WorkfileViewModelKt.isEaaSError(ex);
    }
}
