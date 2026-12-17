package com.cccis.cccone.p002domainobjects;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: WorkOrders.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/domainobjects/LaborType;", "", "value", "", "code", "", "description", "<init>", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", "getValue", "()I", "getCode", "()Ljava/lang/String;", "getDescription", "Body", "Diagnostic", "Electrical", "Refinish", "Structural", "Frame", "Mechanical", "Glass", "UserDefined", "LaborTotal", "UserDefined1", "UserDefined2", "UserDefined3", "UserDefined4", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum LaborType {
    Body(1, "LAB", "Body"),
    Diagnostic(2, "LAD", "Diagnostic"),
    Electrical(3, "LAE", "Electrical"),
    Refinish(4, "LAR", "Paint"),
    Structural(5, "LAS", "Structural"),
    Frame(6, "LAF", "Frame"),
    Mechanical(7, "LAM", "Mechanical"),
    Glass(8, "LAG", "Glass"),
    UserDefined(9, "LAU", "User Defined"),
    LaborTotal(10, "LAT", "Labor Total"),
    UserDefined1(11, "LA1", "User defined Type 1"),
    UserDefined2(12, "LA2", "User defined Type 2"),
    UserDefined3(13, "LA3", "User defined Type 3"),
    UserDefined4(14, "LA4", "User defined Type 4");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String code;
    private final String description;
    private final int value;

    public static EnumEntries<LaborType> getEntries() {
        return $ENTRIES;
    }

    LaborType(int i, String str, String str2) {
        this.value = i;
        this.code = str;
        this.description = str2;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getValue() {
        return this.value;
    }
}
