package com.okta.webauthenticationui;

import android.content.Context;
import android.net.Uri;
import com.okta.authfoundation.client.OidcClient;
import com.okta.authfoundation.client.OidcClientResult;
import com.okta.authfoundation.client.internal.SdkVersionsRegistry;
import com.okta.authfoundation.credential.Token;
import com.okta.oauth2.AuthorizationCodeFlow;
import com.okta.oauth2.RedirectEndSessionFlow;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebAuthenticationClient.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \"2\u00020\u0001:\u0002\"#B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006JG\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u0019H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001dJ/\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00142\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u0019H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010!R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\t\u001a\u00020\n8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006$"}, d2 = {"Lcom/okta/webauthenticationui/WebAuthenticationClient;", "", "oidcClient", "Lcom/okta/authfoundation/client/OidcClient;", "webAuthenticationProvider", "Lcom/okta/webauthenticationui/WebAuthenticationProvider;", "(Lcom/okta/authfoundation/client/OidcClient;Lcom/okta/webauthenticationui/WebAuthenticationProvider;)V", "authorizationCodeFlow", "Lcom/okta/oauth2/AuthorizationCodeFlow;", "redirectCoordinator", "Lcom/okta/webauthenticationui/RedirectCoordinator;", "getRedirectCoordinator$web_authentication_ui_release$annotations", "()V", "getRedirectCoordinator$web_authentication_ui_release", "()Lcom/okta/webauthenticationui/RedirectCoordinator;", "setRedirectCoordinator$web_authentication_ui_release", "(Lcom/okta/webauthenticationui/RedirectCoordinator;)V", "redirectEndSessionFlow", "Lcom/okta/oauth2/RedirectEndSessionFlow;", "login", "Lcom/okta/authfoundation/client/OidcClientResult;", "Lcom/okta/authfoundation/credential/Token;", "context", "Landroid/content/Context;", "redirectUrl", "", "extraRequestParameters", "", "scope", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logoutOfBrowser", "", "idToken", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "FlowCancelledException", "web-authentication-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class WebAuthenticationClient {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AuthorizationCodeFlow authorizationCodeFlow;
    private final OidcClient oidcClient;
    private RedirectCoordinator redirectCoordinator;
    private final RedirectEndSessionFlow redirectEndSessionFlow;
    private final WebAuthenticationProvider webAuthenticationProvider;

    /* JADX INFO: renamed from: com.okta.webauthenticationui.WebAuthenticationClient$login$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebAuthenticationClient.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.webauthenticationui.WebAuthenticationClient", f = "WebAuthenticationClient.kt", i = {0, 1, 1}, l = {94, 114, 123}, m = "login", n = {"this", "this", "flowContext"}, s = {"L$0", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebAuthenticationClient.this.login(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.okta.webauthenticationui.WebAuthenticationClient$logoutOfBrowser$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebAuthenticationClient.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.webauthenticationui.WebAuthenticationClient", f = "WebAuthenticationClient.kt", i = {0, 1, 1}, l = {137, 157}, m = "logoutOfBrowser", n = {"this", "this", "flowContext"}, s = {"L$0", "L$0", "L$1"})
    static final class C13181 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C13181(Continuation<? super C13181> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebAuthenticationClient.this.logoutOfBrowser(null, null, null, this);
        }
    }

    public /* synthetic */ WebAuthenticationClient(OidcClient oidcClient, WebAuthenticationProvider webAuthenticationProvider, DefaultConstructorMarker defaultConstructorMarker) {
        this(oidcClient, webAuthenticationProvider);
    }

    public static /* synthetic */ void getRedirectCoordinator$web_authentication_ui_release$annotations() {
    }

    private WebAuthenticationClient(OidcClient oidcClient, WebAuthenticationProvider webAuthenticationProvider) {
        this.oidcClient = oidcClient;
        this.webAuthenticationProvider = webAuthenticationProvider;
        this.authorizationCodeFlow = AuthorizationCodeFlow.INSTANCE.createAuthorizationCodeFlow(oidcClient);
        this.redirectEndSessionFlow = RedirectEndSessionFlow.INSTANCE.createRedirectEndSessionFlow(oidcClient);
        this.redirectCoordinator = SingletonRedirectCoordinator.INSTANCE;
    }

    /* JADX INFO: compiled from: WebAuthenticationClient.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/okta/webauthenticationui/WebAuthenticationClient$Companion;", "", "()V", "createWebAuthenticationClient", "Lcom/okta/webauthenticationui/WebAuthenticationClient;", "Lcom/okta/authfoundation/client/OidcClient;", "webAuthenticationProvider", "Lcom/okta/webauthenticationui/WebAuthenticationProvider;", "web-authentication-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ WebAuthenticationClient createWebAuthenticationClient$default(Companion companion, OidcClient oidcClient, WebAuthenticationProvider webAuthenticationProvider, int i, Object obj) {
            if ((i & 1) != 0) {
                webAuthenticationProvider = new DefaultWebAuthenticationProvider(oidcClient.getConfiguration().getEventCoordinator());
            }
            return companion.createWebAuthenticationClient(oidcClient, webAuthenticationProvider);
        }

        public final WebAuthenticationClient createWebAuthenticationClient(OidcClient oidcClient, WebAuthenticationProvider webAuthenticationProvider) {
            Intrinsics.checkNotNullParameter(oidcClient, "<this>");
            Intrinsics.checkNotNullParameter(webAuthenticationProvider, "webAuthenticationProvider");
            return new WebAuthenticationClient(oidcClient, webAuthenticationProvider, null);
        }
    }

    static {
        SdkVersionsRegistry.INSTANCE.register(_InternalVersionKt.SDK_VERSION);
    }

    /* JADX INFO: renamed from: getRedirectCoordinator$web_authentication_ui_release, reason: from getter */
    public final RedirectCoordinator getRedirectCoordinator() {
        return this.redirectCoordinator;
    }

    public final void setRedirectCoordinator$web_authentication_ui_release(RedirectCoordinator redirectCoordinator) {
        Intrinsics.checkNotNullParameter(redirectCoordinator, "<set-?>");
        this.redirectCoordinator = redirectCoordinator;
    }

    /* JADX INFO: compiled from: WebAuthenticationClient.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007\b\u0000¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/okta/webauthenticationui/WebAuthenticationClient$FlowCancelledException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "()V", "web-authentication-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class FlowCancelledException extends Exception {
        public FlowCancelledException() {
            super("Flow cancelled.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Object login(Context context, String str, Map<String, String> map, String str2, Continuation<? super OidcClientResult<Token>> continuation) {
        AnonymousClass1 anonymousClass1;
        WebAuthenticationClient webAuthenticationClient;
        AuthorizationCodeFlow.Context context2;
        RedirectResult redirectResult;
        Object objResume;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objInitialize = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i != 0) {
            if (i == 1) {
                this = (WebAuthenticationClient) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objInitialize);
            } else {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objInitialize);
                    return objInitialize;
                }
                context2 = (AuthorizationCodeFlow.Context) anonymousClass1.L$1;
                webAuthenticationClient = (WebAuthenticationClient) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objInitialize);
            }
            redirectResult = (RedirectResult) objInitialize;
            if (redirectResult instanceof RedirectResult.Error) {
                return new OidcClientResult.Error(((RedirectResult.Error) redirectResult).getException());
            }
            if (redirectResult instanceof RedirectResult.Redirect) {
                Uri uri = ((RedirectResult.Redirect) redirectResult).getUri();
                AuthorizationCodeFlow authorizationCodeFlow = webAuthenticationClient.authorizationCodeFlow;
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 3;
                objResume = authorizationCodeFlow.resume(uri, context2, anonymousClass1);
                if (objResume != coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objResume;
            }
            throw new NoWhenBranchMatchedException();
        }
        ResultKt.throwOnFailure(objInitialize);
        RedirectCoordinator redirectCoordinator = this.redirectCoordinator;
        WebAuthenticationProvider webAuthenticationProvider = this.webAuthenticationProvider;
        WebAuthenticationClient$login$initializationResult$1 webAuthenticationClient$login$initializationResult$1 = new WebAuthenticationClient$login$initializationResult$1(this, str, map, str2, null);
        anonymousClass1.L$0 = this;
        anonymousClass1.label = 1;
        objInitialize = redirectCoordinator.initialize(webAuthenticationProvider, context, webAuthenticationClient$login$initializationResult$1, anonymousClass1);
        if (objInitialize != coroutine_suspended) {
        }
        return coroutine_suspended;
        RedirectInitializationResult redirectInitializationResult = (RedirectInitializationResult) objInitialize;
        if (redirectInitializationResult instanceof RedirectInitializationResult.Error) {
            return new OidcClientResult.Error(((RedirectInitializationResult.Error) redirectInitializationResult).getException());
        }
        if (redirectInitializationResult instanceof RedirectInitializationResult.Success) {
            AuthorizationCodeFlow.Context context3 = (AuthorizationCodeFlow.Context) ((RedirectInitializationResult.Success) redirectInitializationResult).getFlowContext();
            RedirectCoordinator redirectCoordinator2 = this.redirectCoordinator;
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = context3;
            anonymousClass1.label = 2;
            objInitialize = redirectCoordinator2.listenForResult(anonymousClass1);
            if (objInitialize != coroutine_suspended) {
                webAuthenticationClient = this;
                context2 = context3;
                redirectResult = (RedirectResult) objInitialize;
                if (redirectResult instanceof RedirectResult.Error) {
                    return new OidcClientResult.Error(((RedirectResult.Error) redirectResult).getException());
                }
                if (redirectResult instanceof RedirectResult.Redirect) {
                    Uri uri2 = ((RedirectResult.Redirect) redirectResult).getUri();
                    AuthorizationCodeFlow authorizationCodeFlow2 = webAuthenticationClient.authorizationCodeFlow;
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 3;
                    objResume = authorizationCodeFlow2.resume(uri2, context2, anonymousClass1);
                    if (objResume != coroutine_suspended) {
                        return objResume;
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
            return coroutine_suspended;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object login$default(WebAuthenticationClient webAuthenticationClient, Context context, String str, Map map, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        Map map2 = map;
        if ((i & 8) != 0) {
            str2 = webAuthenticationClient.oidcClient.getConfiguration().getDefaultScope();
        }
        return webAuthenticationClient.login(context, str, map2, str2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0095  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object logoutOfBrowser(Context context, String str, String str2, Continuation<? super OidcClientResult<Unit>> continuation) {
        C13181 c13181;
        WebAuthenticationClient webAuthenticationClient;
        RedirectEndSessionFlow.Context context2;
        RedirectResult redirectResult;
        if (continuation instanceof C13181) {
            c13181 = (C13181) continuation;
            if ((c13181.label & Integer.MIN_VALUE) != 0) {
                c13181.label -= Integer.MIN_VALUE;
            } else {
                c13181 = new C13181(continuation);
            }
        } else {
            c13181 = new C13181(continuation);
        }
        Object objInitialize = c13181.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13181.label;
        if (i != 0) {
            if (i == 1) {
                this = (WebAuthenticationClient) c13181.L$0;
                ResultKt.throwOnFailure(objInitialize);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                context2 = (RedirectEndSessionFlow.Context) c13181.L$1;
                webAuthenticationClient = (WebAuthenticationClient) c13181.L$0;
                ResultKt.throwOnFailure(objInitialize);
            }
            redirectResult = (RedirectResult) objInitialize;
            if (redirectResult instanceof RedirectResult.Error) {
                return new OidcClientResult.Error(((RedirectResult.Error) redirectResult).getException());
            }
            if (redirectResult instanceof RedirectResult.Redirect) {
                return webAuthenticationClient.redirectEndSessionFlow.resume(((RedirectResult.Redirect) redirectResult).getUri(), context2);
            }
            throw new NoWhenBranchMatchedException();
        }
        ResultKt.throwOnFailure(objInitialize);
        RedirectCoordinator redirectCoordinator = this.redirectCoordinator;
        WebAuthenticationProvider webAuthenticationProvider = this.webAuthenticationProvider;
        WebAuthenticationClient$logoutOfBrowser$initializationResult$1 webAuthenticationClient$logoutOfBrowser$initializationResult$1 = new WebAuthenticationClient$logoutOfBrowser$initializationResult$1(this, str, str2, null);
        c13181.L$0 = this;
        c13181.label = 1;
        objInitialize = redirectCoordinator.initialize(webAuthenticationProvider, context, webAuthenticationClient$logoutOfBrowser$initializationResult$1, c13181);
        if (objInitialize != coroutine_suspended) {
        }
        return coroutine_suspended;
        RedirectInitializationResult redirectInitializationResult = (RedirectInitializationResult) objInitialize;
        if (redirectInitializationResult instanceof RedirectInitializationResult.Error) {
            return new OidcClientResult.Error(((RedirectInitializationResult.Error) redirectInitializationResult).getException());
        }
        if (redirectInitializationResult instanceof RedirectInitializationResult.Success) {
            RedirectEndSessionFlow.Context context3 = (RedirectEndSessionFlow.Context) ((RedirectInitializationResult.Success) redirectInitializationResult).getFlowContext();
            RedirectCoordinator redirectCoordinator2 = this.redirectCoordinator;
            c13181.L$0 = this;
            c13181.L$1 = context3;
            c13181.label = 2;
            objInitialize = redirectCoordinator2.listenForResult(c13181);
            if (objInitialize != coroutine_suspended) {
                webAuthenticationClient = this;
                context2 = context3;
                redirectResult = (RedirectResult) objInitialize;
                if (redirectResult instanceof RedirectResult.Error) {
                    return new OidcClientResult.Error(((RedirectResult.Error) redirectResult).getException());
                }
                if (redirectResult instanceof RedirectResult.Redirect) {
                    return webAuthenticationClient.redirectEndSessionFlow.resume(((RedirectResult.Redirect) redirectResult).getUri(), context2);
                }
                throw new NoWhenBranchMatchedException();
            }
            return coroutine_suspended;
        }
        throw new NoWhenBranchMatchedException();
    }
}
