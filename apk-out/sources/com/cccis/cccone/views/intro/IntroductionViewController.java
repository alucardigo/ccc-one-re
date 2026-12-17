package com.cccis.cccone.views.intro;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.core.content.ContextCompat;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.framework.core.android.tools.ScreenUtil;
import com.cccis.framework.core.common.imaging.ColorUtil;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.widget.ViewPagerEx;

/* JADX INFO: loaded from: classes6.dex */
public final class IntroductionViewController extends BaseIntroductionViewController<IntroView> implements IntroRootViewDelegate {
    static final int IMAGE_ALPHA_ANIMATION_DURATION_MS = 1750;
    private static final Object LOGIN_VISIBLE_TAG = new Object();
    static final int PHOTO_PHONE_ANIMATION_DURATION_MS = 1500;
    static final int VIEW_ALPHA_SHORT_ANIMATION_DURATION_MS = 750;
    private final String colorWhiteStr;
    protected IIntroductionDelegate delegate;
    private final int depth3Pixels;
    private final int extraBottomPaddingPx;
    private boolean loginButtonTransformed;
    private final int primaryBlueColor;

    public interface IIntroductionDelegate {
        void onLoginSelected();
    }

    public IntroductionViewController(BaseActivity baseActivity, IntroView introView, ActivityViewController<?, ?> activityViewController, IIntroductionDelegate iIntroductionDelegate) {
        super(baseActivity, introView, activityViewController);
        this.loginButtonTransformed = false;
        this.delegate = iIntroductionDelegate;
        this.colorWhiteStr = ColorUtil.colorResToStr(baseActivity, R.color.white);
        this.depth3Pixels = baseActivity.getResources().getDimensionPixelSize(com.cccis.cccone.R.dimen.elevationDepth3);
        this.primaryBlueColor = ContextCompat.getColor(baseActivity, com.cccis.cccone.R.color.primaryBlue);
        this.extraBottomPaddingPx = (int) ScreenUtil.convertDipToPixel((Context) baseActivity, 0.5f);
        ((ViewPagerEx) introView.getViewPager()).setPagingEnabled(true);
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() throws Exception {
        setupViewControllers();
        ((IntroView) this.view).getLoginBtn().setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.intro.IntroductionViewController$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$run$0(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$run$0(View view) {
        this.delegate.onLoginSelected();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Activity, android.content.Context] */
    private void setupViewControllers() {
        ?? activity = getActivity();
        addViewController(new GetStartedIntroViewController((BaseActivity) this.activity, new GetStartedView(activity), this, this));
        addViewController(new CapturePhotosIntroViewController((BaseActivity) this.activity, new CapturePhotosIntroView(activity), this, this));
        addViewController(new VinScanIntroViewController((BaseActivity) this.activity, new VinScanIntroView(activity), this, this));
        addViewController(new ManageRepairsIntroViewController((BaseActivity) this.activity, new ManageRepairsIntroView(activity), this, this));
        ((IntroView) this.view).setupIcons(this.viewControllers.size());
    }

    @Override // com.cccis.cccone.views.intro.IntroRootViewDelegate
    public void initialAnimationsDone() {
        if (this.loginButtonTransformed || loginButtonHasDisplayed()) {
            return;
        }
        ((IntroView) this.view).initialAnimationsDone();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.SlidingTabViewController, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        if (this.selectedTabViewController != null) {
            this.selectedTabViewController.deactivate();
        }
        this.selectedTabViewController = (ActivityViewController) this.viewControllers.get(i);
        this.selectedTabViewController.execute(this.savedInstanceState);
        ((IntroView) this.view).getPageIndicatorView().setSelectedIcon(i);
    }

    @Override // com.cccis.cccone.views.intro.IntroRootViewDelegate
    public void ensureLoginControlsVisible() {
        if (((IntroView) this.view).getLoginBtn().getAlpha() < 1.0f) {
            ((IntroView) this.view).getLoginBtn().setTag(LOGIN_VISIBLE_TAG);
            ((IntroView) this.view).getLoginBtn().setAlpha(1.0f);
            ((IntroView) this.view).getPageIndicatorView().setAlpha(1.0f);
        }
    }

    @Override // com.cccis.cccone.views.intro.IntroRootViewDelegate
    public void transformLoginButton() {
        if (this.loginButtonTransformed) {
            return;
        }
        this.loginButtonTransformed = true;
        Drawable drawable = ContextCompat.getDrawable(this.activity, com.cccis.framework.ui.R.drawable.material_btn_primary_bg);
        if (drawable != null) {
            drawable.mutate();
            Button loginBtn = ((IntroView) this.view).getLoginBtn();
            loginBtn.setBackgroundColor(this.primaryBlueColor);
            loginBtn.setBackground(drawable);
            loginBtn.setElevation(this.depth3Pixels);
            loginBtn.setTextColor(Color.parseColor(this.colorWhiteStr));
            loginBtn.setAlpha(1.0f);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) loginBtn.getLayoutParams();
            marginLayoutParams.bottomMargin += this.extraBottomPaddingPx;
            loginBtn.setLayoutParams(marginLayoutParams);
            loginBtn.setTag(LOGIN_VISIBLE_TAG);
            loginBtn.invalidate();
            ((IntroView) this.view).invalidate();
        }
    }

    @Override // com.cccis.cccone.views.intro.IntroRootViewDelegate
    public boolean loginButtonHasDisplayed() {
        return ((IntroView) this.view).getLoginBtn().getTag() == LOGIN_VISIBLE_TAG;
    }
}
