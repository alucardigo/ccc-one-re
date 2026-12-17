package com.cccis.cccone.views.repairMethods;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.ClientCertRequest;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.messaging.Constants;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RepairMethodsWebView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0016\u0010\n\u001a\u0012\u0012\b\u0012\u00060\u000bj\u0002`\f\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u0017H\u0002J\u0010\u0010\u001f\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010\u0005J\b\u0010!\u001a\u00020\tH\u0002J\u0010\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020$H\u0002J&\u0010%\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010$2\b\u0010 \u001a\u0004\u0018\u00010\u00052\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\u001c\u0010)\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010$2\b\u0010 \u001a\u0004\u0018\u00010\u0005H\u0016J&\u0010*\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010$2\b\u0010+\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J&\u0010/\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010$2\b\u0010+\u001a\u0004\u0018\u00010,2\b\u00100\u001a\u0004\u0018\u000101H\u0016J&\u00102\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010$2\b\u00103\u001a\u0004\u0018\u0001042\b\u0010-\u001a\u0004\u0018\u000105H\u0016J\u001c\u00106\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010$2\b\u0010+\u001a\u0004\u0018\u000107H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R!\u0010\n\u001a\u0012\u0012\b\u0012\u00060\u000bj\u0002`\f\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/cccis/cccone/views/repairMethods/CustomWebViewClient;", "Landroid/webkit/WebViewClient;", "viewModel", "Lcom/cccis/cccone/views/repairMethods/RepairMethodsViewModel;", "customScript", "", "onLoadScript", "onUrlChanged", "Lkotlin/Function1;", "", "onError", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Lcom/cccis/cccone/views/repairMethods/RepairMethodsViewModel;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getOnLoadScript", "()Ljava/lang/String;", "setOnLoadScript", "(Ljava/lang/String;)V", "getOnUrlChanged", "()Lkotlin/jvm/functions/Function1;", "getOnError", "isPageLoadError", "", "isPageLoaded", "timeoutInSec", "", "timer", "Ljava/util/Timer;", "setPageLoadedFlag", "isLoaded", "startTimer", ImagesContract.URL, "stopTimer", "loadCustomScript", "webView", "Landroid/webkit/WebView;", "onPageStarted", Promotion.ACTION_VIEW, "favicon", "Landroid/graphics/Bitmap;", "onPageFinished", "onReceivedError", "request", "Landroid/webkit/WebResourceRequest;", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Landroid/webkit/WebResourceError;", "onReceivedHttpError", "errorResponse", "Landroid/webkit/WebResourceResponse;", "onReceivedSslError", "handler", "Landroid/webkit/SslErrorHandler;", "Landroid/net/http/SslError;", "onReceivedClientCertRequest", "Landroid/webkit/ClientCertRequest;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class CustomWebViewClient extends WebViewClient {
    private final String customScript;
    private boolean isPageLoadError;
    private boolean isPageLoaded;
    private final Function1<Exception, Unit> onError;
    private String onLoadScript;
    private final Function1<String, Unit> onUrlChanged;
    private final long timeoutInSec;
    private Timer timer;
    private final RepairMethodsViewModel viewModel;

    /* JADX WARN: Multi-variable type inference failed */
    public CustomWebViewClient(RepairMethodsViewModel viewModel, String customScript, String str, Function1<? super String, Unit> function1, Function1<? super Exception, Unit> onError) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(customScript, "customScript");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.viewModel = viewModel;
        this.customScript = customScript;
        this.onLoadScript = str;
        this.onUrlChanged = function1;
        this.onError = onError;
        this.timeoutInSec = 20L;
    }

    public /* synthetic */ CustomWebViewClient(RepairMethodsViewModel repairMethodsViewModel, String str, String str2, Function1 function1, Function1 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(repairMethodsViewModel, str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : function1, function2);
    }

    public final String getOnLoadScript() {
        return this.onLoadScript;
    }

    public final void setOnLoadScript(String str) {
        this.onLoadScript = str;
    }

    public final Function1<String, Unit> getOnUrlChanged() {
        return this.onUrlChanged;
    }

    public final Function1<Exception, Unit> getOnError() {
        return this.onError;
    }

    private final void setPageLoadedFlag(boolean isLoaded) {
        this.isPageLoaded = isLoaded;
    }

    public final void startTimer(final String url) {
        stopTimer();
        setPageLoadedFlag(false);
        this.timer = new Timer();
        TimerTask timerTask = new TimerTask() { // from class: com.cccis.cccone.views.repairMethods.CustomWebViewClient$startTimer$timerTask$1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (!this.this$0.isPageLoaded) {
                    this.this$0.isPageLoadError = true;
                    this.this$0.getOnError().invoke(new WebViewCCCTimeoutError(url, false, 2, null));
                } else {
                    cancel();
                }
            }
        };
        Timer timer = this.timer;
        Intrinsics.checkNotNull(timer);
        timer.schedule(timerTask, this.timeoutInSec * 1000);
    }

    private final void stopTimer() {
        Timer timer = this.timer;
        if (timer != null) {
            Intrinsics.checkNotNull(timer);
            timer.cancel();
            this.timer = null;
        }
    }

    private final void loadCustomScript(WebView webView) {
        webView.evaluateJavascript(this.customScript, null);
        String str = this.onLoadScript;
        if (str != null) {
            webView.evaluateJavascript(str, null);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView view, String url, Bitmap favicon) {
        super.onPageStarted(view, url, favicon);
        this.isPageLoadError = false;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView view, String url) {
        Function1<String, Unit> function1;
        super.onPageFinished(view, url);
        if (this.isPageLoadError) {
            return;
        }
        setPageLoadedFlag(true);
        if (url != null && (function1 = this.onUrlChanged) != null) {
            function1.invoke(url);
        }
        Intrinsics.checkNotNull(view);
        loadCustomScript(view);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
        this.isPageLoadError = true;
        stopTimer();
        super.onReceivedError(view, request, error);
        this.onError.invoke(new WebViewNetworkError(request, error, this.viewModel.isDeviceOffline()));
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
        this.isPageLoadError = true;
        stopTimer();
        super.onReceivedHttpError(view, request, errorResponse);
        this.onError.invoke(new WebViewHttpError(request, errorResponse));
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
        this.isPageLoadError = true;
        stopTimer();
        super.onReceivedSslError(view, handler, error);
        this.onError.invoke(new WebViewSslError(handler, error));
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedClientCertRequest(WebView view, ClientCertRequest request) {
        this.isPageLoadError = true;
        stopTimer();
        super.onReceivedClientCertRequest(view, request);
        this.onError.invoke(new WebViewCertificateError(request));
    }
}
