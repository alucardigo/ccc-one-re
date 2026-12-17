package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkFileTaskListViewItemBinding implements ViewBinding {
    public final TextView assignedToTextView;
    public final View dividerView;
    public final ConstraintLayout dropShadowConstraintLayout;
    public final ImageView iconView;
    public final TextView nameLabel;
    private final FrameLayout rootView;
    public final View statusIndicatorView;

    private WorkFileTaskListViewItemBinding(FrameLayout frameLayout, TextView textView, View view, ConstraintLayout constraintLayout, ImageView imageView, TextView textView2, View view2) {
        this.rootView = frameLayout;
        this.assignedToTextView = textView;
        this.dividerView = view;
        this.dropShadowConstraintLayout = constraintLayout;
        this.iconView = imageView;
        this.nameLabel = textView2;
        this.statusIndicatorView = view2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static WorkFileTaskListViewItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WorkFileTaskListViewItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.work_file_task_list_view_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static WorkFileTaskListViewItemBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.assignedToTextView;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.dividerView))) != null) {
            i = R.id.dropShadowConstraintLayout;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null) {
                i = R.id.iconView;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.nameLabel;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.statusIndicatorView))) != null) {
                        return new WorkFileTaskListViewItemBinding((FrameLayout) view, textView, viewFindChildViewById, constraintLayout, imageView, textView2, viewFindChildViewById2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
