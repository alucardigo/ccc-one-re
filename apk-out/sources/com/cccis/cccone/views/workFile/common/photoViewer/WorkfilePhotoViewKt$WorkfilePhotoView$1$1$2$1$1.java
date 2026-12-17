package com.cccis.cccone.views.workFile.common.photoViewer;

import android.graphics.Bitmap;
import com.cccis.framework.core.android.imaging.ImageUtil_extKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkfilePhotoView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.common.photoViewer.WorkfilePhotoViewKt$WorkfilePhotoView$1$1$2$1$1", f = "WorkfilePhotoView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class WorkfilePhotoViewKt$WorkfilePhotoView$1$1$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    final /* synthetic */ byte[] $it;
    final /* synthetic */ int $targetHeightPx;
    final /* synthetic */ int $targetWidthPx;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkfilePhotoViewKt$WorkfilePhotoView$1$1$2$1$1(byte[] bArr, int i, int i2, Continuation<? super WorkfilePhotoViewKt$WorkfilePhotoView$1$1$2$1$1> continuation) {
        super(2, continuation);
        this.$it = bArr;
        this.$targetWidthPx = i;
        this.$targetHeightPx = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkfilePhotoViewKt$WorkfilePhotoView$1$1$2$1$1(this.$it, this.$targetWidthPx, this.$targetHeightPx, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((WorkfilePhotoViewKt$WorkfilePhotoView$1$1$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return ImageUtil_extKt.decodeSampledBitmap(WorkfilePhotoViewKt.imageUtil, this.$it, this.$targetWidthPx, this.$targetHeightPx);
    }
}
