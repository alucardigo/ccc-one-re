package com.cccis.cccone.rfmobilex.workfilecommon.photoViewer;

import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.rfmobilex.workfilecommon.photoDetail.PhotoDetailModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoDetail.PhotoDetailViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SharedWorkfilePhotoViewerViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoDetail/PhotoDetailViewModel;", "m", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/SharedWorkfilePhotoViewerModel;", "details", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerViewModel$currentPhotoDetailViewModel$1", f = "SharedWorkfilePhotoViewerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class SharedWorkfilePhotoViewerViewModel$currentPhotoDetailViewModel$1 extends SuspendLambda implements Function3<SharedWorkfilePhotoViewerModel, List<? extends PhotoDetailViewModel>, Continuation<? super PhotoDetailViewModel>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    SharedWorkfilePhotoViewerViewModel$currentPhotoDetailViewModel$1(Continuation<? super SharedWorkfilePhotoViewerViewModel$currentPhotoDetailViewModel$1> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(SharedWorkfilePhotoViewerModel sharedWorkfilePhotoViewerModel, List<? extends PhotoDetailViewModel> list, Continuation<? super PhotoDetailViewModel> continuation) {
        SharedWorkfilePhotoViewerViewModel$currentPhotoDetailViewModel$1 sharedWorkfilePhotoViewerViewModel$currentPhotoDetailViewModel$1 = new SharedWorkfilePhotoViewerViewModel$currentPhotoDetailViewModel$1(continuation);
        sharedWorkfilePhotoViewerViewModel$currentPhotoDetailViewModel$1.L$0 = sharedWorkfilePhotoViewerModel;
        sharedWorkfilePhotoViewerViewModel$currentPhotoDetailViewModel$1.L$1 = list;
        return sharedWorkfilePhotoViewerViewModel$currentPhotoDetailViewModel$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WorkfilePhotoModel photo;
        AttachmentHeader attachment;
        SharedWorkfilePhotoViewerModel sharedWorkfilePhotoViewerModel = (SharedWorkfilePhotoViewerModel) this.L$0;
        List list = (List) this.L$1;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        PhotoDetailModel currentPhotoDetail = sharedWorkfilePhotoViewerModel.getCurrentPhotoDetail();
        String guid = (currentPhotoDetail == null || (photo = currentPhotoDetail.getPhoto()) == null || (attachment = photo.getAttachment()) == null) ? null : attachment.getGuid();
        for (Object obj2 : list) {
            AttachmentHeader attachment2 = ((PhotoDetailViewModel) obj2).getModel().getValue().getPhoto().getAttachment();
            if (StringsKt.equals(attachment2 != null ? attachment2.getGuid() : null, guid, true)) {
                return obj2;
            }
        }
        return null;
    }
}
