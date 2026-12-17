package com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.cccis.framework.core.common.api.Tracer;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: SVGGraphicsWebView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/SVGWebViewClient;", "Landroid/webkit/WebViewClient;", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/SVGModel;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/SVGModel;Lkotlinx/coroutines/CoroutineScope;)V", "onPageFinished", "", Promotion.ACTION_VIEW, "Landroid/webkit/WebView;", ImagesContract.URL, "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class SVGWebViewClient extends WebViewClient {
    private final CoroutineScope scope;
    private final SVGModel viewModel;

    public SVGWebViewClient(SVGModel viewModel, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.viewModel = viewModel;
        this.scope = scope;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView view, String url) {
        super.onPageFinished(view, url);
        if (view != null) {
            view.evaluateJavascript(this.viewModel.getScriptContents(), new ValueCallback() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGWebViewClient$$ExternalSyntheticLambda0
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    SVGWebViewClient.onPageFinished$lambda$0(this.f$0, (String) obj);
                }
            });
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass2(view, null), 3, null);
    }

    static final void onPageFinished$lambda$0(SVGWebViewClient sVGWebViewClient, String str) {
        if (Intrinsics.areEqual(str, AbstractJsonLexerKt.NULL)) {
            return;
        }
        Intrinsics.checkNotNull(str);
        JavascriptLoadingError javascriptLoadingError = new JavascriptLoadingError(str, null, 2, null);
        sVGWebViewClient.viewModel.setLoadingState(WebViewLoadingState.LoadingError);
        Function1<Exception, Unit> onErrorLoading = sVGWebViewClient.viewModel.getOnErrorLoading();
        if (onErrorLoading != null) {
            onErrorLoading.invoke(javascriptLoadingError);
        }
        Tracer.traceError(javascriptLoadingError, "Error when evaluateJavascript at getSVGInteraction script", new Object[0]);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGWebViewClient$onPageFinished$2, reason: invalid class name */
    /* JADX INFO: compiled from: SVGGraphicsWebView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGWebViewClient$onPageFinished$2", f = "SVGGraphicsWebView.kt", i = {0}, l = {106}, m = "invokeSuspend", n = {"jsFunc"}, nl = {107}, s = {"L$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WebView $view;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(WebView webView, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$view = webView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SVGWebViewClient.this.new AnonymousClass2(this.$view, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0056  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            Exception e;
            Function1<Exception, Unit> onErrorLoading;
            String str2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    this.L$0 = "";
                    this.label = 1;
                    Object jsFunc = SVGWebViewClient.this.viewModel.getJsFunc(this);
                    if (jsFunc == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = "";
                    obj = jsFunc;
                } catch (CancellationException unused) {
                    str = "";
                    str2 = str;
                } catch (Exception e2) {
                    str = "";
                    e = e2;
                    SVGWebViewClient.this.viewModel.setLoadingState(WebViewLoadingState.LoadingError);
                    onErrorLoading = SVGWebViewClient.this.viewModel.getOnErrorLoading();
                    if (onErrorLoading != null) {
                        onErrorLoading.invoke(new JavascriptLoadingError("Failed to get JS Func", e));
                    }
                    str2 = str;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (CancellationException unused2) {
                    str2 = str;
                } catch (Exception e3) {
                    e = e3;
                    SVGWebViewClient.this.viewModel.setLoadingState(WebViewLoadingState.LoadingError);
                    onErrorLoading = SVGWebViewClient.this.viewModel.getOnErrorLoading();
                    if (onErrorLoading != null) {
                        onErrorLoading.invoke(new JavascriptLoadingError("Failed to get JS Func", e));
                    }
                    str2 = str;
                }
            }
            str2 = (String) obj;
            if (str2.length() > 0) {
                WebView webView = this.$view;
                if (webView != null) {
                    final SVGWebViewClient sVGWebViewClient = SVGWebViewClient.this;
                    webView.evaluateJavascript(str2, new ValueCallback() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGWebViewClient$onPageFinished$2$$ExternalSyntheticLambda0
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj2) {
                            SVGWebViewClient.AnonymousClass2.invokeSuspend$lambda$0(sVGWebViewClient, (String) obj2);
                        }
                    });
                }
                SVGWebViewClient.this.viewModel.highlightPaths();
            }
            return Unit.INSTANCE;
        }

        static final void invokeSuspend$lambda$0(SVGWebViewClient sVGWebViewClient, String str) {
            if (Intrinsics.areEqual(str, AbstractJsonLexerKt.NULL)) {
                return;
            }
            sVGWebViewClient.viewModel.setLoadingState(WebViewLoadingState.LoadingError);
            Function1<Exception, Unit> onErrorLoading = sVGWebViewClient.viewModel.getOnErrorLoading();
            if (onErrorLoading != null) {
                onErrorLoading.invoke(new JavascriptLoadingError("Error when evaluateJavascript at loadSVG script: " + str, null, 2, null));
            }
        }
    }
}
