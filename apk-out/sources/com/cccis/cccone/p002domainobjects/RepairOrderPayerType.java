package com.cccis.cccone.p002domainobjects;

import com.cccis.framework.core.common.objectmodel.Identifiable;

/* JADX INFO: loaded from: classes6.dex */
public enum RepairOrderPayerType implements Identifiable<Integer> {
    REPAIR_ORDER_PAYER_TYPE_NOTSET(0),
    REPAIR_ORDER_PAYER_TYPE_FLEET(1),
    REPAIR_ORDER_PAYER_TYPE_INSURANCE_COMPANY(2),
    REPAIR_ORDER_PAYER_TYPE_INTERNAL(3),
    REPAIR_ORDER_PAYER_TYPE_OTHER(4),
    REPAIR_ORDER_PAYER_TYPE_SELF_PAY(5),
    REPAIR_ORDER_PAYER_TYPE_WARRANTY(6);

    private final Integer id;

    RepairOrderPayerType(Integer num) {
        this.id = num;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.framework.core.common.objectmodel.Identifiable
    public Integer getId() {
        return this.id;
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (ordinal()) {
            case 1:
                return "Fleet";
            case 2:
                return "Insurance Company";
            case 3:
                return "Internal";
            case 4:
                return "Other";
            case 5:
                return "Self Pay";
            case 6:
                return "Warranty";
            default:
                return "";
        }
    }
}
