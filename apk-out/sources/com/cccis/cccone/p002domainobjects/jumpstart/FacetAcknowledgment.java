package com.cccis.cccone.p002domainobjects.jumpstart;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FacetAcknowledgment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/FacetAcknowledgment;", "", "type", "", "value", "universalKey", "", "locationId", "useLocation", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/String;Z)V", "getType", "()Ljava/lang/String;", "getValue", "getUniversalKey", "()Ljava/lang/Number;", "getLocationId", "getUseLocation", "()Z", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FacetAcknowledgment {
    private final String locationId;
    private final String type;
    private final Number universalKey;
    private final boolean useLocation;
    private final String value;

    public FacetAcknowledgment(String type, String str, Number number, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.value = str;
        this.universalKey = number;
        this.locationId = str2;
        this.useLocation = z;
    }

    public final String getType() {
        return this.type;
    }

    public final String getValue() {
        return this.value;
    }

    public final Number getUniversalKey() {
        return this.universalKey;
    }

    public final String getLocationId() {
        return this.locationId;
    }

    public final boolean getUseLocation() {
        return this.useLocation;
    }
}
