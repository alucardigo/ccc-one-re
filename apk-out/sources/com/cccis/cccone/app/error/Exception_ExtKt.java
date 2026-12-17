package com.cccis.cccone.app.error;

import com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertType;
import com.cccis.cccone.views.repairMethods.WebViewCCCTimeoutError;
import com.cccis.cccone.views.repairMethods.WebViewNetworkError;
import com.cccis.cccone.xrfmobile.core.exceptions.IExpectedError;
import com.cccis.cccone.xrfmobile.services.util.Exception_TypesKt;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import com.cccis.framework.core.common.tools.ExceptionUtilKt;
import java.net.SocketTimeoutException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Exception+Ext.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u000e\u0010\u0000\u001a\u00020\u0001*\u00060\u0002j\u0002`\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u0005*\u00060\u0002j\u0002`\u0003\u001a-\u0010\u0006\u001a\u0004\u0018\u0001H\u0007\"\b\b\u0000\u0010\u0007*\u00020\b*\u00060\u0002j\u0002`\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00070\n¢\u0006\u0002\u0010\u000b\"\u0015\u0010\f\u001a\u00020\u0005*\u00020\b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0015\u0010\u000e\u001a\u00020\u0005*\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"toFriendlyErrorMessage", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "isTimeout", "", "findErrorOfType", "T", "", "type", "Lkotlin/reflect/KClass;", "(Ljava/lang/Exception;Lkotlin/reflect/KClass;)Ljava/lang/Throwable;", "isExpectedError", "(Ljava/lang/Throwable;)Z", "isKmpExpectedNetworkError", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class Exception_ExtKt {
    public static final String toFriendlyErrorMessage(Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "<this>");
        Exception exc2 = exc;
        if (ExceptionUtilKt.isUnauthorizedError(exc2)) {
            return "Unauthorized Access";
        }
        if (((exc instanceof WebViewNetworkError) && ((WebViewNetworkError) exc).getIsOffline()) || ExceptionUtilExtensions.INSTANCE.isDeviceOfflineNetworkError(exc2)) {
            return "The internet connection appears to be offline.";
        }
        if (isTimeout(exc)) {
            return "The request timed out.";
        }
        if (ExceptionUtilKt.isNetworkError(exc2)) {
            return ErrorAlertType.InternetConnection.toString();
        }
        if (ExceptionUtilKt.isCCCBusinessLogicException(exc2)) {
            String message = exc.getMessage();
            if (message == null) {
                message = exc.getLocalizedMessage();
            }
            Intrinsics.checkNotNull(message);
            return message;
        }
        String localizedMessage = exc.getLocalizedMessage();
        Intrinsics.checkNotNull(localizedMessage);
        return localizedMessage;
    }

    public static final boolean isTimeout(Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "<this>");
        Exception exc2 = exc;
        return ExceptionUtilKt.INSTANCE.unwrappedExceptionIsType(exc2, Reflection.getOrCreateKotlinClass(SocketTimeoutException.class)) || ExceptionUtilKt.INSTANCE.unwrappedExceptionIsType(exc2, Reflection.getOrCreateKotlinClass(WebViewCCCTimeoutError.class));
    }

    public static final <T extends Throwable> T findErrorOfType(Exception exc, KClass<T> type) {
        Intrinsics.checkNotNullParameter(exc, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        T t = (T) ExceptionUtilKt.INSTANCE.unwrapExceptionToTypes((Throwable) exc, (KClass<?>) type);
        if (t instanceof Throwable) {
            return t;
        }
        return null;
    }

    public static final boolean isExpectedError(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        return ExceptionUtilKt.INSTANCE.unwrappedExceptionIsType(th, Reflection.getOrCreateKotlinClass(IExpectedError.class));
    }

    public static final boolean isKmpExpectedNetworkError(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        return Exception_TypesKt.isNetworkError(th);
    }
}
