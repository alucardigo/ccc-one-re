package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;
import com.cccis.framework.ui.AdjustableListView;

/* JADX INFO: loaded from: classes6.dex */
public final class WhatsNewBinding implements ViewBinding {
    public final AdjustableListView listView;
    public final View materialCardDivider;
    private final FrameLayout rootView;
    public final TextView whatsNewTitle;
    public final LinearLayout whatsNewView;

    private WhatsNewBinding(FrameLayout frameLayout, AdjustableListView adjustableListView, View view, TextView textView, LinearLayout linearLayout) {
        this.rootView = frameLayout;
        this.listView = adjustableListView;
        this.materialCardDivider = view;
        this.whatsNewTitle = textView;
        this.whatsNewView = linearLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static WhatsNewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WhatsNewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.whats_new, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static WhatsNewBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.listView;
        AdjustableListView adjustableListView = (AdjustableListView) ViewBindings.findChildViewById(view, i);
        if (adjustableListView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.material_card_divider))) != null) {
            i = R.id.whats_new_title;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.whats_new_view;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    return new WhatsNewBinding((FrameLayout) view, adjustableListView, viewFindChildViewById, textView, linearLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
