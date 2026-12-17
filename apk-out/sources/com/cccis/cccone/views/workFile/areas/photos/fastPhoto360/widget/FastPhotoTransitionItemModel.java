package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.widget;

import android.graphics.Bitmap;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.viewModel.FastPhotoCaptureItemModel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FastPhotoTransitionView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012,\u0010\u0004\u001a(\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005j\u0004\u0018\u0001`\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R9\u0010\u0004\u001a(\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005j\u0004\u0018\u0001`\b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u001a\u0010\r\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0019\"\u0004\b\u001b\u0010\u001cR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u000e\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/widget/FastPhotoTransitionItemModel;", "", "fastPhotoItem", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/viewModel/FastPhotoCaptureItemModel;", "bitmapLoader", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "Landroid/graphics/Bitmap;", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/widget/BitmapLoader;", "bitmap", "showInfoView", "", "animate", "isActive", "isTransitioningLeft", "<init>", "(Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/viewModel/FastPhotoCaptureItemModel;Lkotlin/jvm/functions/Function2;Landroid/graphics/Bitmap;ZZZLjava/lang/Boolean;)V", "getFastPhotoItem", "()Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/viewModel/FastPhotoCaptureItemModel;", "getBitmapLoader", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "getBitmap", "()Landroid/graphics/Bitmap;", "getShowInfoView", "()Z", "getAnimate", "setActive", "(Z)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FastPhotoTransitionItemModel {
    public static final int $stable = 8;
    private final boolean animate;
    private final Bitmap bitmap;
    private final Function2<FastPhotoCaptureItemModel, Continuation<? super Bitmap>, Object> bitmapLoader;
    private final FastPhotoCaptureItemModel fastPhotoItem;
    private boolean isActive;
    private final Boolean isTransitioningLeft;
    private final boolean showInfoView;

    /* JADX WARN: Multi-variable type inference failed */
    public FastPhotoTransitionItemModel(FastPhotoCaptureItemModel fastPhotoItem, Function2<? super FastPhotoCaptureItemModel, ? super Continuation<? super Bitmap>, ? extends Object> function2, Bitmap bitmap, boolean z, boolean z2, boolean z3, Boolean bool) {
        Intrinsics.checkNotNullParameter(fastPhotoItem, "fastPhotoItem");
        this.fastPhotoItem = fastPhotoItem;
        this.bitmapLoader = function2;
        this.bitmap = bitmap;
        this.showInfoView = z;
        this.animate = z2;
        this.isActive = z3;
        this.isTransitioningLeft = bool;
    }

    public /* synthetic */ FastPhotoTransitionItemModel(FastPhotoCaptureItemModel fastPhotoCaptureItemModel, Function2 function2, Bitmap bitmap, boolean z, boolean z2, boolean z3, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(fastPhotoCaptureItemModel, function2, (i & 4) != 0 ? null : bitmap, z, z2, z3, (i & 64) != 0 ? null : bool);
    }

    public final FastPhotoCaptureItemModel getFastPhotoItem() {
        return this.fastPhotoItem;
    }

    public final Function2<FastPhotoCaptureItemModel, Continuation<? super Bitmap>, Object> getBitmapLoader() {
        return this.bitmapLoader;
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final boolean getShowInfoView() {
        return this.showInfoView;
    }

    public final boolean getAnimate() {
        return this.animate;
    }

    /* JADX INFO: renamed from: isActive, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    public final void setActive(boolean z) {
        this.isActive = z;
    }

    /* JADX INFO: renamed from: isTransitioningLeft, reason: from getter */
    public final Boolean getIsTransitioningLeft() {
        return this.isTransitioningLeft;
    }
}
