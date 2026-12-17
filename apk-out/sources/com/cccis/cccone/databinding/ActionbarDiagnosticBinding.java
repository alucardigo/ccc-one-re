package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;
import com.cccis.framework.ui.widget.CCCImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class ActionbarDiagnosticBinding implements ViewBinding {
    public final ConstraintLayout actionbarDiagnostic;
    public final TextView diagnosticSubtitle;
    public final TextView diagnosticTitle;
    public final FrameLayout imageContainer;
    private final ConstraintLayout rootView;
    public final CCCImageView sideMenuBtn;

    private ActionbarDiagnosticBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, FrameLayout frameLayout, CCCImageView cCCImageView) {
        this.rootView = constraintLayout;
        this.actionbarDiagnostic = constraintLayout2;
        this.diagnosticSubtitle = textView;
        this.diagnosticTitle = textView2;
        this.imageContainer = frameLayout;
        this.sideMenuBtn = cCCImageView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActionbarDiagnosticBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActionbarDiagnosticBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.actionbar_diagnostic, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActionbarDiagnosticBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.diagnostic_subtitle;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.diagnostic_title;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.image_container;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                if (frameLayout != null) {
                    i = R.id.sideMenuBtn;
                    CCCImageView cCCImageView = (CCCImageView) ViewBindings.findChildViewById(view, i);
                    if (cCCImageView != null) {
                        return new ActionbarDiagnosticBinding(constraintLayout, constraintLayout, textView, textView2, frameLayout, cCCImageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
