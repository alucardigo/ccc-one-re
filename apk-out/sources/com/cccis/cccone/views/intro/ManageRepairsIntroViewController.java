package com.cccis.cccone.views.intro;

import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.framework.ui.android.BaseActivity;

/* JADX INFO: loaded from: classes6.dex */
public class ManageRepairsIntroViewController extends ActivityViewController<BaseActivity, ManageRepairsIntroView> {
    private IntroRootViewDelegate viewDelegate;

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() throws Exception {
    }

    public ManageRepairsIntroViewController(BaseActivity baseActivity, ManageRepairsIntroView manageRepairsIntroView, ActivityViewController<?, ?> activityViewController, IntroRootViewDelegate introRootViewDelegate) {
        super(baseActivity, manageRepairsIntroView, activityViewController);
        setIconResourceId(Integer.valueOf(R.drawable.error_red_on_white));
        this.viewDelegate = introRootViewDelegate;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        ((ManageRepairsIntroView) this.view).beginAnimations();
        this.viewDelegate.ensureLoginControlsVisible();
        this.viewDelegate.transformLoginButton();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDeactivated() {
        super.onDeactivated();
        ((ManageRepairsIntroView) this.view).endAnimations();
    }
}
