package com.cccis.cccone.domainObjects.rfcloud.workfile;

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

/* JADX INFO: compiled from: SopItemType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0010\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001#B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\n\u0010\"\u001a\u00020\u0017H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u001e\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\u001f\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001cR\u0011\u0010 \u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b \u0010\u001cR\u0011\u0010!\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b!\u0010\u001cj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006$"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/workfile/SopItemType;", "Lcom/cccis/cccone/xrfmobile/core/enum/RawRepresentable;", "", "", "rawValue", "<init>", "(Ljava/lang/String;II)V", "getRawValue", "()Ljava/lang/Integer;", "PassFail", "Checkbox", "PhotoRequired", "RadioPresets", "SeatPositions", "ConvertRO", "UPD", "DashLightsBefore", "Signature", "NoteRequired", "DashLightsAfter", "YesNo", "FormLetter", "label", "", "getLabel", "()Ljava/lang/String;", "isDashLightType", "", "()Z", "isPriorDamageType", "isBooleanType", "isComplexEditType", "isDashLightTypeProperty", "isPriorDamageTypeProperty", "toString", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public enum SopItemType implements RawRepresentable<Integer> {
    PassFail(1),
    Checkbox(2),
    PhotoRequired(3),
    RadioPresets(4),
    SeatPositions(5),
    ConvertRO(6),
    UPD(7),
    DashLightsBefore(8),
    Signature(9),
    NoteRequired(10),
    DashLightsAfter(11),
    YesNo(12),
    FormLetter(13);

    private final int rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.workfile.SopItemType$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SopItemType._init_$_anonymous_();
        }
    });

    /* JADX INFO: compiled from: SopItemType.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SopItemType.values().length];
            try {
                iArr[SopItemType.PassFail.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SopItemType.Checkbox.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SopItemType.PhotoRequired.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SopItemType.RadioPresets.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SopItemType.SeatPositions.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SopItemType.ConvertRO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SopItemType.UPD.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[SopItemType.DashLightsBefore.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[SopItemType.Signature.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[SopItemType.NoteRequired.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[SopItemType.DashLightsAfter.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[SopItemType.YesNo.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[SopItemType.FormLetter.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<SopItemType> getEntries() {
        return $ENTRIES;
    }

    SopItemType(int i) {
        this.rawValue = i;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable
    public Integer getRawValue() {
        return Integer.valueOf(this.rawValue);
    }

    public final String getLabel() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return "Pass/Fail";
            case 2:
                return "Checkbox";
            case 3:
                return "Photo Required - single";
            case 4:
                return "Radio Presets";
            case 5:
                return "Seat Position";
            case 6:
                return "Convert RO";
            case 7:
                return "UPD";
            case 8:
                return "Warning Lights (before)";
            case 9:
                return "Signature";
            case 10:
                return "Note Required";
            case 11:
                return "Warning Lights (after)";
            case 12:
                return "Yes/No";
            case 13:
                return "FormLetter";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final boolean isDashLightType() {
        return this == DashLightsBefore || this == DashLightsAfter;
    }

    private final boolean isPriorDamageType() {
        return this == UPD;
    }

    public final boolean isBooleanType() {
        return this == PassFail || this == YesNo || this == Checkbox;
    }

    public final boolean isComplexEditType() {
        return isPriorDamageType() || isDashLightType();
    }

    public final boolean isDashLightTypeProperty() {
        return isDashLightType();
    }

    public final boolean isPriorDamageTypeProperty() {
        return isPriorDamageType();
    }

    @Override // java.lang.Enum
    public String toString() {
        return getLabel();
    }

    /* JADX INFO: compiled from: SopItemType.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/workfile/SopItemType$Companion;", "", "<init>", "()V", "fromRawValue", "Lcom/cccis/cccone/domainObjects/rfcloud/workfile/SopItemType;", "rawValue", "", "serializer", "Lkotlinx/serialization/KSerializer;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) SopItemType.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<SopItemType> serializer() {
            return get$cachedSerializer();
        }

        public final SopItemType fromRawValue(int rawValue) {
            SopItemType next;
            Iterator<SopItemType> it = SopItemType.getEntries().iterator();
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
        return EnumsKt.createSimpleEnumSerializer("com.cccis.cccone.domainObjects.rfcloud.workfile.SopItemType", values());
    }
}
