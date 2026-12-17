package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects;

import com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TotalLossRefurbInteriorType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\u0011B\u0019\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbInteriorType;", "Lcom/cccis/cccone/xrfmobile/core/enum/RawRepresentable;", "", "", "rawValue", "description", "", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "getRawValue", "()Ljava/lang/Integer;", "getDescription", "()Ljava/lang/String;", "None", "Leather", "Cloth", "Vinyl", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum TotalLossRefurbInteriorType implements RawRepresentable<Integer> {
    None(0, "None"),
    Leather(1, "Leather"),
    Cloth(2, "Cloth"),
    Vinyl(3, "Vinyl");

    private final String description;
    private final int rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<TotalLossRefurbInteriorType> getEntries() {
        return $ENTRIES;
    }

    TotalLossRefurbInteriorType(int i, String str) {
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

    /* JADX INFO: compiled from: TotalLossRefurbInteriorType.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbInteriorType$Companion;", "", "<init>", "()V", "fromRawValue", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbInteriorType;", "value", "", "fromDescription", "", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TotalLossRefurbInteriorType fromRawValue(int value) {
            TotalLossRefurbInteriorType next;
            Iterator<TotalLossRefurbInteriorType> it = TotalLossRefurbInteriorType.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (next.getRawValue().intValue() == value) {
                    return next;
                }
            }
            next = null;
            return next;
        }

        public final TotalLossRefurbInteriorType fromDescription(String value) {
            Object lowerCase;
            TotalLossRefurbInteriorType next;
            String lowerCase2;
            Iterator<TotalLossRefurbInteriorType> it = TotalLossRefurbInteriorType.getEntries().iterator();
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
                return (TotalLossRefurbInteriorType) lowerCase;
            } while (!Intrinsics.areEqual(lowerCase2, lowerCase));
            lowerCase = next;
            return (TotalLossRefurbInteriorType) lowerCase;
        }
    }
}
