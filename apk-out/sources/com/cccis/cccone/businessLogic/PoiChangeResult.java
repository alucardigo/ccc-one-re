package com.cccis.cccone.businessLogic;

import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.PointOfImpactOrdinal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: WorkfileBusinessLogic.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/businessLogic/PoiChangeResult;", "", "ordinal", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/PointOfImpactOrdinal;", "<init>", "(Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/PointOfImpactOrdinal;)V", "getOrdinal", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/PointOfImpactOrdinal;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PoiChangeResult {
    public static final int $stable = 0;
    private final PointOfImpactOrdinal ordinal;

    /* JADX WARN: Multi-variable type inference failed */
    public PoiChangeResult() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public PoiChangeResult(PointOfImpactOrdinal pointOfImpactOrdinal) {
        this.ordinal = pointOfImpactOrdinal;
    }

    public /* synthetic */ PoiChangeResult(PointOfImpactOrdinal pointOfImpactOrdinal, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : pointOfImpactOrdinal);
    }

    public final PointOfImpactOrdinal getOrdinal() {
        return this.ordinal;
    }
}
