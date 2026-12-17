package com.cccis.cccone.rfmobilex.fusionai.models;

import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import java.util.Map;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FusionAIModelLoader.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/models/FusionDownloadPendingModelsException;", "Lcom/cccis/cccone/xrfmobile/core/exceptions/CCCException;", "errors", "", "", "", "<init>", "(Ljava/util/Map;)V", "getErrors", "()Ljava/util/Map;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FusionDownloadPendingModelsException extends CCCException {
    private final Map<String, Throwable> errors;

    public final Map<String, Throwable> getErrors() {
        return this.errors;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FusionDownloadPendingModelsException(Map<String, ? extends Throwable> errors) {
        Intrinsics.checkNotNullParameter(errors, "errors");
        StringBuilder sb = new StringBuilder();
        sb.append("Batch download models failed with " + errors.size() + " error(s).\n");
        for (Map.Entry entry : errors.entrySet()) {
            String str = (String) entry.getKey();
            Throwable th = (Throwable) entry.getValue();
            String message = th.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            sb.append("- " + str + ": " + message + "\n");
            sb.append(ExceptionsKt.stackTraceToString(th));
            sb.append("\n");
        }
        super(StringsKt.trimEnd((CharSequence) sb.toString()).toString(), null, 2, null);
        this.errors = errors;
    }
}
