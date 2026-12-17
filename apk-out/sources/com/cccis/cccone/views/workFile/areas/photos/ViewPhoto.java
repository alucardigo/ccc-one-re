package com.cccis.cccone.views.workFile.areas.photos;

import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoThumbnailViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotosViewEvent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/ViewPhoto;", "Lcom/cccis/cccone/views/workFile/areas/photos/PhotosViewEvent;", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailViewModel;", "<init>", "(Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailViewModel;)V", "getViewModel", "()Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailViewModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ViewPhoto extends PhotosViewEvent {
    public static final int $stable = 8;
    private final PhotoThumbnailViewModel viewModel;

    public static /* synthetic */ ViewPhoto copy$default(ViewPhoto viewPhoto, PhotoThumbnailViewModel photoThumbnailViewModel, int i, Object obj) {
        if ((i & 1) != 0) {
            photoThumbnailViewModel = viewPhoto.viewModel;
        }
        return viewPhoto.copy(photoThumbnailViewModel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PhotoThumbnailViewModel getViewModel() {
        return this.viewModel;
    }

    public final ViewPhoto copy(PhotoThumbnailViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return new ViewPhoto(viewModel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ViewPhoto) && Intrinsics.areEqual(this.viewModel, ((ViewPhoto) other).viewModel);
    }

    public int hashCode() {
        return this.viewModel.hashCode();
    }

    public String toString() {
        return "ViewPhoto(viewModel=" + this.viewModel + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewPhoto(PhotoThumbnailViewModel viewModel) {
        super(null);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
    }

    public final PhotoThumbnailViewModel getViewModel() {
        return this.viewModel;
    }
}
