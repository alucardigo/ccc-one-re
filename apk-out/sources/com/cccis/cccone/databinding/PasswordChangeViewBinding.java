package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;
import com.cccis.framework.ui.MaterialTextLayout;
import com.google.android.material.textfield.TextInputEditText;

/* JADX INFO: loaded from: classes6.dex */
public final class PasswordChangeViewBinding implements ViewBinding {
    public final Button btnFormatError;
    public final LinearLayout content;
    public final TextInputEditText etConfirmPassword;
    public final TextInputEditText etPassword;
    public final MaterialTextLayout mtlConfirm;
    public final MaterialTextLayout mtlPassword;
    private final LinearLayout rootView;

    private PasswordChangeViewBinding(LinearLayout linearLayout, Button button, LinearLayout linearLayout2, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, MaterialTextLayout materialTextLayout, MaterialTextLayout materialTextLayout2) {
        this.rootView = linearLayout;
        this.btnFormatError = button;
        this.content = linearLayout2;
        this.etConfirmPassword = textInputEditText;
        this.etPassword = textInputEditText2;
        this.mtlConfirm = materialTextLayout;
        this.mtlPassword = materialTextLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static PasswordChangeViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PasswordChangeViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.password_change_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static PasswordChangeViewBinding bind(View view) {
        int i = R.id.btn_format_error;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i = R.id.et_confirm_password;
            TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(view, i);
            if (textInputEditText != null) {
                i = R.id.et_password;
                TextInputEditText textInputEditText2 = (TextInputEditText) ViewBindings.findChildViewById(view, i);
                if (textInputEditText2 != null) {
                    i = R.id.mtl_confirm;
                    MaterialTextLayout materialTextLayout = (MaterialTextLayout) ViewBindings.findChildViewById(view, i);
                    if (materialTextLayout != null) {
                        i = R.id.mtl_password;
                        MaterialTextLayout materialTextLayout2 = (MaterialTextLayout) ViewBindings.findChildViewById(view, i);
                        if (materialTextLayout2 != null) {
                            return new PasswordChangeViewBinding(linearLayout, button, linearLayout, textInputEditText, textInputEditText2, materialTextLayout, materialTextLayout2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
