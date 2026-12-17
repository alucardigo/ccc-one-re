package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.widget;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FastPhotoTransitionView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/widget/FastPhotoTransitionModel;", "", "leftItem", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/widget/FastPhotoTransitionItemModel;", "centerItem", "rightItem", "<init>", "(Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/widget/FastPhotoTransitionItemModel;Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/widget/FastPhotoTransitionItemModel;Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/widget/FastPhotoTransitionItemModel;)V", "getLeftItem", "()Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/widget/FastPhotoTransitionItemModel;", "getCenterItem", "getRightItem", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FastPhotoTransitionModel {
    public static final int $stable = 8;
    private final FastPhotoTransitionItemModel centerItem;
    private final FastPhotoTransitionItemModel leftItem;
    private final FastPhotoTransitionItemModel rightItem;

    public FastPhotoTransitionModel() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ FastPhotoTransitionModel copy$default(FastPhotoTransitionModel fastPhotoTransitionModel, FastPhotoTransitionItemModel fastPhotoTransitionItemModel, FastPhotoTransitionItemModel fastPhotoTransitionItemModel2, FastPhotoTransitionItemModel fastPhotoTransitionItemModel3, int i, Object obj) {
        if ((i & 1) != 0) {
            fastPhotoTransitionItemModel = fastPhotoTransitionModel.leftItem;
        }
        if ((i & 2) != 0) {
            fastPhotoTransitionItemModel2 = fastPhotoTransitionModel.centerItem;
        }
        if ((i & 4) != 0) {
            fastPhotoTransitionItemModel3 = fastPhotoTransitionModel.rightItem;
        }
        return fastPhotoTransitionModel.copy(fastPhotoTransitionItemModel, fastPhotoTransitionItemModel2, fastPhotoTransitionItemModel3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FastPhotoTransitionItemModel getLeftItem() {
        return this.leftItem;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FastPhotoTransitionItemModel getCenterItem() {
        return this.centerItem;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FastPhotoTransitionItemModel getRightItem() {
        return this.rightItem;
    }

    public final FastPhotoTransitionModel copy(FastPhotoTransitionItemModel leftItem, FastPhotoTransitionItemModel centerItem, FastPhotoTransitionItemModel rightItem) {
        return new FastPhotoTransitionModel(leftItem, centerItem, rightItem);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FastPhotoTransitionModel)) {
            return false;
        }
        FastPhotoTransitionModel fastPhotoTransitionModel = (FastPhotoTransitionModel) other;
        return Intrinsics.areEqual(this.leftItem, fastPhotoTransitionModel.leftItem) && Intrinsics.areEqual(this.centerItem, fastPhotoTransitionModel.centerItem) && Intrinsics.areEqual(this.rightItem, fastPhotoTransitionModel.rightItem);
    }

    public int hashCode() {
        FastPhotoTransitionItemModel fastPhotoTransitionItemModel = this.leftItem;
        int iHashCode = (fastPhotoTransitionItemModel == null ? 0 : fastPhotoTransitionItemModel.hashCode()) * 31;
        FastPhotoTransitionItemModel fastPhotoTransitionItemModel2 = this.centerItem;
        int iHashCode2 = (iHashCode + (fastPhotoTransitionItemModel2 == null ? 0 : fastPhotoTransitionItemModel2.hashCode())) * 31;
        FastPhotoTransitionItemModel fastPhotoTransitionItemModel3 = this.rightItem;
        return iHashCode2 + (fastPhotoTransitionItemModel3 != null ? fastPhotoTransitionItemModel3.hashCode() : 0);
    }

    public String toString() {
        return "FastPhotoTransitionModel(leftItem=" + this.leftItem + ", centerItem=" + this.centerItem + ", rightItem=" + this.rightItem + ")";
    }

    public FastPhotoTransitionModel(FastPhotoTransitionItemModel fastPhotoTransitionItemModel, FastPhotoTransitionItemModel fastPhotoTransitionItemModel2, FastPhotoTransitionItemModel fastPhotoTransitionItemModel3) {
        this.leftItem = fastPhotoTransitionItemModel;
        this.centerItem = fastPhotoTransitionItemModel2;
        this.rightItem = fastPhotoTransitionItemModel3;
    }

    public /* synthetic */ FastPhotoTransitionModel(FastPhotoTransitionItemModel fastPhotoTransitionItemModel, FastPhotoTransitionItemModel fastPhotoTransitionItemModel2, FastPhotoTransitionItemModel fastPhotoTransitionItemModel3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : fastPhotoTransitionItemModel, (i & 2) != 0 ? null : fastPhotoTransitionItemModel2, (i & 4) != 0 ? null : fastPhotoTransitionItemModel3);
    }

    public final FastPhotoTransitionItemModel getLeftItem() {
        return this.leftItem;
    }

    public final FastPhotoTransitionItemModel getCenterItem() {
        return this.centerItem;
    }

    public final FastPhotoTransitionItemModel getRightItem() {
        return this.rightItem;
    }
}
