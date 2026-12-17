package com.cccis.cccone.views.kpi;

import android.content.Context;
import android.view.LayoutInflater;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import com.cccis.cccone.databinding.KpiDashboardViewBinding;
import com.cccis.framework.core.common.api.Tracer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KPIDashboardView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u0011H\u0003R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/views/kpi/KPIDashboardView;", "Landroid/widget/LinearLayout;", "ctx", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "binding", "Lcom/cccis/cccone/databinding/KpiDashboardViewBinding;", "webView", "Landroid/webkit/WebView;", "getWebView", "()Landroid/webkit/WebView;", "progressBar", "Landroid/widget/ProgressBar;", "getProgressBar", "()Landroid/widget/ProgressBar;", "bindData", "", "viewModel", "Lcom/cccis/cccone/views/kpi/KPIDashboardViewModel;", "onInitComplete", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class KPIDashboardView extends LinearLayout {
    public static final int $stable = 8;
    private final KpiDashboardViewBinding binding;
    private final ProgressBar progressBar;
    private final WebView webView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KPIDashboardView(Context ctx) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        KpiDashboardViewBinding kpiDashboardViewBindingInflate = KpiDashboardViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(kpiDashboardViewBindingInflate, "inflate(...)");
        this.binding = kpiDashboardViewBindingInflate;
        WebView kpiWebView = kpiDashboardViewBindingInflate.kpiWebView;
        Intrinsics.checkNotNullExpressionValue(kpiWebView, "kpiWebView");
        this.webView = kpiWebView;
        ProgressBar kpiProgressBar = kpiDashboardViewBindingInflate.kpiProgressBar;
        Intrinsics.checkNotNullExpressionValue(kpiProgressBar, "kpiProgressBar");
        this.progressBar = kpiProgressBar;
        onInitComplete();
    }

    public final WebView getWebView() {
        return this.webView;
    }

    public final ProgressBar getProgressBar() {
        return this.progressBar;
    }

    public final void bindData(KPIDashboardViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.webView.loadUrl(viewModel.getDashboardUrl());
        Tracer.traceDebug("kpi dashboard loaded url:  %s", viewModel.getDashboardUrl());
    }

    private final void onInitComplete() {
        this.webView.getSettings().setJavaScriptEnabled(true);
    }
}
