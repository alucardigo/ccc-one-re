package com.cccis.cccone.services.estimating;

import com.cccis.framework.core.common.exceptions.CCCException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EaaSErrorFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/services/estimating/EaaSError;", "Lcom/cccis/framework/core/common/exceptions/CCCException;", "message", "", "innerEx", "Ljava/lang/Exception;", "Lkotlin/Exception;", "errorBody", "<init>", "(Ljava/lang/String;Ljava/lang/Exception;Ljava/lang/String;)V", "getInnerEx", "()Ljava/lang/Exception;", "getErrorBody", "()Ljava/lang/String;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class EaaSError extends CCCException {
    public static final int $stable = 8;
    private final String errorBody;
    private final Exception innerEx;

    public /* synthetic */ EaaSError(String str, Exception exc, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : exc, (i & 4) != 0 ? null : str2);
    }

    public final String getErrorBody() {
        return this.errorBody;
    }

    public final Exception getInnerEx() {
        return this.innerEx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EaaSError(String message, Exception exc, String str) {
        super(message + "\nerrorBody:" + str, exc);
        Intrinsics.checkNotNullParameter(message, "message");
        this.innerEx = exc;
        this.errorBody = str;
    }
}
