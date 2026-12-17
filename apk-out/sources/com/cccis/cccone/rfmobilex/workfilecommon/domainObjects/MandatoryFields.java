package com.cccis.cccone.rfmobilex.workfilecommon.domainObjects;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MandatoryFieldsResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/domainObjects/MandatoryFields;", "", "fields", "", "Lcom/cccis/cccone/rfmobilex/workfilecommon/domainObjects/MandatoryField;", "<init>", "(Ljava/util/List;)V", "getFields", "()Ljava/util/List;", "isMandatory", "", "field", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MandatoryFields {
    private final List<MandatoryField> fields;

    /* JADX WARN: Multi-variable type inference failed */
    public MandatoryFields(List<? extends MandatoryField> fields) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        this.fields = fields;
    }

    public final List<MandatoryField> getFields() {
        return this.fields;
    }

    public final boolean isMandatory(MandatoryField field) {
        Intrinsics.checkNotNullParameter(field, "field");
        return this.fields.contains(field);
    }
}
