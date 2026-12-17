package com.cccis.cccone.services.estimating;

import com.cccis.cccone.xrfmobile.core.exceptions.IExpectedError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EaaSErrorFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/services/estimating/BuildSheetGeneralError;", "Lcom/cccis/cccone/services/estimating/EaaSError;", "Lcom/cccis/cccone/xrfmobile/core/exceptions/IExpectedError;", "message", "", "innerEx", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/String;Ljava/lang/Exception;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BuildSheetGeneralError extends EaaSError implements IExpectedError {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildSheetGeneralError(String message, Exception innerEx) {
        super(message, innerEx, null, 4, null);
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(innerEx, "innerEx");
    }
}
