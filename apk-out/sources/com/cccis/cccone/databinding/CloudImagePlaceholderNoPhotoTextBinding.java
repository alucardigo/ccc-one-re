package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class CloudImagePlaceholderNoPhotoTextBinding implements ViewBinding {
    private final ConstraintLayout rootView;

    private CloudImagePlaceholderNoPhotoTextBinding(ConstraintLayout constraintLayout) {
        this.rootView = constraintLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static CloudImagePlaceholderNoPhotoTextBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CloudImagePlaceholderNoPhotoTextBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.cloud_image_placeholder_no_photo_text, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static CloudImagePlaceholderNoPhotoTextBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new CloudImagePlaceholderNoPhotoTextBinding((ConstraintLayout) view);
    }
}
