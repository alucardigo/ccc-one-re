package com.cccis.cccone.views.myPay.paySheet.paysheetView.totals.sections;

import com.cccis.cccone.xrfmobile.core.currency.CurrencyFormatter;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import io.ktor.http.LinkHeader;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TotalsSectionItemViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\nR\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\nR\u0011\u0010\u0006\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/totals/sections/TotalsSectionItemViewModel;", "", LinkHeader.Parameters.Title, "", "hours", "", "total", "<init>", "(Ljava/lang/String;DD)V", "getTitle", "()Ljava/lang/String;", "hoursFormat", "Ljava/text/DecimalFormat;", "id", "getId", "hoursValue", "totalValue", "getHours", "getTotal", ProductAction.ACTION_ADD, "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TotalsSectionItemViewModel {
    public static final int $stable = 8;
    private final DecimalFormat hoursFormat;
    private double hoursValue;
    private final String title;
    private double totalValue;

    public TotalsSectionItemViewModel(String title, double d, double d2) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        DecimalFormat decimalFormat = new DecimalFormat("#,##0.00");
        decimalFormat.setMaximumFractionDigits(2);
        decimalFormat.setMinimumFractionDigits(2);
        decimalFormat.setRoundingMode(RoundingMode.DOWN);
        this.hoursFormat = decimalFormat;
        this.hoursValue = d;
        this.totalValue = d2;
    }

    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: getId, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final String getHours() {
        return "(" + this.hoursFormat.format(this.hoursValue) + " hrs)";
    }

    public final String getTotal() {
        return new CurrencyFormatter().format(this.totalValue);
    }

    public final void add(double hours, double total) {
        this.hoursValue += hours;
        this.totalValue += total;
    }
}
