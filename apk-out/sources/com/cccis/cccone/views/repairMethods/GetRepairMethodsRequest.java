package com.cccis.cccone.views.repairMethods;

import com.cccis.cccone.p002domainobjects.Vehicle;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetRepairMethodsRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/views/repairMethods/GetRepairMethodsRequest;", "", "licenseNumber", "", "id", "vehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "timestamp", "group", "subGroup", FirebaseAnalytics.Param.LOCATION, "searchTerm", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainobjects/Vehicle;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLicenseNumber", "()Ljava/lang/String;", "getId", "getVehicle", "()Lcom/cccis/cccone/domainobjects/Vehicle;", "getTimestamp", "getGroup", "getSubGroup", "getLocation", "getSearchTerm", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GetRepairMethodsRequest {
    public static final int $stable = 8;
    private final String group;
    private final String id;
    private final String licenseNumber;
    private final String location;
    private final String searchTerm;
    private final String subGroup;
    private final String timestamp;
    private final Vehicle vehicle;

    public GetRepairMethodsRequest(String licenseNumber, String id, Vehicle vehicle, String timestamp, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(licenseNumber, "licenseNumber");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        this.licenseNumber = licenseNumber;
        this.id = id;
        this.vehicle = vehicle;
        this.timestamp = timestamp;
        this.group = str;
        this.subGroup = str2;
        this.location = str3;
        this.searchTerm = str4;
    }

    public final String getLicenseNumber() {
        return this.licenseNumber;
    }

    public final String getId() {
        return this.id;
    }

    public final Vehicle getVehicle() {
        return this.vehicle;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public final String getGroup() {
        return this.group;
    }

    public final String getSubGroup() {
        return this.subGroup;
    }

    public final String getLocation() {
        return this.location;
    }

    public final String getSearchTerm() {
        return this.searchTerm;
    }
}
