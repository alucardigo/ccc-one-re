package com.cccis.framework.monthYearPicker;

import android.view.View;
import android.widget.NumberPicker;
import com.github.dewinjm.monthyearpicker.R;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MonthYearPickerView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J \u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J(\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u001b\u0010\u001b\u001a\u00020\u00112\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0002\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u0013H\u0016J\u0010\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0013H\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000f¨\u0006$"}, d2 = {"Lcom/cccis/framework/monthYearPicker/MonthYearPickerView;", "Lcom/cccis/framework/monthYearPicker/IMonthYearPickerView;", Promotion.ACTION_VIEW, "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "monthPicker", "Landroid/widget/NumberPicker;", "getMonthPicker", "()Landroid/widget/NumberPicker;", "yearPicker", "getYearPicker", "months", "", "", "[Ljava/lang/String;", "updateMonthSpinners", "", "max", "", "min", "current", "Ljava/util/Calendar;", "updateYearSpinners", "dateUpdate", "field", "Lcom/cccis/framework/monthYearPicker/PickerField;", "setMonths", "([Ljava/lang/String;)V", "setOnValueChanged", "onValueChangeListener", "Landroid/widget/NumberPicker$OnValueChangeListener;", "monthSetValue", "month", "yearSetValue", "year", "FrameworkMonthYearPicker"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MonthYearPickerView implements IMonthYearPickerView {
    private final NumberPicker monthPicker;
    private String[] months;
    private final NumberPicker yearPicker;

    /* JADX INFO: compiled from: MonthYearPickerView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PickerField.values().length];
            try {
                iArr[PickerField.YEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PickerField.MONTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MonthYearPickerView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(R.id.monthPicker);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.monthPicker = (NumberPicker) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.yearPicker);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.yearPicker = (NumberPicker) viewFindViewById2;
        this.months = new String[0];
        getMonthPicker().setMinValue(0);
        getMonthPicker().setMaxValue(11);
        getMonthPicker().setOnLongPressUpdateInterval(200L);
        getYearPicker().setOnLongPressUpdateInterval(100L);
    }

    @Override // com.cccis.framework.monthYearPicker.IMonthYearPickerView
    public NumberPicker getMonthPicker() {
        return this.monthPicker;
    }

    @Override // com.cccis.framework.monthYearPicker.IMonthYearPickerView
    public NumberPicker getYearPicker() {
        return this.yearPicker;
    }

    private final void updateMonthSpinners(int max, int min, Calendar current) {
        getMonthPicker().setDisplayedValues(null);
        getMonthPicker().setMinValue(min);
        getMonthPicker().setMaxValue(max);
        getMonthPicker().setWrapSelectorWheel(min == 0);
        getMonthPicker().setDisplayedValues((String[]) ArraysKt.copyOfRange(this.months, getMonthPicker().getMinValue(), getMonthPicker().getMaxValue() + 1));
        getMonthPicker().setValue(current.get(2));
    }

    private final void updateYearSpinners(int max, int min, Calendar current) {
        getYearPicker().setMinValue(min);
        getYearPicker().setMaxValue(max);
        getYearPicker().setWrapSelectorWheel(false);
        getYearPicker().setValue(current.get(1));
    }

    @Override // com.cccis.framework.monthYearPicker.IMonthYearPickerView
    public void dateUpdate(PickerField field, int max, int min, Calendar current) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(current, "current");
        int i = WhenMappings.$EnumSwitchMapping$0[field.ordinal()];
        if (i == 1) {
            updateYearSpinners(max, min, current);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            updateMonthSpinners(max, min, current);
        }
    }

    @Override // com.cccis.framework.monthYearPicker.IMonthYearPickerView
    public void setMonths(String[] months) {
        Intrinsics.checkNotNullParameter(months, "months");
        this.months = months;
        getMonthPicker().setDisplayedValues(months);
    }

    @Override // com.cccis.framework.monthYearPicker.IMonthYearPickerView
    public void setOnValueChanged(NumberPicker.OnValueChangeListener onValueChangeListener) {
        Intrinsics.checkNotNullParameter(onValueChangeListener, "onValueChangeListener");
        getMonthPicker().setOnValueChangedListener(onValueChangeListener);
        getYearPicker().setOnValueChangedListener(onValueChangeListener);
    }

    @Override // com.cccis.framework.monthYearPicker.IMonthYearPickerView
    public void monthSetValue(int month) {
        getMonthPicker().setValue(month);
    }

    @Override // com.cccis.framework.monthYearPicker.IMonthYearPickerView
    public void yearSetValue(int year) {
        getYearPicker().setValue(year);
    }
}
