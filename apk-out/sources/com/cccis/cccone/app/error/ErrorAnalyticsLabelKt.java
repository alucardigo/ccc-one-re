package com.cccis.cccone.app.error;

import com.cccis.cccone.services.jumpstart.JumpStartBuildEstimateError;
import com.cccis.framework.core.common.tools.ExceptionUtilKt;
import java.net.SocketTimeoutException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.hildan.krossbow.stomp.headers.HeaderNames;
import retrofit2.HttpException;

/* JADX INFO: compiled from: ErrorAnalyticsLabel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0003\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"getErrorAnalyticsLabel", "", "", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ErrorAnalyticsLabelKt {
    public static final String getErrorAnalyticsLabel(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        Throwable thUnwrapExceptionToTypes = ExceptionUtilKt.INSTANCE.unwrapExceptionToTypes(th, Reflection.getOrCreateKotlinClass(HttpException.class));
        if (!ExceptionUtilKt.INSTANCE.unwrappedExceptionIsType(th, Reflection.getOrCreateKotlinClass(SocketTimeoutException.class))) {
            boolean z = thUnwrapExceptionToTypes instanceof HttpException;
            if (z && ((HttpException) thUnwrapExceptionToTypes).code() == 408) {
                return "timeout";
            }
            if (ExceptionUtilKt.isDeviceOfflineNetworkError(th)) {
                return "device offline";
            }
            if ((z && ((HttpException) thUnwrapExceptionToTypes).code() != 200) || (ExceptionUtilKt.INSTANCE.unwrapExceptionToTypes(th, Reflection.getOrCreateKotlinClass(JumpStartBuildEstimateError.class)) instanceof JumpStartBuildEstimateError)) {
                return HeaderNames.SERVER;
            }
            return "Other";
        }
        return "timeout";
    }
}
