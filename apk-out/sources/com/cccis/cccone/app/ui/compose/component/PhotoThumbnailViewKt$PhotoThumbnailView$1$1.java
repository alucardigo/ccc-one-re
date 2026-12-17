package com.cccis.cccone.app.ui.compose.component;

import android.graphics.Bitmap;
import androidx.compose.runtime.MutableState;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.framework.core.common.api.Tracer;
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
import kotlinx.coroutines.Deferred;

/* JADX INFO: compiled from: PhotoThumbnailView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.ui.compose.component.PhotoThumbnailViewKt$PhotoThumbnailView$1$1", f = "PhotoThumbnailView.kt", i = {0, 0, 1, 1}, l = {45, 45}, m = "invokeSuspend", n = {"it", "$i$a$-let-PhotoThumbnailViewKt$PhotoThumbnailView$1$1$1", "it", "$i$a$-let-PhotoThumbnailViewKt$PhotoThumbnailView$1$1$1"}, nl = {45, 46}, s = {"L$1", "I$0", "L$1", "I$0"}, v = 2)
final class PhotoThumbnailViewKt$PhotoThumbnailView$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AttachmentService $attachmentService;
    final /* synthetic */ MutableState<Bitmap> $bitmap;
    final /* synthetic */ MutableState<Boolean> $failedDownload;
    final /* synthetic */ String $guid;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PhotoThumbnailViewKt$PhotoThumbnailView$1$1(String str, MutableState<Bitmap> mutableState, AttachmentService attachmentService, MutableState<Boolean> mutableState2, Continuation<? super PhotoThumbnailViewKt$PhotoThumbnailView$1$1> continuation) {
        super(2, continuation);
        this.$guid = str;
        this.$bitmap = mutableState;
        this.$attachmentService = attachmentService;
        this.$failedDownload = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PhotoThumbnailViewKt$PhotoThumbnailView$1$1(this.$guid, this.$bitmap, this.$attachmentService, this.$failedDownload, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PhotoThumbnailViewKt$PhotoThumbnailView$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        MutableState<Boolean> mutableState;
        MutableState<Bitmap> mutableState2;
        int i;
        MutableState<Boolean> mutableState3;
        MutableState mutableState4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            str = this.$guid;
            if (str != null) {
                MutableState<Bitmap> mutableState5 = this.$bitmap;
                AttachmentService attachmentService = this.$attachmentService;
                mutableState = this.$failedDownload;
                try {
                    this.L$0 = mutableState;
                    this.L$1 = str;
                    this.L$2 = mutableState5;
                    this.I$0 = 0;
                    this.label = 1;
                    Object objDownloadThumbnailBitmapAsync = attachmentService.downloadThumbnailBitmapAsync(str, this);
                    if (objDownloadThumbnailBitmapAsync != coroutine_suspended) {
                        mutableState2 = mutableState5;
                        obj = objDownloadThumbnailBitmapAsync;
                        i = 0;
                    }
                    return coroutine_suspended;
                } catch (Exception e) {
                    e = e;
                    mutableState3 = mutableState;
                    mutableState3.setValue(Boxing.boxBoolean(true));
                    Tracer.traceError(e, "Failed to get attachment bytes for guid: " + str, new Object[0]);
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableState4 = (MutableState) this.L$2;
            str = (String) this.L$1;
            mutableState3 = (MutableState) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                mutableState4.setValue(obj);
            } catch (Exception e2) {
                e = e2;
                mutableState3.setValue(Boxing.boxBoolean(true));
                Tracer.traceError(e, "Failed to get attachment bytes for guid: " + str, new Object[0]);
            }
            return Unit.INSTANCE;
        }
        int i3 = this.I$0;
        mutableState2 = (MutableState) this.L$2;
        String str2 = (String) this.L$1;
        MutableState<Boolean> mutableState6 = (MutableState) this.L$0;
        try {
            ResultKt.throwOnFailure(obj);
            i = i3;
            str = str2;
            mutableState = mutableState6;
        } catch (Exception e3) {
            e = e3;
            str = str2;
            mutableState3 = mutableState6;
            mutableState3.setValue(Boxing.boxBoolean(true));
            Tracer.traceError(e, "Failed to get attachment bytes for guid: " + str, new Object[0]);
        }
        this.L$0 = mutableState;
        this.L$1 = str;
        this.L$2 = mutableState2;
        this.I$0 = i;
        this.label = 2;
        obj = ((Deferred) obj).await(this);
        if (obj != coroutine_suspended) {
            mutableState4 = mutableState2;
            mutableState3 = mutableState;
            mutableState4.setValue(obj);
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
