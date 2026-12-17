package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.complete;

import kotlin.Metadata;

/* JADX INFO: compiled from: FastPhotoCompleteActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/complete/FastPhotoCompleteExtra;", "", "photosTime", "", "photosCount", "workFileId", "", "<init>", "(IIJ)V", "getPhotosTime", "()I", "getPhotosCount", "getWorkFileId", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FastPhotoCompleteExtra {
    public static final int $stable = 0;
    private final int photosCount;
    private final int photosTime;
    private final long workFileId;

    public static /* synthetic */ FastPhotoCompleteExtra copy$default(FastPhotoCompleteExtra fastPhotoCompleteExtra, int i, int i2, long j, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = fastPhotoCompleteExtra.photosTime;
        }
        if ((i3 & 2) != 0) {
            i2 = fastPhotoCompleteExtra.photosCount;
        }
        if ((i3 & 4) != 0) {
            j = fastPhotoCompleteExtra.workFileId;
        }
        return fastPhotoCompleteExtra.copy(i, i2, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPhotosTime() {
        return this.photosTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPhotosCount() {
        return this.photosCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getWorkFileId() {
        return this.workFileId;
    }

    public final FastPhotoCompleteExtra copy(int photosTime, int photosCount, long workFileId) {
        return new FastPhotoCompleteExtra(photosTime, photosCount, workFileId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FastPhotoCompleteExtra)) {
            return false;
        }
        FastPhotoCompleteExtra fastPhotoCompleteExtra = (FastPhotoCompleteExtra) other;
        return this.photosTime == fastPhotoCompleteExtra.photosTime && this.photosCount == fastPhotoCompleteExtra.photosCount && this.workFileId == fastPhotoCompleteExtra.workFileId;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.photosTime) * 31) + Integer.hashCode(this.photosCount)) * 31) + Long.hashCode(this.workFileId);
    }

    public String toString() {
        return "FastPhotoCompleteExtra(photosTime=" + this.photosTime + ", photosCount=" + this.photosCount + ", workFileId=" + this.workFileId + ")";
    }

    public FastPhotoCompleteExtra(int i, int i2, long j) {
        this.photosTime = i;
        this.photosCount = i2;
        this.workFileId = j;
    }

    public final int getPhotosCount() {
        return this.photosCount;
    }

    public final int getPhotosTime() {
        return this.photosTime;
    }

    public final long getWorkFileId() {
        return this.workFileId;
    }
}
