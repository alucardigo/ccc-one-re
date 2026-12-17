package com.cccis.cccone.views.repairMethods;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import kotlin.Metadata;

/* JADX INFO: compiled from: RepairMethodsWebView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/views/repairMethods/WebViewHttpError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "request", "Landroid/webkit/WebResourceRequest;", "response", "Landroid/webkit/WebResourceResponse;", "<init>", "(Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceResponse;)V", "getRequest", "()Landroid/webkit/WebResourceRequest;", "getResponse", "()Landroid/webkit/WebResourceResponse;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WebViewHttpError extends Exception {
    public static final int $stable = 8;
    private final WebResourceRequest request;
    private final WebResourceResponse response;

    public WebViewHttpError(WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        this.request = webResourceRequest;
        this.response = webResourceResponse;
    }

    public final WebResourceRequest getRequest() {
        return this.request;
    }

    public final WebResourceResponse getResponse() {
        return this.response;
    }
}
