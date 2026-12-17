package com.cccis.cccone.views.repairMethods;

import android.content.Context;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintManager;
import android.webkit.WebView;
import com.cccis.framework.core.common.api.Tracer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebViewPrintManager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/repairMethods/WebViewPrintManager;", "", "webView", "Landroid/webkit/WebView;", "<init>", "(Landroid/webkit/WebView;)V", "createWebPrintJob", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WebViewPrintManager {
    public static final int $stable = 8;
    private final WebView webView;

    public WebViewPrintManager(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.webView = webView;
    }

    public final void createWebPrintJob() {
        Context context = this.webView.getContext();
        Object systemService = context != null ? context.getSystemService("print") : null;
        PrintManager printManager = systemService instanceof PrintManager ? (PrintManager) systemService : null;
        if (printManager != null) {
            try {
                PrintDocumentAdapter printDocumentAdapterCreatePrintDocumentAdapter = this.webView.createPrintDocumentAdapter("Repair Methods Document");
                Intrinsics.checkNotNullExpressionValue(printDocumentAdapterCreatePrintDocumentAdapter, "createPrintDocumentAdapter(...)");
                Intrinsics.checkNotNull(printManager.print("Repair Methods Document", printDocumentAdapterCreatePrintDocumentAdapter, new PrintAttributes.Builder().build()));
            } catch (Exception e) {
                Tracer.traceError(e, "Failed to print repair methods page.", new Object[0]);
                Unit unit = Unit.INSTANCE;
            }
        }
    }
}
