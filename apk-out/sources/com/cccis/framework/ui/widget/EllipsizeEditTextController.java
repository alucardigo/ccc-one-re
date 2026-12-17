package com.cccis.framework.ui.widget;

import android.app.Activity;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.cccis.framework.core.android.tools.KeyboardUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EllipsizeEditTextController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\"#B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u001e\u001a\u00020\u001fJ\u0006\u0010 \u001a\u00020\u001fJ\u0006\u0010!\u001a\u00020\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0010\u001a\u00060\u0011R\u00020\u0000¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0014\u001a\u00060\u0015R\u00020\u0000¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006$"}, d2 = {"Lcom/cccis/framework/ui/widget/EllipsizeEditTextController;", "", "editText", "Landroid/widget/EditText;", "textView", "Landroid/widget/TextView;", "activity", "Landroid/app/Activity;", "<init>", "(Landroid/widget/EditText;Landroid/widget/TextView;Landroid/app/Activity;)V", "getEditText", "()Landroid/widget/EditText;", "getTextView", "()Landroid/widget/TextView;", "getActivity", "()Landroid/app/Activity;", "editTextFocusListener", "Lcom/cccis/framework/ui/widget/EllipsizeEditTextController$EditTextFocusListener;", "getEditTextFocusListener", "()Lcom/cccis/framework/ui/widget/EllipsizeEditTextController$EditTextFocusListener;", "textViewClickListener", "Lcom/cccis/framework/ui/widget/EllipsizeEditTextController$TextViewClickListener;", "getTextViewClickListener", "()Lcom/cccis/framework/ui/widget/EllipsizeEditTextController$TextViewClickListener;", "disabled", "", "getDisabled", "()Z", "setDisabled", "(Z)V", "configureForViewing", "", "moveCursorToEnd", "configureForEditing", "EditTextFocusListener", "TextViewClickListener", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EllipsizeEditTextController {
    private final Activity activity;
    private boolean disabled;
    private final EditText editText;
    private final EditTextFocusListener editTextFocusListener;
    private final TextView textView;
    private final TextViewClickListener textViewClickListener;

    public EllipsizeEditTextController(EditText editText, TextView textView, Activity activity) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.editText = editText;
        this.textView = textView;
        this.activity = activity;
        this.editTextFocusListener = new EditTextFocusListener();
        this.textViewClickListener = new TextViewClickListener();
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final EditText getEditText() {
        return this.editText;
    }

    public final TextView getTextView() {
        return this.textView;
    }

    /* JADX INFO: compiled from: EllipsizeEditTextController.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/cccis/framework/ui/widget/EllipsizeEditTextController$EditTextFocusListener;", "Landroid/view/View$OnFocusChangeListener;", "<init>", "(Lcom/cccis/framework/ui/widget/EllipsizeEditTextController;)V", "onFocusChange", "", "v", "Landroid/view/View;", "hasFocus", "", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class EditTextFocusListener implements View.OnFocusChangeListener {
        public EditTextFocusListener() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View v, boolean hasFocus) {
            EditText editText;
            if (EllipsizeEditTextController.this.getDisabled() || (editText = (EditText) v) == null) {
                return;
            }
            EllipsizeEditTextController ellipsizeEditTextController = EllipsizeEditTextController.this;
            if (editText.isFocused()) {
                ellipsizeEditTextController.configureForEditing();
            } else {
                ellipsizeEditTextController.configureForViewing();
            }
        }
    }

    /* JADX INFO: compiled from: EllipsizeEditTextController.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/cccis/framework/ui/widget/EllipsizeEditTextController$TextViewClickListener;", "Landroid/view/View$OnClickListener;", "<init>", "(Lcom/cccis/framework/ui/widget/EllipsizeEditTextController;)V", "onClick", "", "v", "Landroid/view/View;", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class TextViewClickListener implements View.OnClickListener {
        public TextViewClickListener() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (EllipsizeEditTextController.this.getDisabled()) {
                return;
            }
            EllipsizeEditTextController.this.configureForEditing();
        }
    }

    public final EditTextFocusListener getEditTextFocusListener() {
        return this.editTextFocusListener;
    }

    public final TextViewClickListener getTextViewClickListener() {
        return this.textViewClickListener;
    }

    public final boolean getDisabled() {
        return this.disabled;
    }

    public final void setDisabled(boolean z) {
        this.disabled = z;
    }

    public final void configureForViewing() {
        EllipsizeEditTextControllerKt.hide(this.editText);
        EllipsizeEditTextControllerKt.show(this.textView);
    }

    public final void moveCursorToEnd() {
        EditText editText = this.editText;
        editText.setSelection(editText.getText().length());
    }

    public final void configureForEditing() {
        Editable text = this.editText.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (StringsKt.isBlank(text)) {
            this.editText.setText((CharSequence) null);
        }
        moveCursorToEnd();
        EllipsizeEditTextControllerKt.hide(this.textView);
        EllipsizeEditTextControllerKt.show(this.editText);
        this.editText.requestFocus();
        KeyboardUtil.show(this.activity, this.editText);
    }
}
