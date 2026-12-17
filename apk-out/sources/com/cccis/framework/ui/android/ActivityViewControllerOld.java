package com.cccis.framework.ui.android;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import com.cccis.framework.core.android.async.UIThreadExecutor;
import com.cccis.framework.core.android.base.ForActivity;
import com.cccis.framework.core.android.tools.KeyboardManager;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ActivityViewControllerOld<TActivity extends Activity, TView extends View> extends ViewController<TView> implements Application.ActivityLifecycleCallbacks, IActivityViewController<TActivity, TView> {

    @Inject
    @ForActivity
    Context context;

    @Inject
    protected KeyboardManager keyboardManager;
    protected boolean keyboardVisible;

    protected abstract void buildObjectGraph();

    protected void init() {
    }

    protected void onKeyboardHidden() {
    }

    protected void onKeyboardShown(Rect rect) {
    }

    public ActivityViewControllerOld(TView tview, INavigationController iNavigationController, IViewController iViewController) {
        super(tview, iNavigationController);
        this.parentViewController = iViewController;
        init();
    }

    @Override // com.cccis.framework.ui.android.ViewController, android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        KeyboardManager keyboardManager;
        super.onGlobalLayout();
        TActivity activity = getActivity();
        if (!this.isPreExecuted || this.isDisposed || !this.isGlobalLayoutListenerEnabled || (keyboardManager = this.keyboardManager) == null) {
            return;
        }
        if (keyboardManager.isAcceptingInput() && !this.keyboardVisible) {
            Point point = new Point();
            Rect rect = new Rect();
            activity.getWindowManager().getDefaultDisplay().getSize(point);
            activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            int i = point.y - rect.bottom;
            if (i <= 0 || i >= rect.height()) {
                return;
            }
            notifyKeyboardShown(new Rect(0, point.y - i, point.x, point.y));
            return;
        }
        if (this.keyboardVisible) {
            notifyKeyboardHidden();
        }
    }

    private void notifyKeyboardHidden() {
        this.keyboardVisible = false;
        try {
            enableGlobalLayoutListener(false);
            onKeyboardHidden();
        } finally {
            UIThreadExecutor.execute(new Runnable() { // from class: com.cccis.framework.ui.android.ActivityViewControllerOld$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$notifyKeyboardHidden$0();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyKeyboardHidden$0() {
        enableGlobalLayoutListener(true);
    }

    private void notifyKeyboardShown(Rect rect) {
        this.keyboardVisible = true;
        try {
            enableGlobalLayoutListener(false);
            onKeyboardShown(rect);
        } finally {
            UIThreadExecutor.execute(new Runnable() { // from class: com.cccis.framework.ui.android.ActivityViewControllerOld$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$notifyKeyboardShown$1();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyKeyboardShown$1() {
        enableGlobalLayoutListener(true);
    }
}
