package com.cccis.cccone.app.ui.inputFilter;

import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EmojiInputFilter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/app/ui/inputFilter/EmojiInputFilter;", "Lcom/cccis/cccone/app/ui/inputFilter/ITextInputFilter;", "<init>", "()V", "filter", "", "input", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EmojiInputFilter implements ITextInputFilter {
    public static final int $stable = 0;

    @Override // com.cccis.cccone.app.ui.inputFilter.ITextInputFilter
    public boolean filter(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return Pattern.compile("\\p{So}+", 2).matcher(input).find();
    }
}
