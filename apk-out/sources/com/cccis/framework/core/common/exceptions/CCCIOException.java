package com.cccis.framework.core.common.exceptions;

import com.cccis.framework.core.common.io.FileInfo;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppExceptions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/cccis/framework/core/common/exceptions/CCCIOException;", "Lcom/cccis/framework/core/common/exceptions/CCCException;", "filePath", "", "message", "innerException", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CCCIOException extends CCCException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CCCIOException(String filePath, String message, Exception exc) {
        super(message + "\nFileInfo: " + new FileInfo(new File(filePath)), exc);
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
