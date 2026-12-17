package com.cccis.cccone.p002domainobjects;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Estimate.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a\f\u0010\u0002\u001a\u00020\u0003*\u0004\u0018\u00010\u0004\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"TOTAL_LOSS_SUPPLEMENT_CODE", "", "toEstimateLineType", "Lcom/cccis/cccone/domainobjects/EstimateLineType;", "Lcom/cccis/cccone/domainobjects/EstimateLineItem;", "asLineType", "Lcom/cccis/cccone/domainobjects/GenericLineSourceType;", "", "(Ljava/lang/Integer;)Lcom/cccis/cccone/domainobjects/GenericLineSourceType;", "libCCCDomainObjects"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class EstimateKt {
    public static final String TOTAL_LOSS_SUPPLEMENT_CODE = "TTL";

    public static final EstimateLineType toEstimateLineType(EstimateLineItem estimateLineItem) {
        Integer lineType;
        EstimateLineType estimateLineType;
        if (estimateLineItem != null && (lineType = estimateLineItem.getLineType()) != null) {
            int iIntValue = lineType.intValue();
            if (iIntValue == GenericLineSourceType.Manual.getValue()) {
                estimateLineType = Intrinsics.areEqual((Object) estimateLineItem.getIsPartCodeLine(), (Object) true) ? EstimateLineType.PartCode : EstimateLineType.Manual;
            } else {
                estimateLineType = iIntValue == GenericLineSourceType.Header.getValue() ? EstimateLineType.GroupHeader : EstimateLineType.Standard;
            }
            if (estimateLineType != null) {
                return estimateLineType;
            }
        }
        return EstimateLineType.Standard;
    }

    public static final GenericLineSourceType asLineType(Integer num) {
        for (GenericLineSourceType genericLineSourceType : GenericLineSourceType.values()) {
            int value = genericLineSourceType.getValue();
            if (num != null && num.intValue() == value) {
                return genericLineSourceType;
            }
        }
        return null;
    }
}
