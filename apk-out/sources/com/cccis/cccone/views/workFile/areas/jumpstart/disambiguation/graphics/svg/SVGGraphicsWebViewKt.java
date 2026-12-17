package com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg;

import android.content.Context;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import com.cccis.framework.core.common.api.Tracer;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: SVGGraphicsWebView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a5\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0016\u0010\u0006\u001a\u0012\u0012\b\u0012\u00060\bj\u0002`\t\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"SVGGraphicsWebView", "", ImagesContract.URL, "", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/SVGModel;", "onError", "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "(Ljava/lang/String;Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/SVGModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SVGGraphicsWebViewKt {
    static final Unit SVGGraphicsWebView$lambda$3(String str, SVGModel sVGModel, Function1 function1, int i, Composer composer, int i2) {
        SVGGraphicsWebView(str, sVGModel, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SVGGraphicsWebView(final String url, final SVGModel viewModel, final Function1<? super Exception, Unit> onError, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Composer composerStartRestartGroup = composer.startRestartGroup(88593800);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(SVGGraphicsWebView)N(url,viewModel,onError)29@1065L24,31@1117L1525,70@2656L44,72@2712L109,31@1095L1762:SVGGraphicsWebView.kt#52twlf");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(url) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(viewModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onError) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(88593800, i2, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGGraphicsWebView (SVGGraphicsWebView.kt:28)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -760697123, "CC(remember):SVGGraphicsWebView.kt#9igjgp");
            boolean zChangedInstance = ((i2 & 896) == 256) | composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changedInstance(coroutineScope);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGGraphicsWebViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SVGGraphicsWebViewKt.SVGGraphicsWebView$lambda$0$0(viewModel, coroutineScope, onError, (Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function1 function1 = (Function1) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -760649356, "CC(remember):SVGGraphicsWebView.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGGraphicsWebViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SVGGraphicsWebViewKt.SVGGraphicsWebView$lambda$1$0((SVGWebView) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            Function1 function2 = (Function1) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -760647499, "CC(remember):SVGGraphicsWebView.kt#9igjgp");
            boolean z = (i2 & 14) == 4;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGGraphicsWebViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SVGGraphicsWebViewKt.SVGGraphicsWebView$lambda$2$0(url, (SVGWebView) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            AndroidView_androidKt.AndroidView(function1, modifierFillMaxSize$default, null, function2, (Function1) objRememberedValue4, composerStartRestartGroup, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGGraphicsWebViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SVGGraphicsWebViewKt.SVGGraphicsWebView$lambda$3(url, viewModel, onError, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SVGWebView SVGGraphicsWebView$lambda$0$0(final SVGModel sVGModel, CoroutineScope coroutineScope, final Function1 function1, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final SVGWebView sVGWebView = new SVGWebView(it);
        sVGWebView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        sVGWebView.getSettings().setDomStorageEnabled(true);
        sVGWebView.getSettings().setSupportZoom(true);
        sVGWebView.getSettings().setBuiltInZoomControls(true);
        sVGWebView.getSettings().setDisplayZoomControls(false);
        sVGWebView.getSettings().setJavaScriptEnabled(true);
        sVGWebView.addJavascriptInterface(sVGModel, "Android");
        sVGWebView.setWebChromeClient(new WebChromeClient());
        sVGWebView.setWebViewClient(new SVGWebViewClient(sVGModel, coroutineScope));
        sVGModel.setOnTapPath(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGGraphicsWebViewKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SVGGraphicsWebViewKt.SVGGraphicsWebView$lambda$0$0$0$0(sVGWebView, sVGModel, function1, (String) obj);
            }
        });
        sVGModel.setOnErrorLoading(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGGraphicsWebViewKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SVGGraphicsWebViewKt.SVGGraphicsWebView$lambda$0$0$0$1(function1, (Exception) obj);
            }
        });
        sVGModel.setOnReloadPage(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGGraphicsWebViewKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SVGGraphicsWebViewKt.SVGGraphicsWebView$lambda$0$0$0$2(sVGWebView, (String) obj);
            }
        });
        return sVGWebView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SVGGraphicsWebView$lambda$0$0$0$0(final SVGWebView sVGWebView, final SVGModel sVGModel, final Function1 function1, final String script) {
        Intrinsics.checkNotNullParameter(script, "script");
        sVGWebView.post(new Runnable() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGGraphicsWebViewKt$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SVGGraphicsWebViewKt.SVGGraphicsWebView$lambda$0$0$0$0$0(sVGWebView, script, sVGModel, function1);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SVGGraphicsWebView$lambda$0$0$0$0$0(SVGWebView sVGWebView, String str, final SVGModel sVGModel, final Function1 function1) {
        sVGWebView.evaluateJavascript(str, new ValueCallback() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGGraphicsWebViewKt$$ExternalSyntheticLambda5
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                SVGGraphicsWebViewKt.SVGGraphicsWebView$lambda$0$0$0$0$0$0(sVGModel, function1, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SVGGraphicsWebView$lambda$0$0$0$0$0$0(SVGModel sVGModel, Function1 function1, String str) {
        if (Intrinsics.areEqual(str, AbstractJsonLexerKt.NULL)) {
            sVGModel.setLoadingState(WebViewLoadingState.LoadingFinished);
            return;
        }
        Intrinsics.checkNotNull(str);
        JavascriptLoadingError javascriptLoadingError = new JavascriptLoadingError(str, null, 2, null);
        sVGModel.setLoadingState(WebViewLoadingState.LoadingError);
        function1.invoke(javascriptLoadingError);
        Tracer.traceError(javascriptLoadingError, "Error when evaluateJavascript at drawColor script", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SVGGraphicsWebView$lambda$0$0$0$1(Function1 function1, Exception err) {
        Intrinsics.checkNotNullParameter(err, "err");
        function1.invoke(err);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SVGGraphicsWebView$lambda$0$0$0$2(SVGWebView sVGWebView, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        sVGWebView.loadUrl(url);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SVGGraphicsWebView$lambda$1$0(SVGWebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        webView.destroy();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SVGGraphicsWebView$lambda$2$0(String str, SVGWebView wView) {
        Intrinsics.checkNotNullParameter(wView, "wView");
        if (!Intrinsics.areEqual(wView.getUrl(), str) && str.length() > 0) {
            wView.loadUrl(str);
        }
        return Unit.INSTANCE;
    }
}
