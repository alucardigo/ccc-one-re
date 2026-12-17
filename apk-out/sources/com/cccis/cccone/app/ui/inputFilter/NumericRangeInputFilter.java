package com.cccis.cccone.app.ui.inputFilter;

import java.lang.Comparable;
import java.lang.Number;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NumericRangeInputFilter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\u0010\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u0000*\u0012\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002*\u00020\u00032\u00020\u0004B\u0019\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\b\u0010\u0006\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u0010\u0010\u0005\u001a\u00028\u0000X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0012\u0010\u0006\u001a\u0004\u0018\u00018\u0000X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/app/ui/inputFilter/NumericRangeInputFilter;", "T", "", "", "Lcom/cccis/cccone/app/ui/inputFilter/ITextInputFilter;", "minValue", "maxValue", "<init>", "(Ljava/lang/Number;Ljava/lang/Number;)V", "Ljava/lang/Number;", "filter", "", "input", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NumericRangeInputFilter<T extends Number & Comparable<? super T>> implements ITextInputFilter {
    public static final int $stable = 0;
    private final T maxValue;
    private final T minValue;

    public NumericRangeInputFilter(T minValue, T t) {
        Intrinsics.checkNotNullParameter(minValue, "minValue");
        this.minValue = minValue;
        this.maxValue = t;
    }

    @Override // com.cccis.cccone.app.ui.inputFilter.ITextInputFilter
    public boolean filter(String input) {
        Object doubleOrNull;
        Intrinsics.checkNotNullParameter(input, "input");
        T t = this.minValue;
        if (t instanceof Integer) {
            doubleOrNull = StringsKt.toIntOrNull(input);
        } else if (t instanceof Long) {
            doubleOrNull = StringsKt.toLongOrNull(input);
        } else if (t instanceof Float) {
            doubleOrNull = StringsKt.toFloatOrNull(input);
        } else {
            doubleOrNull = t instanceof Double ? StringsKt.toDoubleOrNull(input) : null;
        }
        if (doubleOrNull == null) {
            return false;
        }
        T t2 = this.maxValue;
        return (t2 == null || ((Comparable) doubleOrNull).compareTo(t2) <= 0) && ((Comparable) doubleOrNull).compareTo(this.minValue) < 0;
    }
}
