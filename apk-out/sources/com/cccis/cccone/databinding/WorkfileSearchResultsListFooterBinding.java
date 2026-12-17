package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkfileSearchResultsListFooterBinding implements ViewBinding {
    public final LinearLayout materialCardContent;
    public final CardView resultsCardHeader;
    private final CardView rootView;
    public final View spacer;

    private WorkfileSearchResultsListFooterBinding(CardView cardView, LinearLayout linearLayout, CardView cardView2, View view) {
        this.rootView = cardView;
        this.materialCardContent = linearLayout;
        this.resultsCardHeader = cardView2;
        this.spacer = view;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static WorkfileSearchResultsListFooterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WorkfileSearchResultsListFooterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.workfile_search_results_list_footer, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static WorkfileSearchResultsListFooterBinding bind(View view) {
        int i = R.id.material_card_content;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            CardView cardView = (CardView) view;
            int i2 = R.id.spacer;
            View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
            if (viewFindChildViewById != null) {
                return new WorkfileSearchResultsListFooterBinding(cardView, linearLayout, cardView, viewFindChildViewById);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
