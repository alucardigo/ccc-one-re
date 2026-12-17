package com.cccis.framework.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ScrollView;

/* JADX INFO: loaded from: classes7.dex */
public class CCCScrollView extends ScrollView {
    private CCCScrollChangeListener listener;

    public interface CCCScrollChangeListener {
        boolean scrollDidChange(int i, int i2, int i3, int i4);
    }

    public void init() {
    }

    public CCCScrollView(Context context) {
        super(context);
        init();
    }

    public CCCScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public CCCScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    public CCCScrollView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        init();
    }

    public void setScrollChangedListener(CCCScrollChangeListener cCCScrollChangeListener) {
        this.listener = cCCScrollChangeListener;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        CCCScrollChangeListener cCCScrollChangeListener = this.listener;
        if (cCCScrollChangeListener != null) {
            if (cCCScrollChangeListener.scrollDidChange(i, i2, i3, i4)) {
                super.onScrollChanged(i, i2, i3, i4);
                return;
            }
            return;
        }
        super.onScrollChanged(i, i2, i3, i4);
    }
}
