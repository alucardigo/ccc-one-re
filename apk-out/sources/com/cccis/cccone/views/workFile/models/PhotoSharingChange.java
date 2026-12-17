package com.cccis.cccone.views.workFile.models;

import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoSharingType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfilePhotosModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/views/workFile/models/PhotoSharingChange;", "", "type", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingType;", "enabled", "", "<init>", "(Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingType;Z)V", "getType", "()Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingType;", "getEnabled", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PhotoSharingChange {
    public static final int $stable = 8;
    private final boolean enabled;
    private final PhotoSharingType type;

    public static /* synthetic */ PhotoSharingChange copy$default(PhotoSharingChange photoSharingChange, PhotoSharingType photoSharingType, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            photoSharingType = photoSharingChange.type;
        }
        if ((i & 2) != 0) {
            z = photoSharingChange.enabled;
        }
        return photoSharingChange.copy(photoSharingType, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PhotoSharingType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    public final PhotoSharingChange copy(PhotoSharingType type, boolean enabled) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new PhotoSharingChange(type, enabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoSharingChange)) {
            return false;
        }
        PhotoSharingChange photoSharingChange = (PhotoSharingChange) other;
        return Intrinsics.areEqual(this.type, photoSharingChange.type) && this.enabled == photoSharingChange.enabled;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + Boolean.hashCode(this.enabled);
    }

    public String toString() {
        return "PhotoSharingChange(type=" + this.type + ", enabled=" + this.enabled + ")";
    }

    public PhotoSharingChange(PhotoSharingType type, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.enabled = z;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final PhotoSharingType getType() {
        return this.type;
    }
}
