package com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase;

import com.cccis.cccone.p002domainobjects.payroll.PaysheetItemBase;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import java.text.DecimalFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaysheetPayableRowViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0017\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/paysheetRowBase/PaysheetPayableRowViewModel;", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/paysheetRowBase/PaysheetRowViewModelBase;", "isPayRequestEnabled", "", "paysheetItem", "Lcom/cccis/cccone/domainobjects/payroll/PaysheetItemBase;", "currencyFormat", "Ljava/text/DecimalFormat;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "<init>", "(ZLcom/cccis/cccone/domainobjects/payroll/PaysheetItemBase;Ljava/text/DecimalFormat;Lcom/cccis/framework/ui/android/ApplicationDialog;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", "payAmount", "", "getPayAmount", "()Ljava/lang/String;", "setPayAmount", "(Ljava/lang/String;)V", "hasUnpaidHours", "getHasUnpaidHours", "()Z", "setHasUnpaidHours", "(Z)V", "hasPaidHours", "getHasPaidHours", "setHasPaidHours", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class PaysheetPayableRowViewModel extends PaysheetRowViewModelBase {
    public static final int $stable = 8;
    private boolean hasPaidHours;
    private boolean hasUnpaidHours;
    private String payAmount;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaysheetPayableRowViewModel(boolean z, PaysheetItemBase paysheetItem, DecimalFormat currencyFormat, ApplicationDialog appDialog, IAnalyticsService analyticsService) {
        String str;
        super(z, appDialog, analyticsService, null, null, 24, null);
        Intrinsics.checkNotNullParameter(paysheetItem, "paysheetItem");
        Intrinsics.checkNotNullParameter(currencyFormat, "currencyFormat");
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        try {
            str = currencyFormat.format(paysheetItem.getPayAmount());
        } catch (ArithmeticException unused) {
            str = "--";
        }
        this.payAmount = str;
        this.hasUnpaidHours = !paysheetItem.isSelected();
        this.hasPaidHours = paysheetItem.isSelected();
    }

    public final String getPayAmount() {
        return this.payAmount;
    }

    public final void setPayAmount(String str) {
        this.payAmount = str;
    }

    public final boolean getHasUnpaidHours() {
        return this.hasUnpaidHours;
    }

    public final void setHasUnpaidHours(boolean z) {
        this.hasUnpaidHours = z;
    }

    public final boolean getHasPaidHours() {
        return this.hasPaidHours;
    }

    public final void setHasPaidHours(boolean z) {
        this.hasPaidHours = z;
    }
}
