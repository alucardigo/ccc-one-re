package com.cccis.cccone.views.vinScan.vinCapture;

import android.content.Context;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.cccis.cccone.databinding.VinScanManualVinViewBinding;
import com.cccis.framework.ui.android.InputFilters;
import com.cccis.framework.ui.widget.ClearableEditTextController;
import com.google.android.material.textfield.TextInputEditText;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ManualVinView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/views/vinScan/vinCapture/ManualVinView;", "Landroid/widget/LinearLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/VinScanManualVinViewBinding;", "editText", "Lcom/google/android/material/textfield/TextInputEditText;", "getEditText", "()Lcom/google/android/material/textfield/TextInputEditText;", "countTextView", "Landroid/widget/TextView;", "getCountTextView", "()Landroid/widget/TextView;", "clearableEditTextController", "Lcom/cccis/framework/ui/widget/ClearableEditTextController;", "getClearableEditTextController", "()Lcom/cccis/framework/ui/widget/ClearableEditTextController;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ManualVinView extends LinearLayout {
    public static final int $stable = 8;
    private final VinScanManualVinViewBinding binding;
    private final ClearableEditTextController clearableEditTextController;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ManualVinView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ManualVinView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManualVinView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        VinScanManualVinViewBinding vinScanManualVinViewBindingInflate = VinScanManualVinViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(vinScanManualVinViewBindingInflate, "inflate(...)");
        this.binding = vinScanManualVinViewBindingInflate;
        ClearableEditTextController clearableEditTextController = new ClearableEditTextController(ctx, 0, 2, null);
        this.clearableEditTextController = clearableEditTextController;
        vinScanManualVinViewBindingInflate.manualVinText.setFilters(new InputFilter[]{new InputFilter.AllCaps(), new InputFilters.ValidCharacters("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ", new InputFilters.Delegate() { // from class: com.cccis.cccone.views.vinScan.vinCapture.ManualVinView$$ExternalSyntheticLambda0
            @Override // com.cccis.framework.ui.android.InputFilters.Delegate
            public final CharSequence getReplacementText(CharSequence charSequence) {
                return ManualVinView._init_$lambda$0(charSequence);
            }
        }), new InputFilter.LengthFilter(17)});
        TextInputEditText manualVinText = vinScanManualVinViewBindingInflate.manualVinText;
        Intrinsics.checkNotNullExpressionValue(manualVinText, "manualVinText");
        clearableEditTextController.setupClearableEditTextWithFocusListener(manualVinText);
    }

    public /* synthetic */ ManualVinView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final TextInputEditText getEditText() {
        TextInputEditText manualVinText = this.binding.manualVinText;
        Intrinsics.checkNotNullExpressionValue(manualVinText, "manualVinText");
        return manualVinText;
    }

    public final TextView getCountTextView() {
        TextView countTextView = this.binding.countTextView;
        Intrinsics.checkNotNullExpressionValue(countTextView, "countTextView");
        return countTextView;
    }

    public final ClearableEditTextController getClearableEditTextController() {
        return this.clearableEditTextController;
    }

    static final CharSequence _init_$lambda$0(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
        if (StringsKt.equals(charSequence.toString(), "I", true)) {
            return "1";
        }
        return StringsKt.equals(charSequence.toString(), "O", true) ? "0" : "";
    }
}
