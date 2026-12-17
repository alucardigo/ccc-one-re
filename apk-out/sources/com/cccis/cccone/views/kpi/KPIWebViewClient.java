package com.cccis.cccone.views.kpi;

import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.webkit.ClientCertRequest;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.cccis.cccone.views.repairMethods.WebViewCertificateError;
import com.cccis.framework.core.android.net.CCCNetworkException;
import com.cccis.framework.core.common.exceptions.CCCUnauthorizedException;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KPIWebViewClient.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0016\u0010\u0005\u001a\u0012\u0012\b\u0012\u00060\u0007j\u0002`\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\"\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J&\u0010\u0019\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J&\u0010\u001c\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001fH\u0016J\u001c\u0010 \u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010!H\u0016J\u0018\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u0012\u0012\b\u0012\u00060\u0007j\u0002`\b\u0012\u0004\u0012\u00020\u00040\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/cccis/cccone/views/kpi/KPIWebViewClient;", "Landroid/webkit/WebViewClient;", "onPageLoaded", "Lkotlin/Function0;", "", "onError", "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "isPageLoadError", "", "isPageLoaded", "shouldOverrideUrlLoading", Promotion.ACTION_VIEW, "Landroid/webkit/WebView;", ImagesContract.URL, "", "onReceivedHttpError", "webView", "request", "Landroid/webkit/WebResourceRequest;", "errorResponse", "Landroid/webkit/WebResourceResponse;", "onReceivedError", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Landroid/webkit/WebResourceError;", "onReceivedSslError", "handler", "Landroid/webkit/SslErrorHandler;", "Landroid/net/http/SslError;", "onReceivedClientCertRequest", "Landroid/webkit/ClientCertRequest;", "onPageFinished", "webview", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class KPIWebViewClient extends WebViewClient {
    public static final int $stable = 8;
    private boolean isPageLoadError;
    private boolean isPageLoaded;
    private final Function1<Exception, Unit> onError;
    private final Function0<Unit> onPageLoaded;

    /* JADX WARN: Multi-variable type inference failed */
    public KPIWebViewClient(Function0<Unit> onPageLoaded, Function1<? super Exception, Unit> onError) {
        Intrinsics.checkNotNullParameter(onPageLoaded, "onPageLoaded");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.onPageLoaded = onPageLoaded;
        this.onError = onError;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        if (Intrinsics.areEqual(uri.getHost(), "qa.www.cccone.com") || Intrinsics.areEqual(uri.getHost(), "www.cccone.com")) {
            return false;
        }
        view.getContext().startActivity(new Intent("android.intent.action.VIEW", uri));
        return true;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest request, WebResourceResponse errorResponse) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(request, "request");
        super.onReceivedHttpError(webView, request, errorResponse);
        if (request.isForMainFrame()) {
            if (errorResponse != null) {
                int statusCode = errorResponse.getStatusCode();
                Function1<Exception, Unit> function1 = this.onError;
                if (statusCode == 401) {
                    String reasonPhrase = errorResponse.getReasonPhrase();
                    Intrinsics.checkNotNullExpressionValue(reasonPhrase, "getReasonPhrase(...)");
                    function1.invoke(new CCCUnauthorizedException(reasonPhrase, 0, 2, null));
                    return;
                } else {
                    String reasonPhrase2 = errorResponse.getReasonPhrase();
                    Intrinsics.checkNotNullExpressionValue(reasonPhrase2, "getReasonPhrase(...)");
                    function1.invoke(new CCCNetworkException(reasonPhrase2));
                    return;
                }
            }
            this.onError.invoke(new CCCNetworkException("Http Error"));
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
        this.isPageLoadError = true;
        super.onReceivedError(view, request, error);
        this.onError.invoke(new CCCNetworkException("KPI Error"));
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
        this.isPageLoadError = true;
        this.onError.invoke(new CCCNetworkException("SSL Error code: " + (error != null ? Integer.valueOf(error.getPrimaryError()) : null)));
        super.onReceivedSslError(view, handler, error);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedClientCertRequest(WebView view, ClientCertRequest request) {
        this.isPageLoadError = true;
        this.onError.invoke(new WebViewCertificateError(request));
        super.onReceivedClientCertRequest(view, request);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webview, String url) {
        Intrinsics.checkNotNullParameter(webview, "webview");
        Intrinsics.checkNotNullParameter(url, "url");
        super.onPageFinished(webview, url);
        this.onPageLoaded.invoke();
    }
}
