package com.cccis.framework.monthYearPicker;

import android.widget.NumberPicker;
import java.util.Calendar;
import kotlin.Metadata;

/* JADX INFO: compiled from: IMonthYearPickerView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001b\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&¢\u0006\u0002\u0010\rJ(\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018H&J\u0010\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0012H&J\u0010\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u0012H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/monthYearPicker/IMonthYearPickerView;", "", "monthPicker", "Landroid/widget/NumberPicker;", "getMonthPicker", "()Landroid/widget/NumberPicker;", "yearPicker", "getYearPicker", "setMonths", "", "months", "", "", "([Ljava/lang/String;)V", "dateUpdate", "field", "Lcom/cccis/framework/monthYearPicker/PickerField;", "max", "", "min", "current", "Ljava/util/Calendar;", "setOnValueChanged", "onValueChangeListener", "Landroid/widget/NumberPicker$OnValueChangeListener;", "monthSetValue", "month", "yearSetValue", "year", "FrameworkMonthYearPicker"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IMonthYearPickerView {
    void dateUpdate(PickerField field, int max, int min, Calendar current);

    NumberPicker getMonthPicker();

    NumberPicker getYearPicker();

    void monthSetValue(int month);

    void setMonths(String[] months);

    void setOnValueChanged(NumberPicker.OnValueChangeListener onValueChangeListener);

    void yearSetValue(int year);
}
