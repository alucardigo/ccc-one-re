package com.cccis.cccone.domainObjects.rfcloud.diagnostics;

import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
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

/* JADX INFO: compiled from: StampUnitOfMeasure.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0010\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\u0012B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/StampUnitOfMeasure;", "Lcom/cccis/cccone/xrfmobile/core/enum/RawRepresentable;", "", "", "rawValue", "<init>", "(Ljava/lang/String;IJ)V", "getRawValue", "()Ljava/lang/Long;", "MILES", "KILOMETERS", "KEYCYCLES", "DATETIME", "UNKNOWN", "description", "", "getDescription", "()Ljava/lang/String;", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable(with = StampUnitOfMeasureSerializer.class)
public enum StampUnitOfMeasure implements RawRepresentable<Long> {
    MILES(0),
    KILOMETERS(1),
    KEYCYCLES(2),
    DATETIME(3),
    UNKNOWN(-1);

    private final long rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: StampUnitOfMeasure.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StampUnitOfMeasure.values().length];
            try {
                iArr[StampUnitOfMeasure.DATETIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StampUnitOfMeasure.KEYCYCLES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StampUnitOfMeasure.KILOMETERS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StampUnitOfMeasure.MILES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StampUnitOfMeasure.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<StampUnitOfMeasure> getEntries() {
        return $ENTRIES;
    }

    StampUnitOfMeasure(long j) {
        this.rawValue = j;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable
    public Long getRawValue() {
        return Long.valueOf(this.rawValue);
    }

    public final String getDescription() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return "";
        }
        if (i == 2) {
            return "cycles";
        }
        if (i == 3) {
            return "km";
        }
        if (i == 4) {
            return "miles";
        }
        if (i == 5) {
            return "";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: compiled from: StampUnitOfMeasure.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/StampUnitOfMeasure$Companion;", "", "<init>", "()V", "of", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/StampUnitOfMeasure;", "rawValue", "", "(Ljava/lang/Long;)Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/StampUnitOfMeasure;", "tryParse", "stringValue", "", "serializer", "Lkotlinx/serialization/KSerializer;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<StampUnitOfMeasure> serializer() {
            return StampUnitOfMeasureSerializer.INSTANCE;
        }

        public final StampUnitOfMeasure of(Long rawValue) {
            try {
                for (StampUnitOfMeasure stampUnitOfMeasure : StampUnitOfMeasure.getEntries()) {
                    long jLongValue = stampUnitOfMeasure.getRawValue().longValue();
                    if (rawValue != null && jLongValue == rawValue.longValue()) {
                        return stampUnitOfMeasure;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            } catch (NoSuchElementException unused) {
                return StampUnitOfMeasure.UNKNOWN;
            }
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final StampUnitOfMeasure tryParse(String stringValue) {
            if (stringValue == null) {
                return null;
            }
            String lowerCase = stringValue.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            switch (lowerCase.hashCode()) {
                case -1526030484:
                    if (lowerCase.equals("keycycles")) {
                        return StampUnitOfMeasure.KEYCYCLES;
                    }
                    break;
                case 103898878:
                    if (lowerCase.equals("miles")) {
                        return StampUnitOfMeasure.MILES;
                    }
                    break;
                case 1793702779:
                    if (lowerCase.equals("datetime")) {
                        return StampUnitOfMeasure.DATETIME;
                    }
                    break;
                case 1834759339:
                    if (lowerCase.equals("kilometers")) {
                        return StampUnitOfMeasure.KILOMETERS;
                    }
                    break;
            }
            TracerKt.getTracerX().traceError("An error occurred while parsing StampUnitOfMeasure.", new CCCException("Failed to convert " + stringValue + " to StampUnitOfMeasure enum.", null, 2, null));
            return null;
        }
    }
}
