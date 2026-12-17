package com.xenione.libs.swipemaker;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes9.dex */
public abstract class AbsCoordinatorLayout extends FrameLayout implements SwipeLayout.OnTranslateChangeListener {
    public Runnable initializeViews;
    private SwipeLayout mForegroundView;

    public abstract void doInitialViewsLocation();

    public AbsCoordinatorLayout(Context context) {
        super(context);
        this.initializeViews = new Runnable() { // from class: com.xenione.libs.swipemaker.AbsCoordinatorLayout.1
            @Override // java.lang.Runnable
            public void run() {
                AbsCoordinatorLayout.this.mForegroundView.translateTo(0);
            }
        };
    }

    public AbsCoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.initializeViews = new Runnable() { // from class: com.xenione.libs.swipemaker.AbsCoordinatorLayout.1
            @Override // java.lang.Runnable
            public void run() {
                AbsCoordinatorLayout.this.mForegroundView.translateTo(0);
            }
        };
    }

    public AbsCoordinatorLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.initializeViews = new Runnable() { // from class: com.xenione.libs.swipemaker.AbsCoordinatorLayout.1
            @Override // java.lang.Runnable
            public void run() {
                AbsCoordinatorLayout.this.mForegroundView.translateTo(0);
            }
        };
    }

    public AbsCoordinatorLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.initializeViews = new Runnable() { // from class: com.xenione.libs.swipemaker.AbsCoordinatorLayout.1
            @Override // java.lang.Runnable
            public void run() {
                AbsCoordinatorLayout.this.mForegroundView.translateTo(0);
            }
        };
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        doInitialViewsLocation();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        SwipeLayout swipeLayout = (SwipeLayout) findViewById(R.id.foregroundView);
        this.mForegroundView = swipeLayout;
        swipeLayout.setOnTranslateChangeListener(this);
        sync();
    }

    public void sync() {
        if (isInEditMode()) {
            return;
        }
        ViewCompat.postOnAnimation(this, this.initializeViews);
    }
}
