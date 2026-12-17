package com.cccis.cccone.app.beamer;

import android.net.http.SslError;
import android.webkit.ClientCertRequest;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.cccis.cccone.views.repairMethods.WebViewCCCTimeoutError;
import com.cccis.cccone.views.repairMethods.WebViewCertificateError;
import com.cccis.cccone.views.repairMethods.WebViewHttpError;
import com.cccis.cccone.views.repairMethods.WebViewNetworkError;
import com.cccis.cccone.views.repairMethods.WebViewSslError;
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

/* JADX INFO: compiled from: BeamerFeedView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0016\u0010\u0007\u001a\u0012\u0012\b\u0012\u00060\tj\u0002`\n\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u0015H\u0002J\u0010\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005J\b\u0010\u001f\u001a\u00020\u000bH\u0002J\u0010\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\"H\u0002J\u001c\u0010#\u001a\u00020\u000b2\b\u0010$\u001a\u0004\u0018\u00010\"2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005H\u0016J&\u0010%\u001a\u00020\u000b2\b\u0010$\u001a\u0004\u0018\u00010\"2\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J&\u0010*\u001a\u00020\u000b2\b\u0010$\u001a\u0004\u0018\u00010\"2\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J&\u0010-\u001a\u00020\u000b2\b\u0010$\u001a\u0004\u0018\u00010\"2\b\u0010.\u001a\u0004\u0018\u00010/2\b\u0010(\u001a\u0004\u0018\u000100H\u0017J\u001c\u00101\u001a\u00020\u000b2\b\u0010$\u001a\u0004\u0018\u00010\"2\b\u0010&\u001a\u0004\u0018\u000102H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R!\u0010\u0007\u001a\u0012\u0012\b\u0012\u00060\tj\u0002`\n\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/cccis/cccone/app/beamer/BeamerWebViewClient;", "Landroid/webkit/WebViewClient;", "viewModel", "Lcom/cccis/cccone/app/beamer/BeamerFeedViewModel;", "customScript", "", "onLoadScript", "onError", "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "<init>", "(Lcom/cccis/cccone/app/beamer/BeamerFeedViewModel;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getOnLoadScript", "()Ljava/lang/String;", "setOnLoadScript", "(Ljava/lang/String;)V", "getOnError", "()Lkotlin/jvm/functions/Function1;", "isPageLoadError", "", "isPageLoaded", "timeoutInSec", "", "timer", "Ljava/util/Timer;", "setPageLoadedFlag", "isLoaded", "startTimer", ImagesContract.URL, "stopTimer", "loadCustomScript", "webView", "Landroid/webkit/WebView;", "onPageFinished", Promotion.ACTION_VIEW, "onReceivedError", "request", "Landroid/webkit/WebResourceRequest;", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Landroid/webkit/WebResourceError;", "onReceivedHttpError", "errorResponse", "Landroid/webkit/WebResourceResponse;", "onReceivedSslError", "handler", "Landroid/webkit/SslErrorHandler;", "Landroid/net/http/SslError;", "onReceivedClientCertRequest", "Landroid/webkit/ClientCertRequest;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class BeamerWebViewClient extends WebViewClient {
    private final String customScript;
    private boolean isPageLoadError;
    private boolean isPageLoaded;
    private final Function1<Exception, Unit> onError;
    private String onLoadScript;
    private final long timeoutInSec;
    private Timer timer;
    private final BeamerFeedViewModel viewModel;

    /* JADX WARN: Multi-variable type inference failed */
    public BeamerWebViewClient(BeamerFeedViewModel viewModel, String customScript, String str, Function1<? super Exception, Unit> onError) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(customScript, "customScript");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.viewModel = viewModel;
        this.customScript = customScript;
        this.onLoadScript = str;
        this.onError = onError;
        this.timeoutInSec = 20L;
    }

    public /* synthetic */ BeamerWebViewClient(BeamerFeedViewModel beamerFeedViewModel, String str, String str2, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(beamerFeedViewModel, str, (i & 4) != 0 ? null : str2, function1);
    }

    public final String getOnLoadScript() {
        return this.onLoadScript;
    }

    public final void setOnLoadScript(String str) {
        this.onLoadScript = str;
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
        TimerTask timerTask = new TimerTask() { // from class: com.cccis.cccone.app.beamer.BeamerWebViewClient$startTimer$timerTask$1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (!this.this$0.isPageLoaded) {
                    this.this$0.isPageLoadError = true;
                    this.this$0.viewModel.setLoadingState(BeamerLoadingState.LoadingError);
                    this.this$0.getOnError().invoke(new WebViewCCCTimeoutError(url, false, 2, null));
                    return;
                }
                cancel();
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

    private final void loadCustomScript(final WebView webView) {
        webView.evaluateJavascript(this.customScript, new ValueCallback() { // from class: com.cccis.cccone.app.beamer.BeamerWebViewClient$$ExternalSyntheticLambda0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                BeamerWebViewClient.loadCustomScript$lambda$0(this.f$0, webView, (String) obj);
            }
        });
    }

    static final void loadCustomScript$lambda$0(BeamerWebViewClient beamerWebViewClient, WebView webView, String str) {
        String str2 = beamerWebViewClient.onLoadScript;
        if (str2 != null) {
            webView.evaluateJavascript(str2, null);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView view, String url) {
        super.onPageFinished(view, url);
        if (this.isPageLoadError) {
            return;
        }
        setPageLoadedFlag(true);
        Intrinsics.checkNotNull(view);
        loadCustomScript(view);
        this.viewModel.setLoadingState(BeamerLoadingState.LoadingFinished);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
        this.isPageLoadError = true;
        stopTimer();
        this.viewModel.setLoadingState(BeamerLoadingState.LoadingError);
        super.onReceivedError(view, request, error);
        this.onError.invoke(new WebViewNetworkError(request, error, this.viewModel.isDeviceOffline()));
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
        this.isPageLoadError = true;
        stopTimer();
        this.viewModel.setLoadingState(BeamerLoadingState.LoadingError);
        super.onReceivedHttpError(view, request, errorResponse);
        this.onError.invoke(new WebViewHttpError(request, errorResponse));
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
        this.isPageLoadError = true;
        stopTimer();
        this.viewModel.setLoadingState(BeamerLoadingState.LoadingError);
        this.onError.invoke(new WebViewSslError(handler, error));
        super.onReceivedSslError(view, handler, error);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedClientCertRequest(WebView view, ClientCertRequest request) {
        this.isPageLoadError = true;
        stopTimer();
        this.viewModel.setLoadingState(BeamerLoadingState.LoadingError);
        super.onReceivedClientCertRequest(view, request);
        this.onError.invoke(new WebViewCertificateError(request));
    }
}
