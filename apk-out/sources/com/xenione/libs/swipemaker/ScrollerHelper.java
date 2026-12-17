package com.xenione.libs.swipemaker;

import android.content.Context;
import android.widget.OverScroller;

/* JADX INFO: loaded from: classes9.dex */
public class ScrollerHelper {
    private static final int SCROLL_ANIMATION_DURATION = 3000;
    private OverScroller mScroller;

    public ScrollerHelper(Context context) {
        this.mScroller = new OverScroller(context);
    }

    public boolean startScroll(int i, int i2) {
        if (i == i2) {
            return false;
        }
        this.mScroller.startScroll(i, 0, i2 - i, 3000);
        return true;
    }

    public void finish() {
        if (this.mScroller.isFinished()) {
            return;
        }
        this.mScroller.forceFinished(true);
    }

    public boolean isFinished() {
        return this.mScroller.isFinished();
    }

    public boolean computeScrollOffset() {
        return this.mScroller.computeScrollOffset();
    }

    public int getCurrX() {
        return this.mScroller.getCurrX();
    }
}
