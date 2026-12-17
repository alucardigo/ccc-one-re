package com.cccis.cccone.app.beamer;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BeamerFeedView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class BeamerFeedViewKt$BeamerFeedView$3$3$1 implements Function1<BeamerWebView, Unit> {
    public static final BeamerFeedViewKt$BeamerFeedView$3$3$1 INSTANCE = new BeamerFeedViewKt$BeamerFeedView$3$3$1();

    BeamerFeedViewKt$BeamerFeedView$3$3$1() {
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(BeamerWebView beamerWebView) {
        invoke2(beamerWebView);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(BeamerWebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        webView.destroy();
    }
}
