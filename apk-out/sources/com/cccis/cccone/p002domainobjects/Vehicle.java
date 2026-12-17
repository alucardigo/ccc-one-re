package com.cccis.cccone.p002domainobjects;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes6.dex */
public class Vehicle {
    public String bodyStyleCode;
    public String bodyStyleName;
    public String cccRefID;
    public VehicleCondition condition;
    public String engineCode;
    public String engineName;
    public String exteriorColor;
    public Integer fuelLevel;
    public String impactNote;
    public List<String> installedOptions;
    public List<String> installedPackages;
    public String interiorColor;
    public Boolean isDrivable;
    public boolean isVehicleDecodedFromVin;
    public Date licensePlateExpirationDate;
    public String licensePlateNumber;
    public String licensePlateStateCode;
    public String makeCode;
    public String makeName;
    public Long mileageIn;
    public String modelCode;
    public String modelName;
    public String modelNumber;
    public String motorChapterID;
    public String motorSubID;
    public String optionSetCode;
    public String options;
    public String package1;
    public String package2;
    public String paintCode;
    public PointOfImpact primaryPOI;
    public Date productionDate;
    public PointOfImpact secondaryPOI;
    private List<String> selectedOptionCodes;
    public List<String> selectedPackages;
    public String trimCode;
    public String typeCode;
    public String unrelatedPriorDamageNote;
    public String vin;
    public Integer year;

    public boolean isValid() {
        return (this.year == null || TextUtils.isEmpty(this.modelName) || TextUtils.isEmpty(this.makeName)) ? false : true;
    }

    public List<String> getSelectedOptionCodes() {
        String str;
        if (this.selectedOptionCodes.isEmpty() && (str = this.options) != null && !str.isEmpty()) {
            this.selectedOptionCodes = (List) Arrays.stream(this.options.split(",")).map(new Function() { // from class: com.cccis.cccone.domainobjects.Vehicle$$ExternalSyntheticLambda1
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((String) obj).trim();
                }
            }).collect(Collectors.toList());
        }
        return this.selectedOptionCodes;
    }

    public void setSelectedOptionCodes(List<String> list) {
        this.selectedOptionCodes.clear();
        if (list != null) {
            this.selectedOptionCodes.addAll(list);
        }
    }

    public void setOptionsCodes(List<String> list) {
        this.options = Vehicle$$ExternalSyntheticBackport0.m(",", list);
    }

    public String getVehicleDescription() {
        return String.format(Locale.getDefault(), "%d %s %s", this.year, this.makeCode, this.modelName);
    }

    public Vehicle() {
        this.package1 = "";
        this.package2 = "";
        this.selectedPackages = new ArrayList();
        this.selectedOptionCodes = new ArrayList();
        this.installedOptions = new ArrayList();
        this.installedPackages = new ArrayList();
    }

    public Vehicle(Vehicle vehicle) {
        this.package1 = "";
        this.package2 = "";
        this.selectedPackages = new ArrayList();
        this.selectedOptionCodes = new ArrayList();
        this.installedOptions = new ArrayList();
        this.installedPackages = new ArrayList();
        this.typeCode = vehicle.typeCode;
        this.vin = vehicle.vin;
        this.cccRefID = vehicle.cccRefID;
        this.year = vehicle.year;
        this.makeName = vehicle.makeName;
        this.makeCode = vehicle.makeCode;
        this.modelName = vehicle.modelName;
        this.modelCode = vehicle.modelCode;
        this.modelNumber = vehicle.modelNumber;
        this.bodyStyleName = vehicle.bodyStyleName;
        this.bodyStyleCode = vehicle.bodyStyleCode;
        this.engineName = vehicle.engineName;
        this.engineCode = vehicle.engineCode;
        this.isVehicleDecodedFromVin = vehicle.isVehicleDecodedFromVin;
        this.isDrivable = vehicle.isDrivable;
        this.productionDate = vehicle.productionDate;
        this.primaryPOI = vehicle.primaryPOI;
        this.secondaryPOI = vehicle.secondaryPOI;
        this.condition = vehicle.condition;
        this.fuelLevel = vehicle.fuelLevel;
        this.interiorColor = vehicle.interiorColor;
        this.exteriorColor = vehicle.exteriorColor;
        this.trimCode = vehicle.trimCode;
        this.paintCode = vehicle.paintCode;
        this.licensePlateStateCode = vehicle.licensePlateStateCode;
        this.licensePlateNumber = vehicle.licensePlateNumber;
        this.mileageIn = vehicle.mileageIn;
        this.licensePlateExpirationDate = vehicle.licensePlateExpirationDate;
        this.motorChapterID = vehicle.motorChapterID;
        this.motorSubID = vehicle.motorSubID;
        this.options = vehicle.options;
        this.optionSetCode = vehicle.optionSetCode;
        this.package1 = vehicle.package1;
        this.package2 = vehicle.package2;
        this.selectedPackages = vehicle.selectedPackages != null ? new ArrayList(vehicle.selectedPackages) : null;
        this.selectedOptionCodes = new ArrayList(vehicle.selectedOptionCodes);
        this.installedOptions = vehicle.installedOptions != null ? new ArrayList(vehicle.installedOptions) : null;
        this.installedPackages = vehicle.installedPackages != null ? new ArrayList(vehicle.installedPackages) : null;
        this.impactNote = vehicle.impactNote;
        this.unrelatedPriorDamageNote = vehicle.unrelatedPriorDamageNote;
    }
}
