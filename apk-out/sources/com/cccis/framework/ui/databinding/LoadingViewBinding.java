package com.cccis.framework.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.framework.ui.LoadingCloudView;
import com.cccis.framework.ui.R;

/* JADX INFO: loaded from: classes7.dex */
public final class LoadingViewBinding implements ViewBinding {
    public final TextView alertTitle;
    public final LoadingCloudView loadingCloudView;
    private final LinearLayout rootView;

    private LoadingViewBinding(LinearLayout linearLayout, TextView textView, LoadingCloudView loadingCloudView) {
        this.rootView = linearLayout;
        this.alertTitle = textView;
        this.loadingCloudView = loadingCloudView;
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
        int i = R.id.alertTitle;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.loadingCloudView;
            LoadingCloudView loadingCloudView = (LoadingCloudView) ViewBindings.findChildViewById(view, i);
            if (loadingCloudView != null) {
                return new LoadingViewBinding((LinearLayout) view, textView, loadingCloudView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
