package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkfileSearchCreateWorkfileViewBinding implements ViewBinding {
    public final Button createWorkfileButton;
    private final FrameLayout rootView;

    private WorkfileSearchCreateWorkfileViewBinding(FrameLayout frameLayout, Button button) {
        this.rootView = frameLayout;
        this.createWorkfileButton = button;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static WorkfileSearchCreateWorkfileViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WorkfileSearchCreateWorkfileViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.workfile_search_create_workfile_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static WorkfileSearchCreateWorkfileViewBinding bind(View view) {
        int i = R.id.createWorkfileButton;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            return new WorkfileSearchCreateWorkfileViewBinding((FrameLayout) view, button);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
