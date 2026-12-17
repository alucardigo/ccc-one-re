package com.okta.authfoundation.credential;

import com.okta.authfoundation.credential.events.NoAccessTokenAvailableEvent;
import com.okta.authfoundation.events.EventCoordinator;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: AccessTokenInterceptor.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B8\u0012\u001e\u0010\u0002\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\nø\u0001\u0000¢\u0006\u0002\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R+\u0010\u0002\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003X\u0082\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Lcom/okta/authfoundation/credential/AccessTokenInterceptor;", "Lokhttp3/Interceptor;", "accessTokenProvider", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "eventCoordinator", "Lcom/okta/authfoundation/events/EventCoordinator;", "credential", "Lcom/okta/authfoundation/credential/Credential;", "(Lkotlin/jvm/functions/Function1;Lcom/okta/authfoundation/events/EventCoordinator;Lcom/okta/authfoundation/credential/Credential;)V", "Lkotlin/jvm/functions/Function1;", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AccessTokenInterceptor implements Interceptor {
    private final Function1<Continuation<? super String>, Object> accessTokenProvider;
    private final Credential credential;
    private final EventCoordinator eventCoordinator;

    /* JADX WARN: Multi-variable type inference failed */
    public AccessTokenInterceptor(Function1<? super Continuation<? super String>, ? extends Object> accessTokenProvider, EventCoordinator eventCoordinator, Credential credential) {
        Intrinsics.checkNotNullParameter(accessTokenProvider, "accessTokenProvider");
        Intrinsics.checkNotNullParameter(eventCoordinator, "eventCoordinator");
        Intrinsics.checkNotNullParameter(credential, "credential");
        this.accessTokenProvider = accessTokenProvider;
        this.eventCoordinator = eventCoordinator;
        this.credential = credential;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        String str = (String) BuildersKt__BuildersKt.runBlocking$default(null, new AccessTokenInterceptor$intercept$accessToken$1(this, null), 1, null);
        if (str == null) {
            this.eventCoordinator.sendEvent(new NoAccessTokenAvailableEvent(this.credential));
            return chain.proceed(chain.request());
        }
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        builderNewBuilder.addHeader("authorization", "Bearer " + str);
        return chain.proceed(builderNewBuilder.build());
    }
}
