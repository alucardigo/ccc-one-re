package com.cccis.cccone.services.estimating;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.HttpException;
import retrofit2.Response;

/* JADX INFO: compiled from: EstimatingService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00060\u0002j\u0002`\u0003¨\u0006\u0004"}, d2 = {"getHttpErrorBody", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class EstimatingServiceKt {
    public static final String getHttpErrorBody(Exception exc) {
        Response<?> response;
        ResponseBody responseBodyErrorBody;
        Intrinsics.checkNotNullParameter(exc, "<this>");
        if (!(exc instanceof HttpException) || (response = ((HttpException) exc).response()) == null || (responseBodyErrorBody = response.errorBody()) == null) {
            return null;
        }
        return responseBodyErrorBody.string();
    }
}
