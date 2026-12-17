package com.cccis.framework.ui.views.debug;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DebugToolsFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/cccis/framework/ui/views/debug/HeapDumpItem;", "", "label", "", "sizeMb", FirebaseAnalytics.Param.INDEX, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getLabel", "()Ljava/lang/String;", "getSizeMb", "getIndex", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HeapDumpItem {
    private final int index;
    private final String label;
    private final String sizeMb;

    public static /* synthetic */ HeapDumpItem copy$default(HeapDumpItem heapDumpItem, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = heapDumpItem.label;
        }
        if ((i2 & 2) != 0) {
            str2 = heapDumpItem.sizeMb;
        }
        if ((i2 & 4) != 0) {
            i = heapDumpItem.index;
        }
        return heapDumpItem.copy(str, str2, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSizeMb() {
        return this.sizeMb;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    public final HeapDumpItem copy(String label, String sizeMb, int index) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(sizeMb, "sizeMb");
        return new HeapDumpItem(label, sizeMb, index);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeapDumpItem)) {
            return false;
        }
        HeapDumpItem heapDumpItem = (HeapDumpItem) other;
        return Intrinsics.areEqual(this.label, heapDumpItem.label) && Intrinsics.areEqual(this.sizeMb, heapDumpItem.sizeMb) && this.index == heapDumpItem.index;
    }

    public int hashCode() {
        return (((this.label.hashCode() * 31) + this.sizeMb.hashCode()) * 31) + Integer.hashCode(this.index);
    }

    public String toString() {
        return "HeapDumpItem(label=" + this.label + ", sizeMb=" + this.sizeMb + ", index=" + this.index + ")";
    }

    public HeapDumpItem(String label, String sizeMb, int i) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(sizeMb, "sizeMb");
        this.label = label;
        this.sizeMb = sizeMb;
        this.index = i;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getSizeMb() {
        return this.sizeMb;
    }
}
