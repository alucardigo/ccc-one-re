package com.cccis.cccone.p002domainobjects.estimating.vehicle;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleDamageInfo.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/domainobjects/estimating/vehicle/VehicleDamageInfo;", "", "drivability", "", "primaryPointOfImpact", "secondaryPointOfImpact", "condition", "impactNotes", "priorDamageNotes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDrivability", "()Ljava/lang/String;", "getPrimaryPointOfImpact", "getSecondaryPointOfImpact", "getCondition", "getImpactNotes", "getPriorDamageNotes", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VehicleDamageInfo {
    private final String condition;
    private final String drivability;
    private final String impactNotes;
    private final String primaryPointOfImpact;
    private final String priorDamageNotes;
    private final String secondaryPointOfImpact;

    public VehicleDamageInfo(String drivability, String str, String str2, String condition, String str3, String str4) {
        Intrinsics.checkNotNullParameter(drivability, "drivability");
        Intrinsics.checkNotNullParameter(condition, "condition");
        this.drivability = drivability;
        this.primaryPointOfImpact = str;
        this.secondaryPointOfImpact = str2;
        this.condition = condition;
        this.impactNotes = str3;
        this.priorDamageNotes = str4;
    }

    public /* synthetic */ VehicleDamageInfo(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6);
    }

    public final String getDrivability() {
        return this.drivability;
    }

    public final String getPrimaryPointOfImpact() {
        return this.primaryPointOfImpact;
    }

    public final String getSecondaryPointOfImpact() {
        return this.secondaryPointOfImpact;
    }

    public final String getCondition() {
        return this.condition;
    }

    public final String getImpactNotes() {
        return this.impactNotes;
    }

    public final String getPriorDamageNotes() {
        return this.priorDamageNotes;
    }
}
