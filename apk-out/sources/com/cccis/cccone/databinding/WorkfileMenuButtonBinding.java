package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkfileMenuButtonBinding implements ViewBinding {
    public final TextView buttonText;
    private final TextView rootView;

    private WorkfileMenuButtonBinding(TextView textView, TextView textView2) {
        this.rootView = textView;
        this.buttonText = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public TextView getRoot() {
        return this.rootView;
    }

    public static WorkfileMenuButtonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WorkfileMenuButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.workfile_menu_button, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static WorkfileMenuButtonBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new WorkfileMenuButtonBinding(textView, textView);
    }
}
