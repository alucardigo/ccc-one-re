package com.cccis.cccone.views.myPay.web.shared;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import android.webkit.URLUtil;
import androidx.compose.runtime.MutableState;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt;
import com.cccis.cccone.app.ui.compose.Context_ExtKt;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.tools.HashUtil;
import com.cccis.cccone.tools.HtmlUtil;
import com.cccis.framework.core.android.tools.FileUtil;
import com.cccis.framework.core.common.system.Guid;
import com.cccis.framework.ui.android.ApplicationDialog;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: MyPayWebVew.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.myPay.web.shared.MyPayWebVewKt$MyPayCheckWebView$1$1$1$3$1", f = "MyPayWebVew.kt", i = {0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5}, l = {81, 86, 113, 124, 125, 136}, m = "invokeSuspend", n = {"pdfBase64", "proposedFileName", "pdfBase64", "proposedFileName", "uri", "$i$a$-let-MyPayWebVewKt$MyPayCheckWebView$1$1$1$3$1$1", "shouldSaveFile", "pdfBase64", "proposedFileName", "uri", "loadingVC", "$i$a$-let-MyPayWebVewKt$MyPayCheckWebView$1$1$1$3$1$1", "shouldSaveFile", "pdfBase64", "proposedFileName", "uri", "pdfBuffer", "loadingVC", "$i$a$-let-MyPayWebVewKt$MyPayCheckWebView$1$1$1$3$1$1", "shouldSaveFile", "pdfBase64", "proposedFileName", "uri", "pdfBuffer", "loadingVC", "$i$a$-let-MyPayWebVewKt$MyPayCheckWebView$1$1$1$3$1$1", "shouldSaveFile", "pdfBase64", "proposedFileName", "uri", "loadingVC", "ex", "$i$a$-let-MyPayWebVewKt$MyPayCheckWebView$1$1$1$3$1$1", "shouldSaveFile"}, nl = {83, 93, 115, 125, 127, 137}, s = {"L$0", "L$1", "L$0", "L$1", "L$10", "I$0", "I$1", "L$0", "L$1", "L$10", "L$11", "I$0", "I$1", "L$0", "L$1", "L$3", "L$4", "L$5", "I$0", "I$1", "L$0", "L$1", "L$3", "L$4", "L$5", "I$0", "I$1", "L$0", "L$1", "L$3", "L$4", "L$5", "I$0", "I$1"}, v = 2)
final class MyPayWebVewKt$MyPayCheckWebView$1$1$1$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $contentDisposition;
    final /* synthetic */ long $contentLength;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<DownloadInfo> $downloadInfo;
    final /* synthetic */ WebViewDownloadListener $downloadListener;
    final /* synthetic */ String $mimeType;
    final /* synthetic */ Function2<String, Continuation<? super Uri>, Object> $onPromptForFolder;
    final /* synthetic */ CheckWebView $this_apply;
    final /* synthetic */ String $url;
    final /* synthetic */ String $userAgent;
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    MyPayWebVewKt$MyPayCheckWebView$1$1$1$3$1(String str, String str2, String str3, Function2<? super String, ? super Continuation<? super Uri>, ? extends Object> function2, Context context, MutableState<DownloadInfo> mutableState, CheckWebView checkWebView, WebViewDownloadListener webViewDownloadListener, String str4, long j, Continuation<? super MyPayWebVewKt$MyPayCheckWebView$1$1$1$3$1> continuation) {
        super(2, continuation);
        this.$url = str;
        this.$contentDisposition = str2;
        this.$mimeType = str3;
        this.$onPromptForFolder = function2;
        this.$context = context;
        this.$downloadInfo = mutableState;
        this.$this_apply = checkWebView;
        this.$downloadListener = webViewDownloadListener;
        this.$userAgent = str4;
        this.$contentLength = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MyPayWebVewKt$MyPayCheckWebView$1$1$1$3$1(this.$url, this.$contentDisposition, this.$mimeType, this.$onPromptForFolder, this.$context, this.$downloadInfo, this.$this_apply, this.$downloadListener, this.$userAgent, this.$contentLength, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MyPayWebVewKt$MyPayCheckWebView$1$1$1$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x019f  */
    /* JADX WARN: Code duplicated, block: B:34:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:36:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:39:0x0213  */
    /* JADX WARN: Code duplicated, block: B:41:0x0233  */
    /* JADX WARN: Code duplicated, block: B:44:0x0244  */
    /* JADX WARN: Code duplicated, block: B:45:0x0247  */
    /* JADX WARN: Code duplicated, block: B:47:0x0250  */
    /* JADX WARN: Code duplicated, block: B:50:0x0261  */
    /* JADX WARN: Code duplicated, block: B:54:0x0287  */
    /* JADX WARN: Code duplicated, block: B:57:0x0296  */
    /* JADX WARN: Code duplicated, block: B:59:0x0299  */
    /* JADX WARN: Code duplicated, block: B:62:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:66:0x0323 A[Catch: Exception -> 0x03b3, TryCatch #2 {Exception -> 0x03b3, blocks: (B:64:0x0318, B:66:0x0323, B:68:0x033e, B:78:0x03af), top: B:94:0x0318 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x033c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x033e A[Catch: Exception -> 0x03b3, TRY_LEAVE, TryCatch #2 {Exception -> 0x03b3, blocks: (B:64:0x0318, B:66:0x0323, B:68:0x033e, B:78:0x03af), top: B:94:0x0318 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x037e  */
    /* JADX WARN: Code duplicated, block: B:77:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:85:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:88:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:66:0x0323, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0083: MOVE (r9 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r1 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:14:0x0081 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0081: MOVE (r25 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:14:0x0081 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v26, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        int i;
        int i2;
        Object obj2;
        String str2;
        String str3;
        Uri uri;
        LoadingViewController loadingViewController;
        int i3;
        ?? r1;
        ApplicationDialog applicationDialogAppDialog;
        Object objInvoke;
        String str4;
        String str5;
        String strNewGuid;
        StringBuilder sb;
        Uri uri2;
        Context context;
        MutableState<DownloadInfo> mutableState;
        String str6;
        String str7;
        String str8;
        CheckWebView checkWebView;
        WebViewDownloadListener webViewDownloadListener;
        String str9;
        long j;
        String str10;
        String str11;
        CheckWebView checkWebView2;
        String str12;
        String str13;
        long j2;
        int i4;
        ApplicationDialog applicationDialogAppDialog2;
        int i5;
        Integer num;
        int i6;
        String str14;
        Object objDisplayNegativePositivePickerDialogAsync;
        Uri uri3;
        long j3;
        int i7;
        WebViewDownloadListener webViewDownloadListener2;
        Context context2;
        CheckWebView checkWebView3;
        String str15;
        String str16;
        int i8;
        int i9;
        LoadingViewController loadingViewControllerCreate;
        WebViewDownloadListener webViewDownloadListener3;
        long j4;
        String str17;
        CheckWebView checkWebView4;
        String str18;
        String str19;
        MutableState<DownloadInfo> mutableState2;
        LoadingViewController loadingViewController2;
        WebViewDownloadListener webViewDownloadListener4;
        String str20;
        Uri uri4;
        CheckWebView checkWebView5;
        WebViewDownloadListener webViewDownloadListener5;
        String str21;
        String str22;
        byte[] bArrDecode;
        ?? r6 = "getBlobUrlContents('";
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    HtmlUtil.Companion companion = HtmlUtil.INSTANCE;
                    String str23 = this.$url;
                    Intrinsics.checkNotNull(str23);
                    String pDFBase64 = companion.getPDFBase64(str23);
                    String strGuessFileName = URLUtil.guessFileName(this.$url, this.$contentDisposition, this.$mimeType);
                    if (strGuessFileName.length() > 256) {
                        if (pDFBase64 != null) {
                            strNewGuid = HashUtil.INSTANCE.generateMD5Hash(pDFBase64);
                            sb = new StringBuilder();
                        } else {
                            strNewGuid = Guid.newGuid();
                            sb = new StringBuilder();
                        }
                        sb.append(strNewGuid);
                        sb.append(".pdf");
                        strGuessFileName = sb.toString();
                    }
                    Function2<String, Continuation<? super Uri>, Object> function2 = this.$onPromptForFolder;
                    Intrinsics.checkNotNull(strGuessFileName);
                    this.L$0 = pDFBase64;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(strGuessFileName);
                    this.label = 1;
                    objInvoke = function2.invoke(strGuessFileName, this);
                    if (objInvoke != coroutine_suspended) {
                        str4 = pDFBase64;
                        str5 = strGuessFileName;
                        uri2 = (Uri) objInvoke;
                        if (uri2 != null) {
                            context = this.$context;
                            mutableState = this.$downloadInfo;
                            str6 = this.$url;
                            str7 = this.$contentDisposition;
                            str8 = this.$mimeType;
                            checkWebView = this.$this_apply;
                            webViewDownloadListener = this.$downloadListener;
                            str9 = this.$userAgent;
                            j = this.$contentLength;
                            str10 = str5;
                            str11 = "getBlobUrlContents('";
                            if (new File(uri2.getPath()).exists()) {
                                applicationDialogAppDialog2 = Context_ExtKt.appDialog(context);
                                if (applicationDialogAppDialog2 != null) {
                                    int i10 = R.string.fileExists;
                                    int i11 = R.string.overwriteFilePrompt;
                                    int i12 = com.cccis.framework.ui.R.string.cancel;
                                    int i13 = R.string.overwrite;
                                    this.L$0 = str4;
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(str10);
                                    this.L$2 = context;
                                    this.L$3 = mutableState;
                                    this.L$4 = str6;
                                    this.L$5 = str7;
                                    this.L$6 = str8;
                                    this.L$7 = checkWebView;
                                    this.L$8 = webViewDownloadListener;
                                    this.L$9 = str9;
                                    this.L$10 = uri2;
                                    this.J$0 = j;
                                    this.I$0 = 0;
                                    this.I$1 = 1;
                                    this.label = 2;
                                    objDisplayNegativePositivePickerDialogAsync = ApplicationDialog_AsyncKt.displayNegativePositivePickerDialogAsync(applicationDialogAppDialog2, i10, i11, i12, i13, this);
                                    if (objDisplayNegativePositivePickerDialogAsync != coroutine_suspended) {
                                        uri3 = uri2;
                                        j3 = j;
                                        i7 = 1;
                                        i6 = 0;
                                        webViewDownloadListener2 = webViewDownloadListener;
                                        context2 = context;
                                        checkWebView3 = checkWebView;
                                        str15 = str9;
                                        str16 = str10;
                                        String str24 = str16;
                                        num = (Integer) objDisplayNegativePositivePickerDialogAsync;
                                        checkWebView = checkWebView3;
                                        context = context2;
                                        str14 = str24;
                                        String str25 = str15;
                                        i5 = i7;
                                        webViewDownloadListener = webViewDownloadListener2;
                                        uri2 = uri3;
                                        j = j3;
                                        str9 = str25;
                                    }
                                } else {
                                    i5 = 1;
                                    num = null;
                                    i6 = 0;
                                    str14 = str10;
                                }
                                checkWebView5 = checkWebView;
                                if (num != null) {
                                    webViewDownloadListener5 = webViewDownloadListener;
                                } else {
                                    webViewDownloadListener5 = webViewDownloadListener;
                                    if (num.intValue() == -2) {
                                        String str26 = str8;
                                        str13 = str9;
                                        j2 = j;
                                        str12 = str26;
                                        checkWebView2 = checkWebView5;
                                        str10 = str14;
                                        i4 = i6;
                                        webViewDownloadListener = webViewDownloadListener5;
                                        i8 = 0;
                                    }
                                    if (i8 == 0) {
                                        return Unit.INSTANCE;
                                    }
                                    LoadingViewController.Companion companion2 = LoadingViewController.INSTANCE;
                                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                                    i9 = i4;
                                    loadingViewControllerCreate = companion2.create((Activity) context, "Downloading file...");
                                    loadingViewControllerCreate.show();
                                    this.L$0 = str4;
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(str10);
                                    this.L$2 = context;
                                    this.L$3 = mutableState;
                                    this.L$4 = str6;
                                    this.L$5 = str7;
                                    this.L$6 = str12;
                                    this.L$7 = checkWebView2;
                                    this.L$8 = webViewDownloadListener;
                                    this.L$9 = str13;
                                    this.L$10 = uri2;
                                    this.L$11 = loadingViewControllerCreate;
                                    this.J$0 = j2;
                                    this.I$0 = i9;
                                    i2 = i8;
                                    this.I$1 = i2;
                                    this.label = 3;
                                    webViewDownloadListener3 = webViewDownloadListener;
                                    obj2 = coroutine_suspended;
                                    if (DelayKt.delay(2000L, this) == obj2) {
                                        return obj2;
                                    }
                                    j4 = j2;
                                    str17 = str12;
                                    checkWebView4 = checkWebView2;
                                    i3 = i9;
                                    str18 = str4;
                                    r6 = context;
                                    str19 = str7;
                                    mutableState2 = mutableState;
                                    loadingViewController2 = loadingViewControllerCreate;
                                    webViewDownloadListener4 = webViewDownloadListener3;
                                    str3 = str10;
                                    str20 = str6;
                                    uri4 = uri2;
                                    str21 = str13;
                                    Intrinsics.checkNotNull(str20);
                                    Intrinsics.checkNotNull(str19);
                                    Intrinsics.checkNotNull(str17);
                                    str22 = str20;
                                    mutableState2.setValue(new DownloadInfo(str22, str19, str17, uri4, loadingViewController2));
                                    try {
                                        if (StringsKt.startsWith$default(str22, "blob:", false, 2, (Object) null)) {
                                            checkWebView4.evaluateJavascript(str11 + str22 + "')", null);
                                        } else if (str18 != null) {
                                            bArrDecode = Base64.decode(str18, 0);
                                            Intrinsics.checkNotNull(bArrDecode);
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(str18);
                                            this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                            this.L$2 = r6;
                                            this.L$3 = SpillingKt.nullOutSpilledVariable(uri4);
                                            this.L$4 = SpillingKt.nullOutSpilledVariable(bArrDecode);
                                            this.L$5 = loadingViewController2;
                                            this.L$6 = null;
                                            this.L$7 = null;
                                            this.L$8 = null;
                                            this.L$9 = null;
                                            this.L$10 = null;
                                            this.L$11 = null;
                                            this.I$0 = i3;
                                            this.I$1 = i2;
                                            this.label = 4;
                                            if (MyPayWebVewKt.savePDFFile(uri4, bArrDecode, r6, this) == obj2) {
                                                return obj2;
                                            }
                                            str2 = str18;
                                            uri = uri4;
                                            loadingViewController = loadingViewController2;
                                            r6 = r6;
                                            try {
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                                                this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                                this.L$2 = r6;
                                                this.L$3 = SpillingKt.nullOutSpilledVariable(uri);
                                                this.L$4 = SpillingKt.nullOutSpilledVariable(bArrDecode);
                                                this.L$5 = loadingViewController;
                                                this.I$0 = i3;
                                                this.I$1 = i2;
                                                this.label = 5;
                                                if (loadingViewController.hideAsync(this) == obj2) {
                                                    return obj2;
                                                }
                                            } catch (Exception e) {
                                                e = e;
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                                                this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                                this.L$2 = r6;
                                                this.L$3 = SpillingKt.nullOutSpilledVariable(uri);
                                                this.L$4 = SpillingKt.nullOutSpilledVariable(loadingViewController);
                                                this.L$5 = e;
                                                this.L$6 = null;
                                                this.L$7 = null;
                                                this.L$8 = null;
                                                this.L$9 = null;
                                                this.L$10 = null;
                                                this.L$11 = null;
                                                this.I$0 = i3;
                                                this.I$1 = i2;
                                                this.label = 6;
                                                if (loadingViewController.hideAsync(this) == obj2) {
                                                    return obj2;
                                                }
                                                r1 = r6;
                                                applicationDialogAppDialog = Context_ExtKt.appDialog(r1);
                                                if (applicationDialogAppDialog != null) {
                                                    applicationDialogAppDialog.displayError(e, "Failed to download file.");
                                                }
                                            }
                                        } else {
                                            webViewDownloadListener4.onDownloadStart(str22, str21, str19, str17, j4);
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        str2 = str18;
                                        uri = uri4;
                                        loadingViewController = loadingViewController2;
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                        this.L$2 = r6;
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(uri);
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(loadingViewController);
                                        this.L$5 = e;
                                        this.L$6 = null;
                                        this.L$7 = null;
                                        this.L$8 = null;
                                        this.L$9 = null;
                                        this.L$10 = null;
                                        this.L$11 = null;
                                        this.I$0 = i3;
                                        this.I$1 = i2;
                                        this.label = 6;
                                        if (loadingViewController.hideAsync(this) == obj2) {
                                            return obj2;
                                        }
                                        r1 = r6;
                                        applicationDialogAppDialog = Context_ExtKt.appDialog(r1);
                                        if (applicationDialogAppDialog != null) {
                                            applicationDialogAppDialog.displayError(e, "Failed to download file.");
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                                if (num != null && num.intValue() == -1) {
                                    FileUtil.deleteFile(uri2);
                                    String str27 = str8;
                                    str13 = str9;
                                    j2 = j;
                                    str12 = str27;
                                    checkWebView2 = checkWebView5;
                                    str10 = str14;
                                    i4 = i6;
                                    webViewDownloadListener = webViewDownloadListener5;
                                } else {
                                    int i14 = i5;
                                    checkWebView2 = checkWebView5;
                                    str10 = str14;
                                    i8 = i14;
                                    String str28 = str8;
                                    str13 = str9;
                                    j2 = j;
                                    str12 = str28;
                                    i4 = i6;
                                    webViewDownloadListener = webViewDownloadListener5;
                                }
                                if (i8 == 0) {
                                    return Unit.INSTANCE;
                                }
                                LoadingViewController.Companion companion3 = LoadingViewController.INSTANCE;
                                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                                i9 = i4;
                                loadingViewControllerCreate = companion3.create((Activity) context, "Downloading file...");
                                loadingViewControllerCreate.show();
                                this.L$0 = str4;
                                this.L$1 = SpillingKt.nullOutSpilledVariable(str10);
                                this.L$2 = context;
                                this.L$3 = mutableState;
                                this.L$4 = str6;
                                this.L$5 = str7;
                                this.L$6 = str12;
                                this.L$7 = checkWebView2;
                                this.L$8 = webViewDownloadListener;
                                this.L$9 = str13;
                                this.L$10 = uri2;
                                this.L$11 = loadingViewControllerCreate;
                                this.J$0 = j2;
                                this.I$0 = i9;
                                i2 = i8;
                                this.I$1 = i2;
                                this.label = 3;
                                webViewDownloadListener3 = webViewDownloadListener;
                                obj2 = coroutine_suspended;
                                if (DelayKt.delay(2000L, this) == obj2) {
                                    return obj2;
                                }
                                j4 = j2;
                                str17 = str12;
                                checkWebView4 = checkWebView2;
                                i3 = i9;
                                str18 = str4;
                                r6 = context;
                                str19 = str7;
                                mutableState2 = mutableState;
                                loadingViewController2 = loadingViewControllerCreate;
                                webViewDownloadListener4 = webViewDownloadListener3;
                                str3 = str10;
                                str20 = str6;
                                uri4 = uri2;
                                str21 = str13;
                                Intrinsics.checkNotNull(str20);
                                Intrinsics.checkNotNull(str19);
                                Intrinsics.checkNotNull(str17);
                                str22 = str20;
                                mutableState2.setValue(new DownloadInfo(str22, str19, str17, uri4, loadingViewController2));
                                if (StringsKt.startsWith$default(str22, "blob:", false, 2, (Object) null)) {
                                    checkWebView4.evaluateJavascript(str11 + str22 + "')", null);
                                } else if (str18 != null) {
                                    bArrDecode = Base64.decode(str18, 0);
                                    Intrinsics.checkNotNull(bArrDecode);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(str18);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                    this.L$2 = r6;
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(uri4);
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(bArrDecode);
                                    this.L$5 = loadingViewController2;
                                    this.L$6 = null;
                                    this.L$7 = null;
                                    this.L$8 = null;
                                    this.L$9 = null;
                                    this.L$10 = null;
                                    this.L$11 = null;
                                    this.I$0 = i3;
                                    this.I$1 = i2;
                                    this.label = 4;
                                    if (MyPayWebVewKt.savePDFFile(uri4, bArrDecode, r6, this) == obj2) {
                                        return obj2;
                                    }
                                    str2 = str18;
                                    uri = uri4;
                                    loadingViewController = loadingViewController2;
                                    r6 = r6;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                    this.L$2 = r6;
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(uri);
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(bArrDecode);
                                    this.L$5 = loadingViewController;
                                    this.I$0 = i3;
                                    this.I$1 = i2;
                                    this.label = 5;
                                    if (loadingViewController.hideAsync(this) == obj2) {
                                        return obj2;
                                    }
                                } else {
                                    webViewDownloadListener4.onDownloadStart(str22, str21, str19, str17, j4);
                                }
                            } else {
                                checkWebView2 = checkWebView;
                                str12 = str8;
                                str13 = str9;
                                j2 = j;
                                i4 = 0;
                            }
                            i8 = 1;
                            if (i8 == 0) {
                                return Unit.INSTANCE;
                            }
                            LoadingViewController.Companion companion4 = LoadingViewController.INSTANCE;
                            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                            i9 = i4;
                            loadingViewControllerCreate = companion4.create((Activity) context, "Downloading file...");
                            loadingViewControllerCreate.show();
                            this.L$0 = str4;
                            this.L$1 = SpillingKt.nullOutSpilledVariable(str10);
                            this.L$2 = context;
                            this.L$3 = mutableState;
                            this.L$4 = str6;
                            this.L$5 = str7;
                            this.L$6 = str12;
                            this.L$7 = checkWebView2;
                            this.L$8 = webViewDownloadListener;
                            this.L$9 = str13;
                            this.L$10 = uri2;
                            this.L$11 = loadingViewControllerCreate;
                            this.J$0 = j2;
                            this.I$0 = i9;
                            i2 = i8;
                            this.I$1 = i2;
                            this.label = 3;
                            webViewDownloadListener3 = webViewDownloadListener;
                            obj2 = coroutine_suspended;
                            if (DelayKt.delay(2000L, this) == obj2) {
                                return obj2;
                            }
                            j4 = j2;
                            str17 = str12;
                            checkWebView4 = checkWebView2;
                            i3 = i9;
                            str18 = str4;
                            r6 = context;
                            str19 = str7;
                            mutableState2 = mutableState;
                            loadingViewController2 = loadingViewControllerCreate;
                            webViewDownloadListener4 = webViewDownloadListener3;
                            str3 = str10;
                            str20 = str6;
                            uri4 = uri2;
                            str21 = str13;
                            Intrinsics.checkNotNull(str20);
                            Intrinsics.checkNotNull(str19);
                            Intrinsics.checkNotNull(str17);
                            str22 = str20;
                            mutableState2.setValue(new DownloadInfo(str22, str19, str17, uri4, loadingViewController2));
                            if (StringsKt.startsWith$default(str22, "blob:", false, 2, (Object) null)) {
                                checkWebView4.evaluateJavascript(str11 + str22 + "')", null);
                            } else if (str18 != null) {
                                bArrDecode = Base64.decode(str18, 0);
                                Intrinsics.checkNotNull(bArrDecode);
                                this.L$0 = SpillingKt.nullOutSpilledVariable(str18);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                this.L$2 = r6;
                                this.L$3 = SpillingKt.nullOutSpilledVariable(uri4);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(bArrDecode);
                                this.L$5 = loadingViewController2;
                                this.L$6 = null;
                                this.L$7 = null;
                                this.L$8 = null;
                                this.L$9 = null;
                                this.L$10 = null;
                                this.L$11 = null;
                                this.I$0 = i3;
                                this.I$1 = i2;
                                this.label = 4;
                                if (MyPayWebVewKt.savePDFFile(uri4, bArrDecode, r6, this) == obj2) {
                                    return obj2;
                                }
                                str2 = str18;
                                uri = uri4;
                                loadingViewController = loadingViewController2;
                                r6 = r6;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                this.L$2 = r6;
                                this.L$3 = SpillingKt.nullOutSpilledVariable(uri);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(bArrDecode);
                                this.L$5 = loadingViewController;
                                this.I$0 = i3;
                                this.I$1 = i2;
                                this.label = 5;
                                if (loadingViewController.hideAsync(this) == obj2) {
                                    return obj2;
                                }
                            } else {
                                webViewDownloadListener4.onDownloadStart(str22, str21, str19, str17, j4);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                case 1:
                    String str29 = (String) this.L$1;
                    String str30 = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objInvoke = obj;
                    str5 = str29;
                    str4 = str30;
                    uri2 = (Uri) objInvoke;
                    if (uri2 != null) {
                        context = this.$context;
                        mutableState = this.$downloadInfo;
                        str6 = this.$url;
                        str7 = this.$contentDisposition;
                        str8 = this.$mimeType;
                        checkWebView = this.$this_apply;
                        webViewDownloadListener = this.$downloadListener;
                        str9 = this.$userAgent;
                        j = this.$contentLength;
                        str10 = str5;
                        str11 = "getBlobUrlContents('";
                        if (new File(uri2.getPath()).exists()) {
                            applicationDialogAppDialog2 = Context_ExtKt.appDialog(context);
                            if (applicationDialogAppDialog2 != null) {
                                int i15 = R.string.fileExists;
                                int i16 = R.string.overwriteFilePrompt;
                                int i17 = com.cccis.framework.ui.R.string.cancel;
                                int i18 = R.string.overwrite;
                                this.L$0 = str4;
                                this.L$1 = SpillingKt.nullOutSpilledVariable(str10);
                                this.L$2 = context;
                                this.L$3 = mutableState;
                                this.L$4 = str6;
                                this.L$5 = str7;
                                this.L$6 = str8;
                                this.L$7 = checkWebView;
                                this.L$8 = webViewDownloadListener;
                                this.L$9 = str9;
                                this.L$10 = uri2;
                                this.J$0 = j;
                                this.I$0 = 0;
                                this.I$1 = 1;
                                this.label = 2;
                                objDisplayNegativePositivePickerDialogAsync = ApplicationDialog_AsyncKt.displayNegativePositivePickerDialogAsync(applicationDialogAppDialog2, i15, i16, i17, i18, this);
                                if (objDisplayNegativePositivePickerDialogAsync != coroutine_suspended) {
                                    uri3 = uri2;
                                    j3 = j;
                                    i7 = 1;
                                    i6 = 0;
                                    webViewDownloadListener2 = webViewDownloadListener;
                                    context2 = context;
                                    checkWebView3 = checkWebView;
                                    str15 = str9;
                                    str16 = str10;
                                    String str210 = str16;
                                    num = (Integer) objDisplayNegativePositivePickerDialogAsync;
                                    checkWebView = checkWebView3;
                                    context = context2;
                                    str14 = str210;
                                    String str211 = str15;
                                    i5 = i7;
                                    webViewDownloadListener = webViewDownloadListener2;
                                    uri2 = uri3;
                                    j = j3;
                                    str9 = str211;
                                }
                                return coroutine_suspended;
                            }
                            i5 = 1;
                            num = null;
                            i6 = 0;
                            str14 = str10;
                            checkWebView5 = checkWebView;
                            if (num != null) {
                                webViewDownloadListener5 = webViewDownloadListener;
                            } else {
                                webViewDownloadListener5 = webViewDownloadListener;
                                if (num.intValue() == -2) {
                                    String str212 = str8;
                                    str13 = str9;
                                    j2 = j;
                                    str12 = str212;
                                    checkWebView2 = checkWebView5;
                                    str10 = str14;
                                    i4 = i6;
                                    webViewDownloadListener = webViewDownloadListener5;
                                    i8 = 0;
                                }
                                if (i8 == 0) {
                                    return Unit.INSTANCE;
                                }
                                LoadingViewController.Companion companion5 = LoadingViewController.INSTANCE;
                                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                                i9 = i4;
                                loadingViewControllerCreate = companion5.create((Activity) context, "Downloading file...");
                                loadingViewControllerCreate.show();
                                this.L$0 = str4;
                                this.L$1 = SpillingKt.nullOutSpilledVariable(str10);
                                this.L$2 = context;
                                this.L$3 = mutableState;
                                this.L$4 = str6;
                                this.L$5 = str7;
                                this.L$6 = str12;
                                this.L$7 = checkWebView2;
                                this.L$8 = webViewDownloadListener;
                                this.L$9 = str13;
                                this.L$10 = uri2;
                                this.L$11 = loadingViewControllerCreate;
                                this.J$0 = j2;
                                this.I$0 = i9;
                                i2 = i8;
                                this.I$1 = i2;
                                this.label = 3;
                                webViewDownloadListener3 = webViewDownloadListener;
                                obj2 = coroutine_suspended;
                                if (DelayKt.delay(2000L, this) == obj2) {
                                    return obj2;
                                }
                                j4 = j2;
                                str17 = str12;
                                checkWebView4 = checkWebView2;
                                i3 = i9;
                                str18 = str4;
                                r6 = context;
                                str19 = str7;
                                mutableState2 = mutableState;
                                loadingViewController2 = loadingViewControllerCreate;
                                webViewDownloadListener4 = webViewDownloadListener3;
                                str3 = str10;
                                str20 = str6;
                                uri4 = uri2;
                                str21 = str13;
                                Intrinsics.checkNotNull(str20);
                                Intrinsics.checkNotNull(str19);
                                Intrinsics.checkNotNull(str17);
                                str22 = str20;
                                mutableState2.setValue(new DownloadInfo(str22, str19, str17, uri4, loadingViewController2));
                                if (StringsKt.startsWith$default(str22, "blob:", false, 2, (Object) null)) {
                                    checkWebView4.evaluateJavascript(str11 + str22 + "')", null);
                                } else if (str18 != null) {
                                    bArrDecode = Base64.decode(str18, 0);
                                    Intrinsics.checkNotNull(bArrDecode);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(str18);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                    this.L$2 = r6;
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(uri4);
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(bArrDecode);
                                    this.L$5 = loadingViewController2;
                                    this.L$6 = null;
                                    this.L$7 = null;
                                    this.L$8 = null;
                                    this.L$9 = null;
                                    this.L$10 = null;
                                    this.L$11 = null;
                                    this.I$0 = i3;
                                    this.I$1 = i2;
                                    this.label = 4;
                                    if (MyPayWebVewKt.savePDFFile(uri4, bArrDecode, r6, this) == obj2) {
                                        return obj2;
                                    }
                                    str2 = str18;
                                    uri = uri4;
                                    loadingViewController = loadingViewController2;
                                    r6 = r6;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                    this.L$2 = r6;
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(uri);
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(bArrDecode);
                                    this.L$5 = loadingViewController;
                                    this.I$0 = i3;
                                    this.I$1 = i2;
                                    this.label = 5;
                                    if (loadingViewController.hideAsync(this) == obj2) {
                                        return obj2;
                                    }
                                } else {
                                    webViewDownloadListener4.onDownloadStart(str22, str21, str19, str17, j4);
                                }
                            }
                            if (num != null) {
                                FileUtil.deleteFile(uri2);
                                String str213 = str8;
                                str13 = str9;
                                j2 = j;
                                str12 = str213;
                                checkWebView2 = checkWebView5;
                                str10 = str14;
                                i4 = i6;
                                webViewDownloadListener = webViewDownloadListener5;
                            }
                            int i19 = i5;
                            checkWebView2 = checkWebView5;
                            str10 = str14;
                            i8 = i19;
                            String str214 = str8;
                            str13 = str9;
                            j2 = j;
                            str12 = str214;
                            i4 = i6;
                            webViewDownloadListener = webViewDownloadListener5;
                            if (i8 == 0) {
                                return Unit.INSTANCE;
                            }
                            LoadingViewController.Companion companion6 = LoadingViewController.INSTANCE;
                            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                            i9 = i4;
                            loadingViewControllerCreate = companion6.create((Activity) context, "Downloading file...");
                            loadingViewControllerCreate.show();
                            this.L$0 = str4;
                            this.L$1 = SpillingKt.nullOutSpilledVariable(str10);
                            this.L$2 = context;
                            this.L$3 = mutableState;
                            this.L$4 = str6;
                            this.L$5 = str7;
                            this.L$6 = str12;
                            this.L$7 = checkWebView2;
                            this.L$8 = webViewDownloadListener;
                            this.L$9 = str13;
                            this.L$10 = uri2;
                            this.L$11 = loadingViewControllerCreate;
                            this.J$0 = j2;
                            this.I$0 = i9;
                            i2 = i8;
                            this.I$1 = i2;
                            this.label = 3;
                            webViewDownloadListener3 = webViewDownloadListener;
                            obj2 = coroutine_suspended;
                            if (DelayKt.delay(2000L, this) == obj2) {
                                return obj2;
                            }
                            j4 = j2;
                            str17 = str12;
                            checkWebView4 = checkWebView2;
                            i3 = i9;
                            str18 = str4;
                            r6 = context;
                            str19 = str7;
                            mutableState2 = mutableState;
                            loadingViewController2 = loadingViewControllerCreate;
                            webViewDownloadListener4 = webViewDownloadListener3;
                            str3 = str10;
                            str20 = str6;
                            uri4 = uri2;
                            str21 = str13;
                            Intrinsics.checkNotNull(str20);
                            Intrinsics.checkNotNull(str19);
                            Intrinsics.checkNotNull(str17);
                            str22 = str20;
                            mutableState2.setValue(new DownloadInfo(str22, str19, str17, uri4, loadingViewController2));
                            if (StringsKt.startsWith$default(str22, "blob:", false, 2, (Object) null)) {
                                checkWebView4.evaluateJavascript(str11 + str22 + "')", null);
                            } else if (str18 != null) {
                                bArrDecode = Base64.decode(str18, 0);
                                Intrinsics.checkNotNull(bArrDecode);
                                this.L$0 = SpillingKt.nullOutSpilledVariable(str18);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                this.L$2 = r6;
                                this.L$3 = SpillingKt.nullOutSpilledVariable(uri4);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(bArrDecode);
                                this.L$5 = loadingViewController2;
                                this.L$6 = null;
                                this.L$7 = null;
                                this.L$8 = null;
                                this.L$9 = null;
                                this.L$10 = null;
                                this.L$11 = null;
                                this.I$0 = i3;
                                this.I$1 = i2;
                                this.label = 4;
                                if (MyPayWebVewKt.savePDFFile(uri4, bArrDecode, r6, this) == obj2) {
                                    return obj2;
                                }
                                str2 = str18;
                                uri = uri4;
                                loadingViewController = loadingViewController2;
                                r6 = r6;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                this.L$2 = r6;
                                this.L$3 = SpillingKt.nullOutSpilledVariable(uri);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(bArrDecode);
                                this.L$5 = loadingViewController;
                                this.I$0 = i3;
                                this.I$1 = i2;
                                this.label = 5;
                                if (loadingViewController.hideAsync(this) == obj2) {
                                    return obj2;
                                }
                            } else {
                                webViewDownloadListener4.onDownloadStart(str22, str21, str19, str17, j4);
                            }
                        } else {
                            checkWebView2 = checkWebView;
                            str12 = str8;
                            str13 = str9;
                            j2 = j;
                            i4 = 0;
                        }
                        i8 = 1;
                        if (i8 == 0) {
                            return Unit.INSTANCE;
                        }
                        LoadingViewController.Companion companion7 = LoadingViewController.INSTANCE;
                        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                        i9 = i4;
                        loadingViewControllerCreate = companion7.create((Activity) context, "Downloading file...");
                        loadingViewControllerCreate.show();
                        this.L$0 = str4;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(str10);
                        this.L$2 = context;
                        this.L$3 = mutableState;
                        this.L$4 = str6;
                        this.L$5 = str7;
                        this.L$6 = str12;
                        this.L$7 = checkWebView2;
                        this.L$8 = webViewDownloadListener;
                        this.L$9 = str13;
                        this.L$10 = uri2;
                        this.L$11 = loadingViewControllerCreate;
                        this.J$0 = j2;
                        this.I$0 = i9;
                        i2 = i8;
                        this.I$1 = i2;
                        this.label = 3;
                        webViewDownloadListener3 = webViewDownloadListener;
                        obj2 = coroutine_suspended;
                        if (DelayKt.delay(2000L, this) == obj2) {
                            return obj2;
                        }
                        j4 = j2;
                        str17 = str12;
                        checkWebView4 = checkWebView2;
                        i3 = i9;
                        str18 = str4;
                        r6 = context;
                        str19 = str7;
                        mutableState2 = mutableState;
                        loadingViewController2 = loadingViewControllerCreate;
                        webViewDownloadListener4 = webViewDownloadListener3;
                        str3 = str10;
                        str20 = str6;
                        uri4 = uri2;
                        str21 = str13;
                        Intrinsics.checkNotNull(str20);
                        Intrinsics.checkNotNull(str19);
                        Intrinsics.checkNotNull(str17);
                        str22 = str20;
                        mutableState2.setValue(new DownloadInfo(str22, str19, str17, uri4, loadingViewController2));
                        if (StringsKt.startsWith$default(str22, "blob:", false, 2, (Object) null)) {
                            checkWebView4.evaluateJavascript(str11 + str22 + "')", null);
                        } else if (str18 != null) {
                            bArrDecode = Base64.decode(str18, 0);
                            Intrinsics.checkNotNull(bArrDecode);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(str18);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                            this.L$2 = r6;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(uri4);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(bArrDecode);
                            this.L$5 = loadingViewController2;
                            this.L$6 = null;
                            this.L$7 = null;
                            this.L$8 = null;
                            this.L$9 = null;
                            this.L$10 = null;
                            this.L$11 = null;
                            this.I$0 = i3;
                            this.I$1 = i2;
                            this.label = 4;
                            if (MyPayWebVewKt.savePDFFile(uri4, bArrDecode, r6, this) == obj2) {
                                return obj2;
                            }
                            str2 = str18;
                            uri = uri4;
                            loadingViewController = loadingViewController2;
                            r6 = r6;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                            this.L$2 = r6;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(uri);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(bArrDecode);
                            this.L$5 = loadingViewController;
                            this.I$0 = i3;
                            this.I$1 = i2;
                            this.label = 5;
                            if (loadingViewController.hideAsync(this) == obj2) {
                                return obj2;
                            }
                        } else {
                            webViewDownloadListener4.onDownloadStart(str22, str21, str19, str17, j4);
                        }
                    }
                    return Unit.INSTANCE;
                case 2:
                    int i20 = this.I$1;
                    int i21 = this.I$0;
                    j3 = this.J$0;
                    uri3 = (Uri) this.L$10;
                    String str31 = (String) this.L$9;
                    webViewDownloadListener2 = (WebViewDownloadListener) this.L$8;
                    checkWebView3 = (CheckWebView) this.L$7;
                    str8 = (String) this.L$6;
                    str7 = (String) this.L$5;
                    str6 = (String) this.L$4;
                    mutableState = (MutableState) this.L$3;
                    context2 = (Context) this.L$2;
                    str16 = (String) this.L$1;
                    String str32 = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    i6 = i21;
                    i7 = i20;
                    str11 = "getBlobUrlContents('";
                    str15 = str31;
                    str4 = str32;
                    objDisplayNegativePositivePickerDialogAsync = obj;
                    String str215 = str16;
                    num = (Integer) objDisplayNegativePositivePickerDialogAsync;
                    checkWebView = checkWebView3;
                    context = context2;
                    str14 = str215;
                    String str216 = str15;
                    i5 = i7;
                    webViewDownloadListener = webViewDownloadListener2;
                    uri2 = uri3;
                    j = j3;
                    str9 = str216;
                    checkWebView5 = checkWebView;
                    if (num != null) {
                        webViewDownloadListener5 = webViewDownloadListener;
                        if (num.intValue() == -2) {
                            String str217 = str8;
                            str13 = str9;
                            j2 = j;
                            str12 = str217;
                            checkWebView2 = checkWebView5;
                            str10 = str14;
                            i4 = i6;
                            webViewDownloadListener = webViewDownloadListener5;
                            i8 = 0;
                        }
                        if (i8 == 0) {
                            return Unit.INSTANCE;
                        }
                        LoadingViewController.Companion companion8 = LoadingViewController.INSTANCE;
                        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                        i9 = i4;
                        loadingViewControllerCreate = companion8.create((Activity) context, "Downloading file...");
                        loadingViewControllerCreate.show();
                        this.L$0 = str4;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(str10);
                        this.L$2 = context;
                        this.L$3 = mutableState;
                        this.L$4 = str6;
                        this.L$5 = str7;
                        this.L$6 = str12;
                        this.L$7 = checkWebView2;
                        this.L$8 = webViewDownloadListener;
                        this.L$9 = str13;
                        this.L$10 = uri2;
                        this.L$11 = loadingViewControllerCreate;
                        this.J$0 = j2;
                        this.I$0 = i9;
                        i2 = i8;
                        this.I$1 = i2;
                        this.label = 3;
                        webViewDownloadListener3 = webViewDownloadListener;
                        obj2 = coroutine_suspended;
                        if (DelayKt.delay(2000L, this) == obj2) {
                            return obj2;
                        }
                        j4 = j2;
                        str17 = str12;
                        checkWebView4 = checkWebView2;
                        i3 = i9;
                        str18 = str4;
                        r6 = context;
                        str19 = str7;
                        mutableState2 = mutableState;
                        loadingViewController2 = loadingViewControllerCreate;
                        webViewDownloadListener4 = webViewDownloadListener3;
                        str3 = str10;
                        str20 = str6;
                        uri4 = uri2;
                        str21 = str13;
                        Intrinsics.checkNotNull(str20);
                        Intrinsics.checkNotNull(str19);
                        Intrinsics.checkNotNull(str17);
                        str22 = str20;
                        mutableState2.setValue(new DownloadInfo(str22, str19, str17, uri4, loadingViewController2));
                        if (StringsKt.startsWith$default(str22, "blob:", false, 2, (Object) null)) {
                            checkWebView4.evaluateJavascript(str11 + str22 + "')", null);
                        } else if (str18 != null) {
                            bArrDecode = Base64.decode(str18, 0);
                            Intrinsics.checkNotNull(bArrDecode);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(str18);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                            this.L$2 = r6;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(uri4);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(bArrDecode);
                            this.L$5 = loadingViewController2;
                            this.L$6 = null;
                            this.L$7 = null;
                            this.L$8 = null;
                            this.L$9 = null;
                            this.L$10 = null;
                            this.L$11 = null;
                            this.I$0 = i3;
                            this.I$1 = i2;
                            this.label = 4;
                            if (MyPayWebVewKt.savePDFFile(uri4, bArrDecode, r6, this) == obj2) {
                                return obj2;
                            }
                            str2 = str18;
                            uri = uri4;
                            loadingViewController = loadingViewController2;
                            r6 = r6;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                            this.L$2 = r6;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(uri);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(bArrDecode);
                            this.L$5 = loadingViewController;
                            this.I$0 = i3;
                            this.I$1 = i2;
                            this.label = 5;
                            if (loadingViewController.hideAsync(this) == obj2) {
                                return obj2;
                            }
                        } else {
                            webViewDownloadListener4.onDownloadStart(str22, str21, str19, str17, j4);
                        }
                        return Unit.INSTANCE;
                    }
                    webViewDownloadListener5 = webViewDownloadListener;
                    if (num != null) {
                        FileUtil.deleteFile(uri2);
                        String str218 = str8;
                        str13 = str9;
                        j2 = j;
                        str12 = str218;
                        checkWebView2 = checkWebView5;
                        str10 = str14;
                        i4 = i6;
                        webViewDownloadListener = webViewDownloadListener5;
                        i8 = 1;
                        if (i8 == 0) {
                            return Unit.INSTANCE;
                        }
                        LoadingViewController.Companion companion9 = LoadingViewController.INSTANCE;
                        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                        i9 = i4;
                        loadingViewControllerCreate = companion9.create((Activity) context, "Downloading file...");
                        loadingViewControllerCreate.show();
                        this.L$0 = str4;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(str10);
                        this.L$2 = context;
                        this.L$3 = mutableState;
                        this.L$4 = str6;
                        this.L$5 = str7;
                        this.L$6 = str12;
                        this.L$7 = checkWebView2;
                        this.L$8 = webViewDownloadListener;
                        this.L$9 = str13;
                        this.L$10 = uri2;
                        this.L$11 = loadingViewControllerCreate;
                        this.J$0 = j2;
                        this.I$0 = i9;
                        i2 = i8;
                        this.I$1 = i2;
                        this.label = 3;
                        webViewDownloadListener3 = webViewDownloadListener;
                        obj2 = coroutine_suspended;
                        if (DelayKt.delay(2000L, this) == obj2) {
                            return obj2;
                        }
                        j4 = j2;
                        str17 = str12;
                        checkWebView4 = checkWebView2;
                        i3 = i9;
                        str18 = str4;
                        r6 = context;
                        str19 = str7;
                        mutableState2 = mutableState;
                        loadingViewController2 = loadingViewControllerCreate;
                        webViewDownloadListener4 = webViewDownloadListener3;
                        str3 = str10;
                        str20 = str6;
                        uri4 = uri2;
                        str21 = str13;
                        Intrinsics.checkNotNull(str20);
                        Intrinsics.checkNotNull(str19);
                        Intrinsics.checkNotNull(str17);
                        str22 = str20;
                        mutableState2.setValue(new DownloadInfo(str22, str19, str17, uri4, loadingViewController2));
                        if (StringsKt.startsWith$default(str22, "blob:", false, 2, (Object) null)) {
                            checkWebView4.evaluateJavascript(str11 + str22 + "')", null);
                        } else if (str18 != null) {
                            bArrDecode = Base64.decode(str18, 0);
                            Intrinsics.checkNotNull(bArrDecode);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(str18);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                            this.L$2 = r6;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(uri4);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(bArrDecode);
                            this.L$5 = loadingViewController2;
                            this.L$6 = null;
                            this.L$7 = null;
                            this.L$8 = null;
                            this.L$9 = null;
                            this.L$10 = null;
                            this.L$11 = null;
                            this.I$0 = i3;
                            this.I$1 = i2;
                            this.label = 4;
                            if (MyPayWebVewKt.savePDFFile(uri4, bArrDecode, r6, this) == obj2) {
                                return obj2;
                            }
                            str2 = str18;
                            uri = uri4;
                            loadingViewController = loadingViewController2;
                            r6 = r6;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                            this.L$2 = r6;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(uri);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(bArrDecode);
                            this.L$5 = loadingViewController;
                            this.I$0 = i3;
                            this.I$1 = i2;
                            this.label = 5;
                            if (loadingViewController.hideAsync(this) == obj2) {
                                return obj2;
                            }
                        } else {
                            webViewDownloadListener4.onDownloadStart(str22, str21, str19, str17, j4);
                        }
                        return Unit.INSTANCE;
                    }
                    int i110 = i5;
                    checkWebView2 = checkWebView5;
                    str10 = str14;
                    i8 = i110;
                    String str219 = str8;
                    str13 = str9;
                    j2 = j;
                    str12 = str219;
                    i4 = i6;
                    webViewDownloadListener = webViewDownloadListener5;
                    if (i8 == 0) {
                        return Unit.INSTANCE;
                    }
                    LoadingViewController.Companion companion10 = LoadingViewController.INSTANCE;
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                    i9 = i4;
                    loadingViewControllerCreate = companion10.create((Activity) context, "Downloading file...");
                    loadingViewControllerCreate.show();
                    this.L$0 = str4;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(str10);
                    this.L$2 = context;
                    this.L$3 = mutableState;
                    this.L$4 = str6;
                    this.L$5 = str7;
                    this.L$6 = str12;
                    this.L$7 = checkWebView2;
                    this.L$8 = webViewDownloadListener;
                    this.L$9 = str13;
                    this.L$10 = uri2;
                    this.L$11 = loadingViewControllerCreate;
                    this.J$0 = j2;
                    this.I$0 = i9;
                    i2 = i8;
                    this.I$1 = i2;
                    this.label = 3;
                    webViewDownloadListener3 = webViewDownloadListener;
                    obj2 = coroutine_suspended;
                    if (DelayKt.delay(2000L, this) == obj2) {
                        return obj2;
                    }
                    j4 = j2;
                    str17 = str12;
                    checkWebView4 = checkWebView2;
                    i3 = i9;
                    str18 = str4;
                    r6 = context;
                    str19 = str7;
                    mutableState2 = mutableState;
                    loadingViewController2 = loadingViewControllerCreate;
                    webViewDownloadListener4 = webViewDownloadListener3;
                    str3 = str10;
                    str20 = str6;
                    uri4 = uri2;
                    str21 = str13;
                    Intrinsics.checkNotNull(str20);
                    Intrinsics.checkNotNull(str19);
                    Intrinsics.checkNotNull(str17);
                    str22 = str20;
                    mutableState2.setValue(new DownloadInfo(str22, str19, str17, uri4, loadingViewController2));
                    if (StringsKt.startsWith$default(str22, "blob:", false, 2, (Object) null)) {
                        checkWebView4.evaluateJavascript(str11 + str22 + "')", null);
                    } else if (str18 != null) {
                        bArrDecode = Base64.decode(str18, 0);
                        Intrinsics.checkNotNull(bArrDecode);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(str18);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                        this.L$2 = r6;
                        this.L$3 = SpillingKt.nullOutSpilledVariable(uri4);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(bArrDecode);
                        this.L$5 = loadingViewController2;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.L$8 = null;
                        this.L$9 = null;
                        this.L$10 = null;
                        this.L$11 = null;
                        this.I$0 = i3;
                        this.I$1 = i2;
                        this.label = 4;
                        if (MyPayWebVewKt.savePDFFile(uri4, bArrDecode, r6, this) == obj2) {
                            return obj2;
                        }
                        str2 = str18;
                        uri = uri4;
                        loadingViewController = loadingViewController2;
                        r6 = r6;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                        this.L$2 = r6;
                        this.L$3 = SpillingKt.nullOutSpilledVariable(uri);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(bArrDecode);
                        this.L$5 = loadingViewController;
                        this.I$0 = i3;
                        this.I$1 = i2;
                        this.label = 5;
                        if (loadingViewController.hideAsync(this) == obj2) {
                            return obj2;
                        }
                    } else {
                        webViewDownloadListener4.onDownloadStart(str22, str21, str19, str17, j4);
                    }
                    return Unit.INSTANCE;
                case 3:
                    int i22 = this.I$1;
                    int i23 = this.I$0;
                    long j5 = this.J$0;
                    LoadingViewController loadingViewController3 = (LoadingViewController) this.L$11;
                    Uri uri5 = (Uri) this.L$10;
                    str13 = (String) this.L$9;
                    WebViewDownloadListener webViewDownloadListener6 = (WebViewDownloadListener) this.L$8;
                    CheckWebView checkWebView6 = (CheckWebView) this.L$7;
                    String str33 = (String) this.L$6;
                    String str34 = (String) this.L$5;
                    String str35 = (String) this.L$4;
                    MutableState<DownloadInfo> mutableState3 = (MutableState) this.L$3;
                    Context context3 = (Context) this.L$2;
                    String str36 = (String) this.L$1;
                    String str37 = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    str11 = "getBlobUrlContents('";
                    r6 = context3;
                    j4 = j5;
                    str20 = str35;
                    str19 = str34;
                    str17 = str33;
                    str3 = str36;
                    str18 = str37;
                    i3 = i23;
                    loadingViewController2 = loadingViewController3;
                    obj2 = coroutine_suspended;
                    mutableState2 = mutableState3;
                    webViewDownloadListener4 = webViewDownloadListener6;
                    checkWebView4 = checkWebView6;
                    uri4 = uri5;
                    i2 = i22;
                    str21 = str13;
                    Intrinsics.checkNotNull(str20);
                    Intrinsics.checkNotNull(str19);
                    Intrinsics.checkNotNull(str17);
                    str22 = str20;
                    mutableState2.setValue(new DownloadInfo(str22, str19, str17, uri4, loadingViewController2));
                    if (StringsKt.startsWith$default(str22, "blob:", false, 2, (Object) null)) {
                        checkWebView4.evaluateJavascript(str11 + str22 + "')", null);
                    } else if (str18 != null) {
                        bArrDecode = Base64.decode(str18, 0);
                        Intrinsics.checkNotNull(bArrDecode);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(str18);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                        this.L$2 = r6;
                        this.L$3 = SpillingKt.nullOutSpilledVariable(uri4);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(bArrDecode);
                        this.L$5 = loadingViewController2;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.L$8 = null;
                        this.L$9 = null;
                        this.L$10 = null;
                        this.L$11 = null;
                        this.I$0 = i3;
                        this.I$1 = i2;
                        this.label = 4;
                        if (MyPayWebVewKt.savePDFFile(uri4, bArrDecode, r6, this) == obj2) {
                            return obj2;
                        }
                        str2 = str18;
                        uri = uri4;
                        loadingViewController = loadingViewController2;
                        r6 = r6;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                        this.L$2 = r6;
                        this.L$3 = SpillingKt.nullOutSpilledVariable(uri);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(bArrDecode);
                        this.L$5 = loadingViewController;
                        this.I$0 = i3;
                        this.I$1 = i2;
                        this.label = 5;
                        if (loadingViewController.hideAsync(this) == obj2) {
                            return obj2;
                        }
                    } else {
                        webViewDownloadListener4.onDownloadStart(str22, str21, str19, str17, j4);
                    }
                    return Unit.INSTANCE;
                case 4:
                    int i24 = this.I$1;
                    i3 = this.I$0;
                    loadingViewController = (LoadingViewController) this.L$5;
                    bArrDecode = (byte[]) this.L$4;
                    uri = (Uri) this.L$3;
                    Context context4 = (Context) this.L$2;
                    str3 = (String) this.L$1;
                    String str38 = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    i2 = i24;
                    obj2 = coroutine_suspended;
                    str2 = str38;
                    r6 = context4;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                    this.L$2 = r6;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(uri);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(bArrDecode);
                    this.L$5 = loadingViewController;
                    this.I$0 = i3;
                    this.I$1 = i2;
                    this.label = 5;
                    if (loadingViewController.hideAsync(this) == obj2) {
                        return obj2;
                    }
                    return Unit.INSTANCE;
                case 5:
                    int i25 = this.I$1;
                    int i26 = this.I$0;
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                case 6:
                    e = (Exception) this.L$5;
                    Context context5 = (Context) this.L$2;
                    ResultKt.throwOnFailure(obj);
                    r1 = context5;
                    applicationDialogAppDialog = Context_ExtKt.appDialog(r1);
                    if (applicationDialogAppDialog != null) {
                        applicationDialogAppDialog.displayError(e, "Failed to download file.");
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Exception e3) {
            e = e3;
            i2 = i;
            obj2 = coroutine_suspended;
            str2 = str;
        }
    }
}
