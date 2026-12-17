package com.cccis.cccone.views.myPay.paySheet.paysheetView;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaysheetViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\u0000J\u0006\u0010\n\u001a\u00020\u000bj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetWageType;", "", "<init>", "(Ljava/lang/String;I)V", "FlatRate", "Hourly", "Salary", "FlatRateHourly", "HourlyFlatRate", "toPayType", "toAnalyticLabel", "", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PaysheetWageType {
    FlatRate,
    Hourly,
    Salary,
    FlatRateHourly,
    HourlyFlatRate;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: PaysheetViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PaysheetWageType.values().length];
            try {
                iArr[PaysheetWageType.FlatRate.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PaysheetWageType.FlatRateHourly.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PaysheetWageType.Hourly.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PaysheetWageType.HourlyFlatRate.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PaysheetWageType.Salary.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<PaysheetWageType> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: compiled from: PaysheetViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetWageType$Companion;", "", "<init>", "()V", "isCombined", "", "type", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetWageType;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isCombined(PaysheetWageType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return type == PaysheetWageType.FlatRateHourly || type == PaysheetWageType.HourlyFlatRate;
        }
    }

    public final PaysheetWageType toPayType() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1 || i == 2) {
            return FlatRate;
        }
        if (i == 3 || i == 4) {
            return Hourly;
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return Salary;
    }

    public final String toAnalyticLabel() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1 || i == 2) {
            return "flat";
        }
        if (i == 3 || i == 4) {
            return "hourly";
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return "salary";
    }
}
