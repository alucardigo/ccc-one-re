package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects;

import com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TotalLossRefurbEngineType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\u0010B\u0019\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbEngineType;", "Lcom/cccis/cccone/xrfmobile/core/enum/RawRepresentable;", "", "", "rawValue", "description", "", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "getRawValue", "()Ljava/lang/Integer;", "getDescription", "()Ljava/lang/String;", "FuelNone", "Gas", "Diesel", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum TotalLossRefurbEngineType implements RawRepresentable<Integer> {
    FuelNone(0, "None"),
    Gas(1, "Gas"),
    Diesel(2, "Diesel");

    private final String description;
    private final int rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<TotalLossRefurbEngineType> getEntries() {
        return $ENTRIES;
    }

    TotalLossRefurbEngineType(int i, String str) {
        this.rawValue = i;
        this.description = str;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable
    public Integer getRawValue() {
        return Integer.valueOf(this.rawValue);
    }

    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: compiled from: TotalLossRefurbEngineType.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbEngineType$Companion;", "", "<init>", "()V", "fromRawValue", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbEngineType;", "value", "", "fromDescription", "", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TotalLossRefurbEngineType fromRawValue(int value) {
            TotalLossRefurbEngineType next;
            Iterator<TotalLossRefurbEngineType> it = TotalLossRefurbEngineType.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (next.getRawValue().intValue() == value) {
                    return next;
                }
            }
            next = null;
            return next;
        }

        public final TotalLossRefurbEngineType fromDescription(String value) {
            Object lowerCase;
            TotalLossRefurbEngineType next;
            String lowerCase2;
            Iterator<TotalLossRefurbEngineType> it = TotalLossRefurbEngineType.getEntries().iterator();
            do {
                lowerCase = null;
                if (it.hasNext()) {
                    next = it.next();
                    lowerCase2 = next.getDescription().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (value != null) {
                        lowerCase = value.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    }
                }
                return (TotalLossRefurbEngineType) lowerCase;
            } while (!Intrinsics.areEqual(lowerCase2, lowerCase));
            lowerCase = next;
            return (TotalLossRefurbEngineType) lowerCase;
        }
    }
}
