package com.cccis.cccone.views.workFile.areas.photos.viewModels;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoSharingType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0002*\u00020\u0001¨\u0006\u0004"}, d2 = {"toSharingType", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingType;", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingViewType;", "toViewType", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PhotoSharingTypeKt {
    public static final PhotoSharingType toSharingType(PhotoSharingViewType photoSharingViewType) {
        Intrinsics.checkNotNullParameter(photoSharingViewType, "<this>");
        return (PhotoSharingType) photoSharingViewType;
    }

    public static final PhotoSharingViewType toViewType(PhotoSharingType photoSharingType) {
        Intrinsics.checkNotNullParameter(photoSharingType, "<this>");
        return (PhotoSharingViewType) photoSharingType;
    }
}
