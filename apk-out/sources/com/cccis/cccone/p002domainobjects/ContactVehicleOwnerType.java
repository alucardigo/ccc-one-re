package com.cccis.cccone.p002domainobjects;

import com.cccis.framework.core.common.objectmodel.Identifiable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: WorkfileContact.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0010\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\u000fJ\n\u0010\u0010\u001a\u00020\u0011H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\rR\u0011\u0010\u000e\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\rj\u0002\b\tj\u0002\b\n¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/domainobjects/ContactVehicleOwnerType;", "Lcom/cccis/framework/core/common/objectmodel/Identifiable;", "", "", "id", "<init>", "(Ljava/lang/String;II)V", "getId", "()I", "Insured", "Claimant", "isInsured", "", "()Z", "isClaimant", "()Ljava/lang/Integer;", "toString", "", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ContactVehicleOwnerType implements Identifiable<Integer> {
    Insured(1),
    Claimant(2);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int id;

    /* JADX INFO: compiled from: WorkfileContact.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ContactVehicleOwnerType.values().length];
            try {
                iArr[ContactVehicleOwnerType.Insured.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ContactVehicleOwnerType.Claimant.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<ContactVehicleOwnerType> getEntries() {
        return $ENTRIES;
    }

    ContactVehicleOwnerType(int i) {
        this.id = i;
    }

    public final int getId() {
        return this.id;
    }

    public final boolean isInsured() {
        return Insured.id == this.id;
    }

    public final boolean isClaimant() {
        return Claimant.id == this.id;
    }

    @Override // com.cccis.framework.core.common.objectmodel.Identifiable
    /* JADX INFO: renamed from: getId */
    public Integer getValue() {
        return Integer.valueOf(this.id);
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return "Insured";
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return "Claimant";
    }
}
