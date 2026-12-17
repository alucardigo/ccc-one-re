package com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PartUkOperation.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0002\u001a\u00020\u0003*\u00020\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0004"}, d2 = {PartUkOperationKt.ICON, "", "copy", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/PartUkOperation;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PartUkOperationKt {
    public static final String ICON = "ICON";

    public static final PartUkOperation copy(PartUkOperation partUkOperation) {
        Intrinsics.checkNotNullParameter(partUkOperation, "<this>");
        return new PartUkOperation(partUkOperation.getSettings(), partUkOperation.getEstimateOperationType(), partUkOperation.getConfidencePercentage(), partUkOperation.getConfidencePercentageString(), partUkOperation.getPredictedLaborHours(), partUkOperation.getLaborHours(), partUkOperation.getUniversalKey(), partUkOperation.getLocation(), partUkOperation.getIsAutoSelected());
    }
}
