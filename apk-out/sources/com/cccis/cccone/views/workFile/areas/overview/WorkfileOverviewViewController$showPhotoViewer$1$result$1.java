package com.cccis.cccone.views.workFile.areas.overview;

import com.cccis.cccone.views.workFile.photoViewer.controller.PhotoViewerDialogResult;
import com.cccis.cccone.views.workFile.photoViewer.controller.PhotoViewerLauncher;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkfileOverviewViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/views/workFile/photoViewer/controller/PhotoViewerDialogResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.overview.WorkfileOverviewViewController$showPhotoViewer$1$result$1", f = "WorkfileOverviewViewController.kt", i = {}, l = {276}, m = "invokeSuspend", n = {}, nl = {280}, s = {}, v = 2)
final class WorkfileOverviewViewController$showPhotoViewer$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PhotoViewerDialogResult>, Object> {
    final /* synthetic */ ThumbnailViewModel $thumbnail;
    int label;
    final /* synthetic */ WorkfileOverviewViewController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkfileOverviewViewController$showPhotoViewer$1$result$1(WorkfileOverviewViewController workfileOverviewViewController, ThumbnailViewModel thumbnailViewModel, Continuation<? super WorkfileOverviewViewController$showPhotoViewer$1$result$1> continuation) {
        super(2, continuation);
        this.this$0 = workfileOverviewViewController;
        this.$thumbnail = thumbnailViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkfileOverviewViewController$showPhotoViewer$1$result$1(this.this$0, this.$thumbnail, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PhotoViewerDialogResult> continuation) {
        return ((WorkfileOverviewViewController$showPhotoViewer$1$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        PhotoViewerLauncher photoViewerLauncher = this.this$0.photoViewerLauncher;
        if (photoViewerLauncher == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoViewerLauncher");
            photoViewerLauncher = null;
        }
        long id = this.this$0.getWorkFileViewModel$androidApp().getId();
        String guid = this.$thumbnail.getGuid();
        Intrinsics.checkNotNull(guid);
        this.label = 1;
        Object objLaunchPhotoViewer = photoViewerLauncher.launchPhotoViewer(id, guid, true, this);
        return objLaunchPhotoViewer == coroutine_suspended ? coroutine_suspended : objLaunchPhotoViewer;
    }
}
