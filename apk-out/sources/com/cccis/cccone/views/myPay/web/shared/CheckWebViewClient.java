package com.cccis.cccone.views.myPay.web.shared;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.webkit.ClientCertRequest;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.cccis.cccone.app.ui.pdf.PDFViewerActivityKt;
import com.cccis.cccone.tools.HashUtil;
import com.cccis.cccone.tools.HtmlUtil;
import com.cccis.cccone.views.myPay.web.checkIntro.MyPayCheckViewModel;
import com.cccis.cccone.views.myPay.web.checkIntro.MyPayCheckViewModelKt;
import com.cccis.cccone.views.repairMethods.WebViewCCCTimeoutError;
import com.cccis.cccone.views.repairMethods.WebViewCertificateError;
import com.cccis.cccone.views.repairMethods.WebViewHttpError;
import com.cccis.cccone.views.repairMethods.WebViewNetworkError;
import com.cccis.cccone.views.repairMethods.WebViewSslError;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.WebViewLoadingState;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.messaging.Constants;
import java.io.ByteArrayInputStream;
import java.security.NoSuchAlgorithmException;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CheckWebViewClient.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\u0010\u0006\u001a\u0012\u0012\b\u0012\u00060\bj\u0002`\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0014H\u0002J\u0010\u0010\u001c\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005J\b\u0010\u001e\u001a\u00020\nH\u0002J&\u0010\u001f\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00052\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u001c\u0010$\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005H\u0016J&\u0010%\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u001e\u0010*\u001a\u0004\u0018\u00010+2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u001c\u0010,\u001a\u00020\u00142\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J&\u0010-\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010.\u001a\u0004\u0018\u00010+H\u0016J&\u0010/\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u00100\u001a\u0004\u0018\u0001012\b\u0010(\u001a\u0004\u0018\u000102H\u0016J\u001c\u00103\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010&\u001a\u0004\u0018\u000104H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R!\u0010\u0006\u001a\u0012\u0012\b\u0012\u00060\bj\u0002`\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/cccis/cccone/views/myPay/web/shared/CheckWebViewClient;", "Landroid/webkit/WebViewClient;", "vm", "Lcom/cccis/cccone/views/myPay/web/checkIntro/MyPayCheckViewModel;", "blobDownloadScript", "", "onError", "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "<init>", "(Lcom/cccis/cccone/views/myPay/web/checkIntro/MyPayCheckViewModel;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getVm", "()Lcom/cccis/cccone/views/myPay/web/checkIntro/MyPayCheckViewModel;", "getBlobDownloadScript", "()Ljava/lang/String;", "getOnError", "()Lkotlin/jvm/functions/Function1;", "isPageLoaded", "", "timeoutInSec", "", "timer", "Ljava/util/Timer;", "isPageLoadError", "setPageLoadedFlag", "isLoaded", "startTimer", ImagesContract.URL, "stopTimer", "onPageStarted", Promotion.ACTION_VIEW, "Landroid/webkit/WebView;", "favicon", "Landroid/graphics/Bitmap;", "onPageFinished", "onReceivedError", "request", "Landroid/webkit/WebResourceRequest;", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Landroid/webkit/WebResourceError;", "shouldInterceptRequest", "Landroid/webkit/WebResourceResponse;", "shouldOverrideUrlLoading", "onReceivedHttpError", "errorResponse", "onReceivedSslError", "handler", "Landroid/webkit/SslErrorHandler;", "Landroid/net/http/SslError;", "onReceivedClientCertRequest", "Landroid/webkit/ClientCertRequest;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CheckWebViewClient extends WebViewClient {
    public static final int $stable = 8;
    private final String blobDownloadScript;
    private boolean isPageLoadError;
    private boolean isPageLoaded;
    private final Function1<Exception, Unit> onError;
    private final long timeoutInSec;
    private Timer timer;
    private final MyPayCheckViewModel vm;

    /* JADX WARN: Multi-variable type inference failed */
    public CheckWebViewClient(MyPayCheckViewModel vm, String blobDownloadScript, Function1<? super Exception, Unit> onError) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(blobDownloadScript, "blobDownloadScript");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.vm = vm;
        this.blobDownloadScript = blobDownloadScript;
        this.onError = onError;
        this.timeoutInSec = 30L;
    }

    public final MyPayCheckViewModel getVm() {
        return this.vm;
    }

    public final String getBlobDownloadScript() {
        return this.blobDownloadScript;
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
        TimerTask timerTask = new TimerTask() { // from class: com.cccis.cccone.views.myPay.web.shared.CheckWebViewClient$startTimer$timerTask$1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (!this.this$0.isPageLoaded) {
                    this.this$0.getVm().setLoadingState(WebViewLoadingState.LoadingError);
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

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView view, String url, Bitmap favicon) {
        super.onPageStarted(view, url, favicon);
        this.vm.setLoadingState(WebViewLoadingState.IsLoading);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView view, String url) {
        super.onPageFinished(view, url);
        if (view != null) {
            view.evaluateJavascript(this.blobDownloadScript, null);
        }
        if (this.isPageLoadError) {
            return;
        }
        setPageLoadedFlag(true);
        this.vm.setLoadingState(WebViewLoadingState.LoadingFinished);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
        this.vm.setLoadingState(WebViewLoadingState.LoadingError);
        stopTimer();
        super.onReceivedError(view, request, error);
        this.onError.invoke(new WebViewNetworkError(request, error, this.vm.isDeviceOffline()));
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
        Uri url;
        String string;
        if (request != null && (url = request.getUrl()) != null && (string = url.toString()) != null) {
            String pDFBase64 = HtmlUtil.INSTANCE.getPDFBase64(string);
            if (!request.isForMainFrame() && pDFBase64 != null) {
                StringBuilder sb = new StringBuilder("<html><head><style>\n.center {\n  display: flex;\n  justify-content: center;\n  align-items: center;\n  height: 100%;\n  border: none; \n  flex-direction: column; \n}\n");
                sb.append("</style></head><body><div style=\"text-align: center; width: 100%; height: 100%\"><div class=\"center\"><div style=\"color: #616161; font-size: 16px\">This device does not support rendering PDF content.  Tap the button below to launch the PDF in a separate window.</h4></div><div><button type=\"button\" style=\"margin-top: 20px; background-color: #039BE5; color: #FFFFFF; padding: 15px 30px 15px 30px; border: none; border-radius: 5px\" onclick=\"Android.launchPDFExternal('" + pDFBase64 + "');\">Display PDF</button></div></div></body></html>");
                byte[] bytes = sb.toString().getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                return new WebResourceResponse("text/html", "utf-8", new ByteArrayInputStream(bytes));
            }
        }
        return super.shouldInterceptRequest(view, request);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) throws NoSuchAlgorithmException {
        Uri url;
        String string = (request == null || (url = request.getUrl()) == null) ? null : url.toString();
        if (request != null && !request.isForMainFrame() && string != null && StringsKt.startsWith$default(string, MyPayCheckViewModelKt.PdfDataURL, false, 2, (Object) null)) {
            String strRemovePrefix = StringsKt.removePrefix(string, (CharSequence) MyPayCheckViewModelKt.PdfDataURL);
            String strGenerateMD5Hash = HashUtil.INSTANCE.generateMD5Hash(strRemovePrefix);
            if (this.vm.cachePDFFile(strRemovePrefix, strGenerateMD5Hash)) {
                Intrinsics.checkNotNull(view);
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                PDFViewerActivityKt.launchPDFViewer(strGenerateMD5Hash, "PDF", context);
                return false;
            }
        }
        return super.shouldOverrideUrlLoading(view, request);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
        if (request != null && !request.isForMainFrame()) {
            super.onReceivedHttpError(view, request, errorResponse);
            return;
        }
        this.isPageLoadError = true;
        this.vm.setLoadingState(WebViewLoadingState.LoadingError);
        stopTimer();
        super.onReceivedHttpError(view, request, errorResponse);
        this.onError.invoke(new WebViewHttpError(request, errorResponse));
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
        this.isPageLoadError = true;
        this.vm.setLoadingState(WebViewLoadingState.LoadingError);
        stopTimer();
        super.onReceivedSslError(view, handler, error);
        this.onError.invoke(new WebViewSslError(handler, error));
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedClientCertRequest(WebView view, ClientCertRequest request) {
        this.isPageLoadError = true;
        this.vm.setLoadingState(WebViewLoadingState.LoadingError);
        stopTimer();
        super.onReceivedClientCertRequest(view, request);
        this.onError.invoke(new WebViewCertificateError(request));
    }
}
