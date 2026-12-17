package com.cccis.framework.ui;

import android.content.Context;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.widget.EditText;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NumericTextInputEditText.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010 \u001a\u00020\u0012H\u0016J\b\u0010#\u001a\u00020\bH\u0016J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\bH\u0016R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u001dX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016¨\u0006'"}, d2 = {"Lcom/cccis/framework/ui/NumericTextInputEditText;", "Lcom/cccis/framework/ui/MaterialTextEdit;", "Lcom/cccis/framework/ui/TraitNumericEditText;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "maxDigits", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "selfRef", "Ljava/lang/ref/WeakReference;", "Landroid/widget/EditText;", "getSelfRef", "()Ljava/lang/ref/WeakReference;", "previousText", "", "getPreviousText", "()Ljava/lang/String;", "setPreviousText", "(Ljava/lang/String;)V", "listeners", "", "Lcom/cccis/framework/ui/NumericValueWatcher;", "getListeners", "()Ljava/util/List;", "textWatcher", "Landroid/text/TextWatcher;", "getTextWatcher", "()Landroid/text/TextWatcher;", "numberFormat", "getNumberFormat", "setNumberFormat", "getMaxDigitsLength", "setMaxDigitsLength", "", "length", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NumericTextInputEditText extends MaterialTextEdit implements TraitNumericEditText {
    private final List<NumericValueWatcher> listeners;
    private int maxDigits;
    private String numberFormat;
    private String previousText;
    private final WeakReference<EditText> selfRef;
    private final TextWatcher textWatcher;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NumericTextInputEditText(Context ctx) {
        this(ctx, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NumericTextInputEditText(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NumericTextInputEditText(Context ctx, AttributeSet attributeSet, int i) {
        this(ctx, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NumericTextInputEditText(Context ctx, AttributeSet attributeSet, int i, int i2) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.maxDigits = i2;
        this.selfRef = new WeakReference<>(this);
        this.previousText = "";
        this.listeners = new ArrayList();
        this.textWatcher = createTextWatcher();
        this.numberFormat = defaultNumberFormat();
        traitInit();
    }

    public /* synthetic */ NumericTextInputEditText(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? Integer.MAX_VALUE : i2);
    }

    @Override // com.cccis.framework.ui.TraitNumericEditText
    public /* bridge */ boolean addNumericValueChangedListener(NumericValueWatcher numericValueWatcher) {
        return super.addNumericValueChangedListener(numericValueWatcher);
    }

    @Override // com.cccis.framework.ui.TraitNumericEditText
    public /* bridge */ void clear() {
        super.clear();
    }

    @Override // com.cccis.framework.ui.TraitNumericEditText
    public /* bridge */ TextWatcher createTextWatcher() {
        return super.createTextWatcher();
    }

    @Override // com.cccis.framework.ui.TraitNumericEditText
    public /* bridge */ String defaultNumberFormat() {
        return super.defaultNumberFormat();
    }

    @Override // com.cccis.framework.ui.TraitNumericEditText
    public /* bridge */ String format(String str) {
        return super.format(str);
    }

    @Override // com.cccis.framework.ui.TraitNumericEditText
    public /* bridge */ Number getNumericValue() {
        return super.getNumericValue();
    }

    @Override // com.cccis.framework.ui.TraitNumericEditText
    public /* bridge */ EditText getSelf() {
        return super.getSelf();
    }

    @Override // com.cccis.framework.ui.TraitNumericEditText
    public /* bridge */ int numDigits(String str) {
        return super.numDigits(str);
    }

    @Override // com.cccis.framework.ui.TraitNumericEditText
    public /* bridge */ void removeAllNumericValueChangedListeners() {
        super.removeAllNumericValueChangedListeners();
    }

    @Override // com.cccis.framework.ui.TraitNumericEditText
    public /* bridge */ void setTextInternal(String str) {
        super.setTextInternal(str);
    }

    @Override // com.cccis.framework.ui.TraitNumericEditText
    public /* bridge */ void traitInit() {
        super.traitInit();
    }

    @Override // com.cccis.framework.ui.TraitNumericEditText
    public WeakReference<EditText> getSelfRef() {
        return this.selfRef;
    }

    @Override // com.cccis.framework.ui.TraitNumericEditText
    public String getPreviousText() {
        return this.previousText;
    }

    @Override // com.cccis.framework.ui.TraitNumericEditText
    public void setPreviousText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.previousText = str;
    }

    @Override // com.cccis.framework.ui.TraitNumericEditText
    public List<NumericValueWatcher> getListeners() {
        return this.listeners;
    }

    @Override // com.cccis.framework.ui.TraitNumericEditText
    public TextWatcher getTextWatcher() {
        return this.textWatcher;
    }

    public final String getNumberFormat() {
        return this.numberFormat;
    }

    public final void setNumberFormat(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.numberFormat = str;
    }

    @Override // com.cccis.framework.ui.TraitNumericEditText
    public String numberFormat() {
        return this.numberFormat;
    }

    @Override // com.cccis.framework.ui.TraitNumericEditText
    /* JADX INFO: renamed from: getMaxDigitsLength, reason: from getter */
    public int getMaxDigits() {
        return this.maxDigits;
    }

    @Override // com.cccis.framework.ui.TraitNumericEditText
    public void setMaxDigitsLength(int length) {
        this.maxDigits = length;
    }
}
