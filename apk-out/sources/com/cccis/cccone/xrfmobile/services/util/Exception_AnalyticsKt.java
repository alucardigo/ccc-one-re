package com.cccis.cccone.xrfmobile.services.util;

import com.cccis.cccone.xrfmobile.common.analytics.ErrorAnalyticsLabelType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Exception+Analytics.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"analyticsLabel", "Lcom/cccis/cccone/xrfmobile/common/analytics/ErrorAnalyticsLabelType;", "", "getAnalyticsLabel", "(Ljava/lang/Throwable;)Lcom/cccis/cccone/xrfmobile/common/analytics/ErrorAnalyticsLabelType;", "services"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class Exception_AnalyticsKt {
    public static final ErrorAnalyticsLabelType getAnalyticsLabel(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        if (Exception_TypesKt.isCCCHttpException(th)) {
            return ErrorAnalyticsLabelType.SERVER;
        }
        if (Exception_TypesKt.isTimeoutError(th)) {
            return ErrorAnalyticsLabelType.TIMEOUT;
        }
        if (Exception_TypesKt.isNetworkError(th)) {
            return ErrorAnalyticsLabelType.NETWORK;
        }
        if (Exception_TypesKt.isInvalidSessionError(th)) {
            return ErrorAnalyticsLabelType.AUTHENTICATION;
        }
        return ErrorAnalyticsLabelType.OTHER;
    }
}
