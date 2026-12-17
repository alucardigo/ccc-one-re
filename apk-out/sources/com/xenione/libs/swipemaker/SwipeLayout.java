package com.xenione.libs.swipemaker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.xenione.libs.swipemaker.orientation.HorizontalOrientationStrategy;
import com.xenione.libs.swipemaker.orientation.OrientationStrategy;
import com.xenione.libs.swipemaker.orientation.OrientationStrategyFactory;
import com.xenione.libs.swipemaker.orientation.VerticalOrientationStrategy;

/* JADX INFO: loaded from: classes9.dex */
public class SwipeLayout extends FrameLayout {
    private static final String TAG = "SwipeLayout";
    OrientationStrategy orientationStrategy;

    public interface OnTranslateChangeListener {
        void onTranslateChange(float f, int i, float f2);
    }

    public enum Orientation {
        HORIZONTAL(0),
        VERTICAL(1);

        final int id;

        Orientation(int i) {
            this.id = i;
        }

        OrientationStrategyFactory get() {
            if (this.id == 0) {
                return new HorizontalOrientationStrategyFactory();
            }
            return new VerticalOrientationStrategyFactory();
        }
    }

    public SwipeLayout(Context context) {
        this(context, null);
    }

    public SwipeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SwipeLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    public SwipeLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        init();
    }

    private void init() {
        this.orientationStrategy = Orientation.HORIZONTAL.get().make(this);
    }

    public void setOrientation(Orientation orientation) {
        this.orientationStrategy = orientation.get().make(this);
    }

    public void anchor(Integer... numArr) {
        this.orientationStrategy.setAnchor(numArr);
    }

    public void setOnTranslateChangeListener(OnTranslateChangeListener onTranslateChangeListener) {
        this.orientationStrategy.setOnTranslateChangeListener(onTranslateChangeListener);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.orientationStrategy.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.orientationStrategy.onTouchEvent(motionEvent)) {
            return true;
        }
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void translateTo(int i) {
        this.orientationStrategy.translateTo(i);
    }

    static class HorizontalOrientationStrategyFactory implements OrientationStrategyFactory {
        HorizontalOrientationStrategyFactory() {
        }

        @Override // com.xenione.libs.swipemaker.orientation.OrientationStrategyFactory
        public OrientationStrategy make(View view) {
            return new HorizontalOrientationStrategy(view);
        }
    }

    static class VerticalOrientationStrategyFactory implements OrientationStrategyFactory {
        VerticalOrientationStrategyFactory() {
        }

        @Override // com.xenione.libs.swipemaker.orientation.OrientationStrategyFactory
        public OrientationStrategy make(View view) {
            return new VerticalOrientationStrategy(view);
        }
    }
}
