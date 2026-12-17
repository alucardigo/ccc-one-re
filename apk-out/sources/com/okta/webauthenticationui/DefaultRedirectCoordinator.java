package com.okta.webauthenticationui;

import android.content.Context;
import android.net.Uri;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.JobKt;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: RedirectCoordinator.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u001a\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u0014\u0010\u001d\u001a\u00020\f2\n\u0010\u001e\u001a\u00060\u001fj\u0002` H\u0016JQ\u0010!\u001a\b\u0012\u0004\u0012\u0002H\"0\u0005\"\u0004\b\u0000\u0010\"2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010#\u001a\u00020$2\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\"0\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010%J\u0018\u0010&\u001a\u00020'2\u0006\u0010#\u001a\u00020$2\u0006\u0010(\u001a\u00020)H\u0016J\u0011\u0010*\u001a\u00020\u0013H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010+J\b\u0010,\u001a\u00020\fH\u0002J\u0015\u0010-\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010+R\u001a\u0010\u0003\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R/\u0010\u0006\u001a\u001e\b\u0001\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007X\u0082\u000eø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\tR,\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\r\u0010\u0002\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R,\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0015\u0010\u0002\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006."}, d2 = {"Lcom/okta/webauthenticationui/DefaultRedirectCoordinator;", "Lcom/okta/webauthenticationui/RedirectCoordinator;", "()V", "initializationContinuation", "Lkotlin/coroutines/Continuation;", "Lcom/okta/webauthenticationui/RedirectInitializationResult;", "initializer", "Lkotlin/Function1;", "", "Lkotlin/jvm/functions/Function1;", "initializerContinuationListeningCallback", "Lkotlin/Function0;", "", "getInitializerContinuationListeningCallback$annotations", "getInitializerContinuationListeningCallback", "()Lkotlin/jvm/functions/Function0;", "setInitializerContinuationListeningCallback", "(Lkotlin/jvm/functions/Function0;)V", "redirectContinuation", "Lcom/okta/webauthenticationui/RedirectResult;", "redirectContinuationListeningCallback", "getRedirectContinuationListeningCallback$annotations", "getRedirectContinuationListeningCallback", "setRedirectContinuationListeningCallback", "webAuthenticationProvider", "Lcom/okta/webauthenticationui/WebAuthenticationProvider;", "emit", "uri", "Landroid/net/Uri;", "emitError", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "initialize", "T", "context", "Landroid/content/Context;", "(Lcom/okta/webauthenticationui/WebAuthenticationProvider;Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchWebAuthenticationProvider", "", ImagesContract.URL, "Lokhttp3/HttpUrl;", "listenForResult", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reset", "runInitializationFunction", "web-authentication-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultRedirectCoordinator implements RedirectCoordinator {
    private volatile Continuation<? super RedirectInitializationResult<?>> initializationContinuation;
    private volatile Function1<? super Continuation<? super RedirectInitializationResult<?>>, ? extends Object> initializer;
    private Function0<Unit> initializerContinuationListeningCallback;
    private volatile Continuation<? super RedirectResult> redirectContinuation;
    private Function0<Unit> redirectContinuationListeningCallback;
    private volatile WebAuthenticationProvider webAuthenticationProvider;

    /* JADX INFO: renamed from: com.okta.webauthenticationui.DefaultRedirectCoordinator$runInitializationFunction$1, reason: invalid class name */
    /* JADX INFO: compiled from: RedirectCoordinator.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.webauthenticationui.DefaultRedirectCoordinator", f = "RedirectCoordinator.kt", i = {0}, l = {75}, m = "runInitializationFunction", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultRedirectCoordinator.this.runInitializationFunction(this);
        }
    }

    public static /* synthetic */ void getInitializerContinuationListeningCallback$annotations() {
    }

    public static /* synthetic */ void getRedirectContinuationListeningCallback$annotations() {
    }

    public final Function0<Unit> getInitializerContinuationListeningCallback() {
        return this.initializerContinuationListeningCallback;
    }

    public final void setInitializerContinuationListeningCallback(Function0<Unit> function0) {
        this.initializerContinuationListeningCallback = function0;
    }

    public final Function0<Unit> getRedirectContinuationListeningCallback() {
        return this.redirectContinuationListeningCallback;
    }

    public final void setRedirectContinuationListeningCallback(Function0<Unit> function0) {
        this.redirectContinuationListeningCallback = function0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.okta.webauthenticationui.RedirectCoordinator
    public Object runInitializationFunction(Continuation<? super RedirectInitializationResult<?>> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object objInvoke = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objInvoke);
            Function1<? super Continuation<? super RedirectInitializationResult<?>>, ? extends Object> function1 = this.initializer;
            if (function1 == null) {
                return new RedirectInitializationResult.Error(new IllegalStateException("No initializer"));
            }
            this.initializer = null;
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            objInvoke = function1.invoke(anonymousClass1);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (DefaultRedirectCoordinator) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objInvoke);
        }
        RedirectInitializationResult redirectInitializationResult = (RedirectInitializationResult) objInvoke;
        Continuation<? super RedirectInitializationResult<?>> continuation2 = this.initializationContinuation;
        this.initializationContinuation = null;
        if (continuation2 != null) {
            Result.Companion companion = Result.INSTANCE;
            continuation2.resumeWith(Result.m12054constructorimpl(redirectInitializationResult));
        }
        return redirectInitializationResult;
    }

    @Override // com.okta.webauthenticationui.RedirectCoordinator
    public boolean launchWebAuthenticationProvider(Context context, HttpUrl url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        WebAuthenticationProvider webAuthenticationProvider = this.webAuthenticationProvider;
        this.webAuthenticationProvider = null;
        if (webAuthenticationProvider != null) {
            Exception excLaunch = webAuthenticationProvider.launch(context, url);
            if (excLaunch == null) {
                return true;
            }
            emitError(excLaunch);
            return false;
        }
        emitError(new IllegalStateException("RedirectListener has not been initialized."));
        return false;
    }

    @Override // com.okta.webauthenticationui.RedirectCoordinator
    public void emitError(Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        RedirectResult.Error error = new RedirectResult.Error(exception);
        Continuation<? super RedirectResult> continuation = this.redirectContinuation;
        reset();
        if (continuation != null) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m12054constructorimpl(error));
        }
    }

    @Override // com.okta.webauthenticationui.RedirectCoordinator
    public void emit(Uri uri) {
        RedirectResult.Error error;
        if (uri != null) {
            error = new RedirectResult.Redirect(uri);
        } else {
            WebAuthenticationClient.FlowCancelledException flowCancelledException = new WebAuthenticationClient.FlowCancelledException();
            Continuation<? super RedirectInitializationResult<?>> continuation = this.initializationContinuation;
            if (continuation != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m12054constructorimpl(new RedirectInitializationResult.Error(flowCancelledException)));
            }
            error = new RedirectResult.Error(flowCancelledException);
        }
        Continuation<? super RedirectResult> continuation2 = this.redirectContinuation;
        reset();
        if (continuation2 != null) {
            Result.Companion companion2 = Result.INSTANCE;
            continuation2.resumeWith(Result.m12054constructorimpl(error));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reset() {
        this.initializationContinuation = null;
        this.initializerContinuationListeningCallback = null;
        this.initializer = null;
        this.redirectContinuation = null;
        this.redirectContinuationListeningCallback = null;
        this.webAuthenticationProvider = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.okta.webauthenticationui.RedirectCoordinator
    public <T> Object initialize(WebAuthenticationProvider webAuthenticationProvider, Context context, Function1<? super Continuation<? super RedirectInitializationResult<T>>, ? extends Object> function1, Continuation<? super RedirectInitializationResult<T>> continuation) {
        if (!JobKt.isActive(continuation.getContext())) {
            reset();
        }
        JobKt.ensureActive(continuation.getContext());
        this.webAuthenticationProvider = webAuthenticationProvider;
        this.initializer = function1;
        if ((context instanceof ComponentActivity) && !((ComponentActivity) context).getLifecycleRegistry().getState().isAtLeast(Lifecycle.State.STARTED)) {
            return new RedirectInitializationResult.Error(new IllegalStateException("Activity is not resumed."));
        }
        context.startActivity(ForegroundActivity.INSTANCE.createIntent(context));
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        cancellableContinuationImpl2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.okta.webauthenticationui.DefaultRedirectCoordinator$initialize$2$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                this.this$0.reset();
            }
        });
        this.initializationContinuation = cancellableContinuationImpl2;
        Function0<Unit> initializerContinuationListeningCallback = getInitializerContinuationListeningCallback();
        if (initializerContinuationListeningCallback != null) {
            initializerContinuationListeningCallback.invoke();
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @Override // com.okta.webauthenticationui.RedirectCoordinator
    public Object listenForResult(Continuation<? super RedirectResult> continuation) {
        if (!JobKt.isActive(continuation.getContext())) {
            reset();
        }
        JobKt.ensureActive(continuation.getContext());
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        cancellableContinuationImpl2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.okta.webauthenticationui.DefaultRedirectCoordinator$listenForResult$2$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                this.this$0.reset();
            }
        });
        this.redirectContinuation = cancellableContinuationImpl2;
        Function0<Unit> redirectContinuationListeningCallback = getRedirectContinuationListeningCallback();
        if (redirectContinuationListeningCallback != null) {
            redirectContinuationListeningCallback.invoke();
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
