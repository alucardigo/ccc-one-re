package com.cccis.cccone.views.myPay.dashboard.dashCards.models;

import android.icu.text.SimpleDateFormat;
import androidx.core.app.NotificationCompat;
import com.cccis.cccone.p002domainobjects.payroll.CoreEmployeePayroll;
import com.cccis.cccone.p002domainobjects.payroll.EmployeePayrollBase;
import com.cccis.cccone.p002domainobjects.payroll.HREmployeePayroll;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayCardContentViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayCardContentViewModel;", "", "payroll", "Lcom/cccis/cccone/domainobjects/payroll/EmployeePayrollBase;", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayCardStatus;", "payPeriod", "", "payDay", "values", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/IPayCardValues;", "action", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/IPayCardAction;", "<init>", "(Lcom/cccis/cccone/domainobjects/payroll/EmployeePayrollBase;Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayCardStatus;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/IPayCardValues;Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/IPayCardAction;)V", "getPayroll", "()Lcom/cccis/cccone/domainobjects/payroll/EmployeePayrollBase;", "getStatus", "()Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayCardStatus;", "getPayPeriod", "()Ljava/lang/String;", "getPayDay", "getValues", "()Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/IPayCardValues;", "getAction", "()Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/IPayCardAction;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PayCardContentViewModel {
    private final IPayCardAction action;
    private final String payDay;
    private final String payPeriod;
    private final EmployeePayrollBase payroll;
    private final PayCardStatus status;
    private final IPayCardValues values;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public PayCardContentViewModel(EmployeePayrollBase payroll, PayCardStatus status, String payPeriod, String str, IPayCardValues iPayCardValues, IPayCardAction action) {
        Intrinsics.checkNotNullParameter(payroll, "payroll");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(payPeriod, "payPeriod");
        Intrinsics.checkNotNullParameter(action, "action");
        this.payroll = payroll;
        this.status = status;
        this.payPeriod = payPeriod;
        this.payDay = str;
        this.values = iPayCardValues;
        this.action = action;
    }

    public /* synthetic */ PayCardContentViewModel(EmployeePayrollBase employeePayrollBase, PayCardStatus payCardStatus, String str, String str2, IPayCardValues iPayCardValues, IPayCardAction iPayCardAction, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(employeePayrollBase, payCardStatus, str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : iPayCardValues, iPayCardAction);
    }

    public final EmployeePayrollBase getPayroll() {
        return this.payroll;
    }

    public final PayCardStatus getStatus() {
        return this.status;
    }

    public final String getPayPeriod() {
        return this.payPeriod;
    }

    public final String getPayDay() {
        return this.payDay;
    }

    public final IPayCardValues getValues() {
        return this.values;
    }

    public final IPayCardAction getAction() {
        return this.action;
    }

    /* JADX INFO: compiled from: PayCardContentViewModel.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fJ*\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayCardContentViewModel$Companion;", "", "<init>", "()V", "fromCorePayroll", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayCardContentViewModel;", "corePayroll", "Lcom/cccis/cccone/domainobjects/payroll/CoreEmployeePayroll;", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayCardStatus;", "payDay", "", "values", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/IPayCardValues;", "action", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/IPayCardAction;", "fromHRPayroll", "hrPayroll", "Lcom/cccis/cccone/domainobjects/payroll/HREmployeePayroll;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ PayCardContentViewModel fromCorePayroll$default(Companion companion, CoreEmployeePayroll coreEmployeePayroll, PayCardStatus payCardStatus, String str, IPayCardValues iPayCardValues, IPayCardAction iPayCardAction, int i, Object obj) {
            if ((i & 4) != 0) {
                str = null;
            }
            if ((i & 8) != 0) {
                iPayCardValues = null;
            }
            return companion.fromCorePayroll(coreEmployeePayroll, payCardStatus, str, iPayCardValues, iPayCardAction);
        }

        public final PayCardContentViewModel fromCorePayroll(CoreEmployeePayroll corePayroll, PayCardStatus status, String payDay, IPayCardValues values, IPayCardAction action) {
            String str;
            Intrinsics.checkNotNullParameter(corePayroll, "corePayroll");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(action, "action");
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("M/d/yy", Locale.getDefault());
            try {
                String strSubstring = corePayroll.getPayPeriodStart().substring(0, 10);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String str2 = simpleDateFormat2.format(simpleDateFormat.parse(strSubstring));
                String strSubstring2 = corePayroll.getPayPeriodEnd().substring(0, 10);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                str = str2 + " - " + simpleDateFormat2.format(simpleDateFormat.parse(strSubstring2));
            } catch (RuntimeException unused) {
                str = corePayroll.getPayPeriodStart() + " - " + corePayroll.getPayPeriodEnd();
            }
            String str3 = str;
            String str4 = null;
            if (payDay != null) {
                try {
                    String strSubstring3 = payDay.substring(0, 10);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                    str4 = "Payday " + simpleDateFormat2.format(simpleDateFormat.parse(strSubstring3));
                } catch (RuntimeException unused2) {
                }
            }
            return new PayCardContentViewModel(corePayroll, status, str3, str4, values, action);
        }

        public static /* synthetic */ PayCardContentViewModel fromHRPayroll$default(Companion companion, HREmployeePayroll hREmployeePayroll, PayCardStatus payCardStatus, IPayCardValues iPayCardValues, IPayCardAction iPayCardAction, int i, Object obj) {
            if ((i & 4) != 0) {
                iPayCardValues = null;
            }
            return companion.fromHRPayroll(hREmployeePayroll, payCardStatus, iPayCardValues, iPayCardAction);
        }

        public final PayCardContentViewModel fromHRPayroll(HREmployeePayroll hrPayroll, PayCardStatus status, IPayCardValues values, IPayCardAction action) {
            String str;
            String str2;
            Intrinsics.checkNotNullParameter(hrPayroll, "hrPayroll");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(action, "action");
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("M/d/yy", Locale.getDefault());
            try {
                String strSubstring = hrPayroll.getPayDay().substring(0, 10);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                str = "Payday " + simpleDateFormat2.format(simpleDateFormat.parse(strSubstring));
            } catch (RuntimeException unused) {
                str = null;
            }
            String str3 = str;
            try {
                String strSubstring2 = hrPayroll.getPayrollStart().substring(0, 10);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                String str4 = simpleDateFormat2.format(simpleDateFormat.parse(strSubstring2));
                String strSubstring3 = hrPayroll.getPayrollEnd().substring(0, 10);
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                str2 = str4 + " - " + simpleDateFormat2.format(simpleDateFormat.parse(strSubstring3));
            } catch (RuntimeException unused2) {
                str2 = "";
            }
            return new PayCardContentViewModel(hrPayroll, status, str2, str3, values, action);
        }
    }
}
