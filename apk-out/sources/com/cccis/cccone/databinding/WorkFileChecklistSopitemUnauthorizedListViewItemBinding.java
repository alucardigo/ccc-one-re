package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkFileChecklistSopitemUnauthorizedListViewItemBinding implements ViewBinding {
    public final View dividerView;
    public final FrameLayout dropShadowView;
    public final ImageView isLockedImageView;
    public final LinearLayout modifiedByInfoContainer;
    public final TextView nameLabel;
    private final FrameLayout rootView;
    public final View statusIndicatorView;
    public final TextView unauthorizedReasonTextView;

    private WorkFileChecklistSopitemUnauthorizedListViewItemBinding(FrameLayout frameLayout, View view, FrameLayout frameLayout2, ImageView imageView, LinearLayout linearLayout, TextView textView, View view2, TextView textView2) {
        this.rootView = frameLayout;
        this.dividerView = view;
        this.dropShadowView = frameLayout2;
        this.isLockedImageView = imageView;
        this.modifiedByInfoContainer = linearLayout;
        this.nameLabel = textView;
        this.statusIndicatorView = view2;
        this.unauthorizedReasonTextView = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static WorkFileChecklistSopitemUnauthorizedListViewItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WorkFileChecklistSopitemUnauthorizedListViewItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.work_file_checklist_sopitem_unauthorized_list_view_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static WorkFileChecklistSopitemUnauthorizedListViewItemBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.dividerView;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById2 != null) {
            i = R.id.dropShadowView;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout != null) {
                i = R.id.isLockedImageView;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.modifiedByInfoContainer;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        i = R.id.nameLabel;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.statusIndicatorView))) != null) {
                            i = R.id.unauthorizedReasonTextView;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                return new WorkFileChecklistSopitemUnauthorizedListViewItemBinding((FrameLayout) view, viewFindChildViewById2, frameLayout, imageView, linearLayout, textView, viewFindChildViewById, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
