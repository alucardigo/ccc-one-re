package com.cccis.framework.monthYearPicker;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.github.dewinjm.monthyearpicker.R;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MonthYearPickerDialogFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\b\u0016\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0002J \u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J \u0010\u001b\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001aH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/cccis/framework/monthYearPicker/MonthYearPickerDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "dateChangeListener", "Lcom/cccis/framework/monthYearPicker/MonthYearPickerDialog$DateChangeListener;", "dialogTheme", "", "getDialogTheme", "()I", "setDialogTheme", "(I)V", "setDateChangeListener", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "parseBundleData", "Lcom/cccis/framework/monthYearPicker/MonthYearPickerDialogFragment$DateValues;", "arguments", "checkForValidMinDate", MonthYearPickerDialogFragment.ARG_YEAR, MonthYearPickerDialogFragment.ARG_MONTH, "minDate", "", "checkForValidMaxDate", "maxDate", "DateValues", "Companion", "FrameworkMonthYearPicker"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class MonthYearPickerDialogFragment extends DialogFragment {
    private static final String ARG_MAX_DATE = "max_date";
    private static final String ARG_MIN_DATE = "min_date";
    private static final String ARG_MONTH = "month";
    private static final String ARG_YEAR = "year";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final long NULL_NUMBER = -1;
    private MonthYearPickerDialog.DateChangeListener dateChangeListener;
    private int dialogTheme = R.style.NumberPickerTheme;

    public final int getDialogTheme() {
        return this.dialogTheme;
    }

    public final void setDialogTheme(int i) {
        this.dialogTheme = i;
    }

    public final void setDateChangeListener(MonthYearPickerDialog.DateChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.dateChangeListener = listener;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        DateValues bundleData = parseBundleData(getArguments());
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return new MonthYearPickerDialog(fragmentActivityRequireActivity, this.dialogTheme, bundleData.getYear(), bundleData.getMonth(), this.dateChangeListener, bundleData.getMinDate(), bundleData.getMaxDate());
    }

    /* JADX INFO: compiled from: MonthYearPickerDialogFragment.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ:\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/cccis/framework/monthYearPicker/MonthYearPickerDialogFragment$DateValues;", "", MonthYearPickerDialogFragment.ARG_YEAR, "", MonthYearPickerDialogFragment.ARG_MONTH, "minDate", "", "maxDate", "<init>", "(IILjava/lang/Long;Ljava/lang/Long;)V", "getYear", "()I", "getMonth", "getMinDate", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getMaxDate", "component1", "component2", "component3", "component4", "copy", "(IILjava/lang/Long;Ljava/lang/Long;)Lcom/cccis/framework/monthYearPicker/MonthYearPickerDialogFragment$DateValues;", "equals", "", "other", "hashCode", "toString", "", "FrameworkMonthYearPicker"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DateValues {
        private final Long maxDate;
        private final Long minDate;
        private final int month;
        private final int year;

        public static /* synthetic */ DateValues copy$default(DateValues dateValues, int i, int i2, Long l, Long l2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = dateValues.year;
            }
            if ((i3 & 2) != 0) {
                i2 = dateValues.month;
            }
            if ((i3 & 4) != 0) {
                l = dateValues.minDate;
            }
            if ((i3 & 8) != 0) {
                l2 = dateValues.maxDate;
            }
            return dateValues.copy(i, i2, l, l2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getYear() {
            return this.year;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getMonth() {
            return this.month;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Long getMinDate() {
            return this.minDate;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Long getMaxDate() {
            return this.maxDate;
        }

        public final DateValues copy(int year, int month, Long minDate, Long maxDate) {
            return new DateValues(year, month, minDate, maxDate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DateValues)) {
                return false;
            }
            DateValues dateValues = (DateValues) other;
            return this.year == dateValues.year && this.month == dateValues.month && Intrinsics.areEqual(this.minDate, dateValues.minDate) && Intrinsics.areEqual(this.maxDate, dateValues.maxDate);
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.year) * 31) + Integer.hashCode(this.month)) * 31;
            Long l = this.minDate;
            int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
            Long l2 = this.maxDate;
            return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
        }

        public String toString() {
            return "DateValues(year=" + this.year + ", month=" + this.month + ", minDate=" + this.minDate + ", maxDate=" + this.maxDate + ")";
        }

        public DateValues(int i, int i2, Long l, Long l2) {
            this.year = i;
            this.month = i2;
            this.minDate = l;
            this.maxDate = l2;
        }

        public final Long getMaxDate() {
            return this.maxDate;
        }

        public final Long getMinDate() {
            return this.minDate;
        }

        public final int getMonth() {
            return this.month;
        }

        public final int getYear() {
            return this.year;
        }
    }

    private final DateValues parseBundleData(Bundle arguments) {
        if (arguments == null) {
            throw new AssertionError("MonthYearPickerDialogFragment arguments cannot be null");
        }
        int i = arguments.getInt(ARG_YEAR);
        int i2 = arguments.getInt(ARG_MONTH);
        long j = arguments.getLong(ARG_MIN_DATE);
        long j2 = arguments.getLong(ARG_MAX_DATE);
        Long lValueOf = j == -1 ? null : Long.valueOf(j);
        Long lValueOf2 = j2 != -1 ? Long.valueOf(j2) : null;
        if (lValueOf != null) {
            checkForValidMinDate(i, i2, lValueOf.longValue());
        }
        if (lValueOf2 != null) {
            checkForValidMaxDate(i, i2, lValueOf2.longValue());
        }
        return new DateValues(i, i2, lValueOf, lValueOf2);
    }

    private final void checkForValidMinDate(int year, int month, long minDate) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(1, year);
        calendar.add(2, month);
        if (calendar.getTimeInMillis() < minDate) {
            throw new IllegalArgumentException("The min date should be less than initial date set".toString());
        }
    }

    private final void checkForValidMaxDate(int year, int month, long maxDate) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(1, year);
        calendar.add(2, month);
        if (calendar.getTimeInMillis() < maxDate) {
            throw new IllegalArgumentException("The max date should not be less than current date.".toString());
        }
    }

    /* JADX INFO: compiled from: MonthYearPickerDialogFragment.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u000eH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/cccis/framework/monthYearPicker/MonthYearPickerDialogFragment$Companion;", "", "<init>", "()V", "NULL_NUMBER", "", "ARG_MONTH", "", "ARG_YEAR", "ARG_MIN_DATE", "ARG_MAX_DATE", "getInstance", "Lcom/cccis/framework/monthYearPicker/MonthYearPickerDialogFragment;", MonthYearPickerDialogFragment.ARG_MONTH, "", MonthYearPickerDialogFragment.ARG_YEAR, "minDate", "maxDate", "dialogTheme", "FrameworkMonthYearPicker"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MonthYearPickerDialogFragment getInstance(int i, int i2) {
            return getInstance$default(this, i, i2, 0L, 0L, 0, 28, null);
        }

        public final MonthYearPickerDialogFragment getInstance(int i, int i2, long j) {
            return getInstance$default(this, i, i2, j, 0L, 0, 24, null);
        }

        public final MonthYearPickerDialogFragment getInstance(int i, int i2, long j, long j2) {
            return getInstance$default(this, i, i2, j, j2, 0, 16, null);
        }

        private Companion() {
        }

        public static /* synthetic */ MonthYearPickerDialogFragment getInstance$default(Companion companion, int i, int i2, long j, long j2, int i3, int i4, Object obj) {
            if ((i4 & 4) != 0) {
                j = -1;
            }
            if ((i4 & 8) != 0) {
                j2 = -1;
            }
            if ((i4 & 16) != 0) {
                i3 = R.style.NumberPickerTheme;
            }
            return companion.getInstance(i, i2, j, j2, i3);
        }

        public final MonthYearPickerDialogFragment getInstance(int month, int year, long minDate, long maxDate, int dialogTheme) {
            MonthYearPickerDialogFragment monthYearPickerDialogFragment = new MonthYearPickerDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putInt(MonthYearPickerDialogFragment.ARG_MONTH, month);
            bundle.putInt(MonthYearPickerDialogFragment.ARG_YEAR, year);
            bundle.putLong(MonthYearPickerDialogFragment.ARG_MIN_DATE, minDate);
            bundle.putLong(MonthYearPickerDialogFragment.ARG_MAX_DATE, maxDate);
            monthYearPickerDialogFragment.setArguments(bundle);
            monthYearPickerDialogFragment.setDialogTheme(dialogTheme);
            return monthYearPickerDialogFragment;
        }
    }
}
