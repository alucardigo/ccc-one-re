package com.cccis.cccone.domainObjects.rfcloud.repairOrder;

import com.cccis.cccone.constants.Strings;
import com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;

/* JADX INFO: compiled from: CustomerVisitStageType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0087\u0081\u0002\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\u0013B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/CustomerVisitStageType;", "Lcom/cccis/cccone/xrfmobile/core/enum/RawRepresentable;", "", "", "rawValue", "<init>", "(Ljava/lang/String;II)V", "getRawValue", "()Ljava/lang/Integer;", "UnsupportedType", Strings.UNKNOWN_STRING, "Lead", "Opportunity", "RepairOrder", "Pathways4_5_Workfile", "Assignment", "WorkfileCopy", "SupplementAssignment", "ArchivedWorkfile", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable(with = CustomerVisitStageTypeSerializer.class)
public enum CustomerVisitStageType implements RawRepresentable<Integer> {
    UnsupportedType(-1),
    Unknown(0),
    Lead(1),
    Opportunity(2),
    RepairOrder(3),
    Pathways4_5_Workfile(4),
    Assignment(5),
    WorkfileCopy(6),
    SupplementAssignment(7),
    ArchivedWorkfile(8);

    private final int rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<CustomerVisitStageType> getEntries() {
        return $ENTRIES;
    }

    CustomerVisitStageType(int i) {
        this.rawValue = i;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable
    public Integer getRawValue() {
        return Integer.valueOf(this.rawValue);
    }

    /* JADX INFO: compiled from: CustomerVisitStageType.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/CustomerVisitStageType$Companion;", "", "<init>", "()V", "fromRawValue", "Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/CustomerVisitStageType;", "value", "", "serializer", "Lkotlinx/serialization/KSerializer;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<CustomerVisitStageType> serializer() {
            return CustomerVisitStageTypeSerializer.INSTANCE;
        }

        public final CustomerVisitStageType fromRawValue(int value) {
            CustomerVisitStageType next;
            Iterator<CustomerVisitStageType> it = CustomerVisitStageType.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (next.getRawValue().intValue() == value) {
                    return next;
                }
            }
            next = null;
            return next;
        }
    }
}
