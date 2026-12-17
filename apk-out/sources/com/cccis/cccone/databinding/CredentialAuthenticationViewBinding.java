package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class CredentialAuthenticationViewBinding implements ViewBinding {
    public final Button btnLogin;
    public final ConstraintLayout constraintLayout;
    public final View ghostInputPane;
    public final TextView hint;
    public final ImageView imageView;
    public final LinearLayout loginButtonContainer;
    private final FrameLayout rootView;
    public final ScrollView scrollView;
    public final EditText txtPassword;
    public final EditText txtUsername;

    private CredentialAuthenticationViewBinding(FrameLayout frameLayout, Button button, ConstraintLayout constraintLayout, View view, TextView textView, ImageView imageView, LinearLayout linearLayout, ScrollView scrollView, EditText editText, EditText editText2) {
        this.rootView = frameLayout;
        this.btnLogin = button;
        this.constraintLayout = constraintLayout;
        this.ghostInputPane = view;
        this.hint = textView;
        this.imageView = imageView;
        this.loginButtonContainer = linearLayout;
        this.scrollView = scrollView;
        this.txtPassword = editText;
        this.txtUsername = editText2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static CredentialAuthenticationViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CredentialAuthenticationViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.credential_authentication_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static CredentialAuthenticationViewBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.btnLogin;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.constraintLayout;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.ghostInputPane))) != null) {
                i = R.id.hint;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.imageView;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        i = R.id.loginButtonContainer;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout != null) {
                            i = R.id.scrollView;
                            ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i);
                            if (scrollView != null) {
                                i = R.id.txtPassword;
                                EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
                                if (editText != null) {
                                    i = R.id.txtUsername;
                                    EditText editText2 = (EditText) ViewBindings.findChildViewById(view, i);
                                    if (editText2 != null) {
                                        return new CredentialAuthenticationViewBinding((FrameLayout) view, button, constraintLayout, viewFindChildViewById, textView, imageView, linearLayout, scrollView, editText, editText2);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
