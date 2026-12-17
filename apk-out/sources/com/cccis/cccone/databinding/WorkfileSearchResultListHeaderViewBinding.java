package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkfileSearchResultListHeaderViewBinding implements ViewBinding {
    public final View divider;
    public final CardView resultsCardHeader;
    private final CardView rootView;
    public final TextView textView;

    private WorkfileSearchResultListHeaderViewBinding(CardView cardView, View view, CardView cardView2, TextView textView) {
        this.rootView = cardView;
        this.divider = view;
        this.resultsCardHeader = cardView2;
        this.textView = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static WorkfileSearchResultListHeaderViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WorkfileSearchResultListHeaderViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.workfile_search_result_list_header_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static WorkfileSearchResultListHeaderViewBinding bind(View view) {
        int i = R.id.divider;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById != null) {
            CardView cardView = (CardView) view;
            int i2 = R.id.textView;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView != null) {
                return new WorkfileSearchResultListHeaderViewBinding(cardView, viewFindChildViewById, cardView, textView);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
