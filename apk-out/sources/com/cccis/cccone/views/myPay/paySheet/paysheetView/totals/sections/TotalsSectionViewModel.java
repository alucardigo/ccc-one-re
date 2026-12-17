package com.cccis.cccone.views.myPay.paySheet.paysheetView.totals.sections;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import com.cccis.cccone.xrfmobile.core.currency.CurrencyFormatter;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.LinkHeader;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TotalsSectionViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000fR\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u000fR\u0011\u0010\u001f\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R+\u0010\"\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b\"\u0010 \"\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/totals/sections/TotalsSectionViewModel;", "", LinkHeader.Parameters.Title, "", "hours", "", "total", FirebaseAnalytics.Param.ITEMS, "", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/totals/sections/TotalsSectionItemViewModel;", "isWorksheetSalary", "", "<init>", "(Ljava/lang/String;Ljava/lang/Double;DLjava/util/List;Z)V", "getTitle", "()Ljava/lang/String;", "hoursFormat", "Ljava/text/DecimalFormat;", "id", "getId", "hoursValue", "Ljava/lang/Double;", "totalValue", "getTotalValue", "()D", "setTotalValue", "(D)V", "getItems", "()Ljava/util/List;", "getHours", "getTotal", "isExpandable", "()Z", "<set-?>", "isExpanded", "setExpanded", "(Z)V", "isExpanded$delegate", "Landroidx/compose/runtime/MutableState;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TotalsSectionViewModel {
    public static final int $stable = 8;
    private final DecimalFormat hoursFormat;
    private Double hoursValue;

    /* JADX INFO: renamed from: isExpanded$delegate, reason: from kotlin metadata */
    private final MutableState isExpanded;
    private final boolean isWorksheetSalary;
    private final List<TotalsSectionItemViewModel> items;
    private final String title;
    private double totalValue;

    public TotalsSectionViewModel(String title, Double d, double d2, List<TotalsSectionItemViewModel> list, boolean z) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        this.isWorksheetSalary = z;
        DecimalFormat decimalFormat = new DecimalFormat("#,##0.00");
        decimalFormat.setMaximumFractionDigits(2);
        decimalFormat.setMinimumFractionDigits(2);
        decimalFormat.setRoundingMode(RoundingMode.DOWN);
        this.hoursFormat = decimalFormat;
        this.hoursValue = d;
        this.totalValue = d2;
        this.items = list == null ? CollectionsKt.emptyList() : list;
        this.isExpanded = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    public /* synthetic */ TotalsSectionViewModel(String str, Double d, double d2, List list, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, d, d2, list, (i & 16) != 0 ? false : z);
    }

    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: getId, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final double getTotalValue() {
        return this.totalValue;
    }

    public final void setTotalValue(double d) {
        this.totalValue = d;
    }

    public final List<TotalsSectionItemViewModel> getItems() {
        return this.items;
    }

    public final String getHours() {
        String str;
        Double d = this.hoursValue;
        if (d != null) {
            double dDoubleValue = d.doubleValue();
            if (dDoubleValue > 0.0d) {
                str = "(" + this.hoursFormat.format(dDoubleValue) + " hrs)";
            } else {
                str = "";
            }
            if (str != null) {
                return str;
            }
        }
        return "";
    }

    public final String getTotal() {
        return this.isWorksheetSalary ? new CurrencyFormatter().format(0.0d) : new CurrencyFormatter().format(this.totalValue);
    }

    public final boolean isExpandable() {
        return !this.items.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isExpanded() {
        return ((Boolean) this.isExpanded.getValue()).booleanValue();
    }

    public final void setExpanded(boolean z) {
        this.isExpanded.setValue(Boolean.valueOf(z));
    }
}
