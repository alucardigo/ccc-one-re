package com.cccis.cccone.p002domainobjects;

import com.cccis.framework.core.common.objectmodel.Identifiable;

/* JADX INFO: loaded from: classes6.dex */
public enum DashLight implements Identifiable<Integer> {
    DashLightEngine(1),
    DashLightWarning(2),
    DashLightABS(4),
    DashLightBrake(8),
    DashLightBattery(16),
    DashLightTirePressure(32),
    DashLightOilPressure(64),
    DashLightAirbag(128),
    DashLightTraction(256),
    DashLightGlowPlug(512),
    DashLightTemperature(1024),
    DashLightOther(1073741824);

    private final int id;

    DashLight(int i) {
        this.id = i;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.framework.core.common.objectmodel.Identifiable
    public Integer getId() {
        return Integer.valueOf(this.id);
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (this) {
            case DashLightEngine:
                return "Engine";
            case DashLightWarning:
                return "Warning";
            case DashLightABS:
                return "ABS";
            case DashLightBrake:
                return "Brake";
            case DashLightBattery:
                return "Battery";
            case DashLightTirePressure:
                return "Tire";
            case DashLightOilPressure:
                return "Oil";
            case DashLightAirbag:
                return "Airbag";
            case DashLightTraction:
                return "Traction";
            case DashLightGlowPlug:
            default:
                return "";
            case DashLightTemperature:
                return "Temp";
            case DashLightOther:
                return "Other";
        }
    }
}
