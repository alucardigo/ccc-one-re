package com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels;

import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.google.firebase.messaging.Constants;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PayChangeRequestViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0018B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u000f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0007R\u0011\u0010\u0011\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0007R\u0011\u0010\u0013\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0007R\u0011\u0010\u0015\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0017j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0019"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PaychangeRequestType;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "ADVANCE", "BONUS_ADJUSTMENT", "COMMISSION_ADJUSTMENT", "MISSING_LABOR", "PAY_ADJUSTMENT", "PTO", "STO", "displayName", "getDisplayName", "apiValue", "getApiValue", "analyticLabel", "getAnalyticLabel", "isLaborType", "", "()Z", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PaychangeRequestType {
    ADVANCE("advance"),
    BONUS_ADJUSTMENT("bonuspay"),
    COMMISSION_ADJUSTMENT("commission"),
    MISSING_LABOR("missinglabor"),
    PAY_ADJUSTMENT("payadjustment"),
    PTO("paidtimeoff"),
    STO("sickpay");

    private final String rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: PayChangeRequestViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PaychangeRequestType.values().length];
            try {
                iArr[PaychangeRequestType.ADVANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PaychangeRequestType.BONUS_ADJUSTMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PaychangeRequestType.COMMISSION_ADJUSTMENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PaychangeRequestType.MISSING_LABOR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PaychangeRequestType.PAY_ADJUSTMENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PaychangeRequestType.PTO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PaychangeRequestType.STO.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<PaychangeRequestType> getEntries() {
        return $ENTRIES;
    }

    PaychangeRequestType(String str) {
        this.rawValue = str;
    }

    public final String getRawValue() {
        return this.rawValue;
    }

    /* JADX INFO: compiled from: PayChangeRequestViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0007¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PaychangeRequestType$Companion;", "", "<init>", "()V", "create", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PaychangeRequestType;", "rawValue", "", "getTypesFromDisplayName", Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PaychangeRequestType create(String rawValue) {
            PaychangeRequestType next;
            Iterator<PaychangeRequestType> it = PaychangeRequestType.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (StringsKt.equals(next.getRawValue(), rawValue, true)) {
                    return next;
                }
            }
            next = null;
            return next;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final PaychangeRequestType getTypesFromDisplayName(String display) throws CCCBusinessLogicException {
            Intrinsics.checkNotNullParameter(display, "display");
            switch (display.hashCode()) {
                case -1392688190:
                    if (display.equals("Commission Adjustment")) {
                        return PaychangeRequestType.COMMISSION_ADJUSTMENT;
                    }
                    break;
                case 257111750:
                    if (display.equals("Sick Pay")) {
                        return PaychangeRequestType.STO;
                    }
                    break;
                case 514802454:
                    if (display.equals("Paid Time Off (PTO)")) {
                        return PaychangeRequestType.PTO;
                    }
                    break;
                case 533086306:
                    if (display.equals("Advance")) {
                        return PaychangeRequestType.ADVANCE;
                    }
                    break;
                case 556516389:
                    if (display.equals("Pay Adjustment")) {
                        return PaychangeRequestType.PAY_ADJUSTMENT;
                    }
                    break;
                case 721046606:
                    if (display.equals("Bonus Adjustment")) {
                        return PaychangeRequestType.BONUS_ADJUSTMENT;
                    }
                    break;
                case 1270916703:
                    if (display.equals("Labor Request")) {
                        return PaychangeRequestType.MISSING_LABOR;
                    }
                    break;
            }
            throw new CCCBusinessLogicException("Couldn't get PaychangeRequestType based on display name", null, 0, 6, null);
        }
    }

    public final String getDisplayName() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return "Advance";
            case 2:
                return "Bonus Adjustment";
            case 3:
                return "Commission Adjustment";
            case 4:
                return "Labor Request";
            case 5:
                return "Pay Adjustment";
            case 6:
                return "Paid Time Off (PTO)";
            case 7:
                return "Sick Pay";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final String getApiValue() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return "Advance";
            case 2:
                return "BonusPay";
            case 3:
                return "Commission";
            case 4:
                return "MissingLabor";
            case 5:
                return "PayAdjustment";
            case 6:
                return "PaidTimeOff";
            case 7:
                return "SickPay";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final String getAnalyticLabel() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return "advance";
            case 2:
                return "bonus";
            case 3:
                return "commission";
            case 4:
                return "missing_labor";
            case 5:
                return "labor_adj";
            case 6:
                return "pto";
            case 7:
                return "sick";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean isLaborType() {
        return this == PAY_ADJUSTMENT || this == MISSING_LABOR;
    }
}
