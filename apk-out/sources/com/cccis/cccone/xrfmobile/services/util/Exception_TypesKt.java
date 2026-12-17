package com.cccis.cccone.xrfmobile.services.util;

import com.cccis.cccone.xrfmobile.common.exceptions.Exception_ExtKt;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCBusinessLogicException;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCHttpException;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCNetworkException;
import com.cccis.cccone.xrfmobile.core.exceptions.InvalidSessionException;
import io.ktor.client.network.sockets.ConnectTimeoutException;
import io.ktor.client.plugins.HttpRequestTimeoutException;
import java.net.SocketTimeoutException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: Exception+Types.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u0003\n\u0002\b\u0007\u001a\f\u0010\b\u001a\u00020\u0001*\u00020\u0002H\u0002\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0003\"\u0015\u0010\u0005\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003\"\u0015\u0010\u0006\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0003\"\u0015\u0010\u0007\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0003¨\u0006\t"}, d2 = {"isCCCBusinessLogicException", "", "", "(Ljava/lang/Throwable;)Z", "isInvalidSessionError", "isNetworkError", "isTimeoutError", "isCCCHttpException", "isKtorTimeoutException", "services"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class Exception_TypesKt {
    public static final boolean isCCCBusinessLogicException(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        return Exception_ExtKt.containsExceptionOfType(th, Reflection.getOrCreateKotlinClass(CCCBusinessLogicException.class));
    }

    public static final boolean isInvalidSessionError(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        return Exception_ExtKt.containsExceptionOfType(th, Reflection.getOrCreateKotlinClass(InvalidSessionException.class));
    }

    public static final boolean isNetworkError(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        return Exception_ExtKt.containsExceptionOfType(th, Reflection.getOrCreateKotlinClass(CCCNetworkException.class)) || isKtorTimeoutException(th);
    }

    public static final boolean isTimeoutError(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        return isKtorTimeoutException(th);
    }

    public static final boolean isCCCHttpException(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        return Exception_ExtKt.containsExceptionOfType(th, Reflection.getOrCreateKotlinClass(CCCHttpException.class));
    }

    private static final boolean isKtorTimeoutException(Throwable th) {
        return Exception_ExtKt.containsExceptionOfType(th, Reflection.getOrCreateKotlinClass(HttpRequestTimeoutException.class)) || Exception_ExtKt.containsExceptionOfType(th, Reflection.getOrCreateKotlinClass(ConnectTimeoutException.class)) || Exception_ExtKt.containsExceptionOfType(th, Reflection.getOrCreateKotlinClass(SocketTimeoutException.class));
    }
}
