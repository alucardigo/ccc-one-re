package com.cccis.cccone.p002domainobjects.jumpstart;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;

/* JADX INFO: compiled from: UniversalKeyOperation.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\f\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0013\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/UniversalKeyOperation;", "", "universalKey", "", FirebaseAnalytics.Param.LOCATION, "", "operation", "laborHours", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V", "getUniversalKey", "()I", "getLocation", "()Ljava/lang/String;", "getOperation", "getLaborHours", "()Ljava/lang/Double;", "Ljava/lang/Double;", "debugDescription", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UniversalKeyOperation {
    private final Double laborHours;
    private final String location;
    private final String operation;
    private final int universalKey;

    public UniversalKeyOperation(int i, String str, String str2, Double d) {
        this.universalKey = i;
        this.location = str;
        this.operation = str2;
        this.laborHours = d;
    }

    public final Double getLaborHours() {
        return this.laborHours;
    }

    public final String getLocation() {
        return this.location;
    }

    public final String getOperation() {
        return this.operation;
    }

    public final int getUniversalKey() {
        return this.universalKey;
    }

    public final String debugDescription() {
        return "key: " + this.universalKey + ", location: " + this.location + ", operation: " + this.operation + ", laborHours: " + this.laborHours;
    }
}
