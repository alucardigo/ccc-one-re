package com.cccis.cccone.views.intro;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.viewpager.widget.ViewPager;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.SlidingTabView;
import com.cccis.cccone.databinding.IntroViewBinding;
import com.cccis.framework.ui.widget.PulsatingPageIndicatorView;
import com.cccis.framework.ui.widget.SlidingTabLayout;
import com.cccis.framework.ui.widget.SlidingTabStrip;

/* JADX INFO: loaded from: classes6.dex */
public class IntroView extends SlidingTabView implements GetStartedView.Delegate {
    public static final int ICON_DIAMETER_DP = 6;
    public static final int ICON_PADDING_DP = 10;
    public static final int LOGIN_ALPHA_ANIMATION_DURATION_MS = 750;
    public static final float LOGIN_TRANSFORM_EXTRA_BOTTOM_MARGIN_DP = 0.5f;
    private IntroViewBinding binding;
    boolean didAnimationsRun;
    ValueAnimator loginAnimator;
    int pulsateColor;
    int selectedColor;
    int unselectedColor;

    public IntroView(Context context) {
        super(context);
        this.pulsateColor = R.color.primaryBlue;
        this.selectedColor = R.color.midGrey;
        this.unselectedColor = R.color.divider_grey;
        this.didAnimationsRun = false;
    }

    public IntroView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.pulsateColor = R.color.primaryBlue;
        this.selectedColor = R.color.midGrey;
        this.unselectedColor = R.color.divider_grey;
        this.didAnimationsRun = false;
    }

    public IntroView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.pulsateColor = R.color.primaryBlue;
        this.selectedColor = R.color.midGrey;
        this.unselectedColor = R.color.divider_grey;
        this.didAnimationsRun = false;
    }

    @Override // com.cccis.cccone.app.ui.SlidingTabView
    protected void init(AttributeSet attributeSet, int i) {
        IntroViewBinding introViewBindingInflate = IntroViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        this.binding = introViewBindingInflate;
        SlidingTabStrip tabStrip = introViewBindingInflate.slidingTabLayout.getTabStrip();
        ((ViewGroup) tabStrip.getParent()).removeView(tabStrip);
        if (this.binding.loginBtn.getAlpha() <= 0.0f) {
            tabStrip.setAlpha(0.0f);
        } else {
            tabStrip.setAlpha(1.0f);
        }
    }

    public void setupIcons(int i) {
        this.binding.pageIndicatorView.setupIcons(i, 6, 10, this.selectedColor, this.unselectedColor, this.pulsateColor);
    }

    @Override // com.cccis.cccone.views.intro.GetStartedView.Delegate
    public void initialAnimationsDone() {
        if (this.didAnimationsRun) {
            return;
        }
        this.didAnimationsRun = true;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.loginAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(750L);
        this.loginAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.cccis.cccone.views.intro.IntroView$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.lambda$initialAnimationsDone$0(valueAnimator);
            }
        });
        this.loginAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initialAnimationsDone$0(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.binding.loginBtn.setAlpha(fFloatValue);
        this.binding.pageIndicatorView.setAlpha(fFloatValue);
    }

    @Override // com.cccis.cccone.app.ui.SlidingTabView
    public SlidingTabLayout getSlidingTabLayout() {
        return this.binding.slidingTabLayout;
    }

    @Override // com.cccis.cccone.app.ui.SlidingTabView
    public ViewPager getViewPager() {
        return this.binding.viewPager;
    }

    public Button getLoginBtn() {
        return this.binding.loginBtn;
    }

    public PulsatingPageIndicatorView getPageIndicatorView() {
        return this.binding.pageIndicatorView;
    }
}
