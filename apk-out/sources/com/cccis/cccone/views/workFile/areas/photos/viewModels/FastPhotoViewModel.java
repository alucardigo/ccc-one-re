package com.cccis.cccone.views.workFile.areas.photos.viewModels;

import com.google.firebase.perf.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FastPhotoViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/FastPhotoViewModel;", "", "sharingType", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingViewType;", "<init>", "(Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingViewType;)V", "getSharingType", "()Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingViewType;", Constants.ENABLE_DISABLE, "", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FastPhotoViewModel {
    private final boolean isEnabled;
    private final PhotoSharingViewType sharingType;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public static /* synthetic */ FastPhotoViewModel copy$default(FastPhotoViewModel fastPhotoViewModel, PhotoSharingViewType photoSharingViewType, int i, Object obj) {
        if ((i & 1) != 0) {
            photoSharingViewType = fastPhotoViewModel.sharingType;
        }
        return fastPhotoViewModel.copy(photoSharingViewType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PhotoSharingViewType getSharingType() {
        return this.sharingType;
    }

    public final FastPhotoViewModel copy(PhotoSharingViewType sharingType) {
        Intrinsics.checkNotNullParameter(sharingType, "sharingType");
        return new FastPhotoViewModel(sharingType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FastPhotoViewModel) && Intrinsics.areEqual(this.sharingType, ((FastPhotoViewModel) other).sharingType);
    }

    public int hashCode() {
        return this.sharingType.hashCode();
    }

    public String toString() {
        return "FastPhotoViewModel(sharingType=" + this.sharingType + ")";
    }

    public FastPhotoViewModel(PhotoSharingViewType sharingType) {
        Intrinsics.checkNotNullParameter(sharingType, "sharingType");
        this.sharingType = sharingType;
        this.isEnabled = Intrinsics.areEqual(sharingType, PhotoSharingType.All.INSTANCE);
    }

    public final PhotoSharingViewType getSharingType() {
        return this.sharingType;
    }

    /* JADX INFO: renamed from: isEnabled, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* JADX INFO: compiled from: FastPhotoViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/FastPhotoViewModel$Companion;", "", "<init>", "()V", "create", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/FastPhotoViewModel;", "sharingType", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingViewType;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FastPhotoViewModel create(PhotoSharingViewType sharingType) {
            Intrinsics.checkNotNullParameter(sharingType, "sharingType");
            return new FastPhotoViewModel(sharingType);
        }
    }
}
