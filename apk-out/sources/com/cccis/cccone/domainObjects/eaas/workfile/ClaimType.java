package com.cccis.cccone.domainObjects.eaas.workfile;

import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable;
import java.lang.annotation.Annotation;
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

/* JADX INFO: compiled from: ClaimType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0010\n\u0002\b\u0013\b\u0087\u0081\u0002\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\u0015B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/domainObjects/eaas/workfile/ClaimType;", "Lcom/cccis/cccone/xrfmobile/core/enum/RawRepresentable;", "", "", "rawValue", "<init>", "(Ljava/lang/String;II)V", "getRawValue", "()Ljava/lang/Integer;", "VEHICLE", "BUS", "EMERGENCY", "HEAVY_EQUIPMENT", "HEAVY_TRUCK", "MOTORCYCLE", "OTHER", "RECREATIONAL_VEHICLES", "SPORT_OFF_ROAD", "STRUCTURAL", "TRAILER", "WATERCRAFT", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public enum ClaimType implements RawRepresentable<Integer> {
    VEHICLE(1),
    BUS(2),
    EMERGENCY(3),
    HEAVY_EQUIPMENT(4),
    HEAVY_TRUCK(5),
    MOTORCYCLE(6),
    OTHER(7),
    RECREATIONAL_VEHICLES(8),
    SPORT_OFF_ROAD(9),
    STRUCTURAL(10),
    TRAILER(11),
    WATERCRAFT(12);

    private final int rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.eaas.workfile.ClaimType$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ClaimType._init_$_anonymous_();
        }
    });

    public static EnumEntries<ClaimType> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: compiled from: ClaimType.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/domainObjects/eaas/workfile/ClaimType$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/domainObjects/eaas/workfile/ClaimType;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) ClaimType.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<ClaimType> serializer() {
            return get$cachedSerializer();
        }
    }

    ClaimType(int i) {
        this.rawValue = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.cccis.cccone.domainObjects.eaas.workfile.ClaimType", values(), new String[]{EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, "Bus", "Emergency", "HeavyEquipment", "HeavyTruck", "Motorcycle", "Other", "RecreationalVehicles", "SportOffRoad", "Structural", "Trailer", "Watercraft"}, new Annotation[][]{null, null, null, null, null, null, null, null, null, null, null, null}, null);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable
    public Integer getRawValue() {
        return Integer.valueOf(this.rawValue);
    }
}
