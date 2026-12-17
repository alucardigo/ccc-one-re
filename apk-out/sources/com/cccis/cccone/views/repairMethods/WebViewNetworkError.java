package com.cccis.cccone.views.repairMethods;

import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import com.cccis.framework.core.android.net.CCCNetworkException;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RepairMethodsWebView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/views/repairMethods/WebViewNetworkError;", "Lcom/cccis/framework/core/android/net/CCCNetworkException;", "request", "Landroid/webkit/WebResourceRequest;", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Landroid/webkit/WebResourceError;", "isOffline", "", "<init>", "(Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;Z)V", "getRequest", "()Landroid/webkit/WebResourceRequest;", "getError", "()Landroid/webkit/WebResourceError;", "()Z", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WebViewNetworkError extends CCCNetworkException {
    public static final int $stable = 8;
    private final WebResourceError error;
    private final boolean isOffline;
    private final WebResourceRequest request;

    public /* synthetic */ WebViewNetworkError(WebResourceRequest webResourceRequest, WebResourceError webResourceError, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(webResourceRequest, webResourceError, (i & 4) != 0 ? false : z);
    }

    public final WebResourceRequest getRequest() {
        return this.request;
    }

    public final WebResourceError getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: isOffline, reason: from getter */
    public final boolean getIsOffline() {
        return this.isOffline;
    }

    public WebViewNetworkError(WebResourceRequest webResourceRequest, WebResourceError webResourceError, boolean z) {
        super("Webview encountered a network error");
        this.request = webResourceRequest;
        this.error = webResourceError;
        this.isOffline = z;
    }
}
