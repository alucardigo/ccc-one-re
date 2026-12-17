package com.okta.authfoundation.client;

import com.okta.authfoundation.AuthFoundationDefaults;
import com.okta.authfoundation.events.EventCoordinator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import okhttp3.Call;
import okhttp3.CookieJar;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: OidcConfiguration.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 F2\u00020\u0001:\u0001FB\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005Bm\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0002\u0010\u001aR\u001c\u0010\u0012\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0016\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010!R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010$R\u001c\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u001c\u001a\u0004\b&\u0010'R\u001c\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b(\u0010\u001c\u001a\u0004\b)\u0010*R\u001c\u0010\u0018\u001a\u00020\u00198\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b+\u0010\u001c\u001a\u0004\b,\u0010-R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b.\u0010\u001c\u001a\u0004\b/\u0010$R\u001c\u0010\u0014\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b0\u0010\u001c\u001a\u0004\b1\u00102R\u001c\u0010\u000e\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b3\u0010\u001c\u001a\u0004\b4\u00105R\u001c\u0010\u0010\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b6\u0010\u001c\u001a\u0004\b7\u00108R\u001c\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b9\u0010\u001c\u001a\u0004\b:\u0010*R\u001c\u0010;\u001a\u00020<8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b=\u0010\u001c\u001a\u0004\b>\u0010?R!\u0010@\u001a\u00020\b8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\bD\u0010E\u0012\u0004\bA\u0010\u001c\u001a\u0004\bB\u0010C¨\u0006G"}, d2 = {"Lcom/okta/authfoundation/client/OidcConfiguration;", "", "clientId", "", "defaultScope", "(Ljava/lang/String;Ljava/lang/String;)V", "okHttpClientFactory", "Lkotlin/Function0;", "Lokhttp3/Call$Factory;", "ioDispatcher", "Lkotlin/coroutines/CoroutineContext;", "computeDispatcher", "clock", "Lcom/okta/authfoundation/client/OidcClock;", "eventCoordinator", "Lcom/okta/authfoundation/events/EventCoordinator;", "idTokenValidator", "Lcom/okta/authfoundation/client/IdTokenValidator;", "accessTokenValidator", "Lcom/okta/authfoundation/client/AccessTokenValidator;", "deviceSecretValidator", "Lcom/okta/authfoundation/client/DeviceSecretValidator;", "cache", "Lcom/okta/authfoundation/client/Cache;", "cookieJar", "Lokhttp3/CookieJar;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lcom/okta/authfoundation/client/OidcClock;Lcom/okta/authfoundation/events/EventCoordinator;Lcom/okta/authfoundation/client/IdTokenValidator;Lcom/okta/authfoundation/client/AccessTokenValidator;Lcom/okta/authfoundation/client/DeviceSecretValidator;Lcom/okta/authfoundation/client/Cache;Lokhttp3/CookieJar;)V", "getAccessTokenValidator$annotations", "()V", "getAccessTokenValidator", "()Lcom/okta/authfoundation/client/AccessTokenValidator;", "getCache$annotations", "getCache", "()Lcom/okta/authfoundation/client/Cache;", "getClientId$annotations", "getClientId", "()Ljava/lang/String;", "getClock$annotations", "getClock", "()Lcom/okta/authfoundation/client/OidcClock;", "getComputeDispatcher$annotations", "getComputeDispatcher", "()Lkotlin/coroutines/CoroutineContext;", "getCookieJar$annotations", "getCookieJar", "()Lokhttp3/CookieJar;", "getDefaultScope$annotations", "getDefaultScope", "getDeviceSecretValidator$annotations", "getDeviceSecretValidator", "()Lcom/okta/authfoundation/client/DeviceSecretValidator;", "getEventCoordinator$annotations", "getEventCoordinator", "()Lcom/okta/authfoundation/events/EventCoordinator;", "getIdTokenValidator$annotations", "getIdTokenValidator", "()Lcom/okta/authfoundation/client/IdTokenValidator;", "getIoDispatcher$annotations", "getIoDispatcher", "json", "Lkotlinx/serialization/json/Json;", "getJson$annotations", "getJson", "()Lkotlinx/serialization/json/Json;", "okHttpClient", "getOkHttpClient$annotations", "getOkHttpClient", "()Lokhttp3/Call$Factory;", "okHttpClient$delegate", "Lkotlin/Lazy;", "Companion", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OidcConfiguration {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AccessTokenValidator accessTokenValidator;
    private final Cache cache;
    private final String clientId;
    private final OidcClock clock;
    private final CoroutineContext computeDispatcher;
    private final CookieJar cookieJar;
    private final String defaultScope;
    private final DeviceSecretValidator deviceSecretValidator;
    private final EventCoordinator eventCoordinator;
    private final IdTokenValidator idTokenValidator;
    private final CoroutineContext ioDispatcher;
    private final Json json;

    /* JADX INFO: renamed from: okHttpClient$delegate, reason: from kotlin metadata */
    private final Lazy okHttpClient;

    public static /* synthetic */ void getAccessTokenValidator$annotations() {
    }

    public static /* synthetic */ void getCache$annotations() {
    }

    public static /* synthetic */ void getClientId$annotations() {
    }

    public static /* synthetic */ void getClock$annotations() {
    }

    public static /* synthetic */ void getComputeDispatcher$annotations() {
    }

    public static /* synthetic */ void getCookieJar$annotations() {
    }

    public static /* synthetic */ void getDefaultScope$annotations() {
    }

    public static /* synthetic */ void getDeviceSecretValidator$annotations() {
    }

    public static /* synthetic */ void getEventCoordinator$annotations() {
    }

    public static /* synthetic */ void getIdTokenValidator$annotations() {
    }

    public static /* synthetic */ void getIoDispatcher$annotations() {
    }

    public static /* synthetic */ void getJson$annotations() {
    }

    public static /* synthetic */ void getOkHttpClient$annotations() {
    }

    public OidcConfiguration(String clientId, String defaultScope, final Function0<? extends Call.Factory> okHttpClientFactory, CoroutineContext ioDispatcher, CoroutineContext computeDispatcher, OidcClock clock, EventCoordinator eventCoordinator, IdTokenValidator idTokenValidator, AccessTokenValidator accessTokenValidator, DeviceSecretValidator deviceSecretValidator, Cache cache, CookieJar cookieJar) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(defaultScope, "defaultScope");
        Intrinsics.checkNotNullParameter(okHttpClientFactory, "okHttpClientFactory");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(computeDispatcher, "computeDispatcher");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(eventCoordinator, "eventCoordinator");
        Intrinsics.checkNotNullParameter(idTokenValidator, "idTokenValidator");
        Intrinsics.checkNotNullParameter(accessTokenValidator, "accessTokenValidator");
        Intrinsics.checkNotNullParameter(deviceSecretValidator, "deviceSecretValidator");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(cookieJar, "cookieJar");
        this.clientId = clientId;
        this.defaultScope = defaultScope;
        this.ioDispatcher = ioDispatcher;
        this.computeDispatcher = computeDispatcher;
        this.clock = clock;
        this.eventCoordinator = eventCoordinator;
        this.idTokenValidator = idTokenValidator;
        this.accessTokenValidator = accessTokenValidator;
        this.deviceSecretValidator = deviceSecretValidator;
        this.cache = cache;
        this.cookieJar = cookieJar;
        this.okHttpClient = LazyKt.lazy(new Function0<Call.Factory>() { // from class: com.okta.authfoundation.client.OidcConfiguration$okHttpClient$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Call.Factory invoke() {
                Call.Factory factoryInvoke = okHttpClientFactory.invoke();
                return factoryInvoke instanceof OkHttpClient ? ((OkHttpClient) factoryInvoke).newBuilder().addInterceptor(OidcUserAgentInterceptor.INSTANCE).cookieJar(this.getCookieJar()).build() : factoryInvoke;
            }
        });
        this.json = INSTANCE.defaultJson$auth_foundation_release();
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getDefaultScope() {
        return this.defaultScope;
    }

    public final CoroutineContext getIoDispatcher() {
        return this.ioDispatcher;
    }

    public final CoroutineContext getComputeDispatcher() {
        return this.computeDispatcher;
    }

    public final OidcClock getClock() {
        return this.clock;
    }

    public final EventCoordinator getEventCoordinator() {
        return this.eventCoordinator;
    }

    public final IdTokenValidator getIdTokenValidator() {
        return this.idTokenValidator;
    }

    public final AccessTokenValidator getAccessTokenValidator() {
        return this.accessTokenValidator;
    }

    public final DeviceSecretValidator getDeviceSecretValidator() {
        return this.deviceSecretValidator;
    }

    public final Cache getCache() {
        return this.cache;
    }

    public final CookieJar getCookieJar() {
        return this.cookieJar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OidcConfiguration(String clientId, String defaultScope) {
        this(clientId, defaultScope, AuthFoundationDefaults.INSTANCE.getOkHttpClientFactory(), AuthFoundationDefaults.INSTANCE.getIoDispatcher(), AuthFoundationDefaults.INSTANCE.getComputeDispatcher(), AuthFoundationDefaults.INSTANCE.getClock(), AuthFoundationDefaults.INSTANCE.getEventCoordinator(), AuthFoundationDefaults.INSTANCE.getIdTokenValidator(), AuthFoundationDefaults.INSTANCE.getAccessTokenValidator(), AuthFoundationDefaults.INSTANCE.getDeviceSecretValidator(), AuthFoundationDefaults.INSTANCE.getCache(), AuthFoundationDefaults.INSTANCE.getCookieJar());
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(defaultScope, "defaultScope");
    }

    public final Call.Factory getOkHttpClient() {
        return (Call.Factory) this.okHttpClient.getValue();
    }

    public final Json getJson() {
        return this.json;
    }

    /* JADX INFO: compiled from: OidcConfiguration.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u0003\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/okta/authfoundation/client/OidcConfiguration$Companion;", "", "()V", "defaultJson", "Lkotlinx/serialization/json/Json;", "defaultJson$auth_foundation_release", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Json defaultJson$auth_foundation_release() {
            return JsonKt.Json$default(null, new Function1<JsonBuilder, Unit>() { // from class: com.okta.authfoundation.client.OidcConfiguration$Companion$defaultJson$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(JsonBuilder jsonBuilder) {
                    invoke2(jsonBuilder);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(JsonBuilder Json) {
                    Intrinsics.checkNotNullParameter(Json, "$this$Json");
                    Json.setIgnoreUnknownKeys(true);
                }
            }, 1, null);
        }
    }
}
