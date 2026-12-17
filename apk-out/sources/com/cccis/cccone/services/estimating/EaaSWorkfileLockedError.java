package com.cccis.cccone.services.estimating;

import com.cccis.cccone.p002domainobjects.LockInformation;
import com.cccis.cccone.xrfmobile.core.exceptions.IExpectedError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EaaSErrorFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B9\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\u0010\u0007\u001a\u00060\bj\u0002`\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/services/estimating/EaaSWorkfileLockedError;", "Lcom/cccis/cccone/services/estimating/EaaSError;", "Lcom/cccis/cccone/xrfmobile/core/exceptions/IExpectedError;", "message", "", "lockInfo", "Lcom/cccis/cccone/domainobjects/LockInformation;", "ex", "Ljava/lang/Exception;", "Lkotlin/Exception;", "errorBody", "overrideAttempted", "", "<init>", "(Ljava/lang/String;Lcom/cccis/cccone/domainobjects/LockInformation;Ljava/lang/Exception;Ljava/lang/String;Z)V", "getLockInfo", "()Lcom/cccis/cccone/domainobjects/LockInformation;", "getOverrideAttempted", "()Z", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EaaSWorkfileLockedError extends EaaSError implements IExpectedError {
    public static final int $stable = 8;
    private final LockInformation lockInfo;
    private final boolean overrideAttempted;

    public /* synthetic */ EaaSWorkfileLockedError(String str, LockInformation lockInformation, Exception exc, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, lockInformation, exc, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? false : z);
    }

    public final LockInformation getLockInfo() {
        return this.lockInfo;
    }

    public final boolean getOverrideAttempted() {
        return this.overrideAttempted;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EaaSWorkfileLockedError(String message, LockInformation lockInfo, Exception ex, String str, boolean z) {
        super("Workfile locked.  " + message, ex, str);
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(lockInfo, "lockInfo");
        Intrinsics.checkNotNullParameter(ex, "ex");
        this.lockInfo = lockInfo;
        this.overrideAttempted = z;
    }
}
