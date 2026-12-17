package com.cccis.cccone.p002domainobjects;

import com.cccis.framework.core.common.objectmodel.Identifiable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ClaimType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0010\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/domainobjects/ClaimType;", "Lcom/cccis/framework/core/common/objectmodel/Identifiable;", "", "", "enumVal", "<init>", "(Ljava/lang/String;II)V", "ClaimTypeVehicle", "ClaimTypeBus", "ClaimTypeEmergency", "ClaimTypeHeavyEquipment", "ClaimTypeHeavyTruck", "ClaimTypeMotorcycle", "ClaimTypeOther", "ClaimTypeRecreationalVehicles", "ClaimTypeSportOffRoad", "ClaimTypeStructural", "ClaimTypeTrailer", "ClaimTypeWatercraft", "getId", "()Ljava/lang/Integer;", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ClaimType implements Identifiable<Integer> {
    ClaimTypeVehicle(1),
    ClaimTypeBus(2),
    ClaimTypeEmergency(3),
    ClaimTypeHeavyEquipment(4),
    ClaimTypeHeavyTruck(5),
    ClaimTypeMotorcycle(6),
    ClaimTypeOther(7),
    ClaimTypeRecreationalVehicles(8),
    ClaimTypeSportOffRoad(9),
    ClaimTypeStructural(10),
    ClaimTypeTrailer(11),
    ClaimTypeWatercraft(12);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int enumVal;

    public static EnumEntries<ClaimType> getEntries() {
        return $ENTRIES;
    }

    ClaimType(int i) {
        this.enumVal = i;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.framework.core.common.objectmodel.Identifiable
    public Integer getId() {
        return Integer.valueOf(this.enumVal);
    }
}
