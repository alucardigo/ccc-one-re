package com.cccis.cccone.p002domainobjects.vehicleOption;

import com.cccis.cccone.constants.Strings;
import com.cccis.framework.core.common.objectmodel.Identifiable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: VehicleOption.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\r\u001a\u00020\u0002H\u0016R\u0011\u0010\u0004\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/domainobjects/vehicleOption/VehicleOptionType;", "Lcom/cccis/framework/core/common/objectmodel/Identifiable;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", Strings.UNKNOWN_STRING, "Available", "Standard", "Predominant", "getId", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum VehicleOptionType implements Identifiable<String> {
    Unknown(Strings.UNKNOWN_STRING),
    Available("Available"),
    Standard("Standard"),
    Predominant("Predominant");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    public static EnumEntries<VehicleOptionType> getEntries() {
        return $ENTRIES;
    }

    VehicleOptionType(String str) {
        this.value = str;
    }

    public final String getValue() {
        return this.value;
    }

    @Override // com.cccis.framework.core.common.objectmodel.Identifiable
    /* JADX INFO: renamed from: getId, reason: avoid collision after fix types in other method and from getter */
    public String getValue() {
        return this.value;
    }
}
