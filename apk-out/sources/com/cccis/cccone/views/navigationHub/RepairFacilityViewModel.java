package com.cccis.cccone.views.navigationHub;

import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.cccone.p002domainobjects.RepairFacilityReferenceData;

/* JADX INFO: loaded from: classes6.dex */
public class RepairFacilityViewModel {
    public String carwiseShopUrl;
    public Boolean hideAssignedHoursOnWorkOrder;
    private int id;
    private boolean isCarwiseEnabled;
    private boolean isInvoiceScanEnabled;
    private boolean isModernTimeClockEnabled;
    public String licenseNumber;
    public String name;
    public Boolean showLaborAsUnits;
    public String stateCode;
    public String stateDisplayName;
    public String zipCode;

    public RepairFacilityViewModel(RepairFacility repairFacility) {
        this.licenseNumber = "";
        this.stateDisplayName = "";
        this.stateCode = "";
        this.zipCode = "";
        this.id = repairFacility.id;
        this.name = repairFacility.name;
        this.isCarwiseEnabled = true;
    }

    protected RepairFacilityViewModel() {
        this.stateDisplayName = "";
        this.stateCode = "";
        this.zipCode = "";
        this.name = "";
        this.licenseNumber = "";
    }

    public void updateWithReferenceData(RepairFacilityReferenceData repairFacilityReferenceData) {
        this.id = repairFacilityReferenceData.repairFacilityID;
        String str = repairFacilityReferenceData.name;
        if (str == null) {
            str = "";
        }
        this.name = str;
        String str2 = repairFacilityReferenceData.stateCode;
        if (str2 == null) {
            str2 = "";
        }
        this.stateCode = str2;
        this.zipCode = repairFacilityReferenceData.zip != null ? repairFacilityReferenceData.zip : "";
        this.licenseNumber = repairFacilityReferenceData.licenseNumber != null ? repairFacilityReferenceData.licenseNumber : this.licenseNumber;
        this.carwiseShopUrl = repairFacilityReferenceData.carwiseShopUrl;
        this.showLaborAsUnits = Boolean.valueOf(repairFacilityReferenceData.showLaborAsUnits);
        this.hideAssignedHoursOnWorkOrder = Boolean.valueOf(repairFacilityReferenceData.hideAssignedHoursOnWorkOrder);
        this.isCarwiseEnabled = repairFacilityReferenceData.isCarwiseEnabled != null ? repairFacilityReferenceData.isCarwiseEnabled.booleanValue() : false;
        this.isInvoiceScanEnabled = repairFacilityReferenceData.isInvoiceScanEnabled != null ? repairFacilityReferenceData.isInvoiceScanEnabled.booleanValue() : false;
        this.isModernTimeClockEnabled = repairFacilityReferenceData.isModernTimeClockEnabled;
    }

    public RepairFacility toRepairFacility() {
        RepairFacility repairFacility = new RepairFacility();
        repairFacility.name = this.name;
        repairFacility.id = this.id;
        repairFacility.stateCode = this.stateCode;
        repairFacility.zip = this.zipCode;
        return repairFacility;
    }

    public int hashCode() {
        return this.id;
    }

    public boolean equals(Object obj) {
        if (obj instanceof RepairFacilityViewModel) {
            return this == obj || this.id == ((RepairFacilityViewModel) obj).id;
        }
        return false;
    }

    public int getId() {
        return this.id;
    }

    public boolean isCarwiseEnabled() {
        return this.isCarwiseEnabled;
    }

    public boolean isInvoiceScanEnabled() {
        return this.isInvoiceScanEnabled;
    }

    public boolean isModernTimeClockEnabled() {
        return this.isModernTimeClockEnabled;
    }
}
