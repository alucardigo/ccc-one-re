package com.cccis.cccone.rfmobilex.error;

import com.cccis.cccone.xrfmobile.services.backgroundTask.IBackgroundTask;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;

/* JADX INFO: compiled from: IErrorReportBackgroundTaskFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/rfmobilex/error/IErrorReportBackgroundTaskFactory;", "", "createInstance", "Lcom/cccis/cccone/xrfmobile/services/backgroundTask/IBackgroundTask;", "errorReport", "Lcom/cccis/cccone/rfmobilex/error/ErrorReport;", Constants.IPC_BUNDLE_KEY_SEND_ERROR}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IErrorReportBackgroundTaskFactory {
    IBackgroundTask createInstance(ErrorReport errorReport);
}
