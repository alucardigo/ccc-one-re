package com.cccis.cccone.rfmobilex.error;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;

/* JADX INFO: compiled from: IErrorReportFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J%\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¢\u0006\u0002\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/rfmobilex/error/IErrorReportFactory;", "T", "", "createInstance", "Lcom/cccis/cccone/rfmobilex/error/ErrorReport;", "ex", "message", "", "isFatal", "", "(Ljava/lang/Object;Ljava/lang/String;Z)Lcom/cccis/cccone/rfmobilex/error/ErrorReport;", Constants.IPC_BUNDLE_KEY_SEND_ERROR}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IErrorReportFactory<T> {
    ErrorReport createInstance(T ex, String message, boolean isFatal) throws Exception;
}
