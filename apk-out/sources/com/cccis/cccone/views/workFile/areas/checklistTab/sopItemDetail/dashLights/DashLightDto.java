package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.dashLights;

import com.cccis.cccone.p002domainobjects.DashLight;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SopItemDashLightsModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/dashLights/DashLightDto;", "", "dashLight", "Lcom/cccis/cccone/domainobjects/DashLight;", "isSelected", "", "<init>", "(Lcom/cccis/cccone/domainobjects/DashLight;Z)V", "getDashLight", "()Lcom/cccis/cccone/domainobjects/DashLight;", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DashLightDto {
    public static final int $stable = 0;
    private final DashLight dashLight;
    private final boolean isSelected;

    public static /* synthetic */ DashLightDto copy$default(DashLightDto dashLightDto, DashLight dashLight, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            dashLight = dashLightDto.dashLight;
        }
        if ((i & 2) != 0) {
            z = dashLightDto.isSelected;
        }
        return dashLightDto.copy(dashLight, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DashLight getDashLight() {
        return this.dashLight;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final DashLightDto copy(DashLight dashLight, boolean isSelected) {
        Intrinsics.checkNotNullParameter(dashLight, "dashLight");
        return new DashLightDto(dashLight, isSelected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DashLightDto)) {
            return false;
        }
        DashLightDto dashLightDto = (DashLightDto) other;
        return this.dashLight == dashLightDto.dashLight && this.isSelected == dashLightDto.isSelected;
    }

    public int hashCode() {
        return (this.dashLight.hashCode() * 31) + Boolean.hashCode(this.isSelected);
    }

    public String toString() {
        return "DashLightDto(dashLight=" + this.dashLight + ", isSelected=" + this.isSelected + ")";
    }

    public DashLightDto(DashLight dashLight, boolean z) {
        Intrinsics.checkNotNullParameter(dashLight, "dashLight");
        this.dashLight = dashLight;
        this.isSelected = z;
    }

    public final DashLight getDashLight() {
        return this.dashLight;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }
}
