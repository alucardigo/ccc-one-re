package com.cccis.cccone.views.authentication.sso;

import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.p002domainobjects.AuthenticationResponse;
import com.okta.authfoundation.credential.Token;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SSOView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.authentication.sso.SSOViewKt$SSOView$1$1$1$1", f = "SSOView.kt", i = {1, 2, 2, 3}, l = {62, 65, 66, 70}, m = "invokeSuspend", n = {"token", "token", "authResponse", "ex"}, nl = {63, 66, 67, 71}, s = {"L$0", "L$0", "L$1", "L$0"}, v = 2)
final class SSOViewKt$SSOView$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LoadingViewController $loadingIndicator;
    final /* synthetic */ Function1<Exception, Unit> $onSignonFailure;
    final /* synthetic */ Function1<AuthenticationResultInfo, Unit> $onSignonSuccess;
    final /* synthetic */ SSOViewModel $viewModel;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    SSOViewKt$SSOView$1$1$1$1(SSOViewModel sSOViewModel, LoadingViewController loadingViewController, Function1<? super AuthenticationResultInfo, Unit> function1, Function1<? super Exception, Unit> function2, Continuation<? super SSOViewKt$SSOView$1$1$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = sSOViewModel;
        this.$loadingIndicator = loadingViewController;
        this.$onSignonSuccess = function1;
        this.$onSignonFailure = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SSOViewKt$SSOView$1$1$1$1(this.$viewModel, this.$loadingIndicator, this.$onSignonSuccess, this.$onSignonFailure, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SSOViewKt$SSOView$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x007f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0080  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Exception exc;
        Token token;
        AuthenticationResponse authenticationResponse;
        Token token2;
        AuthenticationResponse authenticationResponse2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = this.$viewModel.startSSOSignInAsync(this);
                if (obj == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                token = (Token) this.L$0;
                ResultKt.throwOnFailure(obj);
                authenticationResponse = (AuthenticationResponse) obj;
                this.L$0 = token;
                this.L$1 = authenticationResponse;
                this.label = 3;
                if (this.$loadingIndicator.hideAsync(this) != coroutine_suspended) {
                    return coroutine_suspended;
                }
                token2 = token;
                authenticationResponse2 = authenticationResponse;
            } else {
                if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    exc = (Exception) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    this.$onSignonFailure.invoke(exc);
                    return Unit.INSTANCE;
                }
                authenticationResponse2 = (AuthenticationResponse) this.L$1;
                token2 = (Token) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            this.$onSignonSuccess.invoke(new AuthenticationResultInfo(token2, authenticationResponse2));
            return Unit.INSTANCE;
            Token token3 = (Token) obj;
            if (token3 != null) {
                this.$loadingIndicator.show();
                this.L$0 = token3;
                this.label = 2;
                Object objAuthenticateAsync = this.$viewModel.authenticateAsync(this);
                if (objAuthenticateAsync != coroutine_suspended) {
                    token = token3;
                    obj = objAuthenticateAsync;
                    authenticationResponse = (AuthenticationResponse) obj;
                    this.L$0 = token;
                    this.L$1 = authenticationResponse;
                    this.label = 3;
                    if (this.$loadingIndicator.hideAsync(this) != coroutine_suspended) {
                        token2 = token;
                        authenticationResponse2 = authenticationResponse;
                        this.$onSignonSuccess.invoke(new AuthenticationResultInfo(token2, authenticationResponse2));
                    }
                }
                return coroutine_suspended;
            }
        } catch (Exception e) {
            this.L$0 = e;
            this.L$1 = null;
            this.label = 4;
            if (this.$loadingIndicator.hideAsync(this) != coroutine_suspended) {
                exc = e;
            }
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
