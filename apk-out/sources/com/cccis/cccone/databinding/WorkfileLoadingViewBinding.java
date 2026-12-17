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
import com.cccis.framework.ui.CloudImageView;
import com.cccis.framework.ui.widget.CCCImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkfileLoadingViewBinding implements ViewBinding {
    public final CCCImageView imageView;
    public final TextView jobNumber;
    public final FrameLayout loadingImageContainer;
    private final LinearLayout rootView;
    public final TextView vehicleDetails;
    public final TextView vehicleOwnerName;
    public final CloudImageView workfilePrimaryImage;

    private WorkfileLoadingViewBinding(LinearLayout linearLayout, CCCImageView cCCImageView, TextView textView, FrameLayout frameLayout, TextView textView2, TextView textView3, CloudImageView cloudImageView) {
        this.rootView = linearLayout;
        this.imageView = cCCImageView;
        this.jobNumber = textView;
        this.loadingImageContainer = frameLayout;
        this.vehicleDetails = textView2;
        this.vehicleOwnerName = textView3;
        this.workfilePrimaryImage = cloudImageView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static WorkfileLoadingViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WorkfileLoadingViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.workfile_loading_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static WorkfileLoadingViewBinding bind(View view) {
        int i = R.id.imageView;
        CCCImageView cCCImageView = (CCCImageView) ViewBindings.findChildViewById(view, i);
        if (cCCImageView != null) {
            i = R.id.job_number;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.loadingImageContainer;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                if (frameLayout != null) {
                    i = R.id.vehicle_details;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.vehicle_owner_name;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView3 != null) {
                            i = R.id.workfile_primary_image;
                            CloudImageView cloudImageView = (CloudImageView) ViewBindings.findChildViewById(view, i);
                            if (cloudImageView != null) {
                                return new WorkfileLoadingViewBinding((LinearLayout) view, cCCImageView, textView, frameLayout, textView2, textView3, cloudImageView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
