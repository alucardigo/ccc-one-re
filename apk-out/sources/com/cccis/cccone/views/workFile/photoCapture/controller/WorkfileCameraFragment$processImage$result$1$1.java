package com.cccis.cccone.views.workFile.photoCapture.controller;

import android.graphics.Bitmap;
import com.cccis.framework.camera.ui.thumbnails.TrackableObject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkfileCameraFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment$processImage$result$1$1", f = "WorkfileCameraFragment.kt", i = {}, l = {241}, m = "invokeSuspend", n = {}, nl = {242}, s = {}, v = 2)
final class WorkfileCameraFragment$processImage$result$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $guid;
    final /* synthetic */ Bitmap $largeImage;
    final /* synthetic */ Function2<Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>>, Continuation<? super Unit>, Object> $onBitmapsCreated;
    final /* synthetic */ Bitmap $thumbnailImage;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    WorkfileCameraFragment$processImage$result$1$1(Function2<? super Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>>, ? super Continuation<? super Unit>, ? extends Object> function2, String str, Bitmap bitmap, Bitmap bitmap2, Continuation<? super WorkfileCameraFragment$processImage$result$1$1> continuation) {
        super(2, continuation);
        this.$onBitmapsCreated = function2;
        this.$guid = str;
        this.$largeImage = bitmap;
        this.$thumbnailImage = bitmap2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkfileCameraFragment$processImage$result$1$1(this.$onBitmapsCreated, this.$guid, this.$largeImage, this.$thumbnailImage, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkfileCameraFragment$processImage$result$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Function2<Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>>, Continuation<? super Unit>, Object> function2 = this.$onBitmapsCreated;
            Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>> pair = new Pair<>(new TrackableObject(this.$guid, this.$largeImage), new TrackableObject(this.$guid, this.$thumbnailImage));
            this.label = 1;
            if (function2.invoke(pair, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
