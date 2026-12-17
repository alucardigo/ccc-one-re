package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.intro.IntroView;

/* JADX INFO: loaded from: classes6.dex */
public final class ActivityAppStartupLayoutBinding implements ViewBinding {
    public final IntroView introView;
    private final IntroView rootView;

    private ActivityAppStartupLayoutBinding(IntroView introView, IntroView introView2) {
        this.rootView = introView;
        this.introView = introView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public IntroView getRoot() {
        return this.rootView;
    }

    public static ActivityAppStartupLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityAppStartupLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_app_startup_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityAppStartupLayoutBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        IntroView introView = (IntroView) view;
        return new ActivityAppStartupLayoutBinding(introView, introView);
    }
}
