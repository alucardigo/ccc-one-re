package com.cccis.framework.core.common.exceptions;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0016\u0018\u00002\u00060\u0001j\u0002`\u0002B!\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/cccis/framework/core/common/exceptions/CCCException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "innerException", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class CCCException extends Exception {
    /* JADX WARN: Multi-variable type inference failed */
    public CCCException() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CCCException(String str) {
        this(str, null, 2, 0 == true ? 1 : 0);
    }

    public CCCException(String str, Throwable th) {
        super(str, th);
    }

    public /* synthetic */ CCCException(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : th);
    }
}
