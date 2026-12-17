package com.cccis.framework.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.framework.ui.ActionBarDrawerToggleButton;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.widget.CCCImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class ActionbarViewBinding implements ViewBinding {
    public final ActionBarDrawerToggleButton actionBarToggleBtn;
    public final CCCImageView actionbarClear;
    public final LinearLayout dummyFocusTaker;
    public final EditText homeActionBarSearch;
    private final CardView rootView;

    private ActionbarViewBinding(CardView cardView, ActionBarDrawerToggleButton actionBarDrawerToggleButton, CCCImageView cCCImageView, LinearLayout linearLayout, EditText editText) {
        this.rootView = cardView;
        this.actionBarToggleBtn = actionBarDrawerToggleButton;
        this.actionbarClear = cCCImageView;
        this.dummyFocusTaker = linearLayout;
        this.homeActionBarSearch = editText;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static ActionbarViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActionbarViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.actionbar_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActionbarViewBinding bind(View view) {
        int i = R.id.action_bar_toggle_btn;
        ActionBarDrawerToggleButton actionBarDrawerToggleButton = (ActionBarDrawerToggleButton) ViewBindings.findChildViewById(view, i);
        if (actionBarDrawerToggleButton != null) {
            i = R.id.actionbar_clear;
            CCCImageView cCCImageView = (CCCImageView) ViewBindings.findChildViewById(view, i);
            if (cCCImageView != null) {
                i = R.id.dummyFocusTaker;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    i = R.id.home_action_bar_search;
                    EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
                    if (editText != null) {
                        return new ActionbarViewBinding((CardView) view, actionBarDrawerToggleButton, cCCImageView, linearLayout, editText);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
