package com.cccis.cccone.p002domainobjects.vehicle;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StandardVehicleResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicleResponse;", "", "standardVehicles", "", "Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;", "buildSheetMetadata", "Lcom/cccis/cccone/domainobjects/vehicle/BuildSheetMetaData;", "<init>", "(Ljava/util/List;Lcom/cccis/cccone/domainobjects/vehicle/BuildSheetMetaData;)V", "getStandardVehicles", "()Ljava/util/List;", "getBuildSheetMetadata", "()Lcom/cccis/cccone/domainobjects/vehicle/BuildSheetMetaData;", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StandardVehicleResponse {
    private final BuildSheetMetaData buildSheetMetadata;
    private final List<StandardVehicle> standardVehicles;

    public StandardVehicleResponse(List<StandardVehicle> standardVehicles, BuildSheetMetaData buildSheetMetaData) {
        Intrinsics.checkNotNullParameter(standardVehicles, "standardVehicles");
        this.standardVehicles = standardVehicles;
        this.buildSheetMetadata = buildSheetMetaData;
    }

    public /* synthetic */ StandardVehicleResponse(List list, BuildSheetMetaData buildSheetMetaData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, buildSheetMetaData);
    }

    public final List<StandardVehicle> getStandardVehicles() {
        return this.standardVehicles;
    }

    public final BuildSheetMetaData getBuildSheetMetadata() {
        return this.buildSheetMetadata;
    }
}
