package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.ui.unit.Density;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TwoLayerCCCBottomSheetScaffold.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/app/ui/compose/component/DimensionParams;", "", "fullHeight", "", "density", "Landroidx/compose/ui/unit/Density;", "<init>", "(FLandroidx/compose/ui/unit/Density;)V", "getFullHeight", "()F", "getDensity", "()Landroidx/compose/ui/unit/Density;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DimensionParams {
    public static final int $stable = 0;
    private final Density density;
    private final float fullHeight;

    public static /* synthetic */ DimensionParams copy$default(DimensionParams dimensionParams, float f, Density density, int i, Object obj) {
        if ((i & 1) != 0) {
            f = dimensionParams.fullHeight;
        }
        if ((i & 2) != 0) {
            density = dimensionParams.density;
        }
        return dimensionParams.copy(f, density);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getFullHeight() {
        return this.fullHeight;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Density getDensity() {
        return this.density;
    }

    public final DimensionParams copy(float fullHeight, Density density) {
        Intrinsics.checkNotNullParameter(density, "density");
        return new DimensionParams(fullHeight, density);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DimensionParams)) {
            return false;
        }
        DimensionParams dimensionParams = (DimensionParams) other;
        return Float.compare(this.fullHeight, dimensionParams.fullHeight) == 0 && Intrinsics.areEqual(this.density, dimensionParams.density);
    }

    public int hashCode() {
        return (Float.hashCode(this.fullHeight) * 31) + this.density.hashCode();
    }

    public String toString() {
        return "DimensionParams(fullHeight=" + this.fullHeight + ", density=" + this.density + ")";
    }

    public DimensionParams(float f, Density density) {
        Intrinsics.checkNotNullParameter(density, "density");
        this.fullHeight = f;
        this.density = density;
    }

    public final Density getDensity() {
        return this.density;
    }

    public final float getFullHeight() {
        return this.fullHeight;
    }
}
