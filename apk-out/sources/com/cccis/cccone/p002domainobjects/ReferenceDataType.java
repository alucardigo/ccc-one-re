package com.cccis.cccone.p002domainobjects;

import com.cccis.framework.core.common.objectmodel.Identifiable;

/* JADX INFO: loaded from: classes6.dex */
public enum ReferenceDataType implements Identifiable<Integer> {
    REFERENCE_DATA_TYPE_NOTE_TYPES(0),
    REFERENCE_DATA_TYPE_TASK_ASSIGNABLE_EMPLOYEES(1),
    REFERENCE_DATA_TYPE_CLIENT_FEATURE(2),
    REFERENCE_DATA_TYPE_CLIENT_URL(3),
    REFERENCE_DATA_TYPE_REPAIR_FACILITIES(4),
    REFERENCE_DATA_TYPE_WORKER_TASK_TYPES(5),
    REFERENCE_DATA_TYPE_DIAGNOSTIC_SCAN_PROVIDER(6),
    REFERENCE_DATA_TYPE_REPAIR_METHODS_MAKE_DATA(7),
    REFERENCE_DATA_TYPE_INPUT_FIELD_CATEGORY(8),
    REFERENCE_DATA_TYPE_VENDORS(9),
    REFERENCE_DATA_TYPE_PART_ACCOUNTS(10);

    private final int id;

    ReferenceDataType(int i) {
        this.id = i;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.framework.core.common.objectmodel.Identifiable
    public Integer getId() {
        return Integer.valueOf(this.id);
    }
}
