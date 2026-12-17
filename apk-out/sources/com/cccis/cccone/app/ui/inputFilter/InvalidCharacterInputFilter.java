package com.cccis.cccone.app.ui.inputFilter;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: InvalidCharacterInputFilter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/app/ui/inputFilter/InvalidCharacterInputFilter;", "Lcom/cccis/cccone/app/ui/inputFilter/ITextInputFilter;", "invalidCharactersSet", "", "<init>", "(Ljava/lang/String;)V", "filter", "", "input", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InvalidCharacterInputFilter implements ITextInputFilter {
    public static final int $stable = 0;
    private final String invalidCharactersSet;

    public InvalidCharacterInputFilter(String invalidCharactersSet) {
        Intrinsics.checkNotNullParameter(invalidCharactersSet, "invalidCharactersSet");
        this.invalidCharactersSet = invalidCharactersSet;
    }

    @Override // com.cccis.cccone.app.ui.inputFilter.ITextInputFilter
    public boolean filter(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (this.invalidCharactersSet.length() == 0) {
            return false;
        }
        String str = input;
        for (int i = 0; i < str.length(); i++) {
            if (StringsKt.contains$default((CharSequence) this.invalidCharactersSet, (CharSequence) String.valueOf(Character.valueOf(str.charAt(i))), false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }
}
