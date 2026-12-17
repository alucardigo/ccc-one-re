package com.cccis.framework.core.common.exceptions;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B)\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/cccis/framework/core/common/exceptions/CCCBusinessLogicException;", "Lcom/cccis/framework/core/common/exceptions/CCCException;", NotificationCompat.CATEGORY_MESSAGE, "", "innerException", "", "errorCode", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;I)V", "(Ljava/lang/String;I)V", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class CCCBusinessLogicException extends CCCException {
    public CCCBusinessLogicException(String str) {
        this(str, null, 0, 6, null);
    }

    public CCCBusinessLogicException(String str, Throwable th) {
        this(str, th, 0, 4, null);
    }

    public /* synthetic */ CCCBusinessLogicException(String str, Throwable th, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : th, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CCCBusinessLogicException(String str, Throwable th, int i) {
        String str2 = "";
        str = str == null ? "" : str;
        if (i != 0) {
            str2 = " errorCode=" + i;
        }
        super(str + str2, th);
    }

    public CCCBusinessLogicException(String str, int i) {
        this(str, null, i);
    }
}
