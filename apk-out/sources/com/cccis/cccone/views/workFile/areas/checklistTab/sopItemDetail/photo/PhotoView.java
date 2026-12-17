package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.photo;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.cccis.cccone.databinding.PhotoViewLayoutBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoOverlay.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/photo/PhotoView;", "Landroid/widget/FrameLayout;", "ctx", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "binding", "Lcom/cccis/cccone/databinding/PhotoViewLayoutBinding;", "imageView", "Landroid/widget/ImageView;", "getImageView", "()Landroid/widget/ImageView;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoView extends FrameLayout {
    public static final int $stable = 8;
    private final PhotoViewLayoutBinding binding;
    private final ImageView imageView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoView(Context ctx) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        PhotoViewLayoutBinding photoViewLayoutBindingInflate = PhotoViewLayoutBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(photoViewLayoutBindingInflate, "inflate(...)");
        this.binding = photoViewLayoutBindingInflate;
        ImageView photoImageView = photoViewLayoutBindingInflate.photoImageView;
        Intrinsics.checkNotNullExpressionValue(photoImageView, "photoImageView");
        this.imageView = photoImageView;
    }

    public final ImageView getImageView() {
        return this.imageView;
    }
}
