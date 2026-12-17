package com.cccis.cccone.app.ui;

import com.cccis.cccone.services.workfile.WorkfileError;
import com.cccis.framework.core.common.api.Tracer;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DialogErrorLogger.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/app/ui/DialogErrorLogger;", "Lcom/cccis/cccone/app/ui/IDialogErrorLogger;", "<init>", "()V", "logError", "", "throwable", "", "message", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DialogErrorLogger implements IDialogErrorLogger {
    public static final int $stable = 0;

    @Inject
    public DialogErrorLogger() {
    }

    @Override // com.cccis.cccone.app.ui.IDialogErrorLogger
    public void logError(Throwable throwable, String message) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (throwable instanceof CancellationException) {
            return;
        }
        if (throwable instanceof WorkfileError) {
            message = ((WorkfileError) throwable).loggingErrorMessage();
        }
        if (message == null) {
            message = "";
        }
        Tracer.traceError(throwable, message, new Object[0]);
    }
}
