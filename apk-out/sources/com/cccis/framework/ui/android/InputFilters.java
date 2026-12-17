package com.cccis.framework.ui.android;

import android.text.InputFilter;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class InputFilters {
    public static final Delegate DefaultEmptyReplacementsDelegate = new Delegate() { // from class: com.cccis.framework.ui.android.InputFilters$$ExternalSyntheticLambda0
        @Override // com.cccis.framework.ui.android.InputFilters.Delegate
        public final CharSequence getReplacementText(CharSequence charSequence) {
            return InputFilters.lambda$static$0(charSequence);
        }
    };

    public interface Delegate {
        CharSequence getReplacementText(CharSequence charSequence);
    }

    public static final class ValidCharacters implements InputFilter {
        private final String characterSet;
        private final Delegate delegate;

        public ValidCharacters(String str, Delegate delegate) {
            this.characterSet = str;
            this.delegate = delegate;
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            StringBuilder sb = new StringBuilder(i2 - i);
            boolean z = false;
            int i5 = i;
            while (true) {
                if (i5 >= i2) {
                    break;
                }
                String string = Character.toString(charSequence.charAt(i5));
                if (this.characterSet.contains(string)) {
                    Delegate delegate = this.delegate;
                    CharSequence replacementText = delegate != null ? delegate.getReplacementText(string) : null;
                    if (TextUtils.isEmpty(replacementText)) {
                        sb.append((CharSequence) string);
                    } else {
                        sb.append(replacementText);
                        z = true;
                    }
                } else {
                    z = true;
                }
                i5++;
            }
            if (!z) {
                return null;
            }
            if (!(charSequence instanceof Spanned)) {
                return sb;
            }
            SpannableString spannableString = new SpannableString(sb);
            TextUtils.copySpansFrom((Spanned) charSequence, i, sb.length(), null, spannableString, 0);
            return spannableString;
        }
    }

    public static final class InvalidCharacters implements InputFilter {
        private final String invalidCharacters;

        public InvalidCharacters(String str) {
            this.invalidCharacters = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Boolean lambda$filter$0(Character ch) {
            return Boolean.valueOf(this.invalidCharacters.contains(ch.toString()));
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            if (StringsKt.any(charSequence, new Function1() { // from class: com.cccis.framework.ui.android.InputFilters$InvalidCharacters$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return this.f$0.lambda$filter$0((Character) obj);
                }
            })) {
                return "";
            }
            return null;
        }
    }

    public static final class InvalidSequence implements InputFilter {
        private final Delegate delegate;
        private final String invalidSequence;

        public InvalidSequence(String str, Delegate delegate) {
            this.invalidSequence = str;
            this.delegate = delegate;
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            if (charSequence == null) {
                return null;
            }
            String string = charSequence.toString();
            String str = spanned.toString() + string;
            if (!string.contains(this.invalidSequence) && !str.contains(this.invalidSequence)) {
                return charSequence;
            }
            Delegate delegate = this.delegate;
            if (delegate != null) {
                return delegate.getReplacementText(charSequence);
            }
            return "";
        }
    }

    static /* synthetic */ CharSequence lambda$static$0(CharSequence charSequence) {
        return "";
    }

    public static final class EmojiFilter implements InputFilter {
        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            while (i < i2) {
                int type = Character.getType(charSequence.charAt(i));
                if (type == 19 || type == 28) {
                    return "";
                }
                i++;
            }
            return null;
        }
    }

    public static void addInputFilters(EditText editText, ArrayList<InputFilter> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        InputFilter[] filters = editText.getFilters();
        if (filters != null && filters.length > 0) {
            arrayList2.addAll(inputFiltersToArrayList(filters));
        }
        if (!arrayList.isEmpty()) {
            arrayList2.addAll(arrayList);
        }
        editText.setFilters(inputFiltersToArray(arrayList2));
    }

    public static void addInputFilter(EditText editText, InputFilter inputFilter) {
        addInputFilters(editText, new InputFilter[]{inputFilter});
    }

    public static void addInputFilters(EditText editText, InputFilter[] inputFilterArr) {
        addInputFilters(editText, inputFiltersToArrayList(inputFilterArr));
    }

    private static ArrayList<InputFilter> inputFiltersToArrayList(InputFilter[] inputFilterArr) {
        return new ArrayList<>(Arrays.asList(inputFilterArr));
    }

    private static InputFilter[] inputFiltersToArray(ArrayList<InputFilter> arrayList) {
        return (InputFilter[]) arrayList.toArray(new InputFilter[0]);
    }
}
