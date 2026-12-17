package com.cccis.cccone.xrfmobile.exceptions;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;

/* JADX INFO: compiled from: IErrorTypeChecker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/xrfmobile/exceptions/IErrorTypeChecker;", "", "isErrorOfType", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "type", "Lcom/cccis/cccone/xrfmobile/exceptions/ExpectedErrorType;", "shared"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IErrorTypeChecker {
    boolean isErrorOfType(Object error, ExpectedErrorType type);
}
