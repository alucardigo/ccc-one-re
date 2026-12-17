package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.gridlayout.widget.GridLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;
import com.cccis.cccone.views.authentication.pinCode.PasscodeDisplayView;

/* JADX INFO: loaded from: classes6.dex */
public final class PinLoginViewBinding implements ViewBinding {
    public final ImageButton biometricPinButton;
    public final ImageButton btnDelete;
    public final RelativeLayout girdRelativeLayout;
    public final GridLayout gridlayout;
    public final ImageView imageView;
    public final TextView lblPasscodeTitle;
    public final PasscodeDisplayView passcodeDisplay;
    public final FrameLayout pinLoginRoot;
    public final LinearLayout pinTopLinearLayout;
    public final Button resetButton;
    private final FrameLayout rootView;

    private PinLoginViewBinding(FrameLayout frameLayout, ImageButton imageButton, ImageButton imageButton2, RelativeLayout relativeLayout, GridLayout gridLayout, ImageView imageView, TextView textView, PasscodeDisplayView passcodeDisplayView, FrameLayout frameLayout2, LinearLayout linearLayout, Button button) {
        this.rootView = frameLayout;
        this.biometricPinButton = imageButton;
        this.btnDelete = imageButton2;
        this.girdRelativeLayout = relativeLayout;
        this.gridlayout = gridLayout;
        this.imageView = imageView;
        this.lblPasscodeTitle = textView;
        this.passcodeDisplay = passcodeDisplayView;
        this.pinLoginRoot = frameLayout2;
        this.pinTopLinearLayout = linearLayout;
        this.resetButton = button;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static PinLoginViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PinLoginViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pin_login_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static PinLoginViewBinding bind(View view) {
        int i = R.id.biometric_pin_button;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.btnDelete;
            ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton2 != null) {
                i = R.id.girdRelativeLayout;
                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                if (relativeLayout != null) {
                    i = R.id.gridlayout;
                    GridLayout gridLayout = (GridLayout) ViewBindings.findChildViewById(view, i);
                    if (gridLayout != null) {
                        i = R.id.imageView;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView != null) {
                            i = R.id.lblPasscodeTitle;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null) {
                                i = R.id.passcodeDisplay;
                                PasscodeDisplayView passcodeDisplayView = (PasscodeDisplayView) ViewBindings.findChildViewById(view, i);
                                if (passcodeDisplayView != null) {
                                    FrameLayout frameLayout = (FrameLayout) view;
                                    i = R.id.pinTopLinearLayout;
                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout != null) {
                                        i = R.id.reset_button;
                                        Button button = (Button) ViewBindings.findChildViewById(view, i);
                                        if (button != null) {
                                            return new PinLoginViewBinding(frameLayout, imageButton, imageButton2, relativeLayout, gridLayout, imageView, textView, passcodeDisplayView, frameLayout, linearLayout, button);
                                        }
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
