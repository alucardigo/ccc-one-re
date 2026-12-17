package com.cccis.cccone.xrfmobile.app.error;

import com.cccis.cccone.app.net.CCCHttpException;
import com.cccis.cccone.xrfmobile.core.exceptions.InvalidSessionException;
import com.cccis.cccone.xrfmobile.exceptions.ExpectedErrorType;
import com.cccis.cccone.xrfmobile.exceptions.IErrorTypeChecker;
import com.cccis.cccone.xrfmobile.services.util.Exception_TypesKt;
import com.cccis.core.android.tasks.BackgroundTaskExecutionException;
import com.cccis.core.android.tasks.BackgroundTaskRetryExceededException;
import com.cccis.framework.core.common.exceptions.AttachmentDownloadException;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.cccis.framework.core.common.exceptions.CCCUnauthorizedException;
import com.cccis.framework.core.common.exceptions.InvalidServerSessionException;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import com.cccis.framework.core.common.tools.ExceptionUtilKt;
import com.google.firebase.messaging.Constants;
import java.util.Set;
import javax.net.ssl.SSLException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: ErrorTypeChecker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/xrfmobile/app/error/ErrorTypeChecker;", "Lcom/cccis/cccone/xrfmobile/exceptions/IErrorTypeChecker;", "<init>", "()V", "invalidSessionReasons", "", "", "isErrorOfType", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "type", "Lcom/cccis/cccone/xrfmobile/exceptions/ExpectedErrorType;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ErrorTypeChecker implements IErrorTypeChecker {
    public static final int $stable = 8;
    private final Set<String> invalidSessionReasons = SetsKt.setOf((Object[]) new String[]{InvalidSessionException.REASON_GENERIC_UNAUTHORIZED, InvalidSessionException.REASON_OKTA_TOKEN_EXPIRED, InvalidSessionException.REASON_OKTA_TOKEN_INVALID});

    /* JADX INFO: compiled from: ErrorTypeChecker.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ExpectedErrorType.values().length];
            try {
                iArr[ExpectedErrorType.AttachmentDownloadError.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExpectedErrorType.DeviceOfflineError.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExpectedErrorType.InvalidSessionError.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ExpectedErrorType.NetworkError.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ExpectedErrorType.CCCHttpError.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ExpectedErrorType.CCCBusinessLogicError.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ExpectedErrorType.UnauthorizedError.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ExpectedErrorType.SSLError.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ExpectedErrorType.BackgroundTaskError.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ExpectedErrorType.NetworkRequestForbiddenError.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.cccis.cccone.xrfmobile.exceptions.IErrorTypeChecker
    public boolean isErrorOfType(Object error, ExpectedErrorType type) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(type, "type");
        if (!(error instanceof Throwable)) {
            return false;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                return ExceptionUtilKt.INSTANCE.unwrappedExceptionIsType((Throwable) error, Reflection.getOrCreateKotlinClass(AttachmentDownloadException.class));
            case 2:
                return ExceptionUtilExtensions.INSTANCE.isDeviceOfflineNetworkError((Throwable) error);
            case 3:
                Throwable th = (Throwable) error;
                return ExceptionUtilKt.INSTANCE.unwrappedExceptionIsType(th, Reflection.getOrCreateKotlinClass(InvalidServerSessionException.class)) || (ExceptionUtilKt.INSTANCE.unwrappedExceptionIsType(th, Reflection.getOrCreateKotlinClass(CCCUnauthorizedException.class)) && CollectionsKt.contains(this.invalidSessionReasons, th.getMessage())) || Exception_TypesKt.isInvalidSessionError(th);
            case 4:
                Throwable th2 = (Throwable) error;
                return ExceptionUtilExtensions.INSTANCE.isNetworkError(th2) || Exception_TypesKt.isNetworkError(th2);
            case 5:
                Throwable th3 = (Throwable) error;
                return ExceptionUtilKt.INSTANCE.unwrappedExceptionIsType(th3, Reflection.getOrCreateKotlinClass(CCCHttpException.class)) || Exception_TypesKt.isCCCHttpException(th3);
            case 6:
                return ExceptionUtilKt.INSTANCE.unwrappedExceptionIsType((Throwable) error, Reflection.getOrCreateKotlinClass(CCCBusinessLogicException.class));
            case 7:
                return ExceptionUtilExtensions.INSTANCE.isUnauthorizedError((Throwable) error);
            case 8:
                return ExceptionUtilKt.INSTANCE.unwrappedExceptionIsType((Throwable) error, Reflection.getOrCreateKotlinClass(SSLException.class));
            case 9:
                Throwable th4 = (Throwable) error;
                return ExceptionUtilKt.INSTANCE.unwrappedExceptionIsType(th4, Reflection.getOrCreateKotlinClass(BackgroundTaskExecutionException.class)) || ExceptionUtilKt.INSTANCE.unwrappedExceptionIsType(th4, Reflection.getOrCreateKotlinClass(BackgroundTaskRetryExceededException.class));
            case 10:
                return false;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
