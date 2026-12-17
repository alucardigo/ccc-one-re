package com.cccis.cccone.views.myPay.dashboard.dashCards.models;

import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.constants.Strings;
import io.ktor.http.LinkHeader;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayCardViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayCardStatus;", "", "<init>", "(Ljava/lang/String;I)V", Strings.UNKNOWN_STRING, "Paid", "Pending", "Approved", "Finalized", "Processing", LinkHeader.Parameters.Title, "", "getTitle", "()Ljava/lang/String;", "statusColor", "Landroidx/compose/ui/graphics/Color;", "getStatusColor-0d7_KjU", "()J", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PayCardStatus {
    Unknown,
    Paid,
    Pending,
    Approved,
    Finalized,
    Processing;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: PayCardViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PayCardStatus.values().length];
            try {
                iArr[PayCardStatus.Paid.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PayCardStatus.Pending.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PayCardStatus.Approved.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PayCardStatus.Finalized.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PayCardStatus.Processing.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PayCardStatus.Unknown.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<PayCardStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getTitle() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return "Paid";
            case 2:
                return "Pending";
            case 3:
                return "Approved";
            case 4:
                return "Finalized";
            case 5:
                return "Processing";
            case 6:
                return "";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: getStatusColor-0d7_KjU, reason: not valid java name */
    public final long m11123getStatusColor0d7_KjU() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1 || i == 3 || i == 4 || i == 5) {
            return ColorKt.getGreen();
        }
        return ColorKt.getOrange();
    }

    /* JADX INFO: compiled from: PayCardViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayCardStatus$Companion;", "", "<init>", "()V", "fromString", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayCardStatus;", "str", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final PayCardStatus fromString(String str) {
            String lowerCase;
            if (str != null) {
                lowerCase = str.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                switch (lowerCase.hashCode()) {
                    case -682587753:
                        if (lowerCase.equals("pending")) {
                            return PayCardStatus.Pending;
                        }
                        break;
                    case 3433164:
                        if (lowerCase.equals("paid")) {
                            return PayCardStatus.Paid;
                        }
                        break;
                    case 355903494:
                        if (lowerCase.equals("finalized")) {
                            return PayCardStatus.Finalized;
                        }
                        break;
                    case 422194963:
                        if (lowerCase.equals("processing")) {
                            return PayCardStatus.Processing;
                        }
                        break;
                    case 1185244855:
                        if (lowerCase.equals("approved")) {
                            return PayCardStatus.Approved;
                        }
                        break;
                }
            }
            return PayCardStatus.Unknown;
        }
    }
}
