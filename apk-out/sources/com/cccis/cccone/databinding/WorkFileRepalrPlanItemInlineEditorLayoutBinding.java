package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkFileRepalrPlanItemInlineEditorLayoutBinding implements ViewBinding {
    public final Button button1;
    public final Button button2;
    public final Button button3;
    public final ProgressBar progressBar2;
    private final LinearLayout rootView;

    private WorkFileRepalrPlanItemInlineEditorLayoutBinding(LinearLayout linearLayout, Button button, Button button2, Button button3, ProgressBar progressBar) {
        this.rootView = linearLayout;
        this.button1 = button;
        this.button2 = button2;
        this.button3 = button3;
        this.progressBar2 = progressBar;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static WorkFileRepalrPlanItemInlineEditorLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WorkFileRepalrPlanItemInlineEditorLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.work_file_repalr_plan_item_inline_editor_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static WorkFileRepalrPlanItemInlineEditorLayoutBinding bind(View view) {
        int i = android.R.id.button1;
        Button button = (Button) ViewBindings.findChildViewById(view, android.R.id.button1);
        if (button != null) {
            i = android.R.id.button2;
            Button button2 = (Button) ViewBindings.findChildViewById(view, android.R.id.button2);
            if (button2 != null) {
                i = android.R.id.button3;
                Button button3 = (Button) ViewBindings.findChildViewById(view, android.R.id.button3);
                if (button3 != null) {
                    i = R.id.progressBar2;
                    ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
                    if (progressBar != null) {
                        return new WorkFileRepalrPlanItemInlineEditorLayoutBinding((LinearLayout) view, button, button2, button3, progressBar);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
