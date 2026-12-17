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
public final class VinScanGuidelineViewBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final ImageView scanGuideBottomLeft;
    public final ImageView scanGuideBottomRight;
    public final ImageView scanGuideTopLeft;
    public final ImageView scanGuideTopRight;
    public final TextView text1;

    private VinScanGuidelineViewBinding(FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, TextView textView) {
        this.rootView = frameLayout;
        this.scanGuideBottomLeft = imageView;
        this.scanGuideBottomRight = imageView2;
        this.scanGuideTopLeft = imageView3;
        this.scanGuideTopRight = imageView4;
        this.text1 = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static VinScanGuidelineViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VinScanGuidelineViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vin_scan_guideline_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static VinScanGuidelineViewBinding bind(View view) {
        int i = R.id.scan_guide_bottom_left;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.scan_guide_bottom_right;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView2 != null) {
                i = R.id.scan_guide_top_left;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView3 != null) {
                    i = R.id.scan_guide_top_right;
                    ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView4 != null) {
                        i = android.R.id.text1;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, android.R.id.text1);
                        if (textView != null) {
                            return new VinScanGuidelineViewBinding((FrameLayout) view, imageView, imageView2, imageView3, imageView4, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
