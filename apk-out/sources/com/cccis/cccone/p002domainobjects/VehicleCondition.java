package com.cccis.cccone.p002domainobjects;

import com.cccis.cccone.constants.Strings;
import com.cccis.framework.core.common.objectmodel.Identifiable;

/* JADX INFO: loaded from: classes6.dex */
public enum VehicleCondition implements Identifiable<Integer> {
    VEHICLE_CONDITION_EXCELLENT(1),
    VEHICLE_CONDITION_GOOD(2),
    VEHICLE_CONDITION_FAIR(3),
    VEHICLE_CONDITION_POOR(4);

    private final Integer id;

    VehicleCondition(Integer num) {
        this.id = num;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.framework.core.common.objectmodel.Identifiable
    public Integer getId() {
        return this.id;
    }

    @Override // java.lang.Enum
    public String toString() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "Excellent";
        }
        if (iOrdinal == 1) {
            return "Good";
        }
        if (iOrdinal == 2) {
            return "Fair";
        }
        if (iOrdinal == 3) {
            return "Poor";
        }
        return Strings.UNKNOWN_STRING;
    }
}
