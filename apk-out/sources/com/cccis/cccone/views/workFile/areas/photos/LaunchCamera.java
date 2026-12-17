package com.cccis.cccone.views.workFile.areas.photos;

import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoThumbnailViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotosViewEvent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/LaunchCamera;", "Lcom/cccis/cccone/views/workFile/areas/photos/PhotosViewEvent;", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailViewModel;", "isMultiShot", "", "scrollToBottom", "<init>", "(Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailViewModel;ZZ)V", "getViewModel", "()Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailViewModel;", "()Z", "getScrollToBottom", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LaunchCamera extends PhotosViewEvent {
    public static final int $stable = 8;
    private final boolean isMultiShot;
    private final boolean scrollToBottom;
    private final PhotoThumbnailViewModel viewModel;

    public static /* synthetic */ LaunchCamera copy$default(LaunchCamera launchCamera, PhotoThumbnailViewModel photoThumbnailViewModel, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            photoThumbnailViewModel = launchCamera.viewModel;
        }
        if ((i & 2) != 0) {
            z = launchCamera.isMultiShot;
        }
        if ((i & 4) != 0) {
            z2 = launchCamera.scrollToBottom;
        }
        return launchCamera.copy(photoThumbnailViewModel, z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PhotoThumbnailViewModel getViewModel() {
        return this.viewModel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsMultiShot() {
        return this.isMultiShot;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getScrollToBottom() {
        return this.scrollToBottom;
    }

    public final LaunchCamera copy(PhotoThumbnailViewModel viewModel, boolean isMultiShot, boolean scrollToBottom) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return new LaunchCamera(viewModel, isMultiShot, scrollToBottom);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LaunchCamera)) {
            return false;
        }
        LaunchCamera launchCamera = (LaunchCamera) other;
        return Intrinsics.areEqual(this.viewModel, launchCamera.viewModel) && this.isMultiShot == launchCamera.isMultiShot && this.scrollToBottom == launchCamera.scrollToBottom;
    }

    public int hashCode() {
        return (((this.viewModel.hashCode() * 31) + Boolean.hashCode(this.isMultiShot)) * 31) + Boolean.hashCode(this.scrollToBottom);
    }

    public String toString() {
        return "LaunchCamera(viewModel=" + this.viewModel + ", isMultiShot=" + this.isMultiShot + ", scrollToBottom=" + this.scrollToBottom + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchCamera(PhotoThumbnailViewModel viewModel, boolean z, boolean z2) {
        super(null);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
        this.isMultiShot = z;
        this.scrollToBottom = z2;
    }

    public final boolean getScrollToBottom() {
        return this.scrollToBottom;
    }

    public final PhotoThumbnailViewModel getViewModel() {
        return this.viewModel;
    }

    public final boolean isMultiShot() {
        return this.isMultiShot;
    }
}
