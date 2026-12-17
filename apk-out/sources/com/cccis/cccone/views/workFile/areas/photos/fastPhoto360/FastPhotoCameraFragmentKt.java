package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360;

import android.graphics.Bitmap;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.viewModel.FastPhotoCaptureItemModel;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.widget.FastPhotoTransitionItemModel;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: FastPhotoCameraFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aa\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2.\b\u0002\u0010\n\u001a(\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\u000bj\u0004\u0018\u0001`\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0002\u0010\u0011\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"PHOTO_DISPLAY_DURATION_MS", "", "RETAKE_OFFLINE_MESSAGE", "", "toTransitionModel", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/widget/FastPhotoTransitionItemModel;", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/viewModel/FastPhotoCaptureItemModel;", "showInfo", "", RemoteConfigComponent.ACTIVATE_FILE_NAME, "bitmapLoader", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "Landroid/graphics/Bitmap;", "", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/widget/BitmapLoader;", "isTransitionLeft", "(Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/viewModel/FastPhotoCaptureItemModel;ZZLkotlin/jvm/functions/Function2;Ljava/lang/Boolean;)Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/widget/FastPhotoTransitionItemModel;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FastPhotoCameraFragmentKt {
    private static final long PHOTO_DISPLAY_DURATION_MS = 750;
    private static final String RETAKE_OFFLINE_MESSAGE = "Unable to retake while offline. Please connect to the internet and try again.";

    static /* synthetic */ FastPhotoTransitionItemModel toTransitionModel$default(FastPhotoCaptureItemModel fastPhotoCaptureItemModel, boolean z, boolean z2, Function2 function2, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        if ((i & 4) != 0) {
            function2 = null;
        }
        if ((i & 8) != 0) {
            bool = null;
        }
        return toTransitionModel(fastPhotoCaptureItemModel, z, z2, function2, bool);
    }

    private static final FastPhotoTransitionItemModel toTransitionModel(FastPhotoCaptureItemModel fastPhotoCaptureItemModel, boolean z, boolean z2, Function2<? super FastPhotoCaptureItemModel, ? super Continuation<? super Bitmap>, ? extends Object> function2, Boolean bool) {
        return new FastPhotoTransitionItemModel(fastPhotoCaptureItemModel, function2, null, z, z2, z2, bool);
    }
}
