package com.cccis.framework.ui;

import kotlin.Metadata;

/* JADX INFO: compiled from: AdjustableListView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/cccis/framework/ui/MultiViewTypeInfo;", "", "position", "", "count", "<init>", "(II)V", "getPosition", "()I", "setPosition", "(I)V", "getCount", "setCount", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class MultiViewTypeInfo {
    private int count;
    private int position;

    public static /* synthetic */ MultiViewTypeInfo copy$default(MultiViewTypeInfo multiViewTypeInfo, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = multiViewTypeInfo.position;
        }
        if ((i3 & 2) != 0) {
            i2 = multiViewTypeInfo.count;
        }
        return multiViewTypeInfo.copy(i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    public final MultiViewTypeInfo copy(int position, int count) {
        return new MultiViewTypeInfo(position, count);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiViewTypeInfo)) {
            return false;
        }
        MultiViewTypeInfo multiViewTypeInfo = (MultiViewTypeInfo) other;
        return this.position == multiViewTypeInfo.position && this.count == multiViewTypeInfo.count;
    }

    public int hashCode() {
        return (Integer.hashCode(this.position) * 31) + Integer.hashCode(this.count);
    }

    public String toString() {
        return "MultiViewTypeInfo(position=" + this.position + ", count=" + this.count + ")";
    }

    public MultiViewTypeInfo(int i, int i2) {
        this.position = i;
        this.count = i2;
    }

    public final int getCount() {
        return this.count;
    }

    public final int getPosition() {
        return this.position;
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public final void setPosition(int i) {
        this.position = i;
    }
}
