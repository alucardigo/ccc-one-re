package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;
import com.cccis.framework.ui.AdjustableListView;

/* JADX INFO: loaded from: classes6.dex */
public final class QuickSearchViewBinding implements ViewBinding {
    public final AdjustableListView listView;
    public final View materialCardDivider;
    public final ConstraintLayout quickSearchHeader;
    private final CardView rootView;
    public final TextView textView;

    private QuickSearchViewBinding(CardView cardView, AdjustableListView adjustableListView, View view, ConstraintLayout constraintLayout, TextView textView) {
        this.rootView = cardView;
        this.listView = adjustableListView;
        this.materialCardDivider = view;
        this.quickSearchHeader = constraintLayout;
        this.textView = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static QuickSearchViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static QuickSearchViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.quick_search_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static QuickSearchViewBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.listView;
        AdjustableListView adjustableListView = (AdjustableListView) ViewBindings.findChildViewById(view, i);
        if (adjustableListView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.material_card_divider))) != null) {
            i = R.id.quick_search_header;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null) {
                i = R.id.textView;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    return new QuickSearchViewBinding((CardView) view, adjustableListView, viewFindChildViewById, constraintLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
