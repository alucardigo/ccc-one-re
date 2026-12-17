package com.cccis.framework.monthYearPicker;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.navigation.compose.DialogNavigator;
import com.github.dewinjm.monthyearpicker.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MonthYearPickerDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 #2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\"#BM\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0007H\u0016J\u0018\u0010\u0019\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001bH\u0016J\u000e\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\rJ\u000e\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\rR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/cccis/framework/monthYearPicker/MonthYearPickerDialog;", "Landroid/app/AlertDialog;", "Landroid/content/DialogInterface$OnClickListener;", "Lcom/cccis/framework/monthYearPicker/MonthYearPresenter$DateChangeListener;", "context", "Landroid/content/Context;", "theme", "", MonthYearPickerDialog.YEAR, "monthOfYear", "dateChangeListener", "Lcom/cccis/framework/monthYearPicker/MonthYearPickerDialog$DateChangeListener;", "minDateMs", "", "maxDateMs", "<init>", "(Landroid/content/Context;IIILcom/cccis/framework/monthYearPicker/MonthYearPickerDialog$DateChangeListener;Ljava/lang/Long;Ljava/lang/Long;)V", "presenter", "Lcom/cccis/framework/monthYearPicker/MonthYearPresenter;", "themeContext", "onClick", "", DialogNavigator.NAME, "Landroid/content/DialogInterface;", "which", "onDateChanged", "onSaveInstanceState", "Landroid/os/Bundle;", "onRestoreInstanceState", "savedInstanceState", "setMinDate", "minDate", "setMaxDate", "maxDate", "DateChangeListener", "Companion", "FrameworkMonthYearPicker"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MonthYearPickerDialog extends AlertDialog implements DialogInterface.OnClickListener, MonthYearPresenter.DateChangeListener {
    private static final String MONTH = "month";
    private static final String YEAR = "year";
    private final DateChangeListener dateChangeListener;
    private final MonthYearPresenter presenter;
    private final Context themeContext;

    /* JADX INFO: compiled from: MonthYearPickerDialog.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/monthYearPicker/MonthYearPickerDialog$DateChangeListener;", "", "onDateSet", "", MonthYearPickerDialog.YEAR, "", "monthOfYear", "onDateChanged", "FrameworkMonthYearPicker"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface DateChangeListener {
        void onDateChanged(int year, int monthOfYear);

        void onDateSet(int year, int monthOfYear);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MonthYearPickerDialog(Context context, int i, int i2, int i3, DateChangeListener dateChangeListener) {
        this(context, i, i2, i3, dateChangeListener, null, null, 96, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MonthYearPickerDialog(Context context, int i, int i2, int i3, DateChangeListener dateChangeListener, Long l) {
        this(context, i, i2, i3, dateChangeListener, l, null, 64, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MonthYearPickerDialog(Context context, int i, int i2, DateChangeListener dateChangeListener) {
        this(context, 0, i, i2, dateChangeListener, null, null, 98, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MonthYearPickerDialog(Context context, int i, int i2, int i3, DateChangeListener dateChangeListener, Long l, Long l2) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dateChangeListener = dateChangeListener;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.themeContext = context2;
        View viewInflate = LayoutInflater.from(context2).inflate(R.layout.month_year_picker_dialog, (ViewGroup) null);
        setView(viewInflate);
        MonthYearPickerDialog monthYearPickerDialog = this;
        setButton(-1, context2.getString(R.string.ok), monthYearPickerDialog);
        setButton(-2, context2.getString(R.string.cancel), monthYearPickerDialog);
        Intrinsics.checkNotNull(viewInflate);
        MonthYearPresenter monthYearPresenter = new MonthYearPresenter(new MonthYearPickerView(viewInflate), new MonthsProvider(context2).getMonths(), l, l2);
        this.presenter = monthYearPresenter;
        monthYearPresenter.initialize$FrameworkMonthYearPicker(i2, i3, this);
    }

    public /* synthetic */ MonthYearPickerDialog(Context context, int i, int i2, int i3, DateChangeListener dateChangeListener, Long l, Long l2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? R.style.NumberPickerTheme : i, i2, i3, dateChangeListener, (i4 & 32) != 0 ? null : l, (i4 & 64) != 0 ? null : l2);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialog, int which) {
        DateChangeListener dateChangeListener;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (which == -2) {
            cancel();
        } else if (which == -1 && (dateChangeListener = this.dateChangeListener) != null) {
            dateChangeListener.onDateSet(this.presenter.getYear$FrameworkMonthYearPicker(), this.presenter.getMonth$FrameworkMonthYearPicker());
        }
    }

    @Override // com.cccis.framework.monthYearPicker.MonthYearPresenter.DateChangeListener
    public void onDateChanged(int year, int monthOfYear) {
        DateChangeListener dateChangeListener = this.dateChangeListener;
        if (dateChangeListener != null) {
            dateChangeListener.onDateChanged(year, monthOfYear);
        }
    }

    @Override // android.app.Dialog
    public Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        Intrinsics.checkNotNullExpressionValue(bundleOnSaveInstanceState, "onSaveInstanceState(...)");
        bundleOnSaveInstanceState.putInt(YEAR, this.presenter.getYear$FrameworkMonthYearPicker());
        bundleOnSaveInstanceState.putInt(MONTH, this.presenter.getMonth$FrameworkMonthYearPicker());
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        this.presenter.initialize$FrameworkMonthYearPicker(savedInstanceState.getInt(YEAR), savedInstanceState.getInt(MONTH), this);
    }

    public final void setMinDate(long minDate) {
        this.presenter.setMinDate(minDate);
    }

    public final void setMaxDate(long maxDate) {
        this.presenter.setMaxDate(maxDate);
    }
}
