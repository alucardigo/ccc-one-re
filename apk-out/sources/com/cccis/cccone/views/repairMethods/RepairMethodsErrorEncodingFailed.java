package com.cccis.cccone.views.repairMethods;

import com.cccis.framework.core.common.exceptions.CCCException;
import kotlin.Metadata;

/* JADX INFO: compiled from: RepairMethodsUrlBuilder.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/views/repairMethods/RepairMethodsErrorEncodingFailed;", "Lcom/cccis/framework/core/common/exceptions/CCCException;", "<init>", "()V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RepairMethodsErrorEncodingFailed extends CCCException {
    public static final int $stable = 8;

    public RepairMethodsErrorEncodingFailed() {
        super("Failed to encode URL", null, 2, null);
    }
}
