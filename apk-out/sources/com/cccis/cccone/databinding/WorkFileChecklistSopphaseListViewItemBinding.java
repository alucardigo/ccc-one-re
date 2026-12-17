package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkFileChecklistSopphaseListViewItemBinding implements ViewBinding {
    public final View divider;
    public final FrameLayout dropShadow;
    public final TextView filteredCountLabel;
    public final FrameLayout groupContainer;
    public final ImageView groupHandle;
    public final TextView nameLabel;
    private final FrameLayout rootView;

    private WorkFileChecklistSopphaseListViewItemBinding(FrameLayout frameLayout, View view, FrameLayout frameLayout2, TextView textView, FrameLayout frameLayout3, ImageView imageView, TextView textView2) {
        this.rootView = frameLayout;
        this.divider = view;
        this.dropShadow = frameLayout2;
        this.filteredCountLabel = textView;
        this.groupContainer = frameLayout3;
        this.groupHandle = imageView;
        this.nameLabel = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static WorkFileChecklistSopphaseListViewItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WorkFileChecklistSopphaseListViewItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.work_file_checklist_sopphase_list_view_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static WorkFileChecklistSopphaseListViewItemBinding bind(View view) {
        int i = R.id.divider;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById != null) {
            i = R.id.dropShadow;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout != null) {
                i = R.id.filteredCountLabel;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    FrameLayout frameLayout2 = (FrameLayout) view;
                    i = R.id.group_handle;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        i = R.id.name_label;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            return new WorkFileChecklistSopphaseListViewItemBinding(frameLayout2, viewFindChildViewById, frameLayout, textView, frameLayout2, imageView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
