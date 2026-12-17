package com.cccis.cccone.app.camera.fusionai;

import androidx.compose.ui.geometry.Offset;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FusionAICameraView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\nJ\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/FocusBoxState;", "", "tapOffset", "Landroidx/compose/ui/geometry/Offset;", "previewWidthPx", "", "previewHeightPx", "<init>", "(JFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getTapOffset-F1C5BW0", "()J", "J", "getPreviewWidthPx", "()F", "getPreviewHeightPx", "component1", "component1-F1C5BW0", "component2", "component3", "copy", "copy-9KIMszo", "(JFF)Lcom/cccis/cccone/app/camera/fusionai/FocusBoxState;", "equals", "", "other", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class FocusBoxState {
    private final float previewHeightPx;
    private final float previewWidthPx;
    private final long tapOffset;

    public /* synthetic */ FocusBoxState(long j, float f, float f2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, f, f2);
    }

    /* JADX INFO: renamed from: copy-9KIMszo$default, reason: not valid java name */
    public static /* synthetic */ FocusBoxState m10601copy9KIMszo$default(FocusBoxState focusBoxState, long j, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = focusBoxState.tapOffset;
        }
        if ((i & 2) != 0) {
            f = focusBoxState.previewWidthPx;
        }
        if ((i & 4) != 0) {
            f2 = focusBoxState.previewHeightPx;
        }
        return focusBoxState.m10603copy9KIMszo(j, f, f2);
    }

    /* JADX INFO: renamed from: component1-F1C5BW0, reason: not valid java name and from getter */
    public final long getTapOffset() {
        return this.tapOffset;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getPreviewWidthPx() {
        return this.previewWidthPx;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getPreviewHeightPx() {
        return this.previewHeightPx;
    }

    /* JADX INFO: renamed from: copy-9KIMszo, reason: not valid java name */
    public final FocusBoxState m10603copy9KIMszo(long tapOffset, float previewWidthPx, float previewHeightPx) {
        return new FocusBoxState(tapOffset, previewWidthPx, previewHeightPx, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FocusBoxState)) {
            return false;
        }
        FocusBoxState focusBoxState = (FocusBoxState) other;
        return Offset.m6322equalsimpl0(this.tapOffset, focusBoxState.tapOffset) && Float.compare(this.previewWidthPx, focusBoxState.previewWidthPx) == 0 && Float.compare(this.previewHeightPx, focusBoxState.previewHeightPx) == 0;
    }

    public int hashCode() {
        return (((Offset.m6327hashCodeimpl(this.tapOffset) * 31) + Float.hashCode(this.previewWidthPx)) * 31) + Float.hashCode(this.previewHeightPx);
    }

    public String toString() {
        return "FocusBoxState(tapOffset=" + Offset.m6333toStringimpl(this.tapOffset) + ", previewWidthPx=" + this.previewWidthPx + ", previewHeightPx=" + this.previewHeightPx + ")";
    }

    private FocusBoxState(long j, float f, float f2) {
        this.tapOffset = j;
        this.previewWidthPx = f;
        this.previewHeightPx = f2;
    }

    /* JADX INFO: renamed from: getTapOffset-F1C5BW0, reason: not valid java name */
    public final long m10604getTapOffsetF1C5BW0() {
        return this.tapOffset;
    }

    public final float getPreviewWidthPx() {
        return this.previewWidthPx;
    }

    public final float getPreviewHeightPx() {
        return this.previewHeightPx;
    }
}
