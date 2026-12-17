package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ToolbarTaskBinding implements ViewBinding {
    private final Toolbar rootView;
    public final TextView tbTitle;
    public final TextView tbWfNumber;
    public final Toolbar toolbar;

    private ToolbarTaskBinding(Toolbar toolbar, TextView textView, TextView textView2, Toolbar toolbar2) {
        this.rootView = toolbar;
        this.tbTitle = textView;
        this.tbWfNumber = textView2;
        this.toolbar = toolbar2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public Toolbar getRoot() {
        return this.rootView;
    }

    public static ToolbarTaskBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ToolbarTaskBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.toolbar_task, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ToolbarTaskBinding bind(View view) {
        int i = R.id.tb_title;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.tb_wf_number;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                Toolbar toolbar = (Toolbar) view;
                return new ToolbarTaskBinding(toolbar, textView, textView2, toolbar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
