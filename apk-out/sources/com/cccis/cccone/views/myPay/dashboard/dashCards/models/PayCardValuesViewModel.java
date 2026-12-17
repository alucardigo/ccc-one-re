package com.cccis.cccone.views.myPay.dashboard.dashCards.models;

import com.cccis.cccone.p002domainobjects.payroll.CoreEmployeePayroll;
import com.cccis.cccone.p002domainobjects.payroll.HREmployeePayroll;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayCardValuesViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000b\u0010\u000fB\u0011\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u000b\u0010\u0012R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0016\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayCardValuesViewModel;", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/IPayCardValues;", "mainValue", "", "mainValueDescription", "firstValue", "firstValueDescription", "secondValue", "secondValueDescription", "thirdValue", "thirdValueDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "corePayroll", "Lcom/cccis/cccone/domainobjects/payroll/CoreEmployeePayroll;", "(Lcom/cccis/cccone/domainobjects/payroll/CoreEmployeePayroll;)V", "hrPayroll", "Lcom/cccis/cccone/domainobjects/payroll/HREmployeePayroll;", "(Lcom/cccis/cccone/domainobjects/payroll/HREmployeePayroll;)V", "getMainValue", "()Ljava/lang/String;", "getMainValueDescription", "getFirstValue", "getFirstValueDescription", "getSecondValue", "getSecondValueDescription", "getThirdValue", "getThirdValueDescription", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PayCardValuesViewModel implements IPayCardValues {
    public static final int $stable = 0;
    private final String firstValue;
    private final String firstValueDescription;
    private final String mainValue;
    private final String mainValueDescription;
    private final String secondValue;
    private final String secondValueDescription;
    private final String thirdValue;
    private final String thirdValueDescription;

    public PayCardValuesViewModel(String mainValue, String mainValueDescription, String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(mainValue, "mainValue");
        Intrinsics.checkNotNullParameter(mainValueDescription, "mainValueDescription");
        this.mainValue = mainValue;
        this.mainValueDescription = mainValueDescription;
        this.firstValue = str;
        this.firstValueDescription = str2;
        this.secondValue = str3;
        this.secondValueDescription = str4;
        this.thirdValue = str5;
        this.thirdValueDescription = str6;
    }

    @Override // com.cccis.cccone.views.myPay.dashboard.dashCards.models.IPayCardValues
    public String getMainValue() {
        return this.mainValue;
    }

    @Override // com.cccis.cccone.views.myPay.dashboard.dashCards.models.IPayCardValues
    public String getMainValueDescription() {
        return this.mainValueDescription;
    }

    @Override // com.cccis.cccone.views.myPay.dashboard.dashCards.models.IPayCardValues
    public String getFirstValue() {
        return this.firstValue;
    }

    @Override // com.cccis.cccone.views.myPay.dashboard.dashCards.models.IPayCardValues
    public String getFirstValueDescription() {
        return this.firstValueDescription;
    }

    @Override // com.cccis.cccone.views.myPay.dashboard.dashCards.models.IPayCardValues
    public String getSecondValue() {
        return this.secondValue;
    }

    @Override // com.cccis.cccone.views.myPay.dashboard.dashCards.models.IPayCardValues
    public String getSecondValueDescription() {
        return this.secondValueDescription;
    }

    @Override // com.cccis.cccone.views.myPay.dashboard.dashCards.models.IPayCardValues
    public String getThirdValue() {
        return this.thirdValue;
    }

    @Override // com.cccis.cccone.views.myPay.dashboard.dashCards.models.IPayCardValues
    public String getThirdValueDescription() {
        return this.thirdValueDescription;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PayCardValuesViewModel(CoreEmployeePayroll corePayroll) {
        String str;
        String str2;
        String str3;
        String str4 = "$ 0.00";
        Intrinsics.checkNotNullParameter(corePayroll, "corePayroll");
        try {
            str = IPayCardValues.INSTANCE.currencyFormatter().format(corePayroll.getPaysheetTotal());
        } catch (RuntimeException unused) {
            str = "$ 0.00";
        }
        Intrinsics.checkNotNull(str);
        try {
            str2 = IPayCardValues.INSTANCE.currencyFormatter().format(corePayroll.getRegularPay());
        } catch (RuntimeException unused2) {
            str2 = "$ 0.00";
        }
        try {
            str3 = IPayCardValues.INSTANCE.currencyFormatter().format(corePayroll.getTeamPay());
        } catch (RuntimeException unused3) {
            str3 = "$ 0.00";
        }
        try {
            str4 = IPayCardValues.INSTANCE.currencyFormatter().format(corePayroll.getOtherPay());
        } catch (RuntimeException unused4) {
        }
        this(str, "gross pay", str2, "Regular Pay:", str3, "Team Pay:", str4, "Other Pay:");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PayCardValuesViewModel(HREmployeePayroll hrPayroll) {
        String str;
        String str2;
        String str3;
        String str4 = "$ 0.00";
        Intrinsics.checkNotNullParameter(hrPayroll, "hrPayroll");
        try {
            str = IPayCardValues.INSTANCE.currencyFormatter().format(hrPayroll.getNetPay());
        } catch (RuntimeException unused) {
            str = "$ 0.00";
        }
        Intrinsics.checkNotNull(str);
        try {
            str2 = IPayCardValues.INSTANCE.currencyFormatter().format(hrPayroll.getGrossPay());
        } catch (RuntimeException unused2) {
            str2 = "$ 0.00";
        }
        try {
            str3 = IPayCardValues.INSTANCE.currencyFormatter().format(hrPayroll.getTaxWithheld());
        } catch (RuntimeException unused3) {
            str3 = "$ 0.00";
        }
        try {
            str4 = IPayCardValues.INSTANCE.currencyFormatter().format(hrPayroll.getDeductions());
        } catch (RuntimeException unused4) {
        }
        this(str, "take home pay", str2, "Gross Pay:", str3, "Tax Withheld:", str4, "Deductions:");
    }
}
