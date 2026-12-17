package com.okta.webauthenticationui;

import com.okta.authfoundation.client.OidcClientResult;
import com.okta.oauth2.RedirectEndSessionFlow;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: WebAuthenticationClient.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/okta/webauthenticationui/RedirectInitializationResult;", "Lcom/okta/oauth2/RedirectEndSessionFlow$Context;"}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.okta.webauthenticationui.WebAuthenticationClient$logoutOfBrowser$initializationResult$1", f = "WebAuthenticationClient.kt", i = {}, l = {138}, m = "invokeSuspend", n = {}, s = {})
final class WebAuthenticationClient$logoutOfBrowser$initializationResult$1 extends SuspendLambda implements Function1<Continuation<? super RedirectInitializationResult<RedirectEndSessionFlow.Context>>, Object> {
    final /* synthetic */ String $idToken;
    final /* synthetic */ String $redirectUrl;
    int label;
    final /* synthetic */ WebAuthenticationClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebAuthenticationClient$logoutOfBrowser$initializationResult$1(WebAuthenticationClient webAuthenticationClient, String str, String str2, Continuation<? super WebAuthenticationClient$logoutOfBrowser$initializationResult$1> continuation) {
        super(1, continuation);
        this.this$0 = webAuthenticationClient;
        this.$redirectUrl = str;
        this.$idToken = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new WebAuthenticationClient$logoutOfBrowser$initializationResult$1(this.this$0, this.$redirectUrl, this.$idToken, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super RedirectInitializationResult<RedirectEndSessionFlow.Context>> continuation) {
        return ((WebAuthenticationClient$logoutOfBrowser$initializationResult$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.this$0.redirectEndSessionFlow.start(this.$redirectUrl, this.$idToken, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        OidcClientResult oidcClientResult = (OidcClientResult) obj;
        if (oidcClientResult instanceof OidcClientResult.Success) {
            OidcClientResult.Success success = (OidcClientResult.Success) oidcClientResult;
            return new RedirectInitializationResult.Success(((RedirectEndSessionFlow.Context) success.getResult()).getUrl(), success.getResult());
        }
        if (oidcClientResult instanceof OidcClientResult.Error) {
            return new RedirectInitializationResult.Error(((OidcClientResult.Error) oidcClientResult).getException());
        }
        throw new NoWhenBranchMatchedException();
    }
}
