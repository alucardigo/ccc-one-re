package com.cccis.cccone.views.workFile.common.photoViewer;

import android.graphics.Bitmap;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.DeleteAttachmentResult;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerViewModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.WorkfilePhotoModel;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkfileFusionAIPhotoViewer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$2$3$1$1$1", f = "WorkfileFusionAIPhotoViewer.kt", i = {1, 2, 3, 4}, l = {236, 237, 241, 243, 244}, m = "invokeSuspend", n = {"result", "ex", "ex", "ex"}, nl = {237, 238, 242, 244, 249}, s = {"L$0", "L$0", "L$0", "L$0"}, v = 2)
final class WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$2$3$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ LoadingViewController $loadingView;
    final /* synthetic */ Function1<DeleteAttachmentResult, Unit> $onPhotoDeleted;
    final /* synthetic */ WorkfilePhotoModel $photo;
    final /* synthetic */ SnapshotStateMap<String, Bitmap> $photoBitmapCache;
    final /* synthetic */ SharedWorkfilePhotoViewerViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$2$3$1$1$1(LoadingViewController loadingViewController, WorkfilePhotoModel workfilePhotoModel, SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel, Function1<? super DeleteAttachmentResult, Unit> function1, ApplicationDialog applicationDialog, SnapshotStateMap<String, Bitmap> snapshotStateMap, Continuation<? super WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$2$3$1$1$1> continuation) {
        super(2, continuation);
        this.$loadingView = loadingViewController;
        this.$photo = workfilePhotoModel;
        this.$viewModel = sharedWorkfilePhotoViewerViewModel;
        this.$onPhotoDeleted = function1;
        this.$appDialog = applicationDialog;
        this.$photoBitmapCache = snapshotStateMap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$2$3$1$1$1(this.$loadingView, this.$photo, this.$viewModel, this.$onPhotoDeleted, this.$appDialog, this.$photoBitmapCache, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$2$3$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008e A[Catch: Exception -> 0x0042, CancellationException -> 0x0045, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0045, Exception -> 0x0042, blocks: (B:16:0x003a, B:35:0x008a, B:37:0x008e, B:17:0x003e, B:32:0x0077, B:24:0x004c, B:26:0x0059, B:28:0x005f, B:29:0x0067), top: B:50:0x000b }] */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c1, code lost:
    
        if (com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync$default(r10.$appDialog, com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory.INSTANCE.createError(r0), "Failed to delete photo", null, r10, 4, null) == r1) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00de, code lost:
    
        if (r10.$loadingView.hideAsync(r10) == r1) goto L47;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$2$3$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
