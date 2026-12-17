package com.cccis.cccone.views.workFile.photoDetail.license;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.databinding.DataBindingUtil;
import com.cccis.cccone.databinding.WorkfilePhotoDetailLicenseLayoutBinding;
import com.cccis.cccone.views.workFile.photoDetail.views.WorkfilePhotoDetailViewHolder;
import com.cccis.cccone.views.workFile.photoViewer.controller.IWorkfilePhotoViewerHost;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.core.common.extensions.View_UtilKt;
import com.cccis.framework.ui.widget.ClearableEditTextController;
import com.cccis.framework.ui.widget.TouchImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfilePhotoDetailLicensePlateViewHolder.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010 \u001a\u00020!H\u0016J\u0010\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0003H\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006$"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfilePhotoDetailLicensePlateViewHolder;", "Lcom/cccis/cccone/views/workFile/photoDetail/views/WorkfilePhotoDetailViewHolder;", "Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfileLicensePlatePhotoDetailViewState;", "Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfileLicensePlatePhotoDetailViewModel;", "itemView", "Landroid/view/ViewGroup;", "context", "Landroid/content/Context;", "loader", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "attachmentResolver", "Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;", "photoViewerHost", "Lcom/cccis/cccone/views/workFile/photoViewer/controller/IWorkfilePhotoViewerHost;", "<init>", "(Landroid/view/ViewGroup;Landroid/content/Context;Lcom/cccis/framework/core/android/imaging/ImageLoader;Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;Lcom/cccis/cccone/views/workFile/photoViewer/controller/IWorkfilePhotoViewerHost;)V", "binding", "Lcom/cccis/cccone/databinding/WorkfilePhotoDetailLicenseLayoutBinding;", "getBinding", "()Lcom/cccis/cccone/databinding/WorkfilePhotoDetailLicenseLayoutBinding;", "setBinding", "(Lcom/cccis/cccone/databinding/WorkfilePhotoDetailLicenseLayoutBinding;)V", "controller", "Lcom/cccis/cccone/views/workFile/photoDetail/license/LicensePlateBindingController;", "getController", "()Lcom/cccis/cccone/views/workFile/photoDetail/license/LicensePlateBindingController;", "setController", "(Lcom/cccis/cccone/views/workFile/photoDetail/license/LicensePlateBindingController;)V", "clearController", "Lcom/cccis/framework/ui/widget/ClearableEditTextController;", "getClearController", "()Lcom/cccis/framework/ui/widget/ClearableEditTextController;", "setupBinding", "", "bindViewModel", "viewModel", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfilePhotoDetailLicensePlateViewHolder extends WorkfilePhotoDetailViewHolder<WorkfileLicensePlatePhotoDetailViewState, WorkfileLicensePlatePhotoDetailViewModel> {
    public static final int $stable = 8;
    private WorkfilePhotoDetailLicenseLayoutBinding binding;
    private final ClearableEditTextController clearController;
    private LicensePlateBindingController controller;
    private final IWorkfilePhotoViewerHost photoViewerHost;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfilePhotoDetailLicensePlateViewHolder(ViewGroup itemView, Context context, ImageLoader loader, AttachmentResourceResolver attachmentResolver, IWorkfilePhotoViewerHost photoViewerHost) {
        super(itemView, context, loader, attachmentResolver);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(loader, "loader");
        Intrinsics.checkNotNullParameter(attachmentResolver, "attachmentResolver");
        Intrinsics.checkNotNullParameter(photoViewerHost, "photoViewerHost");
        this.photoViewerHost = photoViewerHost;
        Object lifecycleOwner = getLifecycleOwner();
        Intrinsics.checkNotNull(lifecycleOwner, "null cannot be cast to non-null type android.content.Context");
        this.clearController = new ClearableEditTextController((Context) lifecycleOwner, 0, 2, null);
    }

    public final WorkfilePhotoDetailLicenseLayoutBinding getBinding() {
        return this.binding;
    }

    public final void setBinding(WorkfilePhotoDetailLicenseLayoutBinding workfilePhotoDetailLicenseLayoutBinding) {
        this.binding = workfilePhotoDetailLicenseLayoutBinding;
    }

    public final LicensePlateBindingController getController() {
        return this.controller;
    }

    public final void setController(LicensePlateBindingController licensePlateBindingController) {
        this.controller = licensePlateBindingController;
    }

    public final ClearableEditTextController getClearController() {
        return this.clearController;
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.views.WorkfilePhotoDetailViewHolder
    public void setupBinding() {
        ViewGroup photoDetailLayout = getPhotoDetailLayout();
        if (photoDetailLayout != null) {
            WorkfilePhotoDetailLicenseLayoutBinding workfilePhotoDetailLicenseLayoutBinding = (WorkfilePhotoDetailLicenseLayoutBinding) DataBindingUtil.bind(photoDetailLayout);
            if (workfilePhotoDetailLicenseLayoutBinding != null) {
                workfilePhotoDetailLicenseLayoutBinding.setImageLoader(getLoader());
                workfilePhotoDetailLicenseLayoutBinding.setResolver(getAttachmentResolver());
                workfilePhotoDetailLicenseLayoutBinding.editor.setClearController(this.clearController);
                workfilePhotoDetailLicenseLayoutBinding.editor.setPhotoHost(this.photoViewerHost);
                workfilePhotoDetailLicenseLayoutBinding.setLifecycleOwner(getLifecycleOwner());
                workfilePhotoDetailLicenseLayoutBinding.editor.setLifecycleOwner(getLifecycleOwner());
            } else {
                workfilePhotoDetailLicenseLayoutBinding = null;
            }
            this.binding = workfilePhotoDetailLicenseLayoutBinding;
        }
    }

    @Override // com.cccis.framework.ui.util.ViewHolderBase
    public void bindViewModel(WorkfileLicensePlatePhotoDetailViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        WorkfilePhotoDetailLicenseLayoutBinding workfilePhotoDetailLicenseLayoutBinding = this.binding;
        if (workfilePhotoDetailLicenseLayoutBinding != null) {
            ProgressBar progress = workfilePhotoDetailLicenseLayoutBinding.progress;
            Intrinsics.checkNotNullExpressionValue(progress, "progress");
            View_UtilKt.show(progress);
            workfilePhotoDetailLicenseLayoutBinding.setViewModel(viewModel);
            workfilePhotoDetailLicenseLayoutBinding.setViewState(viewModel.getState().getValue());
            WorkfileLicensePlatePhotoDetailViewState value = viewModel.getState().getValue();
            workfilePhotoDetailLicenseLayoutBinding.setPhotoSharingViewState(value != null ? value.getPhotoSharingState() : null);
            TouchImageView photoDetailImageView = workfilePhotoDetailLicenseLayoutBinding.photoDetailImageView;
            Intrinsics.checkNotNullExpressionValue(photoDetailImageView, "photoDetailImageView");
            configureImageView(photoDetailImageView);
            if (this.controller == null) {
                this.controller = new LicensePlateBindingController(workfilePhotoDetailLicenseLayoutBinding, viewModel, getLifecycleOwner());
            }
            LicensePlateBindingController licensePlateBindingController = this.controller;
            if (licensePlateBindingController != null) {
                licensePlateBindingController.attach();
            }
        }
    }
}
