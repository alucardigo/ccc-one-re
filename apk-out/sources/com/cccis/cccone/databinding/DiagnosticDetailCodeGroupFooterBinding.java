package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class DiagnosticDetailCodeGroupFooterBinding implements ViewBinding {
    public final View codeGroupDashed;
    public final RelativeLayout group;
    private final RelativeLayout rootView;

    private DiagnosticDetailCodeGroupFooterBinding(RelativeLayout relativeLayout, View view, RelativeLayout relativeLayout2) {
        this.rootView = relativeLayout;
        this.codeGroupDashed = view;
        this.group = relativeLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static DiagnosticDetailCodeGroupFooterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DiagnosticDetailCodeGroupFooterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.diagnostic_detail_code_group_footer, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DiagnosticDetailCodeGroupFooterBinding bind(View view) {
        int i = R.id.code_group_dashed;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById != null) {
            RelativeLayout relativeLayout = (RelativeLayout) view;
            return new DiagnosticDetailCodeGroupFooterBinding(relativeLayout, viewFindChildViewById, relativeLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
