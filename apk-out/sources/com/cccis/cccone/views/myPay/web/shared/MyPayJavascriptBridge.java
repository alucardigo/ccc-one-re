package com.cccis.cccone.views.myPay.web.shared;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.webkit.JavascriptInterface;
import android.webkit.URLUtil;
import androidx.compose.runtime.MutableState;
import com.cccis.cccone.app.ui.compose.Context_ExtKt;
import com.cccis.cccone.app.ui.pdf.PDFViewerActivity;
import com.cccis.cccone.app.ui.pdf.PDFViewerActivityKt;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.tools.HashUtil;
import com.cccis.cccone.views.myPay.web.checkIntro.MyPayCheckViewModel;
import com.cccis.cccone.views.myPay.web.checkIntro.MyPayCheckViewModelKt;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.ui.android.ApplicationDialog;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: MyPayJavascriptBridge.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J \u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u000eH\u0007J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0082@¢\u0006\u0002\u0010\u001aR\u0016\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/cccis/cccone/views/myPay/web/shared/MyPayJavascriptBridge;", "", "downloadState", "Landroidx/compose/runtime/MutableState;", "Lcom/cccis/cccone/views/myPay/web/shared/DownloadInfo;", "context", "Landroid/content/Context;", "vm", "Lcom/cccis/cccone/views/myPay/web/checkIntro/MyPayCheckViewModel;", "<init>", "(Landroidx/compose/runtime/MutableState;Landroid/content/Context;Lcom/cccis/cccone/views/myPay/web/checkIntro/MyPayCheckViewModel;)V", "launchPDFExternal", "", "pdfBase64", "", "launchPDFViewer", "guid", "proposedFileName", "onBlobDataReady", "base64Data", "saveFile", "", "uri", "Landroid/net/Uri;", "pdfData", "", "(Landroid/net/Uri;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyPayJavascriptBridge {
    public static final int $stable = 8;
    private final Context context;
    private final MutableState<DownloadInfo> downloadState;
    private final MyPayCheckViewModel vm;

    public MyPayJavascriptBridge(MutableState<DownloadInfo> downloadState, Context context, MyPayCheckViewModel vm) {
        Intrinsics.checkNotNullParameter(downloadState, "downloadState");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.downloadState = downloadState;
        this.context = context;
        this.vm = vm;
    }

    @JavascriptInterface
    public final void launchPDFExternal(String pdfBase64) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(pdfBase64, "pdfBase64");
        String strGenerateMD5Hash = HashUtil.INSTANCE.generateMD5Hash(pdfBase64);
        if (this.vm.cachePDFFile(pdfBase64, strGenerateMD5Hash)) {
            launchPDFViewer(strGenerateMD5Hash, "PDF", this.context);
        }
    }

    private final void launchPDFViewer(String guid, String proposedFileName, Context context) {
        Intent intent = new Intent(context, (Class<?>) PDFViewerActivity.class);
        intent.putExtra(PDFViewerActivityKt.PDFViewerSaveFileNameKey, proposedFileName);
        intent.putExtra(PDFViewerActivityKt.PDFViewerFileCacheKey, guid);
        context.startActivity(intent);
    }

    @JavascriptInterface
    public final void onBlobDataReady(String base64Data) {
        String uri;
        String contentDisposition;
        String mimeType;
        Intrinsics.checkNotNullParameter(base64Data, "base64Data");
        DownloadInfo value = this.downloadState.getValue();
        String str = "";
        if (value == null || (uri = value.getUri()) == null) {
            uri = "";
        }
        DownloadInfo value2 = this.downloadState.getValue();
        if (value2 == null || (contentDisposition = value2.getContentDisposition()) == null) {
            contentDisposition = "";
        }
        DownloadInfo value3 = this.downloadState.getValue();
        if (value3 != null && (mimeType = value3.getMimeType()) != null) {
            str = mimeType;
        }
        String strGuessFileName = URLUtil.guessFileName(uri, contentDisposition, str);
        String strRemovePrefix = StringsKt.removePrefix(base64Data, (CharSequence) MyPayCheckViewModelKt.PdfDataURL);
        Intrinsics.checkNotNull(strGuessFileName);
        if (strGuessFileName.length() > 0 && strRemovePrefix.length() > 0) {
            DownloadInfo value4 = this.downloadState.getValue();
            if ((value4 != null ? value4.getDestinationUri() : null) != null) {
                BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new AnonymousClass1(strRemovePrefix, null), 3, null);
                return;
            }
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new AnonymousClass2(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.web.shared.MyPayJavascriptBridge$onBlobDataReady$1, reason: invalid class name */
    /* JADX INFO: compiled from: MyPayJavascriptBridge.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.web.shared.MyPayJavascriptBridge$onBlobDataReady$1", f = "MyPayJavascriptBridge.kt", i = {}, l = {73, 78}, m = "invokeSuspend", n = {}, nl = {78, 81}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $pdfBase64;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$pdfBase64 = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MyPayJavascriptBridge.this.new AnonymousClass1(this.$pdfBase64, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0067, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.cccis.cccone.views.myPay.web.shared.MyPayJavascriptBridge.AnonymousClass1.C01231(r6.this$0, null), r6) == r0) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L1e
                goto L7d
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L1e
                goto L4e
            L1e:
                r7 = move-exception
                goto L6a
            L20:
                kotlin.ResultKt.throwOnFailure(r7)
                com.cccis.cccone.views.myPay.web.shared.MyPayJavascriptBridge r7 = com.cccis.cccone.views.myPay.web.shared.MyPayJavascriptBridge.this     // Catch: java.lang.Exception -> L1e
                androidx.compose.runtime.MutableState r1 = com.cccis.cccone.views.myPay.web.shared.MyPayJavascriptBridge.access$getDownloadState$p(r7)     // Catch: java.lang.Exception -> L1e
                java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Exception -> L1e
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Exception -> L1e
                com.cccis.cccone.views.myPay.web.shared.DownloadInfo r1 = (com.cccis.cccone.views.myPay.web.shared.DownloadInfo) r1     // Catch: java.lang.Exception -> L1e
                android.net.Uri r1 = r1.getDestinationUri()     // Catch: java.lang.Exception -> L1e
                java.lang.String r4 = r6.$pdfBase64     // Catch: java.lang.Exception -> L1e
                r5 = 0
                byte[] r4 = android.util.Base64.decode(r4, r5)     // Catch: java.lang.Exception -> L1e
                java.lang.String r5 = "decode(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)     // Catch: java.lang.Exception -> L1e
                r5 = r6
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5     // Catch: java.lang.Exception -> L1e
                r6.label = r3     // Catch: java.lang.Exception -> L1e
                java.lang.Object r7 = com.cccis.cccone.views.myPay.web.shared.MyPayJavascriptBridge.access$saveFile(r7, r1, r4, r5)     // Catch: java.lang.Exception -> L1e
                if (r7 != r0) goto L4e
                goto L69
            L4e:
                kotlinx.coroutines.MainCoroutineDispatcher r7 = kotlinx.coroutines.Dispatchers.getMain()     // Catch: java.lang.Exception -> L1e
                kotlin.coroutines.CoroutineContext r7 = (kotlin.coroutines.CoroutineContext) r7     // Catch: java.lang.Exception -> L1e
                com.cccis.cccone.views.myPay.web.shared.MyPayJavascriptBridge$onBlobDataReady$1$1 r1 = new com.cccis.cccone.views.myPay.web.shared.MyPayJavascriptBridge$onBlobDataReady$1$1     // Catch: java.lang.Exception -> L1e
                com.cccis.cccone.views.myPay.web.shared.MyPayJavascriptBridge r3 = com.cccis.cccone.views.myPay.web.shared.MyPayJavascriptBridge.this     // Catch: java.lang.Exception -> L1e
                r4 = 0
                r1.<init>(r3, r4)     // Catch: java.lang.Exception -> L1e
                kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1     // Catch: java.lang.Exception -> L1e
                r3 = r6
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3     // Catch: java.lang.Exception -> L1e
                r6.label = r2     // Catch: java.lang.Exception -> L1e
                java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r7, r1, r3)     // Catch: java.lang.Exception -> L1e
                if (r6 != r0) goto L7d
            L69:
                return r0
            L6a:
                com.cccis.cccone.views.myPay.web.shared.MyPayJavascriptBridge r6 = com.cccis.cccone.views.myPay.web.shared.MyPayJavascriptBridge.this
                android.content.Context r6 = com.cccis.cccone.views.myPay.web.shared.MyPayJavascriptBridge.access$getContext$p(r6)
                com.cccis.framework.ui.android.ApplicationDialog r6 = com.cccis.cccone.app.ui.compose.Context_ExtKt.appDialog(r6)
                if (r6 == 0) goto L7d
                java.lang.Throwable r7 = (java.lang.Throwable) r7
                java.lang.String r0 = "Failed to save file"
                r6.displayError(r7, r0)
            L7d:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.myPay.web.shared.MyPayJavascriptBridge.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.web.shared.MyPayJavascriptBridge$onBlobDataReady$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: MyPayJavascriptBridge.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.views.myPay.web.shared.MyPayJavascriptBridge$onBlobDataReady$1$1", f = "MyPayJavascriptBridge.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
        static final class C01231 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ MyPayJavascriptBridge this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01231(MyPayJavascriptBridge myPayJavascriptBridge, Continuation<? super C01231> continuation) {
                super(2, continuation);
                this.this$0 = myPayJavascriptBridge;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01231(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C01231) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                LoadingViewController loadingVC;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DownloadInfo downloadInfo = (DownloadInfo) this.this$0.downloadState.getValue();
                    if (downloadInfo == null || (loadingVC = downloadInfo.getLoadingVC()) == null) {
                        return null;
                    }
                    this.label = 1;
                    if (loadingVC.hideAsync(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.web.shared.MyPayJavascriptBridge$onBlobDataReady$2, reason: invalid class name */
    /* JADX INFO: compiled from: MyPayJavascriptBridge.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.web.shared.MyPayJavascriptBridge$onBlobDataReady$2", f = "MyPayJavascriptBridge.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, nl = {88}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MyPayJavascriptBridge.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LoadingViewController loadingVC;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DownloadInfo downloadInfo = (DownloadInfo) MyPayJavascriptBridge.this.downloadState.getValue();
                if (downloadInfo != null && (loadingVC = downloadInfo.getLoadingVC()) != null) {
                    this.label = 1;
                    if (loadingVC.hideAsync(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ApplicationDialog applicationDialogAppDialog = Context_ExtKt.appDialog(MyPayJavascriptBridge.this.context);
            if (applicationDialogAppDialog != null) {
                applicationDialogAppDialog.displayError(new CCCException("Invalid file data.  Download failed.", null, 2, null), "Unable to download file");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.web.shared.MyPayJavascriptBridge$saveFile$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MyPayJavascriptBridge.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.web.shared.MyPayJavascriptBridge$saveFile$2", f = "MyPayJavascriptBridge.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C11072 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ byte[] $pdfData;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11072(Uri uri, byte[] bArr, Continuation<? super C11072> continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$pdfData = bArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MyPayJavascriptBridge.this.new C11072(this.$uri, this.$pdfData, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C11072) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws FileNotFoundException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = MyPayJavascriptBridge.this.context.getContentResolver().openFileDescriptor(this.$uri, "w");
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
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object saveFile(Uri uri, byte[] bArr, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C11072(uri, bArr, null), continuation);
    }
}
