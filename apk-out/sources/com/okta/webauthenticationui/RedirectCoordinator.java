package com.okta.webauthenticationui;

import android.content.Context;
import android.net.Uri;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: RedirectCoordinator.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0014\u0010\u0006\u001a\u00020\u00032\n\u0010\u0007\u001a\u00060\bj\u0002`\tH&JQ\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\u0004\b\u0000\u0010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\"\u0010\u0011\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\f0\u000b0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0014J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H&J\u0011\u0010\u0019\u001a\u00020\u001aH¦@ø\u0001\u0000¢\u0006\u0002\u0010\u001bJ\u0015\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u000bH¦@ø\u0001\u0000¢\u0006\u0002\u0010\u001b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, d2 = {"Lcom/okta/webauthenticationui/RedirectCoordinator;", "", "emit", "", "uri", "Landroid/net/Uri;", "emitError", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "initialize", "Lcom/okta/webauthenticationui/RedirectInitializationResult;", "T", "webAuthenticationProvider", "Lcom/okta/webauthenticationui/WebAuthenticationProvider;", "context", "Landroid/content/Context;", "initializer", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lcom/okta/webauthenticationui/WebAuthenticationProvider;Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchWebAuthenticationProvider", "", ImagesContract.URL, "Lokhttp3/HttpUrl;", "listenForResult", "Lcom/okta/webauthenticationui/RedirectResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runInitializationFunction", "web-authentication-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface RedirectCoordinator {
    void emit(Uri uri);

    void emitError(Exception exception);

    <T> Object initialize(WebAuthenticationProvider webAuthenticationProvider, Context context, Function1<? super Continuation<? super RedirectInitializationResult<T>>, ? extends Object> function1, Continuation<? super RedirectInitializationResult<T>> continuation);

    boolean launchWebAuthenticationProvider(Context context, HttpUrl url);

    Object listenForResult(Continuation<? super RedirectResult> continuation);

    Object runInitializationFunction(Continuation<? super RedirectInitializationResult<?>> continuation);
}
