package com.cccis.cccone.views.workFile.areas.photos.controls;

import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoThumbnailViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoGroup.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/controls/PhotoGroup;", "", "first", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailViewModel;", "second", "third", "<init>", "(Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailViewModel;Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailViewModel;Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailViewModel;)V", "getFirst", "()Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailViewModel;", "getSecond", "getThird", "secondAvailable", "", "getSecondAvailable", "()Z", "thirdAvailable", "getThirdAvailable", "count", "", "getCount", "()I", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PhotoGroup {
    private final int count;
    private final PhotoThumbnailViewModel first;
    private final PhotoThumbnailViewModel second;
    private final boolean secondAvailable;
    private final PhotoThumbnailViewModel third;
    private final boolean thirdAvailable;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public static /* synthetic */ PhotoGroup copy$default(PhotoGroup photoGroup, PhotoThumbnailViewModel photoThumbnailViewModel, PhotoThumbnailViewModel photoThumbnailViewModel2, PhotoThumbnailViewModel photoThumbnailViewModel3, int i, Object obj) {
        if ((i & 1) != 0) {
            photoThumbnailViewModel = photoGroup.first;
        }
        if ((i & 2) != 0) {
            photoThumbnailViewModel2 = photoGroup.second;
        }
        if ((i & 4) != 0) {
            photoThumbnailViewModel3 = photoGroup.third;
        }
        return photoGroup.copy(photoThumbnailViewModel, photoThumbnailViewModel2, photoThumbnailViewModel3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PhotoThumbnailViewModel getFirst() {
        return this.first;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PhotoThumbnailViewModel getSecond() {
        return this.second;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PhotoThumbnailViewModel getThird() {
        return this.third;
    }

    public final PhotoGroup copy(PhotoThumbnailViewModel first, PhotoThumbnailViewModel second, PhotoThumbnailViewModel third) {
        Intrinsics.checkNotNullParameter(first, "first");
        return new PhotoGroup(first, second, third);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoGroup)) {
            return false;
        }
        PhotoGroup photoGroup = (PhotoGroup) other;
        return Intrinsics.areEqual(this.first, photoGroup.first) && Intrinsics.areEqual(this.second, photoGroup.second) && Intrinsics.areEqual(this.third, photoGroup.third);
    }

    public int hashCode() {
        int iHashCode = this.first.hashCode() * 31;
        PhotoThumbnailViewModel photoThumbnailViewModel = this.second;
        int iHashCode2 = (iHashCode + (photoThumbnailViewModel == null ? 0 : photoThumbnailViewModel.hashCode())) * 31;
        PhotoThumbnailViewModel photoThumbnailViewModel2 = this.third;
        return iHashCode2 + (photoThumbnailViewModel2 != null ? photoThumbnailViewModel2.hashCode() : 0);
    }

    public String toString() {
        return "PhotoGroup(first=" + this.first + ", second=" + this.second + ", third=" + this.third + ")";
    }

    public PhotoGroup(PhotoThumbnailViewModel first, PhotoThumbnailViewModel photoThumbnailViewModel, PhotoThumbnailViewModel photoThumbnailViewModel2) {
        Intrinsics.checkNotNullParameter(first, "first");
        this.first = first;
        this.second = photoThumbnailViewModel;
        this.third = photoThumbnailViewModel2;
        int i = 1;
        boolean z = photoThumbnailViewModel != null;
        this.secondAvailable = z;
        boolean z2 = photoThumbnailViewModel2 != null;
        this.thirdAvailable = z2;
        if (z && z2) {
            i = 3;
        } else if (z) {
            i = 2;
        }
        this.count = i;
    }

    public final PhotoThumbnailViewModel getFirst() {
        return this.first;
    }

    public final PhotoThumbnailViewModel getSecond() {
        return this.second;
    }

    public final PhotoThumbnailViewModel getThird() {
        return this.third;
    }

    public final boolean getSecondAvailable() {
        return this.secondAvailable;
    }

    public final boolean getThirdAvailable() {
        return this.thirdAvailable;
    }

    public final int getCount() {
        return this.count;
    }

    /* JADX INFO: compiled from: PhotoGroup.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/controls/PhotoGroup$Companion;", "", "<init>", "()V", "group", "", "Lcom/cccis/cccone/views/workFile/areas/photos/controls/PhotoGroup;", "list", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<PhotoGroup> group(List<PhotoThumbnailViewModel> list) {
            PhotoGroup photoGroup;
            Intrinsics.checkNotNullParameter(list, "list");
            List<List> listChunked = CollectionsKt.chunked(list, 3);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listChunked, 10));
            for (List list2 : listChunked) {
                int size = list2.size();
                if (size == 1) {
                    photoGroup = new PhotoGroup((PhotoThumbnailViewModel) list2.get(0), null, null);
                } else if (size == 2) {
                    photoGroup = new PhotoGroup((PhotoThumbnailViewModel) list2.get(0), (PhotoThumbnailViewModel) list2.get(1), null);
                } else if (size == 3) {
                    photoGroup = new PhotoGroup((PhotoThumbnailViewModel) list2.get(0), (PhotoThumbnailViewModel) list2.get(1), (PhotoThumbnailViewModel) list2.get(2));
                } else {
                    throw new RuntimeException("List.chunked(3) sublist.size=" + list2.size());
                }
                arrayList.add(photoGroup);
            }
            return arrayList;
        }
    }
}
