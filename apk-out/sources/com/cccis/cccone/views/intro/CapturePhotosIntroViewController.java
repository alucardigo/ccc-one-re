package com.cccis.cccone.views.intro;

import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.framework.ui.android.BaseActivity;

/* JADX INFO: loaded from: classes6.dex */
public class CapturePhotosIntroViewController extends ActivityViewController<BaseActivity, CapturePhotosIntroView> {
    private IntroRootViewDelegate viewDelegate;

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() throws Exception {
    }

    public CapturePhotosIntroViewController(BaseActivity baseActivity, CapturePhotosIntroView capturePhotosIntroView, ActivityViewController<?, ?> activityViewController, IntroRootViewDelegate introRootViewDelegate) {
        super(baseActivity, capturePhotosIntroView, activityViewController);
        setIconResourceId(Integer.valueOf(R.drawable.error_red_on_white));
        this.viewDelegate = introRootViewDelegate;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        ((CapturePhotosIntroView) this.view).beginAnimations();
        this.viewDelegate.ensureLoginControlsVisible();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDeactivated() {
        super.onDeactivated();
        ((CapturePhotosIntroView) this.view).endAnimations();
    }
}
