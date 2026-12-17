package com.cccis.cccone.domainObjects.rfcloud.workfile;

import com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.EnumsKt;

/* JADX INFO: compiled from: SopItemTriggerType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0010\n\u0002\b\u0019\b\u0087\u0081\u0002\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\u001bB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/workfile/SopItemTriggerType;", "Lcom/cccis/cccone/xrfmobile/core/enum/RawRepresentable;", "", "", "rawValue", "<init>", "(Ljava/lang/String;II)V", "getRawValue", "()Ljava/lang/Integer;", "Always", "RefinishTimeExists", "StructuralRepairExists", "AirbagReplaced", "ConvertedToRepairOrder", "FrameLaborExists", "SectionOperationExists", "SuspensionPartsExists", "VehicleOwnerIsInsured", "SupplementExists", "WorkfileClosed", "TotalLoss", "StructuralOrFrameLaborExists", "NotDrivable", "LaborExists", "ReplacementPartExists", "SubletPartExists", "VehicleMarkedOut", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public enum SopItemTriggerType implements RawRepresentable<Integer> {
    Always(1),
    RefinishTimeExists(2),
    StructuralRepairExists(3),
    AirbagReplaced(4),
    ConvertedToRepairOrder(5),
    FrameLaborExists(6),
    SectionOperationExists(7),
    SuspensionPartsExists(8),
    VehicleOwnerIsInsured(9),
    SupplementExists(10),
    WorkfileClosed(11),
    TotalLoss(12),
    StructuralOrFrameLaborExists(13),
    NotDrivable(14),
    LaborExists(15),
    ReplacementPartExists(16),
    SubletPartExists(17),
    VehicleMarkedOut(18);

    private final int rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.workfile.SopItemTriggerType$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SopItemTriggerType._init_$_anonymous_();
        }
    });

    public static EnumEntries<SopItemTriggerType> getEntries() {
        return $ENTRIES;
    }

    SopItemTriggerType(int i) {
        this.rawValue = i;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable
    public Integer getRawValue() {
        return Integer.valueOf(this.rawValue);
    }

    /* JADX INFO: compiled from: SopItemTriggerType.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/workfile/SopItemTriggerType$Companion;", "", "<init>", "()V", "fromRawValue", "Lcom/cccis/cccone/domainObjects/rfcloud/workfile/SopItemTriggerType;", "rawValue", "", "serializer", "Lkotlinx/serialization/KSerializer;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) SopItemTriggerType.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<SopItemTriggerType> serializer() {
            return get$cachedSerializer();
        }

        public final SopItemTriggerType fromRawValue(int rawValue) {
            SopItemTriggerType next;
            Iterator<SopItemTriggerType> it = SopItemTriggerType.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (next.getRawValue().intValue() == rawValue) {
                    return next;
                }
            }
            next = null;
            return next;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createSimpleEnumSerializer("com.cccis.cccone.domainObjects.rfcloud.workfile.SopItemTriggerType", values());
    }
}
