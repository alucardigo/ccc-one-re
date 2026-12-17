package com.cccis.cccone.xrfmobile.services;

import com.cccis.cccone.xrfmobile.core.configuration.BuildConfigKt;
import com.cccis.cccone.xrfmobile.core.exceptions.InvalidSessionException;
import com.cccis.cccone.xrfmobile.services.core.CCCHttpInterceptorPluginKt;
import com.cccis.cccone.xrfmobile.services.core.IHttpInterceptorClient;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.plugins.HttpCallValidatorConfig;
import io.ktor.client.plugins.HttpCallValidatorKt;
import io.ktor.client.plugins.HttpTimeoutConfig;
import io.ktor.client.plugins.HttpTimeoutKt;
import io.ktor.client.plugins.contentnegotiation.ContentNegotiationConfig;
import io.ktor.client.plugins.contentnegotiation.ContentNegotiationKt;
import io.ktor.client.plugins.logging.LogLevel;
import io.ktor.client.plugins.logging.Logger;
import io.ktor.client.plugins.logging.LoggingConfig;
import io.ktor.client.plugins.logging.LoggingKt;
import io.ktor.serialization.kotlinx.json.JsonSupportKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: RFHttpClientFactory.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u001a\u001e\u0010\u0005\u001a\u00020\u00062\n\u0010\u0007\u001a\u00060\bj\u0002`\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0000¨\u0006\u000b"}, d2 = {"configureCommon", "", "Lio/ktor/client/HttpClientConfig;", "interceptorClient", "Lcom/cccis/cccone/xrfmobile/services/core/IHttpInterceptorClient;", "classifyInvalidSessionReason", "", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "responseBody", "services"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RFHttpClientFactoryKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureCommon(HttpClientConfig<?> httpClientConfig, IHttpInterceptorClient iHttpInterceptorClient) {
        httpClientConfig.setExpectSuccess(true);
        HttpCallValidatorKt.HttpResponseValidator(httpClientConfig, new Function1() { // from class: com.cccis.cccone.xrfmobile.services.RFHttpClientFactoryKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RFHttpClientFactoryKt.configureCommon$lambda$0((HttpCallValidatorConfig) obj);
            }
        });
        httpClientConfig.install(LoggingKt.getLogging(), new Function1() { // from class: com.cccis.cccone.xrfmobile.services.RFHttpClientFactoryKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RFHttpClientFactoryKt.configureCommon$lambda$1((LoggingConfig) obj);
            }
        });
        httpClientConfig.install(HttpTimeoutKt.getHttpTimeout(), new Function1() { // from class: com.cccis.cccone.xrfmobile.services.RFHttpClientFactoryKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RFHttpClientFactoryKt.configureCommon$lambda$2((HttpTimeoutConfig) obj);
            }
        });
        if (!BuildConfigKt.getBuildConfig().isProd() && iHttpInterceptorClient.getConfig() != null) {
            HttpClientConfig.install$default(httpClientConfig, CCCHttpInterceptorPluginKt.cccHttpInterceptorPlugin(iHttpInterceptorClient), null, 2, null);
        }
        httpClientConfig.install(ContentNegotiationKt.getContentNegotiation(), new Function1() { // from class: com.cccis.cccone.xrfmobile.services.RFHttpClientFactoryKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RFHttpClientFactoryKt.configureCommon$lambda$3((ContentNegotiationConfig) obj);
            }
        });
    }

    static final Unit configureCommon$lambda$0(HttpCallValidatorConfig HttpResponseValidator) {
        Intrinsics.checkNotNullParameter(HttpResponseValidator, "$this$HttpResponseValidator");
        HttpResponseValidator.handleResponseExceptionWithRequest(new RFHttpClientFactoryKt$configureCommon$1$1(HttpResponseValidator, null));
        return Unit.INSTANCE;
    }

    static final Unit configureCommon$lambda$1(LoggingConfig install) {
        Intrinsics.checkNotNullParameter(install, "$this$install");
        install.setLogger(new Logger() { // from class: com.cccis.cccone.xrfmobile.services.RFHttpClientFactoryKt$configureCommon$2$1
            @Override // io.ktor.client.plugins.logging.Logger
            public void log(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                System.out.println((Object) ("Http trace: " + message));
            }
        });
        install.setLevel(LogLevel.ALL);
        return Unit.INSTANCE;
    }

    static final Unit configureCommon$lambda$2(HttpTimeoutConfig install) {
        Intrinsics.checkNotNullParameter(install, "$this$install");
        install.setRequestTimeoutMillis(30000L);
        install.setConnectTimeoutMillis(30000L);
        install.setSocketTimeoutMillis(30000L);
        return Unit.INSTANCE;
    }

    static final Unit configureCommon$lambda$3(ContentNegotiationConfig install) {
        Intrinsics.checkNotNullParameter(install, "$this$install");
        JsonSupportKt.json$default(install, JsonKt.Json$default(null, new Function1() { // from class: com.cccis.cccone.xrfmobile.services.RFHttpClientFactoryKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RFHttpClientFactoryKt.configureCommon$lambda$3$0((JsonBuilder) obj);
            }
        }, 1, null), null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureCommon$lambda$3$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setLenient(true);
        Json.setExplicitNulls(false);
        Json.setIgnoreUnknownKeys(true);
        Json.setUseAlternativeNames(false);
        return Unit.INSTANCE;
    }

    public static final String classifyInvalidSessionReason(Exception exception, String str) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        StringBuilder sb = new StringBuilder();
        String message = exception.getMessage();
        if (message == null) {
            message = "";
        }
        sb.append(message);
        sb.append('\n');
        if (str == null) {
            str = "";
        }
        sb.append(str);
        String lowerCase = sb.toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str2 = lowerCase;
        if (StringsKt.contains$default((CharSequence) str2, (CharSequence) "steps.jwt.tokenexpired", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str2, (CharSequence) "token has expired", false, 2, (Object) null)) {
            return InvalidSessionException.REASON_OKTA_TOKEN_EXPIRED;
        }
        if (StringsKt.contains$default((CharSequence) str2, (CharSequence) "jwt-verifyoktatoken", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str2, (CharSequence) "invalid jwt token", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str2, (CharSequence) "steps.jwt.invalidtoken", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str2, (CharSequence) "steps.jwt", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str2, (CharSequence) "invalid token", false, 2, (Object) null)) {
            return InvalidSessionException.REASON_OKTA_TOKEN_INVALID;
        }
        return InvalidSessionException.REASON_GENERIC_UNAUTHORIZED;
    }
}
