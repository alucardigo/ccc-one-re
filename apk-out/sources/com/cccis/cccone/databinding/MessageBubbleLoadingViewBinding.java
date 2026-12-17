package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class MessageBubbleLoadingViewBinding implements ViewBinding {
    public final View circle1;
    public final View circle2;
    public final View circle3;
    public final LinearLayout dotsContainer;
    public final FrameLayout frame;
    private final FrameLayout rootView;

    private MessageBubbleLoadingViewBinding(FrameLayout frameLayout, View view, View view2, View view3, LinearLayout linearLayout, FrameLayout frameLayout2) {
        this.rootView = frameLayout;
        this.circle1 = view;
        this.circle2 = view2;
        this.circle3 = view3;
        this.dotsContainer = linearLayout;
        this.frame = frameLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static MessageBubbleLoadingViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MessageBubbleLoadingViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.message_bubble_loading_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static MessageBubbleLoadingViewBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.circle1;
        View viewFindChildViewById3 = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById3 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.circle2))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.circle3))) != null) {
            i = R.id.dotsContainer;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                FrameLayout frameLayout = (FrameLayout) view;
                return new MessageBubbleLoadingViewBinding(frameLayout, viewFindChildViewById3, viewFindChildViewById, viewFindChildViewById2, linearLayout, frameLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
