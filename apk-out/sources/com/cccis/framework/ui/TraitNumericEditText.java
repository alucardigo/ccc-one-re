package com.cccis.framework.ui;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import com.cccis.framework.core.android.tools.StringExtensionsKt;
import java.lang.ref.WeakReference;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TraitNumericEditText.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0004\n\u0002\b\u0006\bf\u0018\u0000 12\u00020\u0001:\u00011J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\r\u001a\u00020\u000eH&J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000eH&J\b\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0019\u001a\u00020\u0013H\u0016J\b\u0010\u001e\u001a\u00020\u001bH\u0016J\b\u0010\u001f\u001a\u00020\u0010H\u0016J\u0010\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u0013H\u0016J\b\u0010\"\u001a\u00020\u0010H\u0002J\b\u0010#\u001a\u00020\u0010H\u0002J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\nH\u0016J\b\u0010'\u001a\u00020\u0010H\u0016J\u0010\u0010(\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u0013H\u0016J\b\u0010*\u001a\u00020\u0010H\u0016J\n\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u0010\u0010-\u001a\u00020\u00132\u0006\u0010.\u001a\u00020\u0013H\u0016J\u0010\u0010/\u001a\u00020%2\u0006\u00100\u001a\u00020\u0013H\u0002R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0014\u001a\u00020\u0013X¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0012\u0010\u001a\u001a\u00020\u001bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u00062À\u0006\u0003"}, d2 = {"Lcom/cccis/framework/ui/TraitNumericEditText;", "", "selfRef", "Ljava/lang/ref/WeakReference;", "Landroid/widget/EditText;", "getSelfRef", "()Ljava/lang/ref/WeakReference;", "getSelf", "listeners", "", "Lcom/cccis/framework/ui/NumericValueWatcher;", "getListeners", "()Ljava/util/List;", "getMaxDigitsLength", "", "setMaxDigitsLength", "", "length", "numberFormat", "", "previousText", "getPreviousText", "()Ljava/lang/String;", "setPreviousText", "(Ljava/lang/String;)V", "defaultNumberFormat", "textWatcher", "Landroid/text/TextWatcher;", "getTextWatcher", "()Landroid/text/TextWatcher;", "createTextWatcher", "traitInit", "numDigits", "str", "handleNumericValueCleared", "handleNumericValueChanged", "addNumericValueChangedListener", "", "watcher", "removeAllNumericValueChangedListeners", "setTextInternal", "text", "clear", "getNumericValue", "", "format", "original", "hasMultipleDecimalSeparators", "s", "Companion", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TraitNumericEditText {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    List<NumericValueWatcher> getListeners();

    int getMaxDigitsLength();

    String getPreviousText();

    WeakReference<EditText> getSelfRef();

    TextWatcher getTextWatcher();

    String numberFormat();

    void setMaxDigitsLength(int length);

    void setPreviousText(String str);

    /* JADX INFO: compiled from: TraitNumericEditText.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static EditText getSelf(TraitNumericEditText traitNumericEditText) {
            return TraitNumericEditText.super.getSelf();
        }

        @Deprecated
        public static String defaultNumberFormat(TraitNumericEditText traitNumericEditText) {
            return TraitNumericEditText.super.defaultNumberFormat();
        }

        @Deprecated
        public static TextWatcher createTextWatcher(TraitNumericEditText traitNumericEditText) {
            return TraitNumericEditText.super.createTextWatcher();
        }

        @Deprecated
        public static void traitInit(TraitNumericEditText traitNumericEditText) {
            TraitNumericEditText.super.traitInit();
        }

        @Deprecated
        public static int numDigits(TraitNumericEditText traitNumericEditText, String str) {
            Intrinsics.checkNotNullParameter(str, "str");
            return TraitNumericEditText.super.numDigits(str);
        }

        @Deprecated
        public static boolean addNumericValueChangedListener(TraitNumericEditText traitNumericEditText, NumericValueWatcher watcher) {
            Intrinsics.checkNotNullParameter(watcher, "watcher");
            return TraitNumericEditText.super.addNumericValueChangedListener(watcher);
        }

        @Deprecated
        public static void removeAllNumericValueChangedListeners(TraitNumericEditText traitNumericEditText) {
            TraitNumericEditText.super.removeAllNumericValueChangedListeners();
        }

        @Deprecated
        public static void setTextInternal(TraitNumericEditText traitNumericEditText, String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            TraitNumericEditText.super.setTextInternal(text);
        }

        @Deprecated
        public static void clear(TraitNumericEditText traitNumericEditText) {
            TraitNumericEditText.super.clear();
        }

        @Deprecated
        public static Number getNumericValue(TraitNumericEditText traitNumericEditText) {
            return TraitNumericEditText.super.getNumericValue();
        }

        @Deprecated
        public static String format(TraitNumericEditText traitNumericEditText, String original) {
            Intrinsics.checkNotNullParameter(original, "original");
            return TraitNumericEditText.super.format(original);
        }
    }

    default EditText getSelf() {
        return getSelfRef().get();
    }

    default String defaultNumberFormat() {
        return "";
    }

    default TextWatcher createTextWatcher() {
        return new TextWatcher() { // from class: com.cccis.framework.ui.TraitNumericEditText.createTextWatcher.1
            private boolean validateLock;

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                EditText self;
                Intrinsics.checkNotNullParameter(s, "s");
                if (this.validateLock || (self = TraitNumericEditText.this.getSelf()) == null) {
                    return;
                }
                TraitNumericEditText traitNumericEditText = TraitNumericEditText.this;
                String string = s.toString();
                if (traitNumericEditText.hasMultipleDecimalSeparators(string)) {
                    cancelTextChange();
                    return;
                }
                if (s.length() == 0) {
                    traitNumericEditText.handleNumericValueCleared();
                    return;
                }
                String str = traitNumericEditText.format(string);
                if (traitNumericEditText.numDigits(str) > traitNumericEditText.getMaxDigitsLength()) {
                    cancelTextChange();
                    return;
                }
                traitNumericEditText.setTextInternal(str);
                self.setSelection(str.length());
                traitNumericEditText.handleNumericValueChanged();
            }

            public final void cancelTextChange() {
                EditText self = TraitNumericEditText.this.getSelf();
                if (self != null) {
                    TraitNumericEditText traitNumericEditText = TraitNumericEditText.this;
                    this.validateLock = true;
                    self.setText(traitNumericEditText.getPreviousText());
                    self.setSelection(traitNumericEditText.getPreviousText().length());
                    this.validateLock = false;
                }
            }
        };
    }

    default void traitInit() {
        final EditText self = getSelf();
        if (self != null) {
            self.addTextChangedListener(getTextWatcher());
            self.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.framework.ui.TraitNumericEditText$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TraitNumericEditText.traitInit$lambda$0$0(self, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static void traitInit$lambda$0$0(EditText editText, View view) {
        editText.setSelection(editText.getText().length());
    }

    default int numDigits(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        return INSTANCE.getDIGITS_FILTER_REGEX().replace(str, "").length();
    }

    /* JADX INFO: Access modifiers changed from: private */
    default void handleNumericValueCleared() {
        setPreviousText("");
        Iterator<T> it = getListeners().iterator();
        while (it.hasNext()) {
            ((NumericValueWatcher) it.next()).onFieldCleared();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    default void handleNumericValueChanged() {
        EditText self = getSelf();
        if (self != null) {
            setPreviousText(self.getText().toString());
            Iterator<T> it = getListeners().iterator();
            while (it.hasNext()) {
                ((NumericValueWatcher) it.next()).onNumberChanged(getNumericValue());
            }
        }
    }

    default boolean addNumericValueChangedListener(NumericValueWatcher watcher) {
        Intrinsics.checkNotNullParameter(watcher, "watcher");
        return getListeners().add(watcher);
    }

    default void removeAllNumericValueChangedListeners() {
        getListeners().clear();
    }

    default void setTextInternal(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        EditText self = getSelf();
        if (self != null) {
            self.removeTextChangedListener(getTextWatcher());
            self.setText(text);
            self.addTextChangedListener(getTextWatcher());
        }
    }

    default void clear() {
        setTextInternal("");
        handleNumericValueChanged();
    }

    default Number getNumericValue() {
        EditText self = getSelf();
        if (self == null) {
            return null;
        }
        try {
            return NumberFormat.getInstance().parse(INSTANCE.getNUMBER_FILTER_REGEX().replace(self.getText().toString(), ""));
        } catch (ParseException unused) {
            return null;
        }
    }

    default String format(String original) {
        Intrinsics.checkNotNullParameter(original, "original");
        Companion companion = INSTANCE;
        String[] strArr = (String[]) companion.getNUMBER_PARTS_REGEX().split(original, 0).toArray(new String[0]);
        String strRemoveStart = StringExtensionsKt.removeStart(StringsKt.reversed((CharSequence) companion.getDIGITS_REGEX().replace(StringsKt.reversed((CharSequence) companion.getLEADING_ZERO_FILTER_REGEX().replaceFirst(companion.getNUMBER_FILTER_REGEX().replace(strArr[0], ""), "")).toString(), companion.getDIGITS_REPLACEMENT())).toString(), companion.getGROUPING_SEPARATOR());
        if (strArr.length <= 1) {
            return strRemoveStart;
        }
        return strRemoveStart + companion.getDECIMAL_SEPARATOR() + strArr[1];
    }

    /* JADX INFO: Access modifiers changed from: private */
    default boolean hasMultipleDecimalSeparators(String s) {
        return StringExtensionsKt.countMatches(s, INSTANCE.getDECIMAL_SEPARATOR()) > 1;
    }

    /* JADX INFO: compiled from: TraitNumericEditText.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0012\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0011\u0010\u0016\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/cccis/framework/ui/TraitNumericEditText$Companion;", "", "<init>", "()V", "GROUPING_SEPARATOR", "", "getGROUPING_SEPARATOR", "()Ljava/lang/String;", "DECIMAL_SEPARATOR", "getDECIMAL_SEPARATOR", "LEADING_ZERO_FILTER_REGEX", "Lkotlin/text/Regex;", "getLEADING_ZERO_FILTER_REGEX", "()Lkotlin/text/Regex;", "NUMBER_FILTER_REGEX", "getNUMBER_FILTER_REGEX", "NUMBER_PARTS_REGEX", "getNUMBER_PARTS_REGEX", "DIGITS_REGEX", "getDIGITS_REGEX", "DIGITS_REPLACEMENT", "getDIGITS_REPLACEMENT", "DIGITS_FILTER_REGEX", "getDIGITS_FILTER_REGEX", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String DECIMAL_SEPARATOR;
        private static final Regex DIGITS_FILTER_REGEX;
        private static final Regex DIGITS_REGEX;
        private static final String DIGITS_REPLACEMENT;
        private static final String GROUPING_SEPARATOR;
        private static final Regex LEADING_ZERO_FILTER_REGEX;
        private static final Regex NUMBER_FILTER_REGEX;
        private static final Regex NUMBER_PARTS_REGEX;

        private Companion() {
        }

        static {
            String strValueOf = String.valueOf(DecimalFormatSymbols.getInstance().getGroupingSeparator());
            GROUPING_SEPARATOR = strValueOf;
            String strValueOf2 = String.valueOf(DecimalFormatSymbols.getInstance().getDecimalSeparator());
            DECIMAL_SEPARATOR = strValueOf2;
            LEADING_ZERO_FILTER_REGEX = new Regex("^0+(?!$)");
            NUMBER_FILTER_REGEX = new Regex("[^\\d\\" + strValueOf2 + "]");
            StringBuilder sb = new StringBuilder("\\");
            sb.append(strValueOf2);
            NUMBER_PARTS_REGEX = new Regex(sb.toString());
            DIGITS_REGEX = new Regex("(.{3})");
            DIGITS_REPLACEMENT = "$1" + strValueOf;
            DIGITS_FILTER_REGEX = new Regex("[" + strValueOf + "\\" + strValueOf2 + "]");
        }

        public final String getGROUPING_SEPARATOR() {
            return GROUPING_SEPARATOR;
        }

        public final String getDECIMAL_SEPARATOR() {
            return DECIMAL_SEPARATOR;
        }

        public final Regex getLEADING_ZERO_FILTER_REGEX() {
            return LEADING_ZERO_FILTER_REGEX;
        }

        public final Regex getNUMBER_FILTER_REGEX() {
            return NUMBER_FILTER_REGEX;
        }

        public final Regex getNUMBER_PARTS_REGEX() {
            return NUMBER_PARTS_REGEX;
        }

        public final Regex getDIGITS_REGEX() {
            return DIGITS_REGEX;
        }

        public final String getDIGITS_REPLACEMENT() {
            return DIGITS_REPLACEMENT;
        }

        public final Regex getDIGITS_FILTER_REGEX() {
            return DIGITS_FILTER_REGEX;
        }
    }
}
