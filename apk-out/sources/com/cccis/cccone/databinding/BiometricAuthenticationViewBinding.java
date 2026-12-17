package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class BiometricAuthenticationViewBinding implements ViewBinding {
    public final Button button1;
    public final Button button2;
    public final View divider;
    public final View divider2;
    public final LinearLayout enterPasswordContainerView;
    public final ImageView imageView;
    private final FrameLayout rootView;
    public final TextView textView;
    public final TextView textView2;

    private BiometricAuthenticationViewBinding(FrameLayout frameLayout, Button button, Button button2, View view, View view2, LinearLayout linearLayout, ImageView imageView, TextView textView, TextView textView2) {
        this.rootView = frameLayout;
        this.button1 = button;
        this.button2 = button2;
        this.divider = view;
        this.divider2 = view2;
        this.enterPasswordContainerView = linearLayout;
        this.imageView = imageView;
        this.textView = textView;
        this.textView2 = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static BiometricAuthenticationViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static BiometricAuthenticationViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.biometric_authentication_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static BiometricAuthenticationViewBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = android.R.id.button1;
        Button button = (Button) ViewBindings.findChildViewById(view, android.R.id.button1);
        if (button != null) {
            i = android.R.id.button2;
            Button button2 = (Button) ViewBindings.findChildViewById(view, android.R.id.button2);
            if (button2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.divider))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.divider2))) != null) {
                i = R.id.enterPasswordContainerView;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    i = R.id.imageView;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        i = R.id.textView;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.textView2;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                return new BiometricAuthenticationViewBinding((FrameLayout) view, button, button2, viewFindChildViewById, viewFindChildViewById2, linearLayout, imageView, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
