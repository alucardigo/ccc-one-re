package com.cccis.cccone.xrfmobile.services;

import com.cccis.cccone.xrfmobile.core.configuration.BuildConfigKt;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.engine.HttpClientEngineConfig;
import io.ktor.client.engine.okhttp.OkHttpConfig;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: RFHttpClientFactory.android.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0002H\u0000¨\u0006\u0003"}, d2 = {"configureForPlatform", "", "Lio/ktor/client/HttpClientConfig;", "services"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RFHttpClientFactory_androidKt {
    public static final void configureForPlatform(HttpClientConfig<?> httpClientConfig) {
        Intrinsics.checkNotNullParameter(httpClientConfig, "<this>");
        httpClientConfig.engine(new Function1() { // from class: com.cccis.cccone.xrfmobile.services.RFHttpClientFactory_androidKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RFHttpClientFactory_androidKt.configureForPlatform$lambda$0((HttpClientEngineConfig) obj);
            }
        });
    }

    static final Unit configureForPlatform$lambda$0(HttpClientEngineConfig engine) {
        Intrinsics.checkNotNullParameter(engine, "$this$engine");
        ((OkHttpConfig) engine).config(new Function1() { // from class: com.cccis.cccone.xrfmobile.services.RFHttpClientFactory_androidKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RFHttpClientFactory_androidKt.configureForPlatform$lambda$0$0((OkHttpClient.Builder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureForPlatform$lambda$0$0(OkHttpClient.Builder config) throws NoSuchAlgorithmException, KeyManagementException {
        Intrinsics.checkNotNullParameter(config, "$this$config");
        if (!BuildConfigKt.getBuildConfig().isProd()) {
            AllCertsTrustManager allCertsTrustManager = new AllCertsTrustManager();
            SSLContext sSLContext = SSLContext.getInstance("SSL");
            sSLContext.init(null, new AllCertsTrustManager[]{allCertsTrustManager}, new SecureRandom());
            SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
            Intrinsics.checkNotNullExpressionValue(socketFactory, "getSocketFactory(...)");
            config.sslSocketFactory(socketFactory, allCertsTrustManager);
        }
        return Unit.INSTANCE;
    }
}
