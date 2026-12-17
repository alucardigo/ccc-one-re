package com.cccis.cccone.xrfmobile.app.error;

import com.cccis.cccone.xrfmobile.common.exceptions.Exception_ExtKt;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCBusinessLogicException;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCHttpException;
import com.cccis.cccone.xrfmobile.core.exceptions.InvalidSessionException;
import com.cccis.cccone.xrfmobile.services.util.Exception_TypesKt;
import com.cccis.framework.core.android.net.CCCNetworkException;
import com.cccis.framework.core.common.exceptions.CCCUnauthorizedException;
import com.cccis.framework.core.common.exceptions.InvalidServerSessionException;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: KMPErrorFactory.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/xrfmobile/app/error/KMPErrorFactory;", "", "<init>", "()V", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class KMPErrorFactory {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: KMPErrorFactory.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/xrfmobile/app/error/KMPErrorFactory$Companion;", "", "<init>", "()V", "createError", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Throwable createError(Throwable error) {
            String message;
            Intrinsics.checkNotNullParameter(error, "error");
            if (Exception_TypesKt.isInvalidSessionError(error)) {
                InvalidSessionException invalidSessionException = (InvalidSessionException) Exception_ExtKt.getFirstExceptionOfType(error, Reflection.getOrCreateKotlinClass(InvalidSessionException.class));
                String reason = invalidSessionException != null ? invalidSessionException.getReason() : null;
                String str = reason;
                if (str != null && !StringsKt.isBlank(str)) {
                    return new CCCUnauthorizedException(reason, 401);
                }
                return new InvalidServerSessionException();
            }
            if (Exception_TypesKt.isCCCBusinessLogicException(error)) {
                CCCBusinessLogicException cCCBusinessLogicException = (CCCBusinessLogicException) Exception_ExtKt.getFirstExceptionOfType(error, Reflection.getOrCreateKotlinClass(CCCBusinessLogicException.class));
                if (cCCBusinessLogicException == null || (message = cCCBusinessLogicException.getMessage()) == null) {
                    message = error.getMessage();
                }
                return new com.cccis.framework.core.common.exceptions.CCCBusinessLogicException(message, error.getCause(), cCCBusinessLogicException != null ? cCCBusinessLogicException.getCode() : -1);
            }
            if (!Exception_TypesKt.isCCCHttpException(error)) {
                return Exception_TypesKt.isNetworkError(error) ? new CCCNetworkException(error.getMessage(), error.getCause()) : error;
            }
            CCCHttpException cCCHttpException = (CCCHttpException) Exception_ExtKt.getFirstExceptionOfType(error, Reflection.getOrCreateKotlinClass(CCCHttpException.class));
            int httpStatusCode = cCCHttpException != null ? cCCHttpException.getHttpStatusCode() : -1;
            String message2 = error.getMessage();
            if (message2 == null) {
                message2 = "An Http Error occurred";
            }
            return new com.cccis.cccone.app.net.CCCHttpException(httpStatusCode, message2, error.getCause());
        }
    }
}
