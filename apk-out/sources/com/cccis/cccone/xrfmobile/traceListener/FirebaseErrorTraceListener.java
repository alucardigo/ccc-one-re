package com.cccis.cccone.xrfmobile.traceListener;

import com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsService;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCUnhandledException;
import com.cccis.cccone.xrfmobile.core.exceptions.IExpectedError;
import com.cccis.cccone.xrfmobile.core.tracing.ITraceListener;
import com.cccis.cccone.xrfmobile.exceptions.ExpectedErrorType;
import com.cccis.cccone.xrfmobile.exceptions.IErrorTypeChecker;
import com.cccis.cccone.xrfmobile.services.error.ICrashlyticsService;
import com.cccis.cccone.xrfmobile.services.util.Exception_TypesKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FirebaseErrorTraceListener.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/cccis/cccone/xrfmobile/traceListener/FirebaseErrorTraceListener;", "Lcom/cccis/cccone/xrfmobile/core/tracing/ITraceListener;", "analyticsService", "Lcom/cccis/cccone/xrfmobile/core/analytics/IAnalyticsService;", "crashlyticsService", "Lcom/cccis/cccone/xrfmobile/services/error/ICrashlyticsService;", "errorTypeChecker", "Lcom/cccis/cccone/xrfmobile/exceptions/IErrorTypeChecker;", "<init>", "(Lcom/cccis/cccone/xrfmobile/core/analytics/IAnalyticsService;Lcom/cccis/cccone/xrfmobile/services/error/ICrashlyticsService;Lcom/cccis/cccone/xrfmobile/exceptions/IErrorTypeChecker;)V", "expectedErrorTypes", "", "Lcom/cccis/cccone/xrfmobile/exceptions/ExpectedErrorType;", "onTraceInfo", "", "message", "", "onTraceDebug", "category", "onTraceWarning", "onTraceError", "ex", "", "shouldSendErrorAsEvent", "", "shared"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FirebaseErrorTraceListener implements ITraceListener {
    private final IAnalyticsService analyticsService;
    private final ICrashlyticsService crashlyticsService;
    private final IErrorTypeChecker errorTypeChecker;
    private final List<ExpectedErrorType> expectedErrorTypes;

    @Override // com.cccis.cccone.xrfmobile.core.tracing.ITraceListener
    public void onTraceDebug(String message, String category) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(category, "category");
    }

    @Override // com.cccis.cccone.xrfmobile.core.tracing.ITraceListener
    public void onTraceWarning(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public FirebaseErrorTraceListener(IAnalyticsService analyticsService, ICrashlyticsService crashlyticsService, IErrorTypeChecker errorTypeChecker) {
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(crashlyticsService, "crashlyticsService");
        Intrinsics.checkNotNullParameter(errorTypeChecker, "errorTypeChecker");
        this.analyticsService = analyticsService;
        this.crashlyticsService = crashlyticsService;
        this.errorTypeChecker = errorTypeChecker;
        this.expectedErrorTypes = CollectionsKt.toList(ExpectedErrorType.getEntries());
    }

    @Override // com.cccis.cccone.xrfmobile.core.tracing.ITraceListener
    public void onTraceInfo(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.crashlyticsService.log(message);
    }

    @Override // com.cccis.cccone.xrfmobile.core.tracing.ITraceListener
    public void onTraceError(String message, Object ex) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(ex, "ex");
        try {
            EventData eventData = FirebaseErrorTraceListener_androidKt.toEventData(ex, message);
            if (shouldSendErrorAsEvent(ex) && eventData != null) {
                this.analyticsService.trackEvent(eventData.getCategory(), eventData.getEventName(), eventData.getLabel());
                return;
            }
            if (ex instanceof CCCUnhandledException) {
                return;
            }
            boolean z = ex instanceof Throwable;
            ICrashlyticsService iCrashlyticsService = this.crashlyticsService;
            if (z) {
                iCrashlyticsService.record(new Throwable(message, (Throwable) ex));
            } else {
                iCrashlyticsService.record(ex);
            }
        } catch (Exception e) {
            this.crashlyticsService.record(new Throwable("An unknown exception occurred at Firebase error reporting", e));
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x006e  */
    private final boolean shouldSendErrorAsEvent(Object ex) {
        boolean z;
        boolean z2;
        List<ExpectedErrorType> list = this.expectedErrorTypes;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (this.errorTypeChecker.isErrorOfType(ex, (ExpectedErrorType) it.next())) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        boolean z3 = ex instanceof Throwable;
        Throwable th = z3 ? (Throwable) ex : null;
        if (th == null || !Exception_TypesKt.isNetworkError(th)) {
            Throwable th2 = z3 ? (Throwable) ex : null;
            if (th2 == null || !Exception_TypesKt.isCCCBusinessLogicException(th2)) {
                Throwable th3 = z3 ? (Throwable) ex : null;
                if (th3 == null || !Exception_TypesKt.isInvalidSessionError(th3)) {
                    Throwable th4 = z3 ? (Throwable) ex : null;
                    if (th4 == null || !Exception_TypesKt.isCCCHttpException(th4)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                } else {
                    z2 = true;
                }
            } else {
                z2 = true;
            }
        } else {
            z2 = true;
        }
        return z || z2 || (ex instanceof IExpectedError);
    }
}
