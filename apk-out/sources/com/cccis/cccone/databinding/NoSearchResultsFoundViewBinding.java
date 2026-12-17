package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class NoSearchResultsFoundViewBinding implements ViewBinding {
    public final WorkfileSearchCreateWorkfileViewBinding createWorkfileButtonLayout;
    private final LinearLayout rootView;

    private NoSearchResultsFoundViewBinding(LinearLayout linearLayout, WorkfileSearchCreateWorkfileViewBinding workfileSearchCreateWorkfileViewBinding) {
        this.rootView = linearLayout;
        this.createWorkfileButtonLayout = workfileSearchCreateWorkfileViewBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static NoSearchResultsFoundViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NoSearchResultsFoundViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.no_search_results_found_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static NoSearchResultsFoundViewBinding bind(View view) {
        int i = R.id.createWorkfileButtonLayout;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById != null) {
            return new NoSearchResultsFoundViewBinding((LinearLayout) view, WorkfileSearchCreateWorkfileViewBinding.bind(viewFindChildViewById));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
