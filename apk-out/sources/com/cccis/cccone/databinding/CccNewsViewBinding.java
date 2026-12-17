package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class CccNewsViewBinding implements ViewBinding {
    public final TextView cccNewsText;
    public final TextView cccNewsTitle;
    public final LinearLayout cccNewsView;
    public final View materialCardDivider;
    private final CardView rootView;

    private CccNewsViewBinding(CardView cardView, TextView textView, TextView textView2, LinearLayout linearLayout, View view) {
        this.rootView = cardView;
        this.cccNewsText = textView;
        this.cccNewsTitle = textView2;
        this.cccNewsView = linearLayout;
        this.materialCardDivider = view;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static CccNewsViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CccNewsViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ccc_news_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static CccNewsViewBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.ccc_news_text;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.ccc_news_title;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.ccc_news_view;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.material_card_divider))) != null) {
                    return new CccNewsViewBinding((CardView) view, textView, textView2, linearLayout, viewFindChildViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
