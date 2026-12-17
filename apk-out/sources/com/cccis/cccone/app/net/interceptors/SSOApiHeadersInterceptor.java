package com.cccis.cccone.app.net.interceptors;

import com.cccis.cccone.events.SSOTokenRefreshed;
import com.cccis.cccone.events.UserSignedInEvent;
import com.cccis.cccone.modules.authentication.AuthKt;
import com.cccis.cccone.views.authentication.pinCode.PinResetEvent;
import com.cccis.framework.core.common.api.Tracer;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.io.UnsupportedEncodingException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: compiled from: SSOApiHeadersInterceptor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0013H\u0007J\u0012\u0010\u0014\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0015H\u0007R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/app/net/interceptors/SSOApiHeadersInterceptor;", "Lokhttp3/Interceptor;", "eventBus", "Lcom/squareup/otto/Bus;", "<init>", "(Lcom/squareup/otto/Bus;)V", "authorizationValue", "", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "updateBearerAuthorizationValue", "", "accessToken", "onUserSignedIn", "event", "Lcom/cccis/cccone/events/UserSignedInEvent;", "onSSOTokenRefreshed", "Lcom/cccis/cccone/events/SSOTokenRefreshed;", "onPinReset", "Lcom/cccis/cccone/views/authentication/pinCode/PinResetEvent;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SSOApiHeadersInterceptor implements Interceptor {
    public static final int $stable = 8;
    private String authorizationValue;

    public SSOApiHeadersInterceptor(Bus eventBus) {
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        this.authorizationValue = "";
        eventBus.register(this);
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return chain.proceed(chain.request().newBuilder().addHeader("Authorization", this.authorizationValue).build());
    }

    public final void updateBearerAuthorizationValue(String accessToken) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        try {
            this.authorizationValue = AuthKt.encodeCredentialsBearer(accessToken);
        } catch (UnsupportedEncodingException e) {
            Tracer.traceError(e, "failed to encode Bearer Authorization header value.", new Object[0]);
        }
    }

    @Subscribe
    public final void onUserSignedIn(UserSignedInEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        updateBearerAuthorizationValue(event.getToken().getAccessToken());
    }

    @Subscribe
    public final void onSSOTokenRefreshed(SSOTokenRefreshed event) {
        Intrinsics.checkNotNullParameter(event, "event");
        updateBearerAuthorizationValue(event.getToken().getAccessToken());
    }

    @Subscribe
    public final void onPinReset(PinResetEvent event) {
        updateBearerAuthorizationValue("");
    }
}
