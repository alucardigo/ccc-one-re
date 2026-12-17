package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.widget;

import android.graphics.Bitmap;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.viewModel.FastPhotoCaptureItemModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FastPhotoImageLayout.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.widget.FastPhotoImageLayout$loadImageAsync$bitmap$1", f = "FastPhotoImageLayout.kt", i = {}, l = {98}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
final class FastPhotoImageLayout$loadImageAsync$bitmap$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    final /* synthetic */ Function2<FastPhotoCaptureItemModel, Continuation<? super Bitmap>, Object> $bitmapLoader;
    final /* synthetic */ FastPhotoCaptureItemModel $item;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FastPhotoImageLayout$loadImageAsync$bitmap$1(Function2<? super FastPhotoCaptureItemModel, ? super Continuation<? super Bitmap>, ? extends Object> function2, FastPhotoCaptureItemModel fastPhotoCaptureItemModel, Continuation<? super FastPhotoImageLayout$loadImageAsync$bitmap$1> continuation) {
        super(2, continuation);
        this.$bitmapLoader = function2;
        this.$item = fastPhotoCaptureItemModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FastPhotoImageLayout$loadImageAsync$bitmap$1(this.$bitmapLoader, this.$item, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((FastPhotoImageLayout$loadImageAsync$bitmap$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
        Function2<FastPhotoCaptureItemModel, Continuation<? super Bitmap>, Object> function2 = this.$bitmapLoader;
        FastPhotoCaptureItemModel fastPhotoCaptureItemModel = this.$item;
        this.label = 1;
        Object objInvoke = function2.invoke(fastPhotoCaptureItemModel, this);
        return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
    }
}
