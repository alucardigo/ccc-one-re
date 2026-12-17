package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ActivityRfCameraBinding implements ViewBinding {
    public final ImageView backArrow;
    public final FrameLayout contentFrame;
    public final Button doneButton;
    public final TextView photoCountLabel;
    public final CoordinatorLayout rootLayout;
    private final CoordinatorLayout rootView;
    public final ImageView selfieFlash;
    public final Toolbar toolbar;
    public final TextView toolbarTitle;

    private ActivityRfCameraBinding(CoordinatorLayout coordinatorLayout, ImageView imageView, FrameLayout frameLayout, Button button, TextView textView, CoordinatorLayout coordinatorLayout2, ImageView imageView2, Toolbar toolbar, TextView textView2) {
        this.rootView = coordinatorLayout;
        this.backArrow = imageView;
        this.contentFrame = frameLayout;
        this.doneButton = button;
        this.photoCountLabel = textView;
        this.rootLayout = coordinatorLayout2;
        this.selfieFlash = imageView2;
        this.toolbar = toolbar;
        this.toolbarTitle = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CoordinatorLayout getRoot() {
        return this.rootView;
    }

    public static ActivityRfCameraBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityRfCameraBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_rf_camera, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityRfCameraBinding bind(View view) {
        int i = R.id.backArrow;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.content_frame;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout != null) {
                i = R.id.doneButton;
                Button button = (Button) ViewBindings.findChildViewById(view, i);
                if (button != null) {
                    i = R.id.photoCountLabel;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
                        i = R.id.selfieFlash;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView2 != null) {
                            i = R.id.toolbar;
                            Toolbar toolbar = (Toolbar) ViewBindings.findChildViewById(view, i);
                            if (toolbar != null) {
                                i = R.id.toolbarTitle;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView2 != null) {
                                    return new ActivityRfCameraBinding(coordinatorLayout, imageView, frameLayout, button, textView, coordinatorLayout, imageView2, toolbar, textView2);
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
