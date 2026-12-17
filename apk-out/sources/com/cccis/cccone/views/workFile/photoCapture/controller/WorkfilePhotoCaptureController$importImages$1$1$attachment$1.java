package com.cccis.cccone.views.workFile.photoCapture.controller;

import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.views.workFile.photoCapture.API.ProcessPhotoResult;
import com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotoMetaData;
import com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoManager;
import com.cccis.framework.core.android.imaging.ExifData;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkfilePhotoCaptureController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$importImages$1$1$attachment$1", f = "WorkfilePhotoCaptureController.kt", i = {}, l = {343}, m = "invokeSuspend", n = {}, nl = {352}, s = {}, v = 2)
final class WorkfilePhotoCaptureController$importImages$1$1$attachment$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WorkFileAttachment>, Object> {
    final /* synthetic */ AttachmentClassificationType $classificationType;
    final /* synthetic */ String $guid;
    final /* synthetic */ int $index;
    final /* synthetic */ boolean $isFirstImportNewPrimaryPhoto;
    final /* synthetic */ ProcessPhotoResult $result;
    int label;
    final /* synthetic */ WorkfilePhotoCaptureController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkfilePhotoCaptureController$importImages$1$1$attachment$1(WorkfilePhotoCaptureController workfilePhotoCaptureController, ProcessPhotoResult processPhotoResult, boolean z, int i, String str, AttachmentClassificationType attachmentClassificationType, Continuation<? super WorkfilePhotoCaptureController$importImages$1$1$attachment$1> continuation) {
        super(2, continuation);
        this.this$0 = workfilePhotoCaptureController;
        this.$result = processPhotoResult;
        this.$isFirstImportNewPrimaryPhoto = z;
        this.$index = i;
        this.$guid = str;
        this.$classificationType = attachmentClassificationType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkfilePhotoCaptureController$importImages$1$1$attachment$1(this.this$0, this.$result, this.$isFirstImportNewPrimaryPhoto, this.$index, this.$guid, this.$classificationType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WorkFileAttachment> continuation) {
        return ((WorkfilePhotoCaptureController$importImages$1$1$attachment$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
        IWorkfilePhotoManager iWorkfilePhotoManager = this.this$0.photosController;
        byte[] imageBuffer = this.$result.getFullSizeItem().getImageBuffer();
        byte[] imageBuffer2 = this.$result.getThumbnailItem().getImageBuffer();
        boolean defaultIsVisibleInsurance = this.this$0.getDefaultIsVisibleInsurance();
        boolean z = this.$isFirstImportNewPrimaryPhoto && this.$index == 0;
        ExifData exifData = this.$result.getFullSizeItem().getExifData();
        this.label = 1;
        Object objCreateAttachmentAsync = iWorkfilePhotoManager.createAttachmentAsync(new WorkfilePhotoMetaData(this.$guid, null, this.$classificationType, null, imageBuffer, imageBuffer2, null, Boxing.boxBoolean(z), defaultIsVisibleInsurance, exifData, 72, null), this);
        return objCreateAttachmentAsync == coroutine_suspended ? coroutine_suspended : objCreateAttachmentAsync;
    }
}
