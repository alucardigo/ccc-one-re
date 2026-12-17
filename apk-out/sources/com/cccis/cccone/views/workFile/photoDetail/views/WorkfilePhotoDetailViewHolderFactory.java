package com.cccis.cccone.views.workFile.photoDetail.views;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.cccis.cccone.app.ui.ViewTemplateSelector;
import com.cccis.cccone.views.workFile.photoDetail.fuel.WorkfilePhotoDetailFuelViewHolder;
import com.cccis.cccone.views.workFile.photoDetail.fuel.WorkfilePhotoDetailViewState;
import com.cccis.cccone.views.workFile.photoDetail.label.WorkfilePhotoDetailLabelViewHolder;
import com.cccis.cccone.views.workFile.photoDetail.license.WorkfilePhotoDetailLicensePlateViewHolder;
import com.cccis.cccone.views.workFile.photoDetail.odometer.WorkfilePhotoDetailOdometerViewHolder;
import com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel;
import com.cccis.cccone.views.workFile.photoViewer.controller.IWorkfilePhotoViewerHost;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfilePhotoDetailViewHolderFactory.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ(\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00110\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoDetail/views/WorkfilePhotoDetailViewHolderFactory;", "", "context", "Landroid/content/Context;", "dataTemplateSelector", "Lcom/cccis/cccone/app/ui/ViewTemplateSelector;", "imageLoader", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "resolver", "Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;", "photoViewerHost", "Lcom/cccis/cccone/views/workFile/photoViewer/controller/IWorkfilePhotoViewerHost;", "<init>", "(Landroid/content/Context;Lcom/cccis/cccone/app/ui/ViewTemplateSelector;Lcom/cccis/framework/core/android/imaging/ImageLoader;Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;Lcom/cccis/cccone/views/workFile/photoViewer/controller/IWorkfilePhotoViewerHost;)V", "createInstanceForViewType", "Lcom/cccis/cccone/views/workFile/photoDetail/views/WorkfilePhotoDetailViewHolder;", "Lcom/cccis/cccone/views/workFile/photoDetail/fuel/WorkfilePhotoDetailViewState;", "Lcom/cccis/cccone/views/workFile/photoDetail/viewModel/WorkfilePhotoDetailViewModel;", "viewType", "", "parent", "Landroid/view/ViewGroup;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfilePhotoDetailViewHolderFactory {
    public static final int $stable = 8;
    private final Context context;
    private final ViewTemplateSelector dataTemplateSelector;
    private final ImageLoader imageLoader;
    private final IWorkfilePhotoViewerHost photoViewerHost;
    private final AttachmentResourceResolver resolver;

    public WorkfilePhotoDetailViewHolderFactory(Context context, ViewTemplateSelector dataTemplateSelector, ImageLoader imageLoader, AttachmentResourceResolver resolver, IWorkfilePhotoViewerHost photoViewerHost) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataTemplateSelector, "dataTemplateSelector");
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter(photoViewerHost, "photoViewerHost");
        this.context = context;
        this.dataTemplateSelector = dataTemplateSelector;
        this.imageLoader = imageLoader;
        this.resolver = resolver;
        this.photoViewerHost = photoViewerHost;
    }

    public final WorkfilePhotoDetailViewHolder<WorkfilePhotoDetailViewState, WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState>> createInstanceForViewType(int viewType, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewForViewType = this.dataTemplateSelector.getViewForViewType(viewType, parent);
        Intrinsics.checkNotNull(viewForViewType, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewForViewType;
        if (viewType == 1) {
            return new WorkfilePhotoDetailOdometerViewHolder(viewGroup, this.context, this.imageLoader, this.resolver);
        }
        if (viewType == 2) {
            return new WorkfilePhotoDetailFuelViewHolder(viewGroup, this.context, this.imageLoader, this.resolver);
        }
        if (viewType == 3) {
            return new WorkfilePhotoDetailLicensePlateViewHolder(viewGroup, this.context, this.imageLoader, this.resolver, this.photoViewerHost);
        }
        if (viewType != 4) {
            Context context = this.context;
            ImageLoader imageLoader = this.imageLoader;
            AttachmentResourceResolver attachmentResourceResolver = this.resolver;
            Object obj = this.photoViewerHost;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.app.Activity");
            return new WorkfilePhotoDetailLabelViewHolder(viewGroup, context, imageLoader, attachmentResourceResolver, (Activity) obj);
        }
        Context context2 = this.context;
        ImageLoader imageLoader2 = this.imageLoader;
        AttachmentResourceResolver attachmentResourceResolver2 = this.resolver;
        Object obj2 = this.photoViewerHost;
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.app.Activity");
        return new WorkfilePhotoDetailLabelViewHolder(viewGroup, context2, imageLoader2, attachmentResourceResolver2, (Activity) obj2);
    }
}
