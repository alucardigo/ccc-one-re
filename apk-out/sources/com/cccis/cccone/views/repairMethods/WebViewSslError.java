package com.cccis.cccone.views.repairMethods;

import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;

/* JADX INFO: compiled from: RepairMethodsWebView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/views/repairMethods/WebViewSslError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "handler", "Landroid/webkit/SslErrorHandler;", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Landroid/net/http/SslError;", "<init>", "(Landroid/webkit/SslErrorHandler;Landroid/net/http/SslError;)V", "getHandler", "()Landroid/webkit/SslErrorHandler;", "getError", "()Landroid/net/http/SslError;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WebViewSslError extends Exception {
    public static final int $stable = 8;
    private final SslError error;
    private final SslErrorHandler handler;

    public WebViewSslError(SslErrorHandler sslErrorHandler, SslError sslError) {
        this.handler = sslErrorHandler;
        this.error = sslError;
    }

    public final SslError getError() {
        return this.error;
    }

    public final SslErrorHandler getHandler() {
        return this.handler;
    }
}
