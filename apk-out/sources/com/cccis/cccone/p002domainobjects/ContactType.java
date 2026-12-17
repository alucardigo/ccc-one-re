package com.cccis.cccone.p002domainobjects;

import com.cccis.framework.core.common.objectmodel.Identifiable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: WorkfileContact.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0010\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\u0013J\n\u0010\u0014\u001a\u00020\u0015H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/domainobjects/ContactType;", "Lcom/cccis/framework/core/common/objectmodel/Identifiable;", "", "", "id", "<init>", "(Ljava/lang/String;II)V", "getId", "()I", "VehicleOwner", "Supplier", "Adjuster", "Attorney", "Insured", "LienHolder", "Police", "Other", "VehicleDriver", "Witness", "()Ljava/lang/Integer;", "toString", "", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ContactType implements Identifiable<Integer> {
    VehicleOwner(1),
    Supplier(2),
    Adjuster(3),
    Attorney(4),
    Insured(5),
    LienHolder(6),
    Police(7),
    Other(8),
    VehicleDriver(9),
    Witness(10);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int id;

    /* JADX INFO: compiled from: WorkfileContact.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ContactType.values().length];
            try {
                iArr[ContactType.VehicleOwner.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ContactType.Supplier.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ContactType.Adjuster.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ContactType.Attorney.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ContactType.Insured.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ContactType.LienHolder.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ContactType.Police.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ContactType.Other.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ContactType.VehicleDriver.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ContactType.Witness.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<ContactType> getEntries() {
        return $ENTRIES;
    }

    ContactType(int i) {
        this.id = i;
    }

    public final int getId() {
        return this.id;
    }

    @Override // com.cccis.framework.core.common.objectmodel.Identifiable
    /* JADX INFO: renamed from: getId */
    public Integer getValue() {
        return Integer.valueOf(this.id);
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return "Owner";
            case 2:
                return "Supplier";
            case 3:
                return "Adjuster";
            case 4:
                return "Attorney";
            case 5:
                return "Insured";
            case 6:
                return "Lienholder";
            case 7:
                return "Police";
            case 8:
                return "Other";
            case 9:
                return "Driver";
            case 10:
                return "Witness";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
