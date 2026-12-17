package com.cccis.cccone.xrfmobile.services.core;

import androidx.core.app.NotificationCompat;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.Headers;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.io.ByteChannelCtorKt;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.hildan.krossbow.stomp.headers.HeaderNames;

/* JADX INFO: compiled from: CCCHttpInterceptorPlugin.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\n\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\u00020\u001dX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020!X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/core/InterceptorHttpResponse;", "Lio/ktor/client/statement/HttpResponse;", NotificationCompat.CATEGORY_CALL, "Lio/ktor/client/call/HttpClientCall;", NotificationCompat.CATEGORY_STATUS, "Lio/ktor/http/HttpStatusCode;", HeaderNames.VERSION, "Lio/ktor/http/HttpProtocolVersion;", "requestTime", "Lio/ktor/util/date/GMTDate;", "responseTime", "headers", "Lio/ktor/http/Headers;", "responseBody", "", "<init>", "(Lio/ktor/client/call/HttpClientCall;Lio/ktor/http/HttpStatusCode;Lio/ktor/http/HttpProtocolVersion;Lio/ktor/util/date/GMTDate;Lio/ktor/util/date/GMTDate;Lio/ktor/http/Headers;Ljava/lang/String;)V", "getCall", "()Lio/ktor/client/call/HttpClientCall;", "getStatus", "()Lio/ktor/http/HttpStatusCode;", "getVersion", "()Lio/ktor/http/HttpProtocolVersion;", "getRequestTime", "()Lio/ktor/util/date/GMTDate;", "getResponseTime", "getHeaders", "()Lio/ktor/http/Headers;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "rawContent", "Lio/ktor/utils/io/ByteReadChannel;", "getRawContent", "()Lio/ktor/utils/io/ByteReadChannel;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InterceptorHttpResponse extends HttpResponse {
    private final HttpClientCall call;
    private final CoroutineContext coroutineContext;
    private final Headers headers;
    private final ByteReadChannel rawContent;
    private final GMTDate requestTime;
    private final String responseBody;
    private final GMTDate responseTime;
    private final HttpStatusCode status;
    private final HttpProtocolVersion version;

    public InterceptorHttpResponse(HttpClientCall call, HttpStatusCode status, HttpProtocolVersion version, GMTDate requestTime, GMTDate responseTime, Headers headers, String responseBody) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(requestTime, "requestTime");
        Intrinsics.checkNotNullParameter(responseTime, "responseTime");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(responseBody, "responseBody");
        this.call = call;
        this.status = status;
        this.version = version;
        this.requestTime = requestTime;
        this.responseTime = responseTime;
        this.headers = headers;
        this.responseBody = responseBody;
        this.coroutineContext = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.rawContent = ByteChannelCtorKt.ByteReadChannel$default(responseBody, null, 2, null);
    }

    @Override // io.ktor.client.statement.HttpResponse
    public HttpClientCall getCall() {
        return this.call;
    }

    @Override // io.ktor.client.statement.HttpResponse
    public HttpStatusCode getStatus() {
        return this.status;
    }

    public /* synthetic */ InterceptorHttpResponse(HttpClientCall httpClientCall, HttpStatusCode httpStatusCode, HttpProtocolVersion httpProtocolVersion, GMTDate gMTDate, GMTDate gMTDate2, Headers headers, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(httpClientCall, httpStatusCode, (i & 4) != 0 ? HttpProtocolVersion.INSTANCE.getHTTP_1_1() : httpProtocolVersion, (i & 8) != 0 ? DateJvmKt.GMTDate$default(null, 1, null) : gMTDate, (i & 16) != 0 ? DateJvmKt.GMTDate$default(null, 1, null) : gMTDate2, headers, str);
    }

    @Override // io.ktor.client.statement.HttpResponse
    public HttpProtocolVersion getVersion() {
        return this.version;
    }

    @Override // io.ktor.client.statement.HttpResponse
    public GMTDate getRequestTime() {
        return this.requestTime;
    }

    @Override // io.ktor.client.statement.HttpResponse
    public GMTDate getResponseTime() {
        return this.responseTime;
    }

    @Override // io.ktor.http.HttpMessage
    public Headers getHeaders() {
        return this.headers;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // io.ktor.client.statement.HttpResponse
    public ByteReadChannel getRawContent() {
        return this.rawContent;
    }
}
