package com.cccis.cccone.p002domainobjects;

import com.cccis.framework.core.common.objectmodel.Identifiable;

/* JADX INFO: loaded from: classes6.dex */
public enum SopPhaseType implements Identifiable<Integer> {
    SopPhaseTypePreRepair(1),
    SopPhaseTypePostRepair(2),
    SopPhaseTypeRepairPlanPhase(3),
    SopPhaseTypeCustom(4);

    private final Integer id;

    SopPhaseType(Integer num) {
        this.id = num;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.framework.core.common.objectmodel.Identifiable
    public Integer getId() {
        return this.id;
    }
}
