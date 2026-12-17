package com.cccis.cccone.xrfmobile.services;

import com.cccis.cccone.domainObjects.rfcloud.authentication.UserCredential;
import com.cccis.cccone.xrfmobile.services.core.IHttpInterceptorClient;
import io.ktor.client.HttpClient;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.HttpClientJvmKt;
import io.ktor.client.plugins.DefaultRequest;
import io.ktor.client.request.UtilsKt;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.util.Base64Kt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RFHttpClientFactory.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/RFHttpClient;", "", "<init>", "()V", "Factory", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RFHttpClient {

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.cccis.cccone.xrfmobile.services.RFHttpClient$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RFHttpClientFactory.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/RFHttpClient$Factory;", "", "<init>", "()V", "create", "Lio/ktor/client/HttpClient;", "userCredentials", "Lcom/cccis/cccone/domainObjects/rfcloud/authentication/UserCredential;", "interceptorClient", "Lcom/cccis/cccone/xrfmobile/services/core/IHttpInterceptorClient;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ HttpClient create$default(Companion companion, UserCredential userCredential, IHttpInterceptorClient iHttpInterceptorClient, int i, Object obj) {
            if ((i & 1) != 0) {
                userCredential = null;
            }
            return companion.create(userCredential, iHttpInterceptorClient);
        }

        public final HttpClient create(final UserCredential userCredentials, final IHttpInterceptorClient interceptorClient) {
            Intrinsics.checkNotNullParameter(interceptorClient, "interceptorClient");
            return HttpClientJvmKt.HttpClient(new Function1() { // from class: com.cccis.cccone.xrfmobile.services.RFHttpClient$Factory$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RFHttpClient.Companion.create$lambda$0(interceptorClient, userCredentials, (HttpClientConfig) obj);
                }
            });
        }

        static final Unit create$lambda$0(IHttpInterceptorClient iHttpInterceptorClient, final UserCredential userCredential, HttpClientConfig HttpClient) {
            Intrinsics.checkNotNullParameter(HttpClient, "$this$HttpClient");
            RFHttpClientFactoryKt.configureCommon(HttpClient, iHttpInterceptorClient);
            HttpClient.install(DefaultRequest.INSTANCE, new Function1() { // from class: com.cccis.cccone.xrfmobile.services.RFHttpClient$Factory$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RFHttpClient.Companion.create$lambda$0$0(userCredential, (DefaultRequest.DefaultRequestBuilder) obj);
                }
            });
            RFHttpClientFactory_androidKt.configureForPlatform(HttpClient);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit create$lambda$0$0(UserCredential userCredential, DefaultRequest.DefaultRequestBuilder install) {
            Intrinsics.checkNotNullParameter(install, "$this$install");
            DefaultRequest.DefaultRequestBuilder defaultRequestBuilder = install;
            UtilsKt.header(defaultRequestBuilder, "accept", "application/json");
            if (userCredential != null) {
                String strEncodeBase64 = Base64Kt.encodeBase64(userCredential.getUserID() + ServerSentEventKt.COLON + userCredential.getSessionKey());
                StringBuilder sb = new StringBuilder("Basic ");
                sb.append(strEncodeBase64);
                UtilsKt.header(defaultRequestBuilder, "Authorization", sb.toString());
            }
            return Unit.INSTANCE;
        }
    }
}
