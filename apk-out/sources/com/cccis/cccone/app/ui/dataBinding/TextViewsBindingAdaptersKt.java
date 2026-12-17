package com.cccis.cccone.app.ui.dataBinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.databinding.BindingAdapter;
import com.cccis.cccone.R;
import com.cccis.framework.core.android.tools.ColorResCache;
import com.cccis.framework.ui.TraitNumericEditText;
import com.cccis.framework.ui.android.InputFilters;
import com.cccis.framework.ui.widget.ClearableEditTextController;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.perf.util.Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: TextViewsBindingAdapters.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0007\u001a\u001b\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0002\u0010\u0007\u001a\u001b\u0010\b\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0002\u0010\u0007\u001a\u001d\u0010\t\u001a\u00020\u0001*\u00020\u00022\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0002\u0010\u000b\u001a%\u0010\f\u001a\u00020\u0001*\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0002\u0010\u0011\u001a\u0016\u0010\u0012\u001a\u00020\u0001*\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0007\u001a\u001b\u0010\u0016\u001a\u00020\u0001*\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0002\u0010\u0018\u001a \u0010\u0019\u001a\u00020\u0001*\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0007\u001a\u0016\u0010\u001e\u001a\u00020\u0001*\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0007\u001a!\u0010\u001f\u001a\u00020\u0001*\u00020\u00132\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!H\u0007¢\u0006\u0002\u0010#\u001a#\u0010$\u001a\u00020\u0001*\u00020%2\u0006\u0010&\u001a\u00020\u00132\b\u0010$\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0002\u0010'¨\u0006("}, d2 = {"setDrawableTint", "", "Landroid/widget/TextView;", TypedValues.Custom.S_COLOR, "", "underlineWhen", "", "(Landroid/widget/TextView;Ljava/lang/Boolean;)V", "boldWhen", "setTextColorRes", "textColorRes", "(Landroid/widget/TextView;Ljava/lang/Integer;)V", "textBinding", "Lcom/google/android/material/textfield/TextInputEditText;", "text", "", "textEnabled", "(Lcom/google/android/material/textfield/TextInputEditText;Ljava/lang/String;Ljava/lang/Boolean;)V", "setTextWatcher", "Landroid/widget/EditText;", "textWatcher", "Landroid/text/TextWatcher;", "addAllCapsFilter", Constants.ENABLE_DISABLE, "(Landroid/widget/EditText;Ljava/lang/Boolean;)V", "setupClearControllerAndFocusListener", "clearableEditTextController", "Lcom/cccis/framework/ui/widget/ClearableEditTextController;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/view/View$OnFocusChangeListener;", "setClearableEditTextController", "addFilters", "filtersToAdd", "", "Landroid/text/InputFilter;", "(Landroid/widget/EditText;[Landroid/text/InputFilter;)V", "maxDigitsLength", "Lcom/cccis/framework/ui/TraitNumericEditText;", Promotion.ACTION_VIEW, "(Lcom/cccis/framework/ui/TraitNumericEditText;Landroid/widget/EditText;Ljava/lang/Integer;)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TextViewsBindingAdaptersKt {
    @BindingAdapter({"android:drawableTint"})
    public static final void setDrawableTint(TextView textView, final int i) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        Intrinsics.checkNotNullExpressionValue(compoundDrawablesRelative, "getCompoundDrawablesRelative(...)");
        Drawable[] drawableArr = (Drawable[]) SequencesKt.toList(SequencesKt.onEach(SequencesKt.map(ArraysKt.asSequence(compoundDrawablesRelative), new Function1() { // from class: com.cccis.cccone.app.ui.dataBinding.TextViewsBindingAdaptersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TextViewsBindingAdaptersKt.setDrawableTint$lambda$0((Drawable) obj);
            }
        }), new Function1() { // from class: com.cccis.cccone.app.ui.dataBinding.TextViewsBindingAdaptersKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TextViewsBindingAdaptersKt.setDrawableTint$lambda$1(i, (Drawable) obj);
            }
        })).toArray(new Drawable[0]);
        textView.setCompoundDrawablesRelative(drawableArr[0], drawableArr[1], drawableArr[2], drawableArr[3]);
    }

    static final Drawable setDrawableTint$lambda$0(Drawable drawable) {
        if (drawable != null) {
            return drawable.mutate();
        }
        return null;
    }

    static final Unit setDrawableTint$lambda$1(int i, Drawable drawable) {
        if (drawable != null) {
            drawable.setTint(i);
        }
        return Unit.INSTANCE;
    }

    @BindingAdapter({"underlineWhen"})
    public static final void underlineWhen(TextView textView, Boolean bool) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        int paintFlags = textView.getPaintFlags();
        textView.setPaintFlags(Intrinsics.areEqual((Object) bool, (Object) true) ? paintFlags | 8 : paintFlags & (-9));
    }

    @BindingAdapter({"boldWhen"})
    public static final void boldWhen(TextView textView, Boolean bool) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (Intrinsics.areEqual((Object) bool, (Object) true)) {
            textView.setTypeface(textView.getTypeface(), 1);
        } else {
            textView.setTypeface(textView.getTypeface(), 0);
        }
    }

    @BindingAdapter({"textColorRes"})
    public static final void setTextColorRes(TextView textView, Integer num) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (num != null) {
            int iIntValue = num.intValue();
            ColorResCache.Companion companion = ColorResCache.INSTANCE;
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setTextColor(companion.getOrResolve(context, iIntValue));
        }
    }

    @BindingAdapter({"textWatcher"})
    public static final void setTextWatcher(EditText editText, TextWatcher textWatcher) {
        Intrinsics.checkNotNullParameter(editText, "<this>");
        if (textWatcher != null) {
            Object tag = editText.getTag(R.id.textWatcherKey);
            if ((tag instanceof TextWatcher ? (TextWatcher) tag : null) == null) {
                editText.setTag(R.id.textWatcherKey, textWatcher);
                editText.addTextChangedListener(textWatcher);
            }
        }
    }

    @BindingAdapter({"allCapsFilter"})
    public static final void addAllCapsFilter(EditText editText, Boolean bool) {
        Intrinsics.checkNotNullParameter(editText, "<this>");
        if (Intrinsics.areEqual((Object) bool, (Object) true)) {
            Object tag = editText.getTag(R.id.allCapsFilterKey);
            if ((tag instanceof InputFilter ? (InputFilter) tag : null) == null) {
                InputFilter.AllCaps allCaps = new InputFilter.AllCaps();
                editText.setTag(R.id.allCapsFilterKey, allCaps);
                InputFilters.addInputFilter(editText, allCaps);
            }
        }
    }

    @BindingAdapter(requireAll = false, value = {"clearController", "focusChangeListener"})
    public static final void setupClearControllerAndFocusListener(EditText editText, ClearableEditTextController clearableEditTextController, View.OnFocusChangeListener onFocusChangeListener) {
        Intrinsics.checkNotNullParameter(editText, "<this>");
        if (clearableEditTextController != null) {
            clearableEditTextController.setupClearableEditTextWithFocusListener(editText);
            if (onFocusChangeListener != null) {
                clearableEditTextController.addFocusChangeListener(onFocusChangeListener);
            }
        }
    }

    @BindingAdapter({"clearableEditTextController"})
    public static final void setClearableEditTextController(EditText editText, ClearableEditTextController clearableEditTextController) {
        Intrinsics.checkNotNullParameter(editText, "<this>");
        if (clearableEditTextController != null) {
            clearableEditTextController.setupClearableEditTextWithFocusListener(editText);
        }
    }

    @BindingAdapter({"filters"})
    public static final void addFilters(EditText editText, InputFilter[] inputFilterArr) {
        Intrinsics.checkNotNullParameter(editText, "<this>");
        if (inputFilterArr != null) {
            InputFilter[] filters = editText.getFilters();
            Intrinsics.checkNotNullExpressionValue(filters, "getFilters(...)");
            editText.setFilters((InputFilter[]) ArraysKt.union(filters, ArraysKt.asIterable(inputFilterArr)).toArray(new InputFilter[0]));
        }
    }

    @BindingAdapter({"maxDigitsLength"})
    public static final void maxDigitsLength(TraitNumericEditText traitNumericEditText, EditText view, Integer num) {
        Intrinsics.checkNotNullParameter(traitNumericEditText, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        if (num != null) {
            num.intValue();
            traitNumericEditText.setMaxDigitsLength(num.intValue());
        }
    }

    @BindingAdapter({"android:text", "textEnabled"})
    public static final void textBinding(TextInputEditText textInputEditText, String str, Boolean bool) {
        Intrinsics.checkNotNullParameter(textInputEditText, "<this>");
        if (str == null || bool == null) {
            return;
        }
        boolean zBooleanValue = bool.booleanValue();
        if (Intrinsics.areEqual(String.valueOf(textInputEditText.getText()), str)) {
            return;
        }
        if (zBooleanValue) {
            textInputEditText.setText(str, TextView.BufferType.NORMAL);
        } else {
            textInputEditText.setText(str, TextView.BufferType.EDITABLE);
        }
    }
}
