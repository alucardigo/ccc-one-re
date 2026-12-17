package com.cccis.cccone.views.workFile.common.photoViewer;

import android.graphics.Bitmap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerViewModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.WorkfilePhotoModel;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkfileFusionAIPhotoViewer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$2$2$1$1", f = "WorkfileFusionAIPhotoViewer.kt", i = {1}, l = {209, 214}, m = "invokeSuspend", n = {"ex"}, nl = {210, 219}, s = {"L$0"}, v = 2)
final class WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$2$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ MutableState<AttachmentHeader> $pendingRetakeOriginalAttachment$delegate;
    final /* synthetic */ WorkfilePhotoModel $photo;
    final /* synthetic */ SnapshotStateMap<String, Bitmap> $photoBitmapCache;
    final /* synthetic */ SharedWorkfilePhotoViewerViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$2$2$1$1(WorkfilePhotoModel workfilePhotoModel, SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel, ApplicationDialog applicationDialog, SnapshotStateMap<String, Bitmap> snapshotStateMap, MutableState<AttachmentHeader> mutableState, Continuation<? super WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$2$2$1$1> continuation) {
        super(2, continuation);
        this.$photo = workfilePhotoModel;
        this.$viewModel = sharedWorkfilePhotoViewerViewModel;
        this.$appDialog = applicationDialog;
        this.$photoBitmapCache = snapshotStateMap;
        this.$pendingRetakeOriginalAttachment$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$2$2$1$1(this.$photo, this.$viewModel, this.$appDialog, this.$photoBitmapCache, this.$pendingRetakeOriginalAttachment$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$2$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x007c, code lost:
    
        if (com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync$default(r10.$appDialog, com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory.INSTANCE.createError(r0), "Unable to retake photo at the moment.", null, r10, 4, null) == r1) goto L28;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L26
            if (r0 == r3) goto L1f
            if (r0 != r2) goto L17
            java.lang.Object r10 = r10.L$0
            java.lang.Exception r10 = (java.lang.Exception) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto L88
        L17:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L1f:
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> L7f
            goto L4f
        L23:
            r0 = move-exception
            r11 = r0
            goto L5d
        L26:
            kotlin.ResultKt.throwOnFailure(r11)
            com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.WorkfilePhotoModel r11 = r10.$photo     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> L7f
            com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader r11 = r11.getAttachment()     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> L7f
            if (r11 == 0) goto L3f
            java.lang.String r11 = r11.getGuid()     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> L7f
            if (r11 == 0) goto L3f
            androidx.compose.runtime.snapshots.SnapshotStateMap<java.lang.String, android.graphics.Bitmap> r0 = r10.$photoBitmapCache     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> L7f
            java.lang.Object r11 = r0.remove(r11)     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> L7f
            android.graphics.Bitmap r11 = (android.graphics.Bitmap) r11     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> L7f
        L3f:
            com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerViewModel r11 = r10.$viewModel     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> L7f
            com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.WorkfilePhotoModel r0 = r10.$photo     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> L7f
            r4 = r10
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> L7f
            r10.label = r3     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> L7f
            java.lang.Object r11 = r11.onRetakeAttachment(r0, r4)     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> L7f
            if (r11 != r1) goto L4f
            goto L7e
        L4f:
            com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.WorkfilePhotoModel r11 = r10.$photo     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> L7f
            com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader r11 = r11.getAttachment()     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> L7f
            if (r11 == 0) goto L88
            androidx.compose.runtime.MutableState<com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader> r0 = r10.$pendingRetakeOriginalAttachment$delegate     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> L7f
            com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt.access$WorkfileFusionAIPhotoViewer$lambda$10(r0, r11)     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> L7f
            goto L88
        L5d:
            com.cccis.framework.ui.android.ApplicationDialog r3 = r10.$appDialog
            com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory$Companion r0 = com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory.INSTANCE
            r4 = r11
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            java.lang.Throwable r4 = r0.createError(r4)
            r7 = r10
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r10.L$0 = r11
            r10.label = r2
            java.lang.String r5 = "Unable to retake photo at the moment."
            r6 = 0
            r8 = 4
            r9 = 0
            java.lang.Object r10 = com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync$default(r3, r4, r5, r6, r7, r8, r9)
            if (r10 != r1) goto L88
        L7e:
            return r1
        L7f:
            com.cccis.cccone.xrfmobile.core.tracing.Tracer r10 = com.cccis.cccone.xrfmobile.core.tracing.TracerKt.getTracerX()
            java.lang.String r11 = "WorkfileFusionAIPhotoViewer: onRetakeAttachment cancelled"
            r10.traceWarning(r11)
        L88:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$2$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
