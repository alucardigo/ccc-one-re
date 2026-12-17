package com.cccis.cccone.p002domainobjects;

import com.cccis.framework.core.common.objectmodel.Identifiable;

/* JADX INFO: loaded from: classes6.dex */
public enum SopItemTriggerType implements Identifiable<Integer> {
    SopItemTriggerTypeAlways(1),
    SopItemTriggerTypeRefinishTimeExists(2),
    SopItemTriggerTypeStructuralRepairExists(3),
    SopItemTriggerTypeAirbagReplaced(4),
    SopItemTriggerTypeConvertedToRepairOrder(5),
    SopItemTriggerTypeFrameLaborExists(6),
    SopItemTriggerTypeSectionOperationExists(7),
    SopItemTriggerTypeSuspensionPartsExists(8),
    SopItemTriggerTypeVehicleOwnerIsInsured(9),
    SopItemTriggerTypeSupplementExists(10),
    SopItemTriggerTypeWorkfileClosed(11),
    SopItemTriggerTypeTotalLoss(12),
    SopItemTriggerTypeStructuralOrFrameLaborExists(13),
    SopItemTriggerTypeNotDrivable(14),
    SopItemTriggerTypeLaborExists(15),
    SopItemTriggerTypeReplacementPartExists(16),
    SopItemTriggerTypeSubletPartExists(17),
    SopItemTriggerTypeVehicleMarkedOut(18);

    private final Integer id;

    SopItemTriggerType(Integer num) {
        this.id = num;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.framework.core.common.objectmodel.Identifiable
    public Integer getId() {
        return this.id;
    }
}
