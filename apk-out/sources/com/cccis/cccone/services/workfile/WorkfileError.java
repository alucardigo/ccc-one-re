package com.cccis.cccone.services.workfile;

import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import io.ktor.sse.ServerSentEventKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WorkfileError.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b'\u0018\u0000 \u00142\u00060\u0001j\u0002`\u0002:\u0001\u0014B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0011\u001a\u00020\bR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0012\u001a\u00020\bX\u0096\u0084\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/services/workfile/WorkfileError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "type", "Lcom/cccis/cccone/services/workfile/WorkfileErrorType;", "throwable", "", "info", "", "<init>", "(Lcom/cccis/cccone/services/workfile/WorkfileErrorType;Ljava/lang/Throwable;Ljava/lang/String;)V", "getType", "()Lcom/cccis/cccone/services/workfile/WorkfileErrorType;", "getThrowable", "()Ljava/lang/Throwable;", "getInfo", "()Ljava/lang/String;", "loggingErrorMessage", "message", "getMessage", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WorkfileError extends Exception {
    private final String info;
    private final String message;
    private final Throwable throwable;
    private final WorkfileErrorType type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public WorkfileError(WorkfileErrorType type, Throwable th, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.throwable = th;
        this.info = str;
        this.message = loggingErrorMessage();
    }

    public /* synthetic */ WorkfileError(WorkfileErrorType workfileErrorType, Throwable th, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(workfileErrorType, (i & 2) != 0 ? null : th, (i & 4) != 0 ? null : str);
    }

    public WorkfileErrorType getType() {
        return this.type;
    }

    public Throwable getThrowable() {
        return this.throwable;
    }

    protected String getInfo() {
        return this.info;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0060 A[PHI: r0
  0x0060: PHI (r0v8 java.lang.String) = (r0v2 java.lang.String), (r0v7 java.lang.String) binds: [B:18:0x005e, B:26:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    public final String loggingErrorMessage() {
        String string;
        String string2;
        String message;
        Throwable throwable = getThrowable();
        String string3 = "";
        if (throwable == null || (message = throwable.getMessage()) == null || (string = StringsKt.trim((CharSequence) message).toString()) == null) {
            string = "";
        }
        String info = getInfo();
        if (info == null || (string2 = StringsKt.trim((CharSequence) info).toString()) == null) {
            string2 = "";
        }
        if (string != getInfo()) {
            string3 = StringsKt.trim((CharSequence) (string + ServerSentEventKt.SPACE + getInfo())).toString();
        } else if (string.length() > 0) {
            string3 = string;
        } else if (string2.length() > 0) {
            string3 = string2;
        } else {
            Throwable throwable2 = getThrowable();
            if (throwable2 != null && (string = throwable2.toString()) != null) {
                string3 = string;
            }
        }
        return getClass().getSimpleName() + "[" + getType() + "] " + string3;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    /* JADX INFO: compiled from: WorkfileError.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/services/workfile/WorkfileError$Companion;", "", "<init>", "()V", "getErrorType", "Lcom/cccis/cccone/services/workfile/WorkfileErrorType;", "ex", "", "defaultErrorType", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WorkfileErrorType getErrorType(Throwable ex, WorkfileErrorType defaultErrorType) {
            Intrinsics.checkNotNullParameter(ex, "ex");
            Intrinsics.checkNotNullParameter(defaultErrorType, "defaultErrorType");
            if (ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(ex)) {
                return GlobalErrors.Unauthed;
            }
            return ExceptionUtilExtensions.INSTANCE.isNetworkError(ex) ? GlobalErrors.NetworkError : defaultErrorType;
        }
    }
}
