package com.cccis.cccone.rfmobilex.parts.invoicing.notification;

import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import com.cccis.cccone.xrfmobile.core.exceptions.IExpectedError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.network.responses.AuthTokenErrorResponse;

/* JADX INFO: compiled from: InvoiceScanNotificationError.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/notification/InvoiceScanNotificationError;", "Lcom/cccis/cccone/xrfmobile/core/exceptions/CCCException;", "Lcom/cccis/cccone/xrfmobile/core/exceptions/IExpectedError;", "invoiceExtractId", "", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "", "<init>", "(JLjava/lang/String;)V", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InvoiceScanNotificationError extends CCCException implements IExpectedError {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvoiceScanNotificationError(long j, String errorMessage) {
        super("Error processing invoice scan for invoice extract ID " + j + ".  " + errorMessage, null, 2, null);
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
    }
}
