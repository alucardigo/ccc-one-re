package com.cccis.cccone.onecore.domainObjects.attachment;

import com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable;
import java.lang.annotation.Annotation;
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

/* JADX INFO: compiled from: AttachmentClassificationType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0010\n\u0002\b$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u00013B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\n\u0010'\u001a\u00020(H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010)\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b)\u0010+R\u0011\u0010,\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b,\u0010+R\u0011\u0010-\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b-\u0010+R\u001b\u0010.\u001a\u00020(8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b/\u00100j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&¨\u00064"}, d2 = {"Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "Lcom/cccis/cccone/xrfmobile/core/enum/RawRepresentable;", "", "", "rawValue", "<init>", "(Ljava/lang/String;II)V", "getRawValue", "()Ljava/lang/Integer;", "Undefined", "RightFront", "RightFender", "RightSide", "RightQuarterPanel", "RightRear", "LeftFront", "LeftFender", "LeftSide", "LeftQuarterPanel", "LeftRear", "Front", "Rear", "VinNumber", "DashPlate", "LicensePlate", "NamePlate", "Odometer", "OilChangeSticker", "HeadRests", "Exterior", "Interior", "WalkAround", "Primary", "Secondary", "Rollover", "Fuel", "DamageRight", "DamageLeft", "DamageCenter", "toString", "", "isPOIClassification", "", "()Z", "isDamageClassification", "isVehicleClassification", "displayLabel", "getDisplayLabel", "()Ljava/lang/String;", "displayLabel$delegate", "Lkotlin/Lazy;", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public enum AttachmentClassificationType implements RawRepresentable<Integer> {
    Undefined(0),
    RightFront(1),
    RightFender(2),
    RightSide(3),
    RightQuarterPanel(4),
    RightRear(5),
    LeftFront(6),
    LeftFender(7),
    LeftSide(8),
    LeftQuarterPanel(9),
    LeftRear(10),
    Front(11),
    Rear(12),
    VinNumber(13),
    DashPlate(14),
    LicensePlate(15),
    NamePlate(16),
    Odometer(17),
    OilChangeSticker(18),
    HeadRests(19),
    Exterior(20),
    Interior(21),
    WalkAround(22),
    Primary(23),
    Secondary(24),
    Rollover(25),
    Fuel(26),
    DamageRight(27),
    DamageLeft(28),
    DamageCenter(29);


    /* JADX INFO: renamed from: displayLabel$delegate, reason: from kotlin metadata */
    private final Lazy displayLabel = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AttachmentClassificationType.displayLabel_delegate$lambda$0(this.f$0);
        }
    });
    private final int rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AttachmentClassificationType._init_$_anonymous_();
        }
    });

    /* JADX INFO: compiled from: AttachmentClassificationType.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AttachmentClassificationType.values().length];
            try {
                iArr[AttachmentClassificationType.RightFront.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AttachmentClassificationType.RightFender.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AttachmentClassificationType.RightSide.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AttachmentClassificationType.RightQuarterPanel.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AttachmentClassificationType.RightRear.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AttachmentClassificationType.LeftFront.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AttachmentClassificationType.LeftFender.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AttachmentClassificationType.LeftSide.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[AttachmentClassificationType.LeftQuarterPanel.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[AttachmentClassificationType.LeftRear.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[AttachmentClassificationType.Front.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[AttachmentClassificationType.Rear.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[AttachmentClassificationType.VinNumber.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[AttachmentClassificationType.DashPlate.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[AttachmentClassificationType.LicensePlate.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[AttachmentClassificationType.NamePlate.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[AttachmentClassificationType.Odometer.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[AttachmentClassificationType.OilChangeSticker.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[AttachmentClassificationType.HeadRests.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[AttachmentClassificationType.Exterior.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[AttachmentClassificationType.Interior.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[AttachmentClassificationType.WalkAround.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[AttachmentClassificationType.Primary.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[AttachmentClassificationType.Secondary.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[AttachmentClassificationType.Rollover.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[AttachmentClassificationType.Fuel.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[AttachmentClassificationType.DamageLeft.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[AttachmentClassificationType.DamageRight.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[AttachmentClassificationType.DamageCenter.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[AttachmentClassificationType.Undefined.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<AttachmentClassificationType> getEntries() {
        return $ENTRIES;
    }

    AttachmentClassificationType(int i) {
        this.rawValue = i;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable
    public Integer getRawValue() {
        return Integer.valueOf(this.rawValue);
    }

    @Override // java.lang.Enum
    public String toString() {
        return getDisplayLabel();
    }

    /* JADX INFO: compiled from: AttachmentClassificationType.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType$Companion;", "", "<init>", "()V", "fromRawValue", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "value", "", "(Ljava/lang/Integer;)Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "serializer", "Lkotlinx/serialization/KSerializer;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) AttachmentClassificationType.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<AttachmentClassificationType> serializer() {
            return get$cachedSerializer();
        }

        public final AttachmentClassificationType fromRawValue(Integer value) {
            AttachmentClassificationType next;
            Iterator<AttachmentClassificationType> it = AttachmentClassificationType.getEntries().iterator();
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
        return EnumsKt.createAnnotatedEnumSerializer("com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType", values(), new String[]{"Undefined", "RightFront", "RightFender", "RightSide", "RightQuarterPanel", "RightRear", "LeftFront", "LeftFender", "LeftSide", "LeftQuarterPanel", "LeftRear", "Front", "Rear", "VinNumber", "DashPlate", "LicensePlate", "NamePlate", "Odometer", "OilChangeSticker", "HeadRests", "Exterior", "Interior", "WalkAround", "Primary", "Secondary", "Rollover", "Fuel", "DamageRight", "DamageLeft", "DamageCenter"}, new Annotation[][]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null}, null);
    }

    public final boolean isPOIClassification() {
        return AttachmentClassificationTypeKt.getPoiAttachmentTypes().contains(this);
    }

    public final boolean isDamageClassification() {
        return AttachmentClassificationTypeKt.getDamageAttachmentTypes().contains(this);
    }

    public final boolean isVehicleClassification() {
        return (isPOIClassification() || isDamageClassification() || this == Undefined) ? false : true;
    }

    public final String getDisplayLabel() {
        return (String) this.displayLabel.getValue();
    }

    static final String displayLabel_delegate$lambda$0(AttachmentClassificationType attachmentClassificationType) {
        switch (WhenMappings.$EnumSwitchMapping$0[attachmentClassificationType.ordinal()]) {
            case 1:
                return "Right Front";
            case 2:
                return "Right Fender";
            case 3:
                return "Right Side";
            case 4:
                return "Right QP";
            case 5:
                return "Right Rear";
            case 6:
                return "Left Front";
            case 7:
                return "Left Fender";
            case 8:
                return "Left Side";
            case 9:
                return "Left QP";
            case 10:
                return "Left Rear";
            case 11:
                return "Front";
            case 12:
                return "Rear";
            case 13:
                return "VIN Number";
            case 14:
                return "Dash Plate";
            case 15:
                return "License Plate";
            case 16:
                return "Name Plate";
            case 17:
                return "Odometer";
            case 18:
                return "Oil Change Sticker";
            case 19:
                return "Headrests";
            case 20:
                return "Exterior";
            case 21:
                return "Interior";
            case 22:
                return "Walk Around";
            case 23:
                return "Primary";
            case 24:
                return "Secondary";
            case 25:
                return "Rollover";
            case 26:
                return "Fuel";
            case 27:
                return "Damage Left";
            case 28:
                return "Damage Right";
            case 29:
                return "Damage Center";
            case 30:
                return "Other Photo";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
