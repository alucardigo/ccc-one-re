package com.cccis.cccone.xrfmobile.services;

import androidx.autofill.HintConstants;
import com.cccis.cccone.xrfmobile.common.SharedAppViewModel;
import com.cccis.cccone.xrfmobile.services.core.IHttpInterceptorClient;
import io.ktor.client.HttpClient;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.HttpClientJvmKt;
import io.ktor.client.plugins.DefaultRequest;
import io.ktor.client.request.UtilsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RFHttpClientFactory.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/OneCoreHttpClient;", "", "<init>", "()V", "Factory", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OneCoreHttpClient {

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.cccis.cccone.xrfmobile.services.OneCoreHttpClient$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RFHttpClientFactory.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/OneCoreHttpClient$Factory;", "", "<init>", "()V", "create", "Lio/ktor/client/HttpClient;", "appViewModel", "Lcom/cccis/cccone/xrfmobile/common/SharedAppViewModel;", "interceptorClient", "Lcom/cccis/cccone/xrfmobile/services/core/IHttpInterceptorClient;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final HttpClient create(final SharedAppViewModel appViewModel, final IHttpInterceptorClient interceptorClient) {
            Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
            Intrinsics.checkNotNullParameter(interceptorClient, "interceptorClient");
            return HttpClientJvmKt.HttpClient(new Function1() { // from class: com.cccis.cccone.xrfmobile.services.OneCoreHttpClient$Factory$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OneCoreHttpClient.Companion.create$lambda$0(interceptorClient, appViewModel, (HttpClientConfig) obj);
                }
            });
        }

        static final Unit create$lambda$0(IHttpInterceptorClient iHttpInterceptorClient, final SharedAppViewModel sharedAppViewModel, HttpClientConfig HttpClient) {
            Intrinsics.checkNotNullParameter(HttpClient, "$this$HttpClient");
            RFHttpClientFactoryKt.configureCommon(HttpClient, iHttpInterceptorClient);
            HttpClient.install(DefaultRequest.INSTANCE, new Function1() { // from class: com.cccis.cccone.xrfmobile.services.OneCoreHttpClient$Factory$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OneCoreHttpClient.Companion.create$lambda$0$0(sharedAppViewModel, (DefaultRequest.DefaultRequestBuilder) obj);
                }
            });
            RFHttpClientFactory_androidKt.configureForPlatform(HttpClient);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit create$lambda$0$0(SharedAppViewModel sharedAppViewModel, DefaultRequest.DefaultRequestBuilder install) {
            Intrinsics.checkNotNullParameter(install, "$this$install");
            DefaultRequest.DefaultRequestBuilder defaultRequestBuilder = install;
            UtilsKt.header(defaultRequestBuilder, "accept", "application/json");
            UtilsKt.header(defaultRequestBuilder, HintConstants.AUTOFILL_HINT_USERNAME, sharedAppViewModel.getUserName());
            UtilsKt.header(defaultRequestBuilder, "applicationId", "5");
            UtilsKt.header(defaultRequestBuilder, "sessionKey", sharedAppViewModel.getSessionKey());
            UtilsKt.header(defaultRequestBuilder, "isTechnician", Boolean.valueOf(sharedAppViewModel.getIsTech()));
            UtilsKt.header(defaultRequestBuilder, "Authorization", "SESSION-KEY");
            return Unit.INSTANCE;
        }
    }
}
