package com.cccis.cccone.common.domainObjects.estimate;

import com.cccis.cccone.constants.Strings;
import com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.EnumsKt;

/* JADX INFO: compiled from: PointOfImpact.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0010\n\u0002\b$\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001)B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\n\u0010'\u001a\u00020(H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&¨\u0006*"}, d2 = {"Lcom/cccis/cccone/common/domainObjects/estimate/PointOfImpact;", "Lcom/cccis/cccone/xrfmobile/core/enum/RawRepresentable;", "", "", "rawValue", "<init>", "(Ljava/lang/String;II)V", "getRawValue", "()Ljava/lang/Integer;", "POI0", "POI1", "POI2", "POI3", "POI4", "POI5", "POI6", "POI7", "POI8", "POI9", "POI10", "POI11", "POI12", "POI13", "POI14", "POI15", "POI16", "POI17", "POI18", "POI19", "POI20", "POI21", "POI22", "POI23", "POI24", "POI25", "POI26", "POI27", "POI28", "POI29", "toString", "", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public enum PointOfImpact implements RawRepresentable<Integer> {
    POI0(1),
    POI1(2),
    POI2(3),
    POI3(4),
    POI4(5),
    POI5(6),
    POI6(7),
    POI7(8),
    POI8(9),
    POI9(10),
    POI10(11),
    POI11(12),
    POI12(13),
    POI13(14),
    POI14(15),
    POI15(16),
    POI16(17),
    POI17(18),
    POI18(19),
    POI19(20),
    POI20(21),
    POI21(22),
    POI22(23),
    POI23(24),
    POI24(25),
    POI25(26),
    POI26(27),
    POI27(28),
    POI28(29),
    POI29(30);

    private static List<? extends PointOfImpact> list;
    private final int rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.common.domainObjects.estimate.PointOfImpact$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PointOfImpact._init_$_anonymous_();
        }
    });

    /* JADX INFO: compiled from: PointOfImpact.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PointOfImpact.values().length];
            try {
                iArr[PointOfImpact.POI0.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PointOfImpact.POI1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PointOfImpact.POI2.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PointOfImpact.POI3.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PointOfImpact.POI4.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PointOfImpact.POI5.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PointOfImpact.POI6.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PointOfImpact.POI7.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[PointOfImpact.POI8.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[PointOfImpact.POI9.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[PointOfImpact.POI10.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[PointOfImpact.POI11.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[PointOfImpact.POI12.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[PointOfImpact.POI13.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[PointOfImpact.POI14.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[PointOfImpact.POI15.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[PointOfImpact.POI16.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[PointOfImpact.POI17.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[PointOfImpact.POI18.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[PointOfImpact.POI19.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[PointOfImpact.POI20.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[PointOfImpact.POI21.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[PointOfImpact.POI22.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[PointOfImpact.POI23.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[PointOfImpact.POI24.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[PointOfImpact.POI25.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[PointOfImpact.POI26.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[PointOfImpact.POI27.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[PointOfImpact.POI28.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[PointOfImpact.POI29.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<PointOfImpact> getEntries() {
        return $ENTRIES;
    }

    PointOfImpact(int i) {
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
                return "None";
            case 2:
                return "Right Front";
            case 3:
                return "Right Pillar";
            case 4:
                return "Right Side";
            case 5:
                return "Right QP";
            case 6:
                return "Right Rear";
            case 7:
                return "Rear";
            case 8:
                return "Left Rear";
            case 9:
                return "Left QP";
            case 10:
                return "Left Side";
            case 11:
                return "Left Pillar";
            case 12:
                return "Left Front";
            case 13:
                return "Front";
            case 14:
                return "Rollover";
            case 15:
                return Strings.UNKNOWN_STRING;
            case 16:
                return "Total Loss";
            case 17:
                return "Non-Collision";
            case 18:
                return "Left & Right Side";
            case 19:
                return "Front & Rear";
            case 20:
                return "All Over";
            case 21:
                return "Strip";
            case 22:
                return "Undercarriage";
            case 23:
                return "Total Burn";
            case 24:
                return "Interior Burn";
            case 25:
                return "Engine Burn";
            case 26:
                return "Fresh Water";
            case 27:
                return "Salt Water";
            case 28:
                return "Hail";
            case 29:
                return "Glass";
            case 30:
                return "Vandalism";
            default:
                return "";
        }
    }

    /* JADX INFO: compiled from: PointOfImpact.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bR0\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/common/domainObjects/estimate/PointOfImpact$Companion;", "", "<init>", "()V", "value", "", "Lcom/cccis/cccone/common/domainObjects/estimate/PointOfImpact;", "list", "getList", "()Ljava/util/List;", "serializer", "Lkotlinx/serialization/KSerializer;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) PointOfImpact.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<PointOfImpact> serializer() {
            return get$cachedSerializer();
        }

        public final List<PointOfImpact> getList() {
            if (PointOfImpact.list == null) {
                PointOfImpact.list = ArraysKt.toList(PointOfImpact.getEntries().toArray(new PointOfImpact[0]));
            }
            return PointOfImpact.list;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.cccis.cccone.common.domainObjects.estimate.PointOfImpact", values(), new String[]{"POI0", "POI1", "POI2", "POI3", "POI4", "POI5", "POI6", "POI7", "POI8", "POI9", "POI10", "POI11", "POI12", "POI13", "POI14", "POI15", "POI16", "POI17", "POI18", "POI19", "POI20", "POI21", "POI22", "POI23", "POI24", "POI25", "POI26", "POI27", "POI28", "POI29"}, new Annotation[][]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null}, null);
    }
}
