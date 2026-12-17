package com.cccis.cccone.app.net.interceptors;

import com.cccis.cccone.xrfmobile.services.core.interceptor.HttpResponseInfo;
import com.cccis.framework.core.common.api.Tracer;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;

/* JADX INFO: compiled from: RemoteHttpInterceptor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u0002H\u0002¨\u0006\u0007"}, d2 = {"toOkhttp3Response", "Lokhttp3/Response;", "Lokhttp3/Request;", "responseInfo", "Lcom/cccis/cccone/xrfmobile/services/core/interceptor/HttpResponseInfo;", "bodyAsString", "", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RemoteHttpInterceptorKt {
    public static final Response toOkhttp3Response(Request request, HttpResponseInfo responseInfo) {
        Intrinsics.checkNotNullParameter(request, "<this>");
        Intrinsics.checkNotNullParameter(responseInfo, "responseInfo");
        return new Response.Builder().request(request).protocol(Protocol.HTTP_1_1).body(ResponseBody.Companion.create$default(ResponseBody.INSTANCE, responseInfo.getResponseBody(), (MediaType) null, 1, (Object) null)).message("").code(responseInfo.getStatusCode()).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String bodyAsString(Request request) {
        try {
            Request requestBuild = request.newBuilder().build();
            Buffer buffer = new Buffer();
            RequestBody requestBodyBody = requestBuild.body();
            if (requestBodyBody == null) {
                return null;
            }
            requestBodyBody.writeTo(buffer);
            return buffer.readUtf8();
        } catch (IOException e) {
            Tracer.traceError(e, "Failed to convert Request body to string", new Object[0]);
            return null;
        }
    }
}
