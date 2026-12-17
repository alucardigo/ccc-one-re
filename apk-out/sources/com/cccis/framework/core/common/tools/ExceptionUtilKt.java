package com.cccis.framework.core.common.tools;

import com.cccis.framework.core.android.net.CCCNetworkException;
import com.cccis.framework.core.android.net.DeviceOfflineException;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.cccis.framework.core.common.exceptions.CCCUnauthorizedException;
import com.cccis.framework.core.common.exceptions.InvalidServerSessionException;
import com.cccis.framework.core.common.objectmodel.IApiResult;
import java.net.HttpRetryException;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URISyntaxException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: ExceptionUtilKt.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tH\u0007J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\nJ\u001c\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tH\u0007J\u001a\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\nJ\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0007H\u0007J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0007H\u0007J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0007H\u0007J\u0014\u0010\u0012\u001a\u00020\u00052\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0014H\u0007J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0007H\u0007J\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0007H\u0007J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0007H\u0007J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0007H\u0007R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/cccis/framework/core/common/tools/ExceptionUtilKt;", "", "<init>", "()V", "unwrappedExceptionIsType", "", "rootError", "", "unwrapToType", "Ljava/lang/Class;", "Lkotlin/reflect/KClass;", "unwrapExceptionToTypes", "isCCCBusinessLogicException", "throwable", "isDeviceOfflineNetworkError", "isCancellationError", "AUTH_ERROR_MESSAGE", "", "isIdmDownError", "apiResult", "Lcom/cccis/framework/core/common/objectmodel/IApiResult;", "isUnauthorizedError", "isInvalidSessionError", "isNetworkError", "isJavaNetException", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ExceptionUtilKt {
    private static final String AUTH_ERROR_MESSAGE = "Unable to authenticate user.";
    public static final ExceptionUtilKt INSTANCE = new ExceptionUtilKt();

    private ExceptionUtilKt() {
    }

    @JvmStatic
    public static final boolean unwrappedExceptionIsType(Throwable rootError, Class<?> unwrapToType) {
        Intrinsics.checkNotNullParameter(rootError, "rootError");
        Intrinsics.checkNotNullParameter(unwrapToType, "unwrapToType");
        return unwrapToType.isAssignableFrom(unwrapExceptionToTypes(rootError, unwrapToType).getClass());
    }

    public final boolean unwrappedExceptionIsType(Throwable rootError, KClass<?> unwrapToType) {
        Intrinsics.checkNotNullParameter(rootError, "rootError");
        Intrinsics.checkNotNullParameter(unwrapToType, "unwrapToType");
        return unwrappedExceptionIsType(rootError, (Class<?>) JvmClassMappingKt.getJavaClass((KClass) unwrapToType));
    }

    @JvmStatic
    public static final Throwable unwrapExceptionToTypes(Throwable rootError, Class<?> unwrapToType) {
        Intrinsics.checkNotNullParameter(rootError, "rootError");
        Intrinsics.checkNotNullParameter(unwrapToType, "unwrapToType");
        for (Throwable cause = rootError; cause != null; cause = cause.getCause()) {
            if (unwrapToType.isInstance(cause)) {
                return cause;
            }
        }
        return rootError;
    }

    public final Throwable unwrapExceptionToTypes(Throwable rootError, KClass<?> unwrapToType) {
        Intrinsics.checkNotNullParameter(rootError, "rootError");
        Intrinsics.checkNotNullParameter(unwrapToType, "unwrapToType");
        return unwrapExceptionToTypes(rootError, (Class<?>) JvmClassMappingKt.getJavaClass((KClass) unwrapToType));
    }

    @JvmStatic
    public static final boolean isCCCBusinessLogicException(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        return INSTANCE.unwrapExceptionToTypes(throwable, Reflection.getOrCreateKotlinClass(CCCBusinessLogicException.class)) instanceof CCCBusinessLogicException;
    }

    @JvmStatic
    public static final boolean isDeviceOfflineNetworkError(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        return INSTANCE.unwrapExceptionToTypes(throwable, Reflection.getOrCreateKotlinClass(DeviceOfflineException.class)) instanceof DeviceOfflineException;
    }

    @JvmStatic
    public static final boolean isCancellationError(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        return INSTANCE.unwrapExceptionToTypes(throwable, Reflection.getOrCreateKotlinClass(CancellationException.class)) instanceof CancellationException;
    }

    @JvmStatic
    public static final boolean isIdmDownError(IApiResult<?> apiResult) {
        Intrinsics.checkNotNullParameter(apiResult, "apiResult");
        return apiResult.hasError() && 401 == apiResult.getErrorCode() && Intrinsics.areEqual(AUTH_ERROR_MESSAGE, apiResult.getErrorMessage());
    }

    @JvmStatic
    public static final boolean isUnauthorizedError(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        ExceptionUtilKt exceptionUtilKt = INSTANCE;
        return exceptionUtilKt.unwrappedExceptionIsType(throwable, Reflection.getOrCreateKotlinClass(CCCUnauthorizedException.class)) || exceptionUtilKt.unwrappedExceptionIsType(throwable, Reflection.getOrCreateKotlinClass(InvalidServerSessionException.class));
    }

    @JvmStatic
    public static final boolean isInvalidSessionError(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        return INSTANCE.unwrappedExceptionIsType(throwable, Reflection.getOrCreateKotlinClass(InvalidServerSessionException.class));
    }

    @JvmStatic
    public static final boolean isNetworkError(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        return INSTANCE.unwrappedExceptionIsType(throwable, Reflection.getOrCreateKotlinClass(CCCNetworkException.class)) || isJavaNetException(throwable);
    }

    @JvmStatic
    public static final boolean isJavaNetException(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        ExceptionUtilKt exceptionUtilKt = INSTANCE;
        return exceptionUtilKt.unwrappedExceptionIsType(throwable, Reflection.getOrCreateKotlinClass(UnknownServiceException.class)) || exceptionUtilKt.unwrappedExceptionIsType(throwable, Reflection.getOrCreateKotlinClass(UnknownHostException.class)) || exceptionUtilKt.unwrappedExceptionIsType(throwable, Reflection.getOrCreateKotlinClass(URISyntaxException.class)) || exceptionUtilKt.unwrappedExceptionIsType(throwable, Reflection.getOrCreateKotlinClass(MalformedURLException.class)) || exceptionUtilKt.unwrappedExceptionIsType(throwable, Reflection.getOrCreateKotlinClass(HttpRetryException.class)) || exceptionUtilKt.unwrappedExceptionIsType(throwable, Reflection.getOrCreateKotlinClass(ProtocolException.class)) || exceptionUtilKt.unwrappedExceptionIsType(throwable, Reflection.getOrCreateKotlinClass(SocketTimeoutException.class)) || exceptionUtilKt.unwrappedExceptionIsType(throwable, Reflection.getOrCreateKotlinClass(SocketException.class));
    }
}
