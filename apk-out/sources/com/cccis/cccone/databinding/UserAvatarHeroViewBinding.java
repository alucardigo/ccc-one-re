package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;
import com.cccis.framework.ui.CloudImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class UserAvatarHeroViewBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final FrameLayout userAvatarContainer;
    public final CloudImageView userAvatarImageView;

    private UserAvatarHeroViewBinding(FrameLayout frameLayout, FrameLayout frameLayout2, CloudImageView cloudImageView) {
        this.rootView = frameLayout;
        this.userAvatarContainer = frameLayout2;
        this.userAvatarImageView = cloudImageView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static UserAvatarHeroViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UserAvatarHeroViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.user_avatar_hero_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static UserAvatarHeroViewBinding bind(View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i = R.id.user_avatar_image_view;
        CloudImageView cloudImageView = (CloudImageView) ViewBindings.findChildViewById(view, i);
        if (cloudImageView != null) {
            return new UserAvatarHeroViewBinding(frameLayout, frameLayout, cloudImageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
