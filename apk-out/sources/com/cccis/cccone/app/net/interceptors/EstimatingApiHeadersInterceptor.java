package com.cccis.cccone.app.net.interceptors;

import androidx.autofill.HintConstants;
import com.cccis.cccone.events.UserAuthenticatedEvent;
import com.cccis.cccone.events.UserReauthenticatedEvent;
import com.cccis.cccone.p002domainobjects.AuthenticationResponse;
import com.cccis.framework.core.common.exceptions.CCCUnauthorizedException;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: compiled from: EstimatingApiHeadersInterceptor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000fH\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/app/net/interceptors/EstimatingApiHeadersInterceptor;", "Lokhttp3/Interceptor;", "eventBus", "Lcom/squareup/otto/Bus;", "userName", "", "sessionKey", "isTechnician", "<init>", "(Lcom/squareup/otto/Bus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "onUserReauthenticated", "", "event", "Lcom/cccis/cccone/events/UserReauthenticatedEvent;", "onUserAuthenticated", "Lcom/cccis/cccone/events/UserAuthenticatedEvent;", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EstimatingApiHeadersInterceptor implements Interceptor {
    public static final int $stable = 8;
    private String isTechnician;
    private String sessionKey;
    private String userName;

    public EstimatingApiHeadersInterceptor(Bus eventBus, String userName, String sessionKey, String isTechnician) {
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(sessionKey, "sessionKey");
        Intrinsics.checkNotNullParameter(isTechnician, "isTechnician");
        this.userName = userName;
        this.sessionKey = sessionKey;
        this.isTechnician = isTechnician;
        eventBus.register(this);
    }

    @Subscribe
    public final void onUserReauthenticated(UserReauthenticatedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        AuthenticationResponse authenticationResponse = event.getAuthenticationResponse();
        Intrinsics.checkNotNullExpressionValue(authenticationResponse, "getAuthenticationResponse(...)");
        String sessionKey = authenticationResponse.sessionKey;
        Intrinsics.checkNotNullExpressionValue(sessionKey, "sessionKey");
        this.sessionKey = sessionKey;
    }

    @Subscribe
    public final void onUserAuthenticated(UserAuthenticatedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        AuthenticationResponse authenticationResponse = event.getAuthenticationResponse();
        Intrinsics.checkNotNullExpressionValue(authenticationResponse, "getAuthenticationResponse(...)");
        String sessionKey = authenticationResponse.sessionKey;
        Intrinsics.checkNotNullExpressionValue(sessionKey, "sessionKey");
        this.sessionKey = sessionKey;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Response responseProceed = chain.proceed(chain.request().newBuilder().addHeader("accept", "application/json").addHeader(HintConstants.AUTOFILL_HINT_USERNAME, this.userName).addHeader("applicationId", "5").addHeader("sessionKey", this.sessionKey).addHeader("Authorization", "SESSION-KEY").addHeader("isTechnician", this.isTechnician).build());
        if (responseProceed.getIsSuccessful() || responseProceed.code() != 401) {
            return responseProceed;
        }
        throw new InterceptorException("Server returned unauthorized http status code", new CCCUnauthorizedException("OptionsApi authorization failed", 0, 2, null));
    }
}
