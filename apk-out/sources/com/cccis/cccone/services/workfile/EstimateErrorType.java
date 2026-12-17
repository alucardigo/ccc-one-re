package com.cccis.cccone.services.workfile;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: WorkfileError.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/services/workfile/EstimateErrorType;", "Lcom/cccis/cccone/services/workfile/WorkfileErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "Generic", "NoEstimate", "TotalLoss", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum EstimateErrorType implements WorkfileErrorType {
    Generic,
    NoEstimate,
    TotalLoss;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<EstimateErrorType> getEntries() {
        return $ENTRIES;
    }
}
