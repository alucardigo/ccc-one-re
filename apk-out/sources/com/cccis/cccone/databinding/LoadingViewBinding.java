package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;
import com.cccis.framework.ui.LoadingCloudView;

/* JADX INFO: loaded from: classes6.dex */
public final class LoadingViewBinding implements ViewBinding {
    public final TextView alertMessage;
    public final TextView alertTitle;
    public final LoadingCloudView loadingCloudView;
    public final FrameLayout loadingCloudViewContainer;
    private final LinearLayout rootView;

    private LoadingViewBinding(LinearLayout linearLayout, TextView textView, TextView textView2, LoadingCloudView loadingCloudView, FrameLayout frameLayout) {
        this.rootView = linearLayout;
        this.alertMessage = textView;
        this.alertTitle = textView2;
        this.loadingCloudView = loadingCloudView;
        this.loadingCloudViewContainer = frameLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static LoadingViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LoadingViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.loading_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static LoadingViewBinding bind(View view) {
        int i = R.id.alertMessage;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.alertTitle;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.loadingCloudView;
                LoadingCloudView loadingCloudView = (LoadingCloudView) ViewBindings.findChildViewById(view, i);
                if (loadingCloudView != null) {
                    i = R.id.loadingCloudViewContainer;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                    if (frameLayout != null) {
                        return new LoadingViewBinding((LinearLayout) view, textView, textView2, loadingCloudView, frameLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
