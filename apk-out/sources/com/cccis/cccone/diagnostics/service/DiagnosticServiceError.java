package com.cccis.cccone.diagnostics.service;

import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticsService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/diagnostics/service/DiagnosticServiceError;", "Lcom/cccis/cccone/xrfmobile/core/exceptions/CCCException;", "message", "", "innerEx", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "diagnostics"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiagnosticServiceError extends CCCException {
    /* JADX WARN: Multi-variable type inference failed */
    public DiagnosticServiceError() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticServiceError(String message, Throwable th) {
        super(message, th);
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public /* synthetic */ DiagnosticServiceError(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "Unknown error" : str, (i & 2) != 0 ? null : th);
    }
}
