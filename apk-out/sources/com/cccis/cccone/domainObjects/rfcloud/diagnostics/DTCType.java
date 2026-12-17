package com.cccis.cccone.domainObjects.rfcloud.diagnostics;

import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Locale;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;

/* JADX INFO: compiled from: DTCType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0010\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\u0081\u0002\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\u0014B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DTCType;", "Lcom/cccis/cccone/xrfmobile/core/enum/RawRepresentable;", "", "", "rawValue", "<init>", "(Ljava/lang/String;II)V", "getRawValue", "()Ljava/lang/Integer;", "UnsupportedType", "PERMANENT", "HISTORICAL", "PENDING", "CURRENT", "ACTIVE", "CONFIRMED", "description", "", "getDescription", "()Ljava/lang/String;", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable(with = DTCTypeSerializer.class)
public enum DTCType implements RawRepresentable<Integer> {
    UnsupportedType(-1),
    PERMANENT(0),
    HISTORICAL(1),
    PENDING(2),
    CURRENT(3),
    ACTIVE(4),
    CONFIRMED(5);

    private final int rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: DTCType.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DTCType.values().length];
            try {
                iArr[DTCType.CONFIRMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DTCType.PERMANENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DTCType.HISTORICAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DTCType.PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DTCType.CURRENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DTCType.ACTIVE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[DTCType.UnsupportedType.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<DTCType> getEntries() {
        return $ENTRIES;
    }

    DTCType(int i) {
        this.rawValue = i;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable
    public Integer getRawValue() {
        return Integer.valueOf(this.rawValue);
    }

    public final String getDescription() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return "Confirmed";
            case 2:
                return "Permanent";
            case 3:
                return "Historical";
            case 4:
                return "Pending";
            case 5:
                return "Current";
            case 6:
                return "Active";
            case 7:
                return "";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: compiled from: DTCType.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DTCType$Companion;", "", "<init>", "()V", "of", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DTCType;", "rawValue", "", "(Ljava/lang/Integer;)Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DTCType;", "tryParse", "stringValue", "", "serializer", "Lkotlinx/serialization/KSerializer;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<DTCType> serializer() {
            return DTCTypeSerializer.INSTANCE;
        }

        public final DTCType of(Integer rawValue) {
            try {
                for (DTCType dTCType : DTCType.getEntries()) {
                    int iIntValue = dTCType.getRawValue().intValue();
                    if (rawValue != null && iIntValue == rawValue.intValue()) {
                        return dTCType;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            } catch (NoSuchElementException unused) {
                return DTCType.UnsupportedType;
            }
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final DTCType tryParse(String stringValue) {
            if (stringValue == null) {
                return null;
            }
            String lowerCase = stringValue.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            switch (lowerCase.hashCode()) {
                case -1422950650:
                    if (lowerCase.equals(AppMeasurementSdk.ConditionalUserProperty.ACTIVE)) {
                        return DTCType.ACTIVE;
                    }
                    break;
                case -804109473:
                    if (lowerCase.equals("confirmed")) {
                        return DTCType.CONFIRMED;
                    }
                    break;
                case -682587753:
                    if (lowerCase.equals("pending")) {
                        return DTCType.PENDING;
                    }
                    break;
                case 668488878:
                    if (lowerCase.equals("permanent")) {
                        return DTCType.PERMANENT;
                    }
                    break;
                case 1126940025:
                    if (lowerCase.equals("current")) {
                        return DTCType.CURRENT;
                    }
                    break;
                case 1950555338:
                    if (lowerCase.equals("historical")) {
                        return DTCType.HISTORICAL;
                    }
                    break;
            }
            TracerKt.getTracerX().traceError("An error occurred while parsing DTC type.", new CCCException("Failed to convert " + stringValue + " to DTCType enum.", null, 2, null));
            return null;
        }
    }
}
