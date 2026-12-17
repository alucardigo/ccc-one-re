package com.cccis.cccone.views.workFile.areas.parts;

import kotlin.Metadata;

/* JADX INFO: compiled from: PartsItemsModels.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/parts/StatusCounts;", "", "notOrdered", "", "ordered", "received", "all", "<init>", "(IIII)V", "getNotOrdered", "()I", "getOrdered", "getReceived", "getAll", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StatusCounts {
    public static final int $stable = 0;
    private final int all;
    private final int notOrdered;
    private final int ordered;
    private final int received;

    public static /* synthetic */ StatusCounts copy$default(StatusCounts statusCounts, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = statusCounts.notOrdered;
        }
        if ((i5 & 2) != 0) {
            i2 = statusCounts.ordered;
        }
        if ((i5 & 4) != 0) {
            i3 = statusCounts.received;
        }
        if ((i5 & 8) != 0) {
            i4 = statusCounts.all;
        }
        return statusCounts.copy(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getNotOrdered() {
        return this.notOrdered;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getOrdered() {
        return this.ordered;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getReceived() {
        return this.received;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getAll() {
        return this.all;
    }

    public final StatusCounts copy(int notOrdered, int ordered, int received, int all) {
        return new StatusCounts(notOrdered, ordered, received, all);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StatusCounts)) {
            return false;
        }
        StatusCounts statusCounts = (StatusCounts) other;
        return this.notOrdered == statusCounts.notOrdered && this.ordered == statusCounts.ordered && this.received == statusCounts.received && this.all == statusCounts.all;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.notOrdered) * 31) + Integer.hashCode(this.ordered)) * 31) + Integer.hashCode(this.received)) * 31) + Integer.hashCode(this.all);
    }

    public String toString() {
        return "StatusCounts(notOrdered=" + this.notOrdered + ", ordered=" + this.ordered + ", received=" + this.received + ", all=" + this.all + ")";
    }

    public StatusCounts(int i, int i2, int i3, int i4) {
        this.notOrdered = i;
        this.ordered = i2;
        this.received = i3;
        this.all = i4;
    }

    public final int getAll() {
        return this.all;
    }

    public final int getNotOrdered() {
        return this.notOrdered;
    }

    public final int getOrdered() {
        return this.ordered;
    }

    public final int getReceived() {
        return this.received;
    }
}
