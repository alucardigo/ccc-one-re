package com.cccis.cccone.domainObjects.rfcloud.repairOrder;

import com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.EnumsKt;

/* JADX INFO: compiled from: RepairOrderPayerType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0010\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\u0012B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\n\u0010\u0010\u001a\u00020\u0011H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairOrderPayerType;", "Lcom/cccis/cccone/xrfmobile/core/enum/RawRepresentable;", "", "", "rawValue", "<init>", "(Ljava/lang/String;II)V", "getRawValue", "()Ljava/lang/Integer;", "NOTSET", "FLEET", "INSURANCE_COMPANY", "INTERNAL", "OTHER", "SELF_PAY", "WARRANTY", "toString", "", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public enum RepairOrderPayerType implements RawRepresentable<Integer> {
    NOTSET(0),
    FLEET(1),
    INSURANCE_COMPANY(2),
    INTERNAL(3),
    OTHER(4),
    SELF_PAY(5),
    WARRANTY(6);

    private final int rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairOrderPayerType$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RepairOrderPayerType._init_$_anonymous_();
        }
    });

    /* JADX INFO: compiled from: RepairOrderPayerType.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RepairOrderPayerType.values().length];
            try {
                iArr[RepairOrderPayerType.FLEET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RepairOrderPayerType.INSURANCE_COMPANY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RepairOrderPayerType.INTERNAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RepairOrderPayerType.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RepairOrderPayerType.SELF_PAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RepairOrderPayerType.WARRANTY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[RepairOrderPayerType.NOTSET.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<RepairOrderPayerType> getEntries() {
        return $ENTRIES;
    }

    RepairOrderPayerType(int i) {
        this.rawValue = i;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable
    public Integer getRawValue() {
        return Integer.valueOf(this.rawValue);
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return "Fleet";
            case 2:
                return "Insurance Company";
            case 3:
                return "Internal";
            case 4:
                return "Other";
            case 5:
                return "Self Pay";
            case 6:
                return "Warranty";
            case 7:
                return "";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: compiled from: RepairOrderPayerType.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairOrderPayerType$Companion;", "", "<init>", "()V", "fromRawValue", "Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairOrderPayerType;", "value", "", "(Ljava/lang/Integer;)Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairOrderPayerType;", "serializer", "Lkotlinx/serialization/KSerializer;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) RepairOrderPayerType.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<RepairOrderPayerType> serializer() {
            return get$cachedSerializer();
        }

        public final RepairOrderPayerType fromRawValue(Integer value) {
            RepairOrderPayerType next;
            Iterator<RepairOrderPayerType> it = RepairOrderPayerType.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                int iIntValue = next.getRawValue().intValue();
                if (value != null && iIntValue == value.intValue()) {
                    return next;
                }
            }
            next = null;
            return next;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createSimpleEnumSerializer("com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairOrderPayerType", values());
    }
}
