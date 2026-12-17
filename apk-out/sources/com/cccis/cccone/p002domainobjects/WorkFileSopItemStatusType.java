package com.cccis.cccone.p002domainobjects;

import com.cccis.framework.core.common.objectmodel.Identifiable;

/* JADX INFO: loaded from: classes6.dex */
public enum WorkFileSopItemStatusType implements Identifiable<Integer> {
    Positive(1),
    Negative(2),
    Unknown(3),
    NotTriggered(4);

    private final Integer id;

    WorkFileSopItemStatusType(Integer num) {
        this.id = num;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.framework.core.common.objectmodel.Identifiable
    public Integer getId() {
        return this.id;
    }

    public static WorkFileSopItemStatusType fromId(Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == 1) {
            return Positive;
        }
        if (iIntValue == 2) {
            return Negative;
        }
        if (iIntValue == 3) {
            return Unknown;
        }
        if (iIntValue == 4) {
            return NotTriggered;
        }
        throw new IllegalArgumentException(String.format("Cannot create instance of WorkFileSopItemStatusType from %d", num));
    }
}
