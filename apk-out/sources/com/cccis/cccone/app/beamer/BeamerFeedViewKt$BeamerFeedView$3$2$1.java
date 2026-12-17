package com.cccis.cccone.app.beamer;

import android.content.Context;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BeamerFeedView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class BeamerFeedViewKt$BeamerFeedView$3$2$1 implements Function1<Context, BeamerWebView> {
    final /* synthetic */ String $beamerScript;
    final /* synthetic */ BeamerWebModel $beamerWebModel;
    final /* synthetic */ BeamerFeedViewModel $model;
    final /* synthetic */ Function1<Exception, Unit> $onError;
    final /* synthetic */ String $onLoadScript;

    /* JADX WARN: Multi-variable type inference failed */
    BeamerFeedViewKt$BeamerFeedView$3$2$1(BeamerFeedViewModel beamerFeedViewModel, String str, String str2, Function1<? super Exception, Unit> function1, BeamerWebModel beamerWebModel) {
        this.$model = beamerFeedViewModel;
        this.$beamerScript = str;
        this.$onLoadScript = str2;
        this.$onError = function1;
        this.$beamerWebModel = beamerWebModel;
    }

    @Override // kotlin.jvm.functions.Function1
    public final BeamerWebView invoke(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BeamerWebView beamerWebView = new BeamerWebView(context);
        BeamerFeedViewModel beamerFeedViewModel = this.$model;
        String str = this.$beamerScript;
        String str2 = this.$onLoadScript;
        Function1<Exception, Unit> function1 = this.$onError;
        BeamerWebModel beamerWebModel = this.$beamerWebModel;
        try {
            beamerWebView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            beamerWebView.getSettings().setJavaScriptEnabled(true);
            beamerWebView.getSettings().setUseWideViewPort(true);
            beamerWebView.getSettings().setLoadWithOverviewMode(true);
            beamerWebView.setWebChromeClient(new WebChromeClient());
            beamerWebView.setWebViewClient(new BeamerWebViewClient(beamerFeedViewModel, str, str2, function1));
            beamerWebView.addJavascriptInterface(beamerWebModel, "Android");
            return beamerWebView;
        } catch (Throwable th) {
            Exception exc = th instanceof Exception ? th : null;
            if (exc != null) {
                function1.invoke(exc);
            }
            return beamerWebView;
        }
    }
}
