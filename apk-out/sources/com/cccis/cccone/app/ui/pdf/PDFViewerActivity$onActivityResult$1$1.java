package com.cccis.cccone.app.ui.pdf;

import android.content.DialogInterface;
import android.net.Uri;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PDFViewerActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.ui.pdf.PDFViewerActivity$onActivityResult$1$1", f = "PDFViewerActivity.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, nl = {121}, s = {}, v = 2)
final class PDFViewerActivity$onActivityResult$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Uri $uri;
    int label;
    final /* synthetic */ PDFViewerActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PDFViewerActivity$onActivityResult$1$1(PDFViewerActivity pDFViewerActivity, Uri uri, Continuation<? super PDFViewerActivity$onActivityResult$1$1> continuation) {
        super(2, continuation);
        this.this$0 = pDFViewerActivity;
        this.$uri = uri;
    }

    static final void invokeSuspend$lambda$0(DialogInterface dialogInterface, int i) {
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PDFViewerActivity$onActivityResult$1$1(this.this$0, this.$uri, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PDFViewerActivity$onActivityResult$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PDFViewerActivity pDFViewerActivity = this.this$0;
            Uri uri = this.$uri;
            File file = pDFViewerActivity.pdfFile;
            if (file == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pdfFile");
                file = null;
            }
            this.label = 1;
            obj = pDFViewerActivity.saveFile(uri, FilesKt.readBytes(file), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.this$0.getAppDialog().displayOkAlert(((Boolean) obj).booleanValue() ? "Successfully saved pdf" : "Failed to save pdf", "Saving", new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.app.ui.pdf.PDFViewerActivity$onActivityResult$1$1$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                PDFViewerActivity$onActivityResult$1$1.invokeSuspend$lambda$0(dialogInterface, i2);
            }
        });
        return Unit.INSTANCE;
    }
}
