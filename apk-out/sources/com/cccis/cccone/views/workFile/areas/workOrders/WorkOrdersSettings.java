package com.cccis.cccone.views.workFile.areas.workOrders;

import kotlin.Metadata;

/* JADX INFO: compiled from: WorkOrdersViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/workOrders/WorkOrdersSettings;", "", "shouldHideAssignedHoursForTechnicians", "", "showLaborAsUnits", "<init>", "(ZZ)V", "getShouldHideAssignedHoursForTechnicians", "()Z", "getShowLaborAsUnits", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WorkOrdersSettings {
    public static final int $stable = 0;
    private final boolean shouldHideAssignedHoursForTechnicians;
    private final boolean showLaborAsUnits;

    public static /* synthetic */ WorkOrdersSettings copy$default(WorkOrdersSettings workOrdersSettings, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = workOrdersSettings.shouldHideAssignedHoursForTechnicians;
        }
        if ((i & 2) != 0) {
            z2 = workOrdersSettings.showLaborAsUnits;
        }
        return workOrdersSettings.copy(z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShouldHideAssignedHoursForTechnicians() {
        return this.shouldHideAssignedHoursForTechnicians;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getShowLaborAsUnits() {
        return this.showLaborAsUnits;
    }

    public final WorkOrdersSettings copy(boolean shouldHideAssignedHoursForTechnicians, boolean showLaborAsUnits) {
        return new WorkOrdersSettings(shouldHideAssignedHoursForTechnicians, showLaborAsUnits);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkOrdersSettings)) {
            return false;
        }
        WorkOrdersSettings workOrdersSettings = (WorkOrdersSettings) other;
        return this.shouldHideAssignedHoursForTechnicians == workOrdersSettings.shouldHideAssignedHoursForTechnicians && this.showLaborAsUnits == workOrdersSettings.showLaborAsUnits;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.shouldHideAssignedHoursForTechnicians) * 31) + Boolean.hashCode(this.showLaborAsUnits);
    }

    public String toString() {
        return "WorkOrdersSettings(shouldHideAssignedHoursForTechnicians=" + this.shouldHideAssignedHoursForTechnicians + ", showLaborAsUnits=" + this.showLaborAsUnits + ")";
    }

    public WorkOrdersSettings(boolean z, boolean z2) {
        this.shouldHideAssignedHoursForTechnicians = z;
        this.showLaborAsUnits = z2;
    }

    public final boolean getShouldHideAssignedHoursForTechnicians() {
        return this.shouldHideAssignedHoursForTechnicians;
    }

    public final boolean getShowLaborAsUnits() {
        return this.showLaborAsUnits;
    }
}
