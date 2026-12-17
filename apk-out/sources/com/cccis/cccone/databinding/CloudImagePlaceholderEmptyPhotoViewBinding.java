package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class CloudImagePlaceholderEmptyPhotoViewBinding implements ViewBinding {
    public final ImageView icon;
    private final ConstraintLayout rootView;

    private CloudImagePlaceholderEmptyPhotoViewBinding(ConstraintLayout constraintLayout, ImageView imageView) {
        this.rootView = constraintLayout;
        this.icon = imageView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static CloudImagePlaceholderEmptyPhotoViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CloudImagePlaceholderEmptyPhotoViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.cloud_image_placeholder_empty_photo_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static CloudImagePlaceholderEmptyPhotoViewBinding bind(View view) {
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, android.R.id.icon);
        if (imageView != null) {
            return new CloudImagePlaceholderEmptyPhotoViewBinding((ConstraintLayout) view, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(android.R.id.icon)));
    }
}
