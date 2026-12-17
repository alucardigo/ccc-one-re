package com.cccis.cccone.services.estimating;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EaaSErrorFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/services/estimating/EaaSWorkfileAccessError;", "Lcom/cccis/cccone/services/estimating/EaaSError;", "ex", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/Exception;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EaaSWorkfileAccessError extends EaaSError {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EaaSWorkfileAccessError(Exception ex) {
        super("Workfile access error", ex, null, 4, null);
        Intrinsics.checkNotNullParameter(ex, "ex");
    }
}
