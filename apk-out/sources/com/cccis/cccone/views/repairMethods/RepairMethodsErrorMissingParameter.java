package com.cccis.cccone.views.repairMethods;

import com.cccis.framework.core.common.exceptions.CCCException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RepairMethodsUrlBuilder.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/repairMethods/RepairMethodsErrorMissingParameter;", "Lcom/cccis/framework/core/common/exceptions/CCCException;", "paramName", "", "<init>", "(Ljava/lang/String;)V", "getParamName", "()Ljava/lang/String;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RepairMethodsErrorMissingParameter extends CCCException {
    public static final int $stable = 8;
    private final String paramName;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RepairMethodsErrorMissingParameter(String paramName) {
        super("Invalid URL.  Missing parameter: " + paramName, null, 2, null);
        Intrinsics.checkNotNullParameter(paramName, "paramName");
        this.paramName = paramName;
    }

    public final String getParamName() {
        return this.paramName;
    }
}
