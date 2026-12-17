package com.cccis.cccone.xrfmobile.traceListener;

import com.cccis.cccone.rfmobilex.error.IErrorReportFactory;
import com.cccis.cccone.rfmobilex.error.IErrorReportingService;
import com.cccis.cccone.xrfmobile.core.configuration.BuildConfigKt;
import com.cccis.cccone.xrfmobile.core.tracing.ITraceListener;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.services.util.Exception_TypesKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WSTErrorTraceListener.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0016J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0006H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/xrfmobile/traceListener/WSTErrorTraceListener;", "Lcom/cccis/cccone/xrfmobile/core/tracing/ITraceListener;", "errorReportingService", "Lcom/cccis/cccone/rfmobilex/error/IErrorReportingService;", "errorReportFactory", "Lcom/cccis/cccone/rfmobilex/error/IErrorReportFactory;", "", "<init>", "(Lcom/cccis/cccone/rfmobilex/error/IErrorReportingService;Lcom/cccis/cccone/rfmobilex/error/IErrorReportFactory;)V", "onTraceInfo", "", "message", "", "onTraceDebug", "category", "onTraceWarning", "onTraceError", "ex", "shared"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WSTErrorTraceListener implements ITraceListener {
    private final IErrorReportFactory<Object> errorReportFactory;
    private final IErrorReportingService errorReportingService;

    @Override // com.cccis.cccone.xrfmobile.core.tracing.ITraceListener
    public void onTraceDebug(String message, String category) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(category, "category");
    }

    @Override // com.cccis.cccone.xrfmobile.core.tracing.ITraceListener
    public void onTraceInfo(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // com.cccis.cccone.xrfmobile.core.tracing.ITraceListener
    public void onTraceWarning(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public WSTErrorTraceListener(IErrorReportingService errorReportingService, IErrorReportFactory<Object> errorReportFactory) {
        Intrinsics.checkNotNullParameter(errorReportingService, "errorReportingService");
        Intrinsics.checkNotNullParameter(errorReportFactory, "errorReportFactory");
        this.errorReportingService = errorReportingService;
        this.errorReportFactory = errorReportFactory;
    }

    @Override // com.cccis.cccone.xrfmobile.core.tracing.ITraceListener
    public void onTraceError(String message, Object ex) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(ex, "ex");
        Exception exc = ex instanceof Exception ? (Exception) ex : null;
        if (exc != null ? Exception_TypesKt.isNetworkError(exc) : false) {
            return;
        }
        boolean zIsProd = BuildConfigKt.getBuildConfig().isProd();
        IErrorReportFactory<Object> iErrorReportFactory = this.errorReportFactory;
        if (zIsProd) {
            try {
                this.errorReportingService.insertError(iErrorReportFactory.createInstance(ex, message, false), false);
                return;
            } catch (Exception unused) {
                TracerKt.getTracerX().traceWarning("Failed to create ErrorReport for message: " + message);
                return;
            }
        }
        this.errorReportingService.insertError(iErrorReportFactory.createInstance(ex, message, false), false);
    }
}
