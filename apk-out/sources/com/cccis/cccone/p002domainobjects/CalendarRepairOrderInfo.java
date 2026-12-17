package com.cccis.cccone.p002domainobjects;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CalendarEvent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001a\u0010\u001c\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u000fR\u001a\u0010\u001f\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u0015R\u001a\u0010\"\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0013\"\u0004\b$\u0010\u0015¨\u0006%"}, d2 = {"Lcom/cccis/cccone/domainobjects/CalendarRepairOrderInfo;", "", "<init>", "()V", "repairOrderID", "", "getRepairOrderID", "()J", "setRepairOrderID", "(J)V", "customerVisitStageID", "", "getCustomerVisitStageID", "()I", "setCustomerVisitStageID", "(I)V", "ownerFirstName", "", "getOwnerFirstName", "()Ljava/lang/String;", "setOwnerFirstName", "(Ljava/lang/String;)V", "ownerLastName", "getOwnerLastName", "setOwnerLastName", "ownerCompanyName", "getOwnerCompanyName", "setOwnerCompanyName", "vehicleYear", "getVehicleYear", "setVehicleYear", "makeCode", "getMakeCode", "setMakeCode", "model", "getModel", "setModel", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CalendarRepairOrderInfo {
    private int customerVisitStageID;
    private long repairOrderID;
    private int vehicleYear;
    private String ownerFirstName = "";
    private String ownerLastName = "";
    private String ownerCompanyName = "";
    private String makeCode = "";
    private String model = "";

    public final long getRepairOrderID() {
        return this.repairOrderID;
    }

    public final void setRepairOrderID(long j) {
        this.repairOrderID = j;
    }

    public final int getCustomerVisitStageID() {
        return this.customerVisitStageID;
    }

    public final void setCustomerVisitStageID(int i) {
        this.customerVisitStageID = i;
    }

    public final String getOwnerFirstName() {
        return this.ownerFirstName;
    }

    public final void setOwnerFirstName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ownerFirstName = str;
    }

    public final String getOwnerLastName() {
        return this.ownerLastName;
    }

    public final void setOwnerLastName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ownerLastName = str;
    }

    public final String getOwnerCompanyName() {
        return this.ownerCompanyName;
    }

    public final void setOwnerCompanyName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ownerCompanyName = str;
    }

    public final int getVehicleYear() {
        return this.vehicleYear;
    }

    public final void setVehicleYear(int i) {
        this.vehicleYear = i;
    }

    public final String getMakeCode() {
        return this.makeCode;
    }

    public final void setMakeCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.makeCode = str;
    }

    public final String getModel() {
        return this.model;
    }

    public final void setModel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.model = str;
    }
}
