package com.cccis.cccone.views.repairMethods;

import android.content.Context;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.webkit.WebViewCompat;
import com.cccis.framework.core.common.api.Tracer;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RepairMethodsWebView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0017¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/views/repairMethods/CustomWebView;", "Landroid/webkit/WebView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "loadUrl", "", ImagesContract.URL, "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class CustomWebView extends WebView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomWebView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.webkit.WebView
    public void loadUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        super.loadUrl(url);
        try {
            WebViewClient webViewClient = WebViewCompat.getWebViewClient(this);
            Intrinsics.checkNotNullExpressionValue(webViewClient, "getWebViewClient(...)");
            ((CustomWebViewClient) webViewClient).startTimer(url);
        } catch (UnsupportedOperationException e) {
            Tracer.traceError(e, "Failed to start webview timeout timer.  Timeout errors will not be supported.", new Object[0]);
        }
    }
}
