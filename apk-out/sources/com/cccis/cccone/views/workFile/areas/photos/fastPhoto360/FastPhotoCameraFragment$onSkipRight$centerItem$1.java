package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360;

import android.graphics.Bitmap;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.viewModel.FastPhotoCaptureItemModel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: FastPhotoCameraFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class FastPhotoCameraFragment$onSkipRight$centerItem$1 extends FunctionReferenceImpl implements Function2<FastPhotoCaptureItemModel, Continuation<? super Bitmap>, Object>, SuspendFunction {
    FastPhotoCameraFragment$onSkipRight$centerItem$1(Object obj) {
        super(2, obj, FastPhotoCameraFragment.class, "loadFastPhotoImage", "loadFastPhotoImage(Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/viewModel/FastPhotoCaptureItemModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FastPhotoCaptureItemModel fastPhotoCaptureItemModel, Continuation<? super Bitmap> continuation) {
        return ((FastPhotoCameraFragment) this.receiver).loadFastPhotoImage(fastPhotoCaptureItemModel, continuation);
    }
}
