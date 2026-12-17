package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;
import com.cccis.cccone.views.navigationHub.user_profile.UserAvatarView;

/* JADX INFO: loaded from: classes6.dex */
public final class UserProfileViewBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final UserAvatarView userAvatarView;

    private UserProfileViewBinding(LinearLayout linearLayout, UserAvatarView userAvatarView) {
        this.rootView = linearLayout;
        this.userAvatarView = userAvatarView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UserProfileViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UserProfileViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.user_profile_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static UserProfileViewBinding bind(View view) {
        int i = R.id.user_avatar_view;
        UserAvatarView userAvatarView = (UserAvatarView) ViewBindings.findChildViewById(view, i);
        if (userAvatarView != null) {
            return new UserProfileViewBinding((LinearLayout) view, userAvatarView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
