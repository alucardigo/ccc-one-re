package com.cccis.framework.camera.ui.thumbnails;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.DataBindingUtil;
import com.cccis.framework.camera.R;
import com.cccis.framework.camera.databinding.CameraThumbnailViewBinding;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.ui.util.ViewHolderBase;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraThumbnailsViewHolder.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/cccis/framework/camera/ui/thumbnails/ThumbnailViewHolder;", "Lcom/cccis/framework/ui/util/ViewHolderBase;", "Lcom/cccis/framework/camera/ui/thumbnails/ThumbnailViewModel;", "itemView", "Landroid/view/View;", "imageLoader", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "resourceResolver", "Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;", "<init>", "(Landroid/view/View;Lcom/cccis/framework/core/android/imaging/ImageLoader;Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;)V", "bindViewModel", "", "viewModel", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ThumbnailViewHolder extends ViewHolderBase<ThumbnailViewModel> {
    private final ImageLoader imageLoader;
    private final AttachmentResourceResolver resourceResolver;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThumbnailViewHolder(View itemView, ImageLoader imageLoader, AttachmentResourceResolver resourceResolver) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        Intrinsics.checkNotNullParameter(resourceResolver, "resourceResolver");
        this.imageLoader = imageLoader;
        this.resourceResolver = resourceResolver;
    }

    @Override // com.cccis.framework.ui.util.ViewHolderBase
    public void bindViewModel(ThumbnailViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (viewModel.getBitmap() != null) {
            ((ImageView) this.itemView.findViewById(R.id.imageView)).setImageBitmap(viewModel.getBitmap());
            return;
        }
        CameraThumbnailViewBinding cameraThumbnailViewBinding = (CameraThumbnailViewBinding) DataBindingUtil.bind(this.itemView);
        if (cameraThumbnailViewBinding != null) {
            cameraThumbnailViewBinding.setViewModel(viewModel);
            cameraThumbnailViewBinding.setImageLoader(this.imageLoader);
            cameraThumbnailViewBinding.setResolver(this.resourceResolver);
        }
    }
}
