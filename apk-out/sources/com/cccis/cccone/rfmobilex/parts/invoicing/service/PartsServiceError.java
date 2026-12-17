package com.cccis.cccone.rfmobilex.parts.invoicing.service;

import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.AspDotNetServiceError;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.PartsServiceDetailErrorResponse;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.PartsServiceErrorResponse;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.PartsServiceFaultResponse;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IPartsService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/service/PartsServiceError;", "Lcom/cccis/cccone/xrfmobile/core/exceptions/CCCException;", "message", "", "errors", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/PartsServiceErrorResponse;", "detailErrors", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/PartsServiceDetailErrorResponse;", "fault", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/PartsServiceFaultResponse;", "aspDotNetError", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/AspDotNetServiceError;", "innerEx", "", "<init>", "(Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/PartsServiceErrorResponse;Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/PartsServiceDetailErrorResponse;Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/PartsServiceFaultResponse;Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/AspDotNetServiceError;Ljava/lang/Throwable;)V", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PartsServiceError extends CCCException {
    public PartsServiceError() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PartsServiceError(String message, PartsServiceErrorResponse partsServiceErrorResponse, PartsServiceDetailErrorResponse partsServiceDetailErrorResponse, PartsServiceFaultResponse partsServiceFaultResponse, AspDotNetServiceError aspDotNetServiceError, Throwable th) {
        super(message, th);
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public /* synthetic */ PartsServiceError(String str, PartsServiceErrorResponse partsServiceErrorResponse, PartsServiceDetailErrorResponse partsServiceDetailErrorResponse, PartsServiceFaultResponse partsServiceFaultResponse, AspDotNetServiceError aspDotNetServiceError, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "Unknown error" : str, (i & 2) != 0 ? null : partsServiceErrorResponse, (i & 4) != 0 ? null : partsServiceDetailErrorResponse, (i & 8) != 0 ? null : partsServiceFaultResponse, (i & 16) != 0 ? null : aspDotNetServiceError, (i & 32) != 0 ? null : th);
    }
}
