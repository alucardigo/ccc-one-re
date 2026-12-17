package com.cccis.cccone.p002domainobjects;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: WorkOrders.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/domainobjects/WagePayType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "Salary", "Hourly", "FlatRateCommission", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum WagePayType {
    Salary(1),
    Hourly(2),
    FlatRateCommission(3);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int value;

    public static EnumEntries<WagePayType> getEntries() {
        return $ENTRIES;
    }

    WagePayType(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
