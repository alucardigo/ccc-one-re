package com.cccis.framework.ui.widget;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnEditTextRightDrawableTouchListener.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/cccis/framework/ui/widget/OnEditTextRightDrawableTouchListener;", "Landroid/view/View$OnTouchListener;", "editText", "Landroid/widget/EditText;", "<init>", "(Landroid/widget/EditText;)V", "getEditText", "()Landroid/widget/EditText;", "onTouch", "", Promotion.ACTION_VIEW, "Landroid/view/View;", "motionEvent", "Landroid/view/MotionEvent;", "onDrawableClick", "", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class OnEditTextRightDrawableTouchListener implements View.OnTouchListener {
    private final EditText editText;

    public abstract void onDrawableClick();

    public OnEditTextRightDrawableTouchListener(EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        this.editText = editText;
    }

    public final EditText getEditText() {
        return this.editText;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        Drawable drawable;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        if (motionEvent.getAction() == 0 && (drawable = this.editText.getCompoundDrawables()[2]) != null) {
            float x = motionEvent.getX();
            int right = this.editText.getRight();
            if (x >= right - drawable.getBounds().width() && x <= right) {
                onDrawableClick();
            }
        }
        return false;
    }
}
