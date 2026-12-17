package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;
import com.cccis.framework.ui.AdjustableListView;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkfileSearchResultListViewBinding implements ViewBinding {
    public final AdjustableListView listView;
    private final LinearLayout rootView;
    public final TextView textView;

    private WorkfileSearchResultListViewBinding(LinearLayout linearLayout, AdjustableListView adjustableListView, TextView textView) {
        this.rootView = linearLayout;
        this.listView = adjustableListView;
        this.textView = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static WorkfileSearchResultListViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WorkfileSearchResultListViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.workfile_search_result_list_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static WorkfileSearchResultListViewBinding bind(View view) {
        int i = R.id.listView;
        AdjustableListView adjustableListView = (AdjustableListView) ViewBindings.findChildViewById(view, i);
        if (adjustableListView != null) {
            i = R.id.textView;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                return new WorkfileSearchResultListViewBinding((LinearLayout) view, adjustableListView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
