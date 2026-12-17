package com.cccis.framework.monthYearPicker;

import android.widget.NumberPicker;
import java.util.Calendar;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.utilities.script.JavascriptRunner;

/* JADX INFO: compiled from: MonthYearPresenter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 22\u00020\u0001:\u000212B7\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\rH\u0002J \u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u0016H\u0016J'\u0010&\u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0000¢\u0006\u0002\b(J\u000e\u0010)\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020\bJ\u000e\u0010+\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\bJ\u0018\u0010-\u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0016H\u0002J\b\u0010.\u001a\u00020\u001fH\u0002J\u000f\u0010/\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0002\u00100R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\u00020\u00168@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00168@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001b¨\u00063"}, d2 = {"Lcom/cccis/framework/monthYearPicker/MonthYearPresenter;", "Landroid/widget/NumberPicker$OnValueChangeListener;", "pickerView", "Lcom/cccis/framework/monthYearPicker/IMonthYearPickerView;", "months", "", "", "minDateMs", "", "maxDateMs", "<init>", "(Lcom/cccis/framework/monthYearPicker/IMonthYearPickerView;[Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)V", "currentLocale", "Ljava/util/Locale;", "defaultCalendar", "Ljava/util/Calendar;", "kotlin.jvm.PlatformType", "tempDate", "currentDate", "minDate", "maxDate", "numberOfMonths", "", "onDateChangedListener", "Lcom/cccis/framework/monthYearPicker/MonthYearPresenter$DateChangeListener;", "year", "getYear$FrameworkMonthYearPicker", "()I", "month", "getMonth$FrameworkMonthYearPicker", "setCurrentLocale", "", JavascriptRunner.GuideContext.LOCALE, "onValueChange", "numberPicker", "Landroid/widget/NumberPicker;", "oldVal", "newVal", "initialize", "monthOfYear", "initialize$FrameworkMonthYearPicker", "setMinDate", "min", "setMaxDate", "max", "setDate", "updateSpinners", "notifyDateChanged", "()Lkotlin/Unit;", "DateChangeListener", "Companion", "FrameworkMonthYearPicker"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MonthYearPresenter implements NumberPicker.OnValueChangeListener {
    public static final int DEFAULT_MAX_YEAR = 2019;
    public static final int DEFAULT_MIN_YEAR = 2010;
    private Calendar currentDate;
    private Locale currentLocale;
    private final Calendar defaultCalendar;
    private Calendar maxDate;
    private Calendar minDate;
    private int numberOfMonths;
    private DateChangeListener onDateChangedListener;
    private final IMonthYearPickerView pickerView;
    private Calendar tempDate;

    /* JADX INFO: compiled from: MonthYearPresenter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/cccis/framework/monthYearPicker/MonthYearPresenter$DateChangeListener;", "", "onDateChanged", "", "year", "", "monthOfYear", "FrameworkMonthYearPicker"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface DateChangeListener {
        void onDateChanged(int year, int monthOfYear);
    }

    public MonthYearPresenter(IMonthYearPickerView pickerView, String[] months, Long l, Long l2) {
        Intrinsics.checkNotNullParameter(pickerView, "pickerView");
        Intrinsics.checkNotNullParameter(months, "months");
        this.pickerView = pickerView;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        this.currentLocale = locale;
        Calendar defaultCalendar = Calendar.getInstance(locale);
        this.defaultCalendar = defaultCalendar;
        Intrinsics.checkNotNullExpressionValue(defaultCalendar, "defaultCalendar");
        this.tempDate = defaultCalendar;
        Intrinsics.checkNotNullExpressionValue(defaultCalendar, "defaultCalendar");
        this.currentDate = defaultCalendar;
        Intrinsics.checkNotNullExpressionValue(defaultCalendar, "defaultCalendar");
        this.minDate = defaultCalendar;
        Intrinsics.checkNotNullExpressionValue(defaultCalendar, "defaultCalendar");
        this.maxDate = defaultCalendar;
        Locale locale2 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
        setCurrentLocale(locale2);
        pickerView.setMonths(months);
        if (l == null) {
            this.tempDate.clear();
            this.tempDate.set(DEFAULT_MIN_YEAR, 0, 1);
            setMinDate(this.tempDate.getTimeInMillis());
        } else {
            setMinDate(l.longValue());
        }
        if (l2 == null) {
            this.tempDate.clear();
            this.tempDate.set(DEFAULT_MAX_YEAR, 11, 31);
            setMaxDate(this.tempDate.getTimeInMillis());
        } else {
            setMaxDate(l2.longValue());
        }
        this.currentDate.setTimeInMillis(System.currentTimeMillis());
        initialize$FrameworkMonthYearPicker(this.currentDate.get(1), this.currentDate.get(2), null);
        pickerView.setOnValueChanged(this);
    }

    public /* synthetic */ MonthYearPresenter(IMonthYearPickerView iMonthYearPickerView, String[] strArr, Long l, Long l2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(iMonthYearPickerView, strArr, (i & 4) != 0 ? null : l, (i & 8) != 0 ? null : l2);
    }

    public final int getYear$FrameworkMonthYearPicker() {
        return this.currentDate.get(1);
    }

    public final int getMonth$FrameworkMonthYearPicker() {
        return this.currentDate.get(2);
    }

    private final void setCurrentLocale(Locale locale) {
        this.currentLocale = locale;
        this.tempDate = MonthYearUtil.INSTANCE.getCalendarForLocale(this.tempDate, locale);
        this.minDate = MonthYearUtil.INSTANCE.getCalendarForLocale(this.minDate, locale);
        this.maxDate = MonthYearUtil.INSTANCE.getCalendarForLocale(this.maxDate, locale);
        this.currentDate = MonthYearUtil.INSTANCE.getCalendarForLocale(this.currentDate, locale);
        this.numberOfMonths = this.tempDate.getActualMaximum(2) + 1;
    }

    @Override // android.widget.NumberPicker.OnValueChangeListener
    public void onValueChange(NumberPicker numberPicker, int oldVal, int newVal) {
        Intrinsics.checkNotNullParameter(numberPicker, "numberPicker");
        this.tempDate.setTimeInMillis(this.currentDate.getTimeInMillis());
        if (numberPicker == this.pickerView.getMonthPicker()) {
            if (oldVal == 11 && newVal == 0) {
                this.tempDate.add(2, 1);
            } else if (oldVal == 0 && newVal == 11) {
                this.tempDate.add(2, -1);
            } else {
                this.tempDate.add(2, newVal - oldVal);
            }
        } else if (numberPicker == this.pickerView.getYearPicker()) {
            this.tempDate.set(1, newVal);
        } else {
            throw new IllegalArgumentException();
        }
        setDate(this.tempDate.get(1), this.tempDate.get(2));
        updateSpinners();
        notifyDateChanged();
    }

    public final void initialize$FrameworkMonthYearPicker(int year, int monthOfYear, DateChangeListener onDateChangedListener) {
        setDate(year, monthOfYear);
        updateSpinners();
        this.onDateChangedListener = onDateChangedListener;
    }

    public final void setMinDate(long min) {
        this.tempDate.setTimeInMillis(min);
        if (this.tempDate.get(1) != this.minDate.get(1) || this.tempDate.get(6) == this.minDate.get(6)) {
            this.minDate.setTimeInMillis(min);
            if (this.currentDate.before(this.minDate)) {
                this.currentDate.setTimeInMillis(this.minDate.getTimeInMillis());
            }
            updateSpinners();
        }
    }

    public final void setMaxDate(long max) {
        this.tempDate.setTimeInMillis(max);
        if (this.tempDate.get(1) != this.maxDate.get(1) || this.tempDate.get(6) == this.maxDate.get(6)) {
            this.maxDate.setTimeInMillis(max);
            if (this.currentDate.after(this.maxDate)) {
                this.currentDate.setTimeInMillis(this.maxDate.getTimeInMillis());
            }
            updateSpinners();
        }
    }

    private final void setDate(int year, int month) {
        this.currentDate.set(1, year);
        this.currentDate.set(2, month);
        boolean zBefore = this.currentDate.before(this.minDate);
        Calendar calendar = this.currentDate;
        if (zBefore) {
            calendar.setTimeInMillis(this.minDate.getTimeInMillis());
        } else if (calendar.after(this.maxDate)) {
            this.currentDate.setTimeInMillis(this.maxDate.getTimeInMillis());
        }
    }

    private final void updateSpinners() {
        int actualMinimum;
        int actualMaximum;
        boolean zAreEqual = Intrinsics.areEqual(this.currentDate, this.minDate);
        Calendar calendar = this.currentDate;
        if (zAreEqual) {
            actualMinimum = calendar.get(2);
            actualMaximum = this.currentDate.getActualMaximum(2);
        } else if (Intrinsics.areEqual(calendar, this.maxDate)) {
            actualMinimum = this.currentDate.getActualMinimum(2);
            actualMaximum = this.currentDate.get(2);
        } else {
            actualMinimum = 0;
            actualMaximum = 11;
        }
        this.pickerView.dateUpdate(PickerField.MONTH, actualMaximum, actualMinimum, this.currentDate);
        this.pickerView.dateUpdate(PickerField.YEAR, this.maxDate.get(1), this.minDate.get(1), this.currentDate);
    }

    private final Unit notifyDateChanged() {
        DateChangeListener dateChangeListener = this.onDateChangedListener;
        if (dateChangeListener == null) {
            return null;
        }
        dateChangeListener.onDateChanged(getYear$FrameworkMonthYearPicker(), getMonth$FrameworkMonthYearPicker());
        return Unit.INSTANCE;
    }
}
