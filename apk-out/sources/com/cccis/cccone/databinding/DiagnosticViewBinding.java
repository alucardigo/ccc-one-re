package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class DiagnosticViewBinding implements ViewBinding {
    public final FrameLayout contentDiagnostic;
    public final ActionbarDiagnosticBinding diagnosticActionbarView;
    private final ConstraintLayout rootView;
    public final SwipeRefreshLayout srlDiagnosticReport;

    private DiagnosticViewBinding(ConstraintLayout constraintLayout, FrameLayout frameLayout, ActionbarDiagnosticBinding actionbarDiagnosticBinding, SwipeRefreshLayout swipeRefreshLayout) {
        this.rootView = constraintLayout;
        this.contentDiagnostic = frameLayout;
        this.diagnosticActionbarView = actionbarDiagnosticBinding;
        this.srlDiagnosticReport = swipeRefreshLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static DiagnosticViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DiagnosticViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.diagnostic_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DiagnosticViewBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.content_diagnostic;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
        if (frameLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.diagnosticActionbarView))) != null) {
            ActionbarDiagnosticBinding actionbarDiagnosticBindingBind = ActionbarDiagnosticBinding.bind(viewFindChildViewById);
            int i2 = R.id.srl_diagnostic_report;
            SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) ViewBindings.findChildViewById(view, i2);
            if (swipeRefreshLayout != null) {
                return new DiagnosticViewBinding((ConstraintLayout) view, frameLayout, actionbarDiagnosticBindingBind, swipeRefreshLayout);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
