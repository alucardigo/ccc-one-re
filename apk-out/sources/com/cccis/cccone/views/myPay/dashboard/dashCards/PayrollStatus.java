package com.cccis.cccone.views.myPay.dashboard.dashCards;

import androidx.core.app.NotificationCompat;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MyPayDashboardViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/myPay/dashboard/dashCards/PayrollStatus;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "PROCESSING", "PAID", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PayrollStatus {
    NONE,
    PROCESSING,
    PAID;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<PayrollStatus> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: compiled from: MyPayDashboardViewModel.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/views/myPay/dashboard/dashCards/PayrollStatus$Companion;", "", "<init>", "()V", "create", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/PayrollStatus;", NotificationCompat.CATEGORY_STATUS, "", "netPay", "", "(Ljava/lang/String;Ljava/lang/Double;)Lcom/cccis/cccone/views/myPay/dashboard/dashCards/PayrollStatus;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PayrollStatus create(String status, Double netPay) {
            String lowerCase;
            if (status != null) {
                lowerCase = status.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (Intrinsics.areEqual(lowerCase, "paid")) {
                return PayrollStatus.PAID;
            }
            return (netPay == null || Intrinsics.areEqual(netPay, 0.0d)) ? PayrollStatus.NONE : PayrollStatus.PROCESSING;
        }
    }
}
