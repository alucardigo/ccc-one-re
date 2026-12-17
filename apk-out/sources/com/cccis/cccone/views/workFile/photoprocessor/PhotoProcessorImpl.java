package com.cccis.cccone.views.workFile.photoprocessor;

import android.content.Context;
import android.graphics.Bitmap;
import com.cccis.cccone.rfmobilex.workfilecommon.photoprocessor.IPhotoProcessor;
import com.cccis.cccone.rfmobilex.workfilecommon.photoprocessor.PhotoProcessorRequest;
import com.cccis.cccone.rfmobilex.workfilecommon.photoprocessor.PhotoProcessorResult;
import com.cccis.cccone.views.common.ViewScope;
import com.cccis.cccone.views.workFile.photoCapture.API.AttachmentProcessor;
import com.cccis.cccone.views.workFile.photoCapture.API.AttachmentProcessorKt;
import com.cccis.cccone.views.workFile.photoCapture.API.IAttachmentProcessor;
import com.cccis.cccone.views.workFile.photoCapture.API.ProcessPhotoRequest;
import com.cccis.cccone.views.workFile.photoCapture.API.ProcessPhotoResult;
import com.cccis.framework.core.android.base.ForApplication;
import com.cccis.framework.core.android.imaging.ImageUtil;
import com.cccis.framework.core.common.objectmodel.Size;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: PhotoProcessorImpl.kt */
/* JADX INFO: loaded from: classes7.dex */
@ViewScope
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoprocessor/PhotoProcessorImpl;", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoprocessor/IPhotoProcessor;", "context", "Landroid/content/Context;", "attachmentProcessor", "Lcom/cccis/cccone/views/workFile/photoCapture/API/AttachmentProcessor;", "<init>", "(Landroid/content/Context;Lcom/cccis/cccone/views/workFile/photoCapture/API/AttachmentProcessor;)V", "processPhotoAsync", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoprocessor/PhotoProcessorResult;", "request", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoprocessor/PhotoProcessorRequest;", "(Lcom/cccis/cccone/rfmobilex/workfilecommon/photoprocessor/PhotoProcessorRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoProcessorImpl implements IPhotoProcessor {
    public static final int $stable = 8;
    private final AttachmentProcessor attachmentProcessor;
    private final Context context;

    @Inject
    public PhotoProcessorImpl(@ForApplication Context context, AttachmentProcessor attachmentProcessor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attachmentProcessor, "attachmentProcessor");
        this.context = context;
        this.attachmentProcessor = attachmentProcessor;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoprocessor.PhotoProcessorImpl$processPhotoAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: PhotoProcessorImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoprocessor/PhotoProcessorResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoprocessor.PhotoProcessorImpl$processPhotoAsync$2", f = "PhotoProcessorImpl.kt", i = {0, 0}, l = {45}, m = "invokeSuspend", n = {"fullSizeBitmap", "processRequest"}, nl = {47}, s = {"L$0", "L$1"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PhotoProcessorResult>, Object> {
        final /* synthetic */ PhotoProcessorRequest $request;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ PhotoProcessorImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(PhotoProcessorRequest photoProcessorRequest, PhotoProcessorImpl photoProcessorImpl, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$request = photoProcessorRequest;
            this.this$0 = photoProcessorImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$request, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PhotoProcessorResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objProcessNewPhotoAsync$default;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Bitmap bitmapResizeImage = ImageUtil.resizeImage(ImageUtil.decodeByteArray(this.$request.getImageBuffer()), new Size(2048, AttachmentProcessorKt.MAX_2K_PHOTO_HEIGHT));
                Intrinsics.checkNotNullExpressionValue(bitmapResizeImage, "resizeImage(...)");
                ProcessPhotoRequest processPhotoRequest = new ProcessPhotoRequest(this.$request.getGuid(), null, null, bitmapResizeImage, Intrinsics.areEqual(this.$request.getShouldTimeStamp(), Boxing.boxBoolean(true)) ? Boxing.boxLong(System.currentTimeMillis() / 1000) : null, false, this.$request.getShouldTimeStamp(), true, this.$request.getShouldSaveToGallery(), 4, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(bitmapResizeImage);
                this.L$1 = SpillingKt.nullOutSpilledVariable(processPhotoRequest);
                this.label = 1;
                objProcessNewPhotoAsync$default = IAttachmentProcessor.processNewPhotoAsync$default(this.this$0.attachmentProcessor, processPhotoRequest, null, this, 2, null);
                if (objProcessNewPhotoAsync$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objProcessNewPhotoAsync$default = obj;
            }
            ProcessPhotoResult processPhotoResult = (ProcessPhotoResult) objProcessNewPhotoAsync$default;
            return new PhotoProcessorResult(this.$request.getGuid(), processPhotoResult.getFullSizeItem().getImageBuffer(), this.$request.getShouldGenerateThumbnail() ? processPhotoResult.getThumbnailItem().getImageBuffer() : null, null);
        }
    }

    @Override // com.cccis.cccone.rfmobilex.workfilecommon.photoprocessor.IPhotoProcessor
    public Object processPhotoAsync(PhotoProcessorRequest photoProcessorRequest, Continuation<? super PhotoProcessorResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(photoProcessorRequest, this, null), continuation);
    }
}
