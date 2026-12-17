package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;
import com.xenione.libs.swipemaker.SwipeLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkFileChecklistSopitemLeftListViewItemBinding implements ViewBinding {
    public final Button action;
    public final RelativeLayout backgroundView;
    public final View divider;
    public final FrameLayout dropShadow;
    public final SwipeLayout foregroundView;
    public final FrameLayout frame;
    public final ImageView isMandatoryImageview;
    public final LinearLayout modifiedByInfoContainer;
    public final TextView modifiedByLabel;
    public final TextView nameLabel;
    private final FrameLayout rootView;
    public final View statusIndicatorView;
    public final LinearLayout textContainer;

    private WorkFileChecklistSopitemLeftListViewItemBinding(FrameLayout frameLayout, Button button, RelativeLayout relativeLayout, View view, FrameLayout frameLayout2, SwipeLayout swipeLayout, FrameLayout frameLayout3, ImageView imageView, LinearLayout linearLayout, TextView textView, TextView textView2, View view2, LinearLayout linearLayout2) {
        this.rootView = frameLayout;
        this.action = button;
        this.backgroundView = relativeLayout;
        this.divider = view;
        this.dropShadow = frameLayout2;
        this.foregroundView = swipeLayout;
        this.frame = frameLayout3;
        this.isMandatoryImageview = imageView;
        this.modifiedByInfoContainer = linearLayout;
        this.modifiedByLabel = textView;
        this.nameLabel = textView2;
        this.statusIndicatorView = view2;
        this.textContainer = linearLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static WorkFileChecklistSopitemLeftListViewItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WorkFileChecklistSopitemLeftListViewItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.work_file_checklist_sopitem_left_list_view_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static WorkFileChecklistSopitemLeftListViewItemBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.action;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.backgroundView;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
            if (relativeLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.divider))) != null) {
                i = R.id.dropShadow;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                if (frameLayout != null) {
                    i = R.id.foregroundView;
                    SwipeLayout swipeLayout = (SwipeLayout) ViewBindings.findChildViewById(view, i);
                    if (swipeLayout != null) {
                        i = R.id.frame;
                        FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                        if (frameLayout2 != null) {
                            i = R.id.isMandatory_imageview;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView != null) {
                                i = R.id.modified_by_info_container;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout != null) {
                                    i = R.id.modified_by_label;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView != null) {
                                        i = R.id.name_label;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView2 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.status_indicator_view))) != null) {
                                            i = R.id.text_container;
                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                            if (linearLayout2 != null) {
                                                return new WorkFileChecklistSopitemLeftListViewItemBinding((FrameLayout) view, button, relativeLayout, viewFindChildViewById, frameLayout, swipeLayout, frameLayout2, imageView, linearLayout, textView, textView2, viewFindChildViewById2, linearLayout2);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
