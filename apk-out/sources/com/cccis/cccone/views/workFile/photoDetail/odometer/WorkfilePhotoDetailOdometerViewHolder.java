package com.cccis.cccone.views.workFile.photoDetail.odometer;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.databinding.DataBindingUtil;
import com.cccis.cccone.databinding.WorkfilePhotoDetailOdometerLayoutBinding;
import com.cccis.cccone.views.workFile.photoDetail.views.WorkfilePhotoDetailViewHolder;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.core.common.extensions.View_UtilKt;
import com.cccis.framework.ui.widget.ClearableEditTextController;
import com.cccis.framework.ui.widget.TouchImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfilePhotoDetailOdometerViewHolder.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B'\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0003H\u0016R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoDetail/odometer/WorkfilePhotoDetailOdometerViewHolder;", "Lcom/cccis/cccone/views/workFile/photoDetail/views/WorkfilePhotoDetailViewHolder;", "Lcom/cccis/cccone/views/workFile/photoDetail/odometer/OdometerViewState;", "Lcom/cccis/cccone/views/workFile/photoDetail/odometer/WorkfileOdometerDetailViewModel;", "itemView", "Landroid/view/ViewGroup;", "context", "Landroid/content/Context;", "loader", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "attachmentResolver", "Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;", "<init>", "(Landroid/view/ViewGroup;Landroid/content/Context;Lcom/cccis/framework/core/android/imaging/ImageLoader;Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;)V", "binding", "Lcom/cccis/cccone/databinding/WorkfilePhotoDetailOdometerLayoutBinding;", "getBinding", "()Lcom/cccis/cccone/databinding/WorkfilePhotoDetailOdometerLayoutBinding;", "setBinding", "(Lcom/cccis/cccone/databinding/WorkfilePhotoDetailOdometerLayoutBinding;)V", "setupBinding", "", "bindViewModel", "viewModel", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfilePhotoDetailOdometerViewHolder extends WorkfilePhotoDetailViewHolder<OdometerViewState, WorkfileOdometerDetailViewModel> {
    public static final int $stable = 8;
    private WorkfilePhotoDetailOdometerLayoutBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfilePhotoDetailOdometerViewHolder(ViewGroup itemView, Context context, ImageLoader loader, AttachmentResourceResolver attachmentResolver) {
        super(itemView, context, loader, attachmentResolver);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(loader, "loader");
        Intrinsics.checkNotNullParameter(attachmentResolver, "attachmentResolver");
    }

    public final WorkfilePhotoDetailOdometerLayoutBinding getBinding() {
        return this.binding;
    }

    public final void setBinding(WorkfilePhotoDetailOdometerLayoutBinding workfilePhotoDetailOdometerLayoutBinding) {
        this.binding = workfilePhotoDetailOdometerLayoutBinding;
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.views.WorkfilePhotoDetailViewHolder
    public void setupBinding() {
        ViewGroup photoDetailLayout = getPhotoDetailLayout();
        if (photoDetailLayout != null) {
            WorkfilePhotoDetailOdometerLayoutBinding workfilePhotoDetailOdometerLayoutBinding = (WorkfilePhotoDetailOdometerLayoutBinding) DataBindingUtil.bind(photoDetailLayout);
            if (workfilePhotoDetailOdometerLayoutBinding != null) {
                workfilePhotoDetailOdometerLayoutBinding.setImageLoader(getLoader());
                workfilePhotoDetailOdometerLayoutBinding.setResolver(getAttachmentResolver());
                workfilePhotoDetailOdometerLayoutBinding.setLifecycleOwner(getLifecycleOwner());
                Context context = photoDetailLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                workfilePhotoDetailOdometerLayoutBinding.setClearTextController(new ClearableEditTextController(context, 0, 2, null));
            } else {
                workfilePhotoDetailOdometerLayoutBinding = null;
            }
            this.binding = workfilePhotoDetailOdometerLayoutBinding;
        }
    }

    @Override // com.cccis.framework.ui.util.ViewHolderBase
    public void bindViewModel(WorkfileOdometerDetailViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        WorkfilePhotoDetailOdometerLayoutBinding workfilePhotoDetailOdometerLayoutBinding = this.binding;
        if (workfilePhotoDetailOdometerLayoutBinding != null) {
            ProgressBar progress = workfilePhotoDetailOdometerLayoutBinding.progress;
            Intrinsics.checkNotNullExpressionValue(progress, "progress");
            View_UtilKt.show(progress);
            workfilePhotoDetailOdometerLayoutBinding.setViewModel(viewModel);
            OdometerViewState value = viewModel.getState().getValue();
            workfilePhotoDetailOdometerLayoutBinding.setPhotoSharingViewState(value != null ? value.getPhotoSharingState() : null);
            TouchImageView photoDetailImageView = workfilePhotoDetailOdometerLayoutBinding.photoDetailImageView;
            Intrinsics.checkNotNullExpressionValue(photoDetailImageView, "photoDetailImageView");
            configureImageView(photoDetailImageView);
        }
    }
}
