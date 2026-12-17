package com.cccis.cccone.p002domainobjects;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Parts.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toBackorderStatus", "Lcom/cccis/cccone/domainobjects/BackorderStatus;", "Lcom/cccis/cccone/domainobjects/PartLineItem;", "libCCCDomainObjects"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PartsKt {
    public static final BackorderStatus toBackorderStatus(PartLineItem partLineItem) {
        BackorderStatus backorderStatus;
        Intrinsics.checkNotNullParameter(partLineItem, "<this>");
        Integer backorderStatus2 = partLineItem.getBackorderStatus();
        if (backorderStatus2 != null) {
            int iIntValue = backorderStatus2.intValue();
            if (iIntValue == BackorderStatus.NotBackordered.getValue()) {
                backorderStatus = BackorderStatus.NotBackordered;
            } else if (iIntValue == BackorderStatus.Backordered.getValue()) {
                backorderStatus = BackorderStatus.Backordered;
            } else {
                backorderStatus = iIntValue == BackorderStatus.PreviouslyBackordered.getValue() ? BackorderStatus.PreviouslyBackordered : null;
            }
            if (backorderStatus != null) {
                return backorderStatus;
            }
        }
        throw new IllegalArgumentException("PartLineItem.toBackorderStatus illegal-value: " + partLineItem.getBackorderStatus());
    }
}
