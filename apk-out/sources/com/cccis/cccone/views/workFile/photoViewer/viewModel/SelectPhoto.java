package com.cccis.cccone.views.workFile.photoViewer.viewModel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: WorkfilePhotoViewerViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/SelectPhoto;", "", "position", "", "shouldAnimateScroll", "", "<init>", "(IZ)V", "getPosition", "()I", "getShouldAnimateScroll", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SelectPhoto {
    public static final int $stable = 0;
    private final int position;
    private final boolean shouldAnimateScroll;

    public static /* synthetic */ SelectPhoto copy$default(SelectPhoto selectPhoto, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = selectPhoto.position;
        }
        if ((i2 & 2) != 0) {
            z = selectPhoto.shouldAnimateScroll;
        }
        return selectPhoto.copy(i, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getShouldAnimateScroll() {
        return this.shouldAnimateScroll;
    }

    public final SelectPhoto copy(int position, boolean shouldAnimateScroll) {
        return new SelectPhoto(position, shouldAnimateScroll);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectPhoto)) {
            return false;
        }
        SelectPhoto selectPhoto = (SelectPhoto) other;
        return this.position == selectPhoto.position && this.shouldAnimateScroll == selectPhoto.shouldAnimateScroll;
    }

    public int hashCode() {
        return (Integer.hashCode(this.position) * 31) + Boolean.hashCode(this.shouldAnimateScroll);
    }

    public String toString() {
        return "SelectPhoto(position=" + this.position + ", shouldAnimateScroll=" + this.shouldAnimateScroll + ")";
    }

    public SelectPhoto(int i, boolean z) {
        this.position = i;
        this.shouldAnimateScroll = z;
    }

    public /* synthetic */ SelectPhoto(int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? true : z);
    }

    public final int getPosition() {
        return this.position;
    }

    public final boolean getShouldAnimateScroll() {
        return this.shouldAnimateScroll;
    }
}
