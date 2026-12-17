package com.cccis.cccone.rfmobilex.error;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;

/* JADX INFO: compiled from: IErrorReportingService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&R\u0014\u0010\t\u001a\u0004\u0018\u00010\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/rfmobilex/error/IErrorReportingService;", "", "insertError", "", "errorReport", "Lcom/cccis/cccone/rfmobilex/error/ErrorReport;", "isFatalError", "", "clearLastCrashReport", "lastCrashReportId", "", "getLastCrashReportId", "()Ljava/lang/String;", "lastCrashReport", "getLastCrashReport", "()Lcom/cccis/cccone/rfmobilex/error/ErrorReport;", Constants.IPC_BUNDLE_KEY_SEND_ERROR}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IErrorReportingService {
    void clearLastCrashReport();

    ErrorReport getLastCrashReport();

    String getLastCrashReportId();

    void insertError(ErrorReport errorReport, boolean isFatalError);
}
