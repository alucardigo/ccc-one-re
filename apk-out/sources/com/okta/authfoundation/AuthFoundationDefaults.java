package com.okta.authfoundation;

import com.okta.authfoundation.client.AccessTokenValidator;
import com.okta.authfoundation.client.Cache;
import com.okta.authfoundation.client.DefaultAccessTokenValidator;
import com.okta.authfoundation.client.DefaultDeviceSecretValidator;
import com.okta.authfoundation.client.DefaultIdTokenValidator;
import com.okta.authfoundation.client.DeviceSecretValidator;
import com.okta.authfoundation.client.DeviceTokenCookieJar;
import com.okta.authfoundation.client.IdTokenValidator;
import com.okta.authfoundation.client.NoOpCache;
import com.okta.authfoundation.client.OidcClock;
import com.okta.authfoundation.events.EventCoordinator;
import com.okta.authfoundation.events.EventHandler;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.Dispatchers;
import okhttp3.Call;
import okhttp3.CookieJar;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: AuthFoundationDefaults.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R+\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR+\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R+\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00138F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u000b\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R+\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u001a8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010\u000b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR+\u0010\"\u001a\u00020!2\u0006\u0010\u0003\u001a\u00020!8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010\u000b\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R+\u0010)\u001a\u00020(2\u0006\u0010\u0003\u001a\u00020(8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010\u000b\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R+\u00100\u001a\u00020/2\u0006\u0010\u0003\u001a\u00020/8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b5\u0010\u000b\u001a\u0004\b1\u00102\"\u0004\b3\u00104R+\u00107\u001a\u0002062\u0006\u0010\u0003\u001a\u0002068F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b<\u0010\u000b\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R+\u0010=\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u001a8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b@\u0010\u000b\u001a\u0004\b>\u0010\u001d\"\u0004\b?\u0010\u001fR7\u0010C\u001a\b\u0012\u0004\u0012\u00020B0A2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020B0A8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bH\u0010\u000b\u001a\u0004\bD\u0010E\"\u0004\bF\u0010G¨\u0006I"}, d2 = {"Lcom/okta/authfoundation/AuthFoundationDefaults;", "", "()V", "<set-?>", "Lcom/okta/authfoundation/client/AccessTokenValidator;", "accessTokenValidator", "getAccessTokenValidator", "()Lcom/okta/authfoundation/client/AccessTokenValidator;", "setAccessTokenValidator", "(Lcom/okta/authfoundation/client/AccessTokenValidator;)V", "accessTokenValidator$delegate", "Lcom/okta/authfoundation/NoSetAfterGetWithLazyDefaultFactory;", "Lcom/okta/authfoundation/client/Cache;", "cache", "getCache", "()Lcom/okta/authfoundation/client/Cache;", "setCache", "(Lcom/okta/authfoundation/client/Cache;)V", "cache$delegate", "Lcom/okta/authfoundation/client/OidcClock;", "clock", "getClock", "()Lcom/okta/authfoundation/client/OidcClock;", "setClock", "(Lcom/okta/authfoundation/client/OidcClock;)V", "clock$delegate", "Lkotlin/coroutines/CoroutineContext;", "computeDispatcher", "getComputeDispatcher", "()Lkotlin/coroutines/CoroutineContext;", "setComputeDispatcher", "(Lkotlin/coroutines/CoroutineContext;)V", "computeDispatcher$delegate", "Lokhttp3/CookieJar;", "cookieJar", "getCookieJar", "()Lokhttp3/CookieJar;", "setCookieJar", "(Lokhttp3/CookieJar;)V", "cookieJar$delegate", "Lcom/okta/authfoundation/client/DeviceSecretValidator;", "deviceSecretValidator", "getDeviceSecretValidator", "()Lcom/okta/authfoundation/client/DeviceSecretValidator;", "setDeviceSecretValidator", "(Lcom/okta/authfoundation/client/DeviceSecretValidator;)V", "deviceSecretValidator$delegate", "Lcom/okta/authfoundation/events/EventCoordinator;", "eventCoordinator", "getEventCoordinator", "()Lcom/okta/authfoundation/events/EventCoordinator;", "setEventCoordinator", "(Lcom/okta/authfoundation/events/EventCoordinator;)V", "eventCoordinator$delegate", "Lcom/okta/authfoundation/client/IdTokenValidator;", "idTokenValidator", "getIdTokenValidator", "()Lcom/okta/authfoundation/client/IdTokenValidator;", "setIdTokenValidator", "(Lcom/okta/authfoundation/client/IdTokenValidator;)V", "idTokenValidator$delegate", "ioDispatcher", "getIoDispatcher", "setIoDispatcher", "ioDispatcher$delegate", "Lkotlin/Function0;", "Lokhttp3/Call$Factory;", "okHttpClientFactory", "getOkHttpClientFactory", "()Lkotlin/jvm/functions/Function0;", "setOkHttpClientFactory", "(Lkotlin/jvm/functions/Function0;)V", "okHttpClientFactory$delegate", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AuthFoundationDefaults {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(AuthFoundationDefaults.class, "okHttpClientFactory", "getOkHttpClientFactory()Lkotlin/jvm/functions/Function0;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(AuthFoundationDefaults.class, "ioDispatcher", "getIoDispatcher()Lkotlin/coroutines/CoroutineContext;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(AuthFoundationDefaults.class, "computeDispatcher", "getComputeDispatcher()Lkotlin/coroutines/CoroutineContext;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(AuthFoundationDefaults.class, "eventCoordinator", "getEventCoordinator()Lcom/okta/authfoundation/events/EventCoordinator;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(AuthFoundationDefaults.class, "clock", "getClock()Lcom/okta/authfoundation/client/OidcClock;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(AuthFoundationDefaults.class, "idTokenValidator", "getIdTokenValidator()Lcom/okta/authfoundation/client/IdTokenValidator;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(AuthFoundationDefaults.class, "accessTokenValidator", "getAccessTokenValidator()Lcom/okta/authfoundation/client/AccessTokenValidator;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(AuthFoundationDefaults.class, "deviceSecretValidator", "getDeviceSecretValidator()Lcom/okta/authfoundation/client/DeviceSecretValidator;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(AuthFoundationDefaults.class, "cache", "getCache()Lcom/okta/authfoundation/client/Cache;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(AuthFoundationDefaults.class, "cookieJar", "getCookieJar()Lokhttp3/CookieJar;", 0))};
    public static final AuthFoundationDefaults INSTANCE = new AuthFoundationDefaults();

    /* JADX INFO: renamed from: okHttpClientFactory$delegate, reason: from kotlin metadata */
    private static final NoSetAfterGetWithLazyDefaultFactory okHttpClientFactory = new NoSetAfterGetWithLazyDefaultFactory(new Function0<Function0<? extends Call.Factory>>() { // from class: com.okta.authfoundation.AuthFoundationDefaults$okHttpClientFactory$2
        @Override // kotlin.jvm.functions.Function0
        public final Function0<? extends Call.Factory> invoke() {
            return new Function0<OkHttpClient>() { // from class: com.okta.authfoundation.AuthFoundationDefaults$okHttpClientFactory$2.1
                @Override // kotlin.jvm.functions.Function0
                public final OkHttpClient invoke() {
                    return new OkHttpClient();
                }
            };
        }
    });

    /* JADX INFO: renamed from: ioDispatcher$delegate, reason: from kotlin metadata */
    private static final NoSetAfterGetWithLazyDefaultFactory ioDispatcher = new NoSetAfterGetWithLazyDefaultFactory(new Function0<CoroutineContext>() { // from class: com.okta.authfoundation.AuthFoundationDefaults$ioDispatcher$2
        @Override // kotlin.jvm.functions.Function0
        public final CoroutineContext invoke() {
            return Dispatchers.getIO();
        }
    });

    /* JADX INFO: renamed from: computeDispatcher$delegate, reason: from kotlin metadata */
    private static final NoSetAfterGetWithLazyDefaultFactory computeDispatcher = new NoSetAfterGetWithLazyDefaultFactory(new Function0<CoroutineContext>() { // from class: com.okta.authfoundation.AuthFoundationDefaults$computeDispatcher$2
        @Override // kotlin.jvm.functions.Function0
        public final CoroutineContext invoke() {
            return Dispatchers.getDefault();
        }
    });

    /* JADX INFO: renamed from: eventCoordinator$delegate, reason: from kotlin metadata */
    private static final NoSetAfterGetWithLazyDefaultFactory eventCoordinator = new NoSetAfterGetWithLazyDefaultFactory(new Function0<EventCoordinator>() { // from class: com.okta.authfoundation.AuthFoundationDefaults$eventCoordinator$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final EventCoordinator invoke() {
            return new EventCoordinator((List<? extends EventHandler>) CollectionsKt.emptyList());
        }
    });

    /* JADX INFO: renamed from: clock$delegate, reason: from kotlin metadata */
    private static final NoSetAfterGetWithLazyDefaultFactory clock = new NoSetAfterGetWithLazyDefaultFactory(AuthFoundationDefaults$clock$2.INSTANCE);

    /* JADX INFO: renamed from: idTokenValidator$delegate, reason: from kotlin metadata */
    private static final NoSetAfterGetWithLazyDefaultFactory idTokenValidator = new NoSetAfterGetWithLazyDefaultFactory(new Function0<IdTokenValidator>() { // from class: com.okta.authfoundation.AuthFoundationDefaults$idTokenValidator$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final IdTokenValidator invoke() {
            return new DefaultIdTokenValidator();
        }
    });

    /* JADX INFO: renamed from: accessTokenValidator$delegate, reason: from kotlin metadata */
    private static final NoSetAfterGetWithLazyDefaultFactory accessTokenValidator = new NoSetAfterGetWithLazyDefaultFactory(new Function0<AccessTokenValidator>() { // from class: com.okta.authfoundation.AuthFoundationDefaults$accessTokenValidator$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AccessTokenValidator invoke() {
            return new DefaultAccessTokenValidator();
        }
    });

    /* JADX INFO: renamed from: deviceSecretValidator$delegate, reason: from kotlin metadata */
    private static final NoSetAfterGetWithLazyDefaultFactory deviceSecretValidator = new NoSetAfterGetWithLazyDefaultFactory(new Function0<DeviceSecretValidator>() { // from class: com.okta.authfoundation.AuthFoundationDefaults$deviceSecretValidator$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DeviceSecretValidator invoke() {
            return new DefaultDeviceSecretValidator();
        }
    });

    /* JADX INFO: renamed from: cache$delegate, reason: from kotlin metadata */
    private static final NoSetAfterGetWithLazyDefaultFactory cache = new NoSetAfterGetWithLazyDefaultFactory(new Function0<Cache>() { // from class: com.okta.authfoundation.AuthFoundationDefaults$cache$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Cache invoke() {
            return new NoOpCache();
        }
    });

    /* JADX INFO: renamed from: cookieJar$delegate, reason: from kotlin metadata */
    private static final NoSetAfterGetWithLazyDefaultFactory cookieJar = new NoSetAfterGetWithLazyDefaultFactory(new Function0<CookieJar>() { // from class: com.okta.authfoundation.AuthFoundationDefaults$cookieJar$2
        @Override // kotlin.jvm.functions.Function0
        public final CookieJar invoke() {
            return new DeviceTokenCookieJar(AuthFoundationDefaults.INSTANCE.getClock());
        }
    });

    private AuthFoundationDefaults() {
    }

    public final Function0<Call.Factory> getOkHttpClientFactory() {
        return (Function0) okHttpClientFactory.getValue(this, $$delegatedProperties[0]);
    }

    public final void setOkHttpClientFactory(Function0<? extends Call.Factory> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        okHttpClientFactory.setValue(this, $$delegatedProperties[0], function0);
    }

    public final CoroutineContext getIoDispatcher() {
        return (CoroutineContext) ioDispatcher.getValue(this, $$delegatedProperties[1]);
    }

    public final void setIoDispatcher(CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(coroutineContext, "<set-?>");
        ioDispatcher.setValue(this, $$delegatedProperties[1], coroutineContext);
    }

    public final CoroutineContext getComputeDispatcher() {
        return (CoroutineContext) computeDispatcher.getValue(this, $$delegatedProperties[2]);
    }

    public final void setComputeDispatcher(CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(coroutineContext, "<set-?>");
        computeDispatcher.setValue(this, $$delegatedProperties[2], coroutineContext);
    }

    public final EventCoordinator getEventCoordinator() {
        return (EventCoordinator) eventCoordinator.getValue(this, $$delegatedProperties[3]);
    }

    public final void setEventCoordinator(EventCoordinator eventCoordinator2) {
        Intrinsics.checkNotNullParameter(eventCoordinator2, "<set-?>");
        eventCoordinator.setValue(this, $$delegatedProperties[3], eventCoordinator2);
    }

    public final OidcClock getClock() {
        return (OidcClock) clock.getValue(this, $$delegatedProperties[4]);
    }

    public final void setClock(OidcClock oidcClock) {
        Intrinsics.checkNotNullParameter(oidcClock, "<set-?>");
        clock.setValue(this, $$delegatedProperties[4], oidcClock);
    }

    public final IdTokenValidator getIdTokenValidator() {
        return (IdTokenValidator) idTokenValidator.getValue(this, $$delegatedProperties[5]);
    }

    public final void setIdTokenValidator(IdTokenValidator idTokenValidator2) {
        Intrinsics.checkNotNullParameter(idTokenValidator2, "<set-?>");
        idTokenValidator.setValue(this, $$delegatedProperties[5], idTokenValidator2);
    }

    public final AccessTokenValidator getAccessTokenValidator() {
        return (AccessTokenValidator) accessTokenValidator.getValue(this, $$delegatedProperties[6]);
    }

    public final void setAccessTokenValidator(AccessTokenValidator accessTokenValidator2) {
        Intrinsics.checkNotNullParameter(accessTokenValidator2, "<set-?>");
        accessTokenValidator.setValue(this, $$delegatedProperties[6], accessTokenValidator2);
    }

    public final DeviceSecretValidator getDeviceSecretValidator() {
        return (DeviceSecretValidator) deviceSecretValidator.getValue(this, $$delegatedProperties[7]);
    }

    public final void setDeviceSecretValidator(DeviceSecretValidator deviceSecretValidator2) {
        Intrinsics.checkNotNullParameter(deviceSecretValidator2, "<set-?>");
        deviceSecretValidator.setValue(this, $$delegatedProperties[7], deviceSecretValidator2);
    }

    public final Cache getCache() {
        return (Cache) cache.getValue(this, $$delegatedProperties[8]);
    }

    public final void setCache(Cache cache2) {
        Intrinsics.checkNotNullParameter(cache2, "<set-?>");
        cache.setValue(this, $$delegatedProperties[8], cache2);
    }

    public final CookieJar getCookieJar() {
        return (CookieJar) cookieJar.getValue(this, $$delegatedProperties[9]);
    }

    public final void setCookieJar(CookieJar cookieJar2) {
        Intrinsics.checkNotNullParameter(cookieJar2, "<set-?>");
        cookieJar.setValue(this, $$delegatedProperties[9], cookieJar2);
    }
}
