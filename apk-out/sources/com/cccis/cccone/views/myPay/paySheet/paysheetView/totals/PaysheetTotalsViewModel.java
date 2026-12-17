package com.cccis.cccone.views.myPay.paySheet.paysheetView.totals;

import com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetWageType;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.totals.sections.TotalsSectionViewModel;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import java.text.DecimalFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaysheetTotalsViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B¯\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001eR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001eR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001eR\u001c\u0010(\u001a\u0004\u0018\u00010)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/totals/PaysheetTotalsViewModel;", "", "payType", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetWageType;", "hasAssigments", "", "hasTimecards", "isWorksheet", "currencyFormatter", "Ljava/text/DecimalFormat;", "paysheetTotalAmount", "", "flatRateSection", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/totals/sections/TotalsSectionViewModel;", "teamSection", "hourlySection", "overtime1Section", "overtime2Section", "salarySection", "bonusSection", "advanceSection", "guaranteeSection", "otherPaySection", "<init>", "(Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetWageType;ZZZLjava/text/DecimalFormat;DLcom/cccis/cccone/views/myPay/paySheet/paysheetView/totals/sections/TotalsSectionViewModel;Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/totals/sections/TotalsSectionViewModel;Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/totals/sections/TotalsSectionViewModel;Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/totals/sections/TotalsSectionViewModel;Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/totals/sections/TotalsSectionViewModel;Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/totals/sections/TotalsSectionViewModel;Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/totals/sections/TotalsSectionViewModel;Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/totals/sections/TotalsSectionViewModel;Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/totals/sections/TotalsSectionViewModel;Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/totals/sections/TotalsSectionViewModel;)V", "getPayType", "()Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetWageType;", "setPayType", "(Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetWageType;)V", "getFlatRateSection", "()Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/totals/sections/TotalsSectionViewModel;", "getTeamSection", "getHourlySection", "getOvertime1Section", "getOvertime2Section", "getSalarySection", "getBonusSection", "getAdvanceSection", "getGuaranteeSection", "getOtherPaySection", "paysheetTotalAmountString", "", "getPaysheetTotalAmountString", "()Ljava/lang/String;", "setPaysheetTotalAmountString", "(Ljava/lang/String;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PaysheetTotalsViewModel {
    public static final int $stable = 8;
    private final TotalsSectionViewModel advanceSection;
    private final TotalsSectionViewModel bonusSection;
    private final TotalsSectionViewModel flatRateSection;
    private final TotalsSectionViewModel guaranteeSection;
    private final TotalsSectionViewModel hourlySection;
    private final TotalsSectionViewModel otherPaySection;
    private final TotalsSectionViewModel overtime1Section;
    private final TotalsSectionViewModel overtime2Section;
    private PaysheetWageType payType;
    private String paysheetTotalAmountString;
    private final TotalsSectionViewModel salarySection;
    private final TotalsSectionViewModel teamSection;

    public PaysheetTotalsViewModel(PaysheetWageType payType, boolean z, boolean z2, boolean z3, DecimalFormat currencyFormatter, double d, TotalsSectionViewModel totalsSectionViewModel, TotalsSectionViewModel totalsSectionViewModel2, TotalsSectionViewModel totalsSectionViewModel3, TotalsSectionViewModel totalsSectionViewModel4, TotalsSectionViewModel totalsSectionViewModel5, TotalsSectionViewModel totalsSectionViewModel6, TotalsSectionViewModel totalsSectionViewModel7, TotalsSectionViewModel totalsSectionViewModel8, TotalsSectionViewModel totalsSectionViewModel9, TotalsSectionViewModel totalsSectionViewModel10) {
        double totalValue;
        String str;
        Intrinsics.checkNotNullParameter(payType, "payType");
        Intrinsics.checkNotNullParameter(currencyFormatter, "currencyFormatter");
        this.payType = payType;
        this.flatRateSection = totalsSectionViewModel;
        this.teamSection = totalsSectionViewModel2;
        this.hourlySection = totalsSectionViewModel3;
        this.overtime1Section = totalsSectionViewModel4;
        this.overtime2Section = totalsSectionViewModel5;
        this.salarySection = totalsSectionViewModel6;
        this.bonusSection = totalsSectionViewModel7;
        this.advanceSection = totalsSectionViewModel8;
        this.guaranteeSection = totalsSectionViewModel9;
        this.otherPaySection = totalsSectionViewModel10;
        if (payType == PaysheetWageType.Salary) {
            totalValue = totalsSectionViewModel6 != null ? totalsSectionViewModel6.getTotalValue() : 0.0d;
            totalValue = totalsSectionViewModel2 != null ? totalValue + totalsSectionViewModel2.getTotalValue() : totalValue;
            if (!z3) {
                totalValue = totalValue + (totalsSectionViewModel7 != null ? totalsSectionViewModel7.getTotalValue() : 0.0d) + (totalsSectionViewModel8 != null ? totalsSectionViewModel8.getTotalValue() : 0.0d);
            }
        } else {
            double totalValue2 = (totalsSectionViewModel == null || !(z || this.payType == PaysheetWageType.FlatRate || PaysheetWageType.INSTANCE.isCombined(this.payType))) ? 0.0d : totalsSectionViewModel.getTotalValue();
            if (z2 || this.payType == PaysheetWageType.Hourly || PaysheetWageType.INSTANCE.isCombined(this.payType)) {
                totalValue2 = totalValue2 + (totalsSectionViewModel3 != null ? totalsSectionViewModel3.getTotalValue() : 0.0d) + (totalsSectionViewModel4 != null ? totalsSectionViewModel4.getTotalValue() : 0.0d) + (totalsSectionViewModel5 != null ? totalsSectionViewModel5.getTotalValue() : 0.0d);
            }
            totalValue2 = totalsSectionViewModel2 != null ? totalValue2 + totalsSectionViewModel2.getTotalValue() : totalValue2;
            if (totalsSectionViewModel8 != null && totalsSectionViewModel8.getTotalValue() != 0.0d) {
                totalValue2 += totalsSectionViewModel8.getTotalValue();
            }
            totalValue = totalValue2 + (totalsSectionViewModel7 != null ? totalsSectionViewModel7.getTotalValue() : 0.0d) + (totalsSectionViewModel9 != null ? totalsSectionViewModel9.getTotalValue() : 0.0d);
            if (totalsSectionViewModel10 != null && totalsSectionViewModel10.getTotalValue() != 0.0d) {
                totalValue += totalsSectionViewModel10.getTotalValue();
            }
        }
        if (z3) {
            str = null;
        } else {
            try {
                str = currencyFormatter.format(totalValue);
            } catch (ArithmeticException unused) {
                str = "$0.00";
            }
        }
        this.paysheetTotalAmountString = str;
        if (d == PaysheetTotalsViewModelKt.roundHalfUpTo2Decimals(totalValue)) {
            return;
        }
        Tracer.traceError(new CCCBusinessLogicException("Incorrect totals for paysheet. Paysheet total: " + d + ", calculated total: " + totalValue, null, 0, 6, null), "Incorrect totals for paysheet. Paysheet total: " + d + ", calculated total: " + totalValue, new Object[0]);
    }

    public /* synthetic */ PaysheetTotalsViewModel(PaysheetWageType paysheetWageType, boolean z, boolean z2, boolean z3, DecimalFormat decimalFormat, double d, TotalsSectionViewModel totalsSectionViewModel, TotalsSectionViewModel totalsSectionViewModel2, TotalsSectionViewModel totalsSectionViewModel3, TotalsSectionViewModel totalsSectionViewModel4, TotalsSectionViewModel totalsSectionViewModel5, TotalsSectionViewModel totalsSectionViewModel6, TotalsSectionViewModel totalsSectionViewModel7, TotalsSectionViewModel totalsSectionViewModel8, TotalsSectionViewModel totalsSectionViewModel9, TotalsSectionViewModel totalsSectionViewModel10, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(paysheetWageType, z, z2, z3, decimalFormat, d, (i & 64) != 0 ? null : totalsSectionViewModel, (i & 128) != 0 ? null : totalsSectionViewModel2, (i & 256) != 0 ? null : totalsSectionViewModel3, (i & 512) != 0 ? null : totalsSectionViewModel4, (i & 1024) != 0 ? null : totalsSectionViewModel5, (i & 2048) != 0 ? null : totalsSectionViewModel6, (i & 4096) != 0 ? null : totalsSectionViewModel7, (i & 8192) != 0 ? null : totalsSectionViewModel8, (i & 16384) != 0 ? null : totalsSectionViewModel9, (i & 32768) != 0 ? null : totalsSectionViewModel10);
    }

    public final PaysheetWageType getPayType() {
        return this.payType;
    }

    public final void setPayType(PaysheetWageType paysheetWageType) {
        Intrinsics.checkNotNullParameter(paysheetWageType, "<set-?>");
        this.payType = paysheetWageType;
    }

    public final TotalsSectionViewModel getFlatRateSection() {
        return this.flatRateSection;
    }

    public final TotalsSectionViewModel getTeamSection() {
        return this.teamSection;
    }

    public final TotalsSectionViewModel getHourlySection() {
        return this.hourlySection;
    }

    public final TotalsSectionViewModel getOvertime1Section() {
        return this.overtime1Section;
    }

    public final TotalsSectionViewModel getOvertime2Section() {
        return this.overtime2Section;
    }

    public final TotalsSectionViewModel getSalarySection() {
        return this.salarySection;
    }

    public final TotalsSectionViewModel getBonusSection() {
        return this.bonusSection;
    }

    public final TotalsSectionViewModel getAdvanceSection() {
        return this.advanceSection;
    }

    public final TotalsSectionViewModel getGuaranteeSection() {
        return this.guaranteeSection;
    }

    public final TotalsSectionViewModel getOtherPaySection() {
        return this.otherPaySection;
    }

    public final String getPaysheetTotalAmountString() {
        return this.paysheetTotalAmountString;
    }

    public final void setPaysheetTotalAmountString(String str) {
        this.paysheetTotalAmountString = str;
    }
}
