package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects;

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
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.EnumsKt;

/* JADX INFO: compiled from: TLValuationRefurbishmentCategory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0010\n\u0002\b\u001c\b\u0087\u0081\u0002\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\u001eB\u0019\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\n\u0010\u001d\u001a\u00020\u0002H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001f"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLValuationRefurbishmentCategory;", "Lcom/cccis/cccone/xrfmobile/core/enum/RawRepresentable;", "", "", "rawValue", "description", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "getDescription", "RebuiltTransmission", "RebuiltEngine", "NewTires", "NewPaint", "ReconditionedInterior", "MaintenanceItems", "SpecialWheels", "CamperShell", "CarpetKit", "GrillGuard", "SuspensionLift", "AfterFactoryOption1", "AfterFactoryOption2", "AfterFactoryOption3", "AfterFactoryOption4", "AfterFactoryOption5", "AfterFactoryOption6", "RestoredVehicle", "toString", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public enum TLValuationRefurbishmentCategory implements RawRepresentable<String> {
    RebuiltTransmission("MT", "Rebuilt Transmission"),
    RebuiltEngine("ME", "Rebuilt Engine"),
    NewTires("T", "New Tires"),
    NewPaint("P", "New Paint"),
    ReconditionedInterior("I", "Reconditioned Interior"),
    MaintenanceItems("MM", "Maintenance Items"),
    SpecialWheels("WH", "Special Wheels"),
    CamperShell("CM", "Camper Shell"),
    CarpetKit("CR", "Carpet Kit"),
    GrillGuard("GR", "Grill Guard"),
    SuspensionLift("SU", "Suspension Lift"),
    AfterFactoryOption1("A1", "After Factory Option 1"),
    AfterFactoryOption2("A2", "After Factory Option 2"),
    AfterFactoryOption3("A3", "After Factory Option 3"),
    AfterFactoryOption4("A4", "After Factory Option 4"),
    AfterFactoryOption5("A5", "After Factory Option 5"),
    AfterFactoryOption6("A6", "After Factory Option 6"),
    RestoredVehicle("RV", "Restored Vehicle");

    private final String description;
    private final String rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLValuationRefurbishmentCategory$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationRefurbishmentCategory._init_$_anonymous_();
        }
    });

    public static EnumEntries<TLValuationRefurbishmentCategory> getEntries() {
        return $ENTRIES;
    }

    TLValuationRefurbishmentCategory(String str, String str2) {
        this.rawValue = str;
        this.description = str2;
    }

    @Override // com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable
    public String getRawValue() {
        return this.rawValue;
    }

    public final String getDescription() {
        return this.description;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.description;
    }

    /* JADX INFO: compiled from: TLValuationRefurbishmentCategory.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLValuationRefurbishmentCategory$Companion;", "", "<init>", "()V", "fromRawValue", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLValuationRefurbishmentCategory;", "value", "", "fromDescription", "serializer", "Lkotlinx/serialization/KSerializer;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) TLValuationRefurbishmentCategory.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<TLValuationRefurbishmentCategory> serializer() {
            return get$cachedSerializer();
        }

        public final TLValuationRefurbishmentCategory fromRawValue(String value) {
            TLValuationRefurbishmentCategory next;
            Iterator<TLValuationRefurbishmentCategory> it = TLValuationRefurbishmentCategory.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (StringsKt.equals(next.getRawValue(), value, true)) {
                    return next;
                }
            }
            next = null;
            return next;
        }

        public final TLValuationRefurbishmentCategory fromDescription(String value) {
            TLValuationRefurbishmentCategory next;
            Iterator<TLValuationRefurbishmentCategory> it = TLValuationRefurbishmentCategory.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (StringsKt.equals(next.getDescription(), value, true)) {
                    return next;
                }
            }
            next = null;
            return next;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createSimpleEnumSerializer("com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLValuationRefurbishmentCategory", values());
    }
}
