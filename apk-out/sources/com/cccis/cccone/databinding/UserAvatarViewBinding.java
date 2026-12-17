package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;
import com.cccis.cccone.views.navigationHub.user_profile.UserAvatarHeroView;

/* JADX INFO: loaded from: classes6.dex */
public final class UserAvatarViewBinding implements ViewBinding {
    public final TextView displayNameTextView;
    public final TextView repairerNameTextView;
    private final LinearLayout rootView;
    public final UserAvatarHeroView userAvatarHero;

    private UserAvatarViewBinding(LinearLayout linearLayout, TextView textView, TextView textView2, UserAvatarHeroView userAvatarHeroView) {
        this.rootView = linearLayout;
        this.displayNameTextView = textView;
        this.repairerNameTextView = textView2;
        this.userAvatarHero = userAvatarHeroView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UserAvatarViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UserAvatarViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.user_avatar_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static UserAvatarViewBinding bind(View view) {
        int i = R.id.display_name_text_view;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.repairer_name_text_view;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.user_avatar_hero;
                UserAvatarHeroView userAvatarHeroView = (UserAvatarHeroView) ViewBindings.findChildViewById(view, i);
                if (userAvatarHeroView != null) {
                    return new UserAvatarViewBinding((LinearLayout) view, textView, textView2, userAvatarHeroView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
