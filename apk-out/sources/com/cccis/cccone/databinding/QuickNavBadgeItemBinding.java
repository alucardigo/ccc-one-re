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
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: loaded from: classes6.dex */
public final class QuickNavBadgeItemBinding implements ViewBinding {
    public final LinearLayout contentFrame;
    public final FloatingActionButton diagQnFab;
    public final TextView diagQnLabel;
    public final TextView itemBadge;
    private final FrameLayout rootView;

    private QuickNavBadgeItemBinding(FrameLayout frameLayout, LinearLayout linearLayout, FloatingActionButton floatingActionButton, TextView textView, TextView textView2) {
        this.rootView = frameLayout;
        this.contentFrame = linearLayout;
        this.diagQnFab = floatingActionButton;
        this.diagQnLabel = textView;
        this.itemBadge = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static QuickNavBadgeItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static QuickNavBadgeItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.quick_nav_badge_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static QuickNavBadgeItemBinding bind(View view) {
        int i = R.id.content_frame;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.diag_qn_fab;
            FloatingActionButton floatingActionButton = (FloatingActionButton) ViewBindings.findChildViewById(view, i);
            if (floatingActionButton != null) {
                i = R.id.diag_qn_label;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.item_badge;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        return new QuickNavBadgeItemBinding((FrameLayout) view, linearLayout, floatingActionButton, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
