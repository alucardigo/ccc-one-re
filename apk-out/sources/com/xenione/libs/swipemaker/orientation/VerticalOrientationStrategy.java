package com.xenione.libs.swipemaker.orientation;

import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.MotionEventCompat;

/* JADX INFO: loaded from: classes9.dex */
public class VerticalOrientationStrategy extends OrientationStrategy {
    private boolean mIsDragging;
    private int mLastTouchY;
    private View mView;

    public VerticalOrientationStrategy(View view) {
        super(view);
        this.mView = view;
    }

    @Override // com.xenione.libs.swipemaker.orientation.OrientationStrategy
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        if (actionMasked == 3 || actionMasked == 1) {
            fling();
            this.mIsDragging = false;
            return false;
        }
        if (actionMasked == 0) {
            this.mLastTouchY = (int) motionEvent.getY();
            this.mHelperScroller.finish();
        } else if (actionMasked == 2) {
            boolean z = Math.abs(((int) motionEvent.getY()) - this.mLastTouchY) > this.mTouchSlop;
            this.mIsDragging = z;
            if (z) {
                disallowParentInterceptTouchEvent(true);
                this.mLastTouchY = (int) motionEvent.getY();
            }
        }
        return this.mIsDragging;
    }

    @Override // com.xenione.libs.swipemaker.orientation.OrientationStrategy
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        if (actionMasked == 3 || actionMasked == 1) {
            if (this.mIsDragging) {
                disallowParentInterceptTouchEvent(false);
            }
            boolean zFling = fling() | this.mIsDragging;
            this.mIsDragging = false;
            return zFling;
        }
        if (actionMasked == 0) {
            this.mLastTouchY = (int) motionEvent.getY();
        } else if (actionMasked == 2) {
            int y = ((int) motionEvent.getY()) - this.mLastTouchY;
            if (this.mIsDragging) {
                translateBy(y);
            } else if (Math.abs(y) > this.mTouchSlop) {
                disallowParentInterceptTouchEvent(true);
                this.mLastTouchY = (int) motionEvent.getY();
                this.mIsDragging = true;
            }
        }
        return this.mIsDragging;
    }

    @Override // com.xenione.libs.swipemaker.orientation.OrientationStrategy
    int getDelta() {
        return (int) this.mView.getTranslationY();
    }

    @Override // com.xenione.libs.swipemaker.orientation.OrientationStrategy
    void setDelta(int i) {
        this.mView.setTranslationY(i);
    }
}
