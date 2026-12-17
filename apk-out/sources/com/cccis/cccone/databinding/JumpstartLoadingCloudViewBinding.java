package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class JumpstartLoadingCloudViewBinding implements ViewBinding {
    public final View circle1View;
    public final View circle2View;
    public final View circle3View;
    public final FrameLayout cloudViewRoot;
    public final ImageView imageView;
    private final FrameLayout rootView;

    private JumpstartLoadingCloudViewBinding(FrameLayout frameLayout, View view, View view2, View view3, FrameLayout frameLayout2, ImageView imageView) {
        this.rootView = frameLayout;
        this.circle1View = view;
        this.circle2View = view2;
        this.circle3View = view3;
        this.cloudViewRoot = frameLayout2;
        this.imageView = imageView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static JumpstartLoadingCloudViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static JumpstartLoadingCloudViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.jumpstart_loading_cloud_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static JumpstartLoadingCloudViewBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.circle1View;
        View viewFindChildViewById3 = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById3 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.circle2View))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.circle3View))) != null) {
            FrameLayout frameLayout = (FrameLayout) view;
            i = R.id.imageView;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                return new JumpstartLoadingCloudViewBinding(frameLayout, viewFindChildViewById3, viewFindChildViewById, viewFindChildViewById2, frameLayout, imageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
