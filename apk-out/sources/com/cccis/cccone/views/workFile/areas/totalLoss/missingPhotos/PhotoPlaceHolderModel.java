package com.cccis.cccone.views.workFile.areas.totalLoss.missingPhotos;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoPlaceHolderModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/totalLoss/missingPhotos/PhotoPlaceHolderModel;", "", "type", "Lcom/cccis/cccone/views/workFile/areas/totalLoss/missingPhotos/PhotoPlaceHolderType;", "<init>", "(Lcom/cccis/cccone/views/workFile/areas/totalLoss/missingPhotos/PhotoPlaceHolderType;)V", "getType", "()Lcom/cccis/cccone/views/workFile/areas/totalLoss/missingPhotos/PhotoPlaceHolderType;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PhotoPlaceHolderModel {
    public static final int $stable = 0;
    private final PhotoPlaceHolderType type;

    public static /* synthetic */ PhotoPlaceHolderModel copy$default(PhotoPlaceHolderModel photoPlaceHolderModel, PhotoPlaceHolderType photoPlaceHolderType, int i, Object obj) {
        if ((i & 1) != 0) {
            photoPlaceHolderType = photoPlaceHolderModel.type;
        }
        return photoPlaceHolderModel.copy(photoPlaceHolderType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PhotoPlaceHolderType getType() {
        return this.type;
    }

    public final PhotoPlaceHolderModel copy(PhotoPlaceHolderType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new PhotoPlaceHolderModel(type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PhotoPlaceHolderModel) && this.type == ((PhotoPlaceHolderModel) other).type;
    }

    public int hashCode() {
        return this.type.hashCode();
    }

    public String toString() {
        return "PhotoPlaceHolderModel(type=" + this.type + ")";
    }

    public PhotoPlaceHolderModel(PhotoPlaceHolderType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
    }

    public final PhotoPlaceHolderType getType() {
        return this.type;
    }
}
