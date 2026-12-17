package com.cccis.cccone.views.myPay.web.shared;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import com.cccis.cccone.views.myPay.web.checkIntro.MyPayCheckViewModel;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.google.android.gms.common.internal.ImagesContract;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: MyPayWebVew.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001ac\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032$\u0010\u0007\u001a \b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b2\u0016\u0010\f\u001a\u0012\u0012\b\u0012\u00060\u000ej\u0002`\u000f\u0012\u0004\u0012\u00020\u00010\rH\u0007¢\u0006\u0002\u0010\u0010\u001a&\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0082@¢\u0006\u0002\u0010\u0018¨\u0006\u0019"}, d2 = {"MyPayCheckWebView", "", ImagesContract.URL, "", "viewModel", "Lcom/cccis/cccone/views/myPay/web/checkIntro/MyPayCheckViewModel;", "blobDownloadScript", "onPromptForFolder", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "Landroid/net/Uri;", "", "onError", "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "(Ljava/lang/String;Lcom/cccis/cccone/views/myPay/web/checkIntro/MyPayCheckViewModel;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "savePDFFile", "", "uri", "pdfData", "", "context", "Landroid/content/Context;", "(Landroid/net/Uri;[BLandroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class MyPayWebVewKt {
    static final Unit MyPayCheckWebView$lambda$5(String str, MyPayCheckViewModel myPayCheckViewModel, String str2, Function2 function2, Function1 function1, int i, Composer composer, int i2) {
        MyPayCheckWebView(str, myPayCheckViewModel, str2, function2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MyPayCheckWebView(final String url, final MyPayCheckViewModel viewModel, final String blobDownloadScript, final Function2<? super String, ? super Continuation<? super Uri>, ? extends Object> onPromptForFolder, final Function1<? super Exception, Unit> onError, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(blobDownloadScript, "blobDownloadScript");
        Intrinsics.checkNotNullParameter(onPromptForFolder, "onPromptForFolder");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Composer composerStartRestartGroup = composer.startRestartGroup(-108153707);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(MyPayCheckWebView)N(url,viewModel,blobDownloadScript,onPromptForFolder,onError)48@1851L7,49@1882L48,50@1958L59,52@2045L3962,142@6021L44,144@6077L109,52@2023L4199:MyPayWebVew.kt#e2buem");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(url) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(viewModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(blobDownloadScript) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onPromptForFolder) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onError) ? 16384 : 8192;
        }
        int i3 = i2;
        if (composerStartRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-108153707, i3, -1, "com.cccis.cccone.views.myPay.web.shared.MyPayCheckWebView (MyPayWebVew.kt:46)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -856489083, "CC(remember):MyPayWebVew.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -856486640, "CC(remember):MyPayWebVew.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new WebViewDownloadListener(context, mutableState);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final WebViewDownloadListener webViewDownloadListener = (WebViewDownloadListener) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -856479953, "CC(remember):MyPayWebVew.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(viewModel) | ((i3 & 896) == 256) | ((57344 & i3) == 16384) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(onPromptForFolder) | composerStartRestartGroup.changedInstance(webViewDownloadListener);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                Function1 function1 = new Function1() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayWebVewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MyPayWebVewKt.MyPayCheckWebView$lambda$2$0(viewModel, blobDownloadScript, onError, mutableState, context, onPromptForFolder, webViewDownloadListener, (Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function1);
                objRememberedValue3 = function1;
            }
            Function1 function2 = (Function1) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -856356639, r9);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayWebVewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MyPayWebVewKt.MyPayCheckWebView$lambda$3$0((CheckWebView) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            Function1 function3 = (Function1) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -856354782, "CC(remember):MyPayWebVew.kt#9igjgp");
            boolean z = (i3 & 14) == 4;
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayWebVewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MyPayWebVewKt.MyPayCheckWebView$lambda$4$0(url, (CheckWebView) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            AndroidView_androidKt.AndroidView(function2, modifierFillMaxSize$default, null, function3, (Function1) objRememberedValue5, composerStartRestartGroup, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayWebVewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyPayWebVewKt.MyPayCheckWebView$lambda$5(url, viewModel, blobDownloadScript, onPromptForFolder, onError, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CheckWebView MyPayCheckWebView$lambda$2$0(MyPayCheckViewModel myPayCheckViewModel, String str, final Function1 function1, final MutableState mutableState, final Context context, final Function2 function2, final WebViewDownloadListener webViewDownloadListener, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final CheckWebView checkWebView = new CheckWebView(it);
        checkWebView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        checkWebView.getSettings().setDomStorageEnabled(true);
        checkWebView.getSettings().setJavaScriptEnabled(true);
        checkWebView.setWebChromeClient(new WebChromeClient());
        checkWebView.setWebViewClient(new CheckWebViewClient(myPayCheckViewModel, str, function1));
        myPayCheckViewModel.setOnErrorLoading(new Function1() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayWebVewKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPayWebVewKt.MyPayCheckWebView$lambda$2$0$0$0(function1, (Exception) obj);
            }
        });
        myPayCheckViewModel.setOnReloadPage(new Function1() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayWebVewKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPayWebVewKt.MyPayCheckWebView$lambda$2$0$0$1(checkWebView, (String) obj);
            }
        });
        checkWebView.addJavascriptInterface(new MyPayJavascriptBridge(mutableState, context, myPayCheckViewModel), "Android");
        checkWebView.setDownloadListener(new DownloadListener() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayWebVewKt$$ExternalSyntheticLambda6
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str2, String str3, String str4, String str5, long j) {
                MyPayWebVewKt.MyPayCheckWebView$lambda$2$0$0$2(function2, context, mutableState, checkWebView, webViewDownloadListener, str2, str3, str4, str5, j);
            }
        });
        return checkWebView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MyPayCheckWebView$lambda$2$0$0$0(Function1 function1, Exception err) {
        Intrinsics.checkNotNullParameter(err, "err");
        function1.invoke(err);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MyPayCheckWebView$lambda$2$0$0$1(CheckWebView checkWebView, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        checkWebView.loadUrl(url);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MyPayCheckWebView$lambda$2$0$0$2(Function2 function2, Context context, MutableState mutableState, CheckWebView checkWebView, WebViewDownloadListener webViewDownloadListener, String str, String str2, String str3, String str4, long j) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new MyPayWebVewKt$MyPayCheckWebView$1$1$1$3$1(str, str3, str4, function2, context, mutableState, checkWebView, webViewDownloadListener, str2, j, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MyPayCheckWebView$lambda$3$0(CheckWebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        webView.destroy();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MyPayCheckWebView$lambda$4$0(String str, CheckWebView wView) {
        Intrinsics.checkNotNullParameter(wView, "wView");
        if (!Intrinsics.areEqual(wView.getUrl(), str) && str.length() > 0) {
            wView.loadUrl(str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.web.shared.MyPayWebVewKt$savePDFFile$2, reason: invalid class name */
    /* JADX INFO: compiled from: MyPayWebVew.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.web.shared.MyPayWebVewKt$savePDFFile$2", f = "MyPayWebVew.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ byte[] $pdfData;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, Uri uri, byte[] bArr, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$uri = uri;
            this.$pdfData = bArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, this.$uri, this.$pdfData, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws FileNotFoundException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.$context.getContentResolver().openFileDescriptor(this.$uri, "w");
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                return Boxing.boxBoolean(false);
            }
            FileOutputStream fileOutputStream = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
            try {
                fileOutputStream.write(this.$pdfData);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStream, null);
                return Boxing.boxBoolean(true);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object savePDFFile(Uri uri, byte[] bArr, Context context, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(context, uri, bArr, null), continuation);
    }
}
