package com.cccis.cccone.app.ui.inputFilter;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MaxLengthInputFilter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/app/ui/inputFilter/MaxLengthInputFilter;", "Lcom/cccis/cccone/app/ui/inputFilter/ITextInputFilter;", "maxLength", "", "<init>", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "filter", "", "input", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MaxLengthInputFilter implements ITextInputFilter {
    public static final int $stable = 0;
    private final Integer maxLength;

    public MaxLengthInputFilter(Integer num) {
        this.maxLength = num;
    }

    @Override // com.cccis.cccone.app.ui.inputFilter.ITextInputFilter
    public boolean filter(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return (StringsKt.isBlank(input) || this.maxLength == null || input.length() <= this.maxLength.intValue()) ? false : true;
    }
}
