package com.okta.webauthenticationui;

import android.content.Context;
import android.net.Uri;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: RedirectCoordinator.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0096\u0001J\u0015\u0010\u0007\u001a\u00020\u00042\n\u0010\b\u001a\u00060\tj\u0002`\nH\u0096\u0001JQ\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\r0\f\"\u0004\b\u0000\u0010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\r0\f0\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0013H\u0096Aø\u0001\u0000¢\u0006\u0002\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001aH\u0096\u0001J\u0011\u0010\u001b\u001a\u00020\u001cH\u0096Aø\u0001\u0000¢\u0006\u0002\u0010\u001dJ\u0015\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\fH\u0096Aø\u0001\u0000¢\u0006\u0002\u0010\u001d\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001f"}, d2 = {"Lcom/okta/webauthenticationui/SingletonRedirectCoordinator;", "Lcom/okta/webauthenticationui/RedirectCoordinator;", "()V", "emit", "", "uri", "Landroid/net/Uri;", "emitError", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "initialize", "Lcom/okta/webauthenticationui/RedirectInitializationResult;", "T", "webAuthenticationProvider", "Lcom/okta/webauthenticationui/WebAuthenticationProvider;", "context", "Landroid/content/Context;", "initializer", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Lcom/okta/webauthenticationui/WebAuthenticationProvider;Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchWebAuthenticationProvider", "", ImagesContract.URL, "Lokhttp3/HttpUrl;", "listenForResult", "Lcom/okta/webauthenticationui/RedirectResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runInitializationFunction", "web-authentication-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SingletonRedirectCoordinator implements RedirectCoordinator {
    public static final SingletonRedirectCoordinator INSTANCE = new SingletonRedirectCoordinator();
    private final /* synthetic */ DefaultRedirectCoordinator $$delegate_0 = new DefaultRedirectCoordinator();

    @Override // com.okta.webauthenticationui.RedirectCoordinator
    public void emit(Uri uri) {
        this.$$delegate_0.emit(uri);
    }

    @Override // com.okta.webauthenticationui.RedirectCoordinator
    public void emitError(Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.$$delegate_0.emitError(exception);
    }

    @Override // com.okta.webauthenticationui.RedirectCoordinator
    public <T> Object initialize(WebAuthenticationProvider webAuthenticationProvider, Context context, Function1<? super Continuation<? super RedirectInitializationResult<T>>, ? extends Object> function1, Continuation<? super RedirectInitializationResult<T>> continuation) {
        return this.$$delegate_0.initialize(webAuthenticationProvider, context, function1, continuation);
    }

    @Override // com.okta.webauthenticationui.RedirectCoordinator
    public boolean launchWebAuthenticationProvider(Context context, HttpUrl url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        return this.$$delegate_0.launchWebAuthenticationProvider(context, url);
    }

    @Override // com.okta.webauthenticationui.RedirectCoordinator
    public Object listenForResult(Continuation<? super RedirectResult> continuation) {
        return this.$$delegate_0.listenForResult(continuation);
    }

    @Override // com.okta.webauthenticationui.RedirectCoordinator
    public Object runInitializationFunction(Continuation<? super RedirectInitializationResult<?>> continuation) {
        return this.$$delegate_0.runInitializationFunction(continuation);
    }

    private SingletonRedirectCoordinator() {
    }
}
