package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ActivityLoginLayoutBinding implements ViewBinding {
    public final ComposeView composeView;
    public final DrawerLayout drawer;
    public final ComposeView leftDrawerComposeContainer;
    private final DrawerLayout rootView;

    private ActivityLoginLayoutBinding(DrawerLayout drawerLayout, ComposeView composeView, DrawerLayout drawerLayout2, ComposeView composeView2) {
        this.rootView = drawerLayout;
        this.composeView = composeView;
        this.drawer = drawerLayout2;
        this.leftDrawerComposeContainer = composeView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public DrawerLayout getRoot() {
        return this.rootView;
    }

    public static ActivityLoginLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityLoginLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_login_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityLoginLayoutBinding bind(View view) {
        int i = R.id.composeView;
        ComposeView composeView = (ComposeView) ViewBindings.findChildViewById(view, i);
        if (composeView != null) {
            DrawerLayout drawerLayout = (DrawerLayout) view;
            int i2 = R.id.leftDrawerComposeContainer;
            ComposeView composeView2 = (ComposeView) ViewBindings.findChildViewById(view, i2);
            if (composeView2 != null) {
                return new ActivityLoginLayoutBinding(drawerLayout, composeView, drawerLayout, composeView2);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
