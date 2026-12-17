package com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels;

import com.google.firebase.perf.util.Constants;
import java.text.DecimalFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PayChangeRequestAmountFieldVM.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001BQ\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0002\u0010\u001bJ\u000e\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0019J\b\u0010\u001e\u001a\u00020\u0005H\u0016J\u0012\u0010\u001f\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010 H\u0016J\b\u0010!\u001a\u00020\"H\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R*\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n@FX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestAmountFieldVM;", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestFieldVM;", "type", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestFieldType;", Constants.ENABLE_DISABLE, "", "isReadOnly", "isFocused", "isRequired", "initialAmount", "", "currencyFormat", "Ljava/text/DecimalFormat;", "<init>", "(Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestFieldType;ZZZZLjava/lang/Double;Ljava/text/DecimalFormat;)V", "getCurrencyFormat", "()Ljava/text/DecimalFormat;", "newValue", "amount", "getAmount", "()Ljava/lang/Double;", "setAmount", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "formatAmountForDisplay", "", "value", "(Ljava/lang/Double;)Ljava/lang/String;", "formatToCurrency", "input", "isValueValid", "validateOnValueChange", "", "clearField", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class PayChangeRequestAmountFieldVM extends PayChangeRequestFieldVM {
    public static final int $stable = 8;
    private Double amount;
    private final DecimalFormat currencyFormat;

    public PayChangeRequestAmountFieldVM() {
        this(null, false, false, false, false, null, null, 127, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayChangeRequestAmountFieldVM(PayChangeRequestFieldType type, boolean z, boolean z2, boolean z3, boolean z4, Double d, DecimalFormat decimalFormat) {
        super(type, z, z2, z3, z4, null, 32, null);
        Intrinsics.checkNotNullParameter(type, "type");
        this.currencyFormat = decimalFormat;
        this.amount = d;
    }

    public /* synthetic */ PayChangeRequestAmountFieldVM(PayChangeRequestFieldType payChangeRequestFieldType, boolean z, boolean z2, boolean z3, boolean z4, Double d, DecimalFormat decimalFormat, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? PayChangeRequestFieldType.AMOUNT : payChangeRequestFieldType, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3, (i & 16) != 0 ? false : z4, (i & 32) != 0 ? null : d, (i & 64) != 0 ? null : decimalFormat);
    }

    public final DecimalFormat getCurrencyFormat() {
        return this.currencyFormat;
    }

    public final Double getAmount() {
        return this.amount;
    }

    public final void setAmount(Double d) {
        this.amount = d;
        setText(formatAmountForDisplay(d));
    }

    protected String formatAmountForDisplay(Double value) {
        if (value == null) {
            return "";
        }
        double dDoubleValue = value.doubleValue();
        DecimalFormat decimalFormat = this.currencyFormat;
        String str = decimalFormat != null ? decimalFormat.format(dDoubleValue) : null;
        return str == null ? "" : str;
    }

    public final String formatToCurrency(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        String strTakeLast = StringsKt.takeLast(input, 6);
        setAmount(Double.valueOf((strTakeLast.length() == 0 ? 0L : Long.parseLong(strTakeLast)) / 100.0d));
        return getText();
    }

    @Override // com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestFieldVM
    public boolean isValueValid() {
        if (!getIsRequired()) {
            return true;
        }
        Double d = this.amount;
        return d != null && d.doubleValue() > 0.0d;
    }

    @Override // com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestFieldVM
    public boolean validateOnValueChange(Object newValue) {
        return isValueValid();
    }

    @Override // com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestFieldVM
    public void clearField() {
        setAmount(null);
    }
}
