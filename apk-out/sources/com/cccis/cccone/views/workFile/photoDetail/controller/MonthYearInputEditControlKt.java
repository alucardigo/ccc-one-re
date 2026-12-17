package com.cccis.cccone.views.workFile.photoDetail.controller;

import androidx.databinding.BindingAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.threeten.bp.LocalDate;

/* JADX INFO: compiled from: MonthYearInputEditControl.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u001b\u0010\u0006\u001a\u00020\u0007*\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0002\u0010\u000b\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0003¨\u0006\f"}, d2 = {"DEFAULT_MIN_DATE", "Lorg/threeten/bp/LocalDate;", "getDEFAULT_MIN_DATE", "()Lorg/threeten/bp/LocalDate;", "DEFAULT_MAX_DATE", "getDEFAULT_MAX_DATE", "setDisplayTextSize", "", "Lcom/cccis/cccone/views/workFile/photoDetail/controller/MonthYearInputEditControl;", "sizeSp", "", "(Lcom/cccis/cccone/views/workFile/photoDetail/controller/MonthYearInputEditControl;Ljava/lang/Integer;)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class MonthYearInputEditControlKt {
    private static final LocalDate DEFAULT_MAX_DATE;
    private static final LocalDate DEFAULT_MIN_DATE;

    static {
        LocalDate localDateOf = LocalDate.of(1950, 1, 1);
        Intrinsics.checkNotNullExpressionValue(localDateOf, "of(...)");
        DEFAULT_MIN_DATE = localDateOf;
        LocalDate localDateOf2 = LocalDate.of(2050, 1, 1);
        Intrinsics.checkNotNullExpressionValue(localDateOf2, "of(...)");
        DEFAULT_MAX_DATE = localDateOf2;
    }

    public static final LocalDate getDEFAULT_MIN_DATE() {
        return DEFAULT_MIN_DATE;
    }

    public static final LocalDate getDEFAULT_MAX_DATE() {
        return DEFAULT_MAX_DATE;
    }

    @BindingAdapter({"monthYearInputDisplayTextSize"})
    public static final void setDisplayTextSize(MonthYearInputEditControl monthYearInputEditControl, Integer num) {
        Intrinsics.checkNotNullParameter(monthYearInputEditControl, "<this>");
        if (num != null) {
            monthYearInputEditControl.setTextSize(num.intValue());
        }
    }
}
