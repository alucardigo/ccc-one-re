package com.cccis.cccone.views.intro;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cccis.cccone.databinding.IntroGetStartedBinding;
import com.cccis.framework.core.android.tools.AnimationUtil;
import com.cccis.framework.core.android.tools.ScreenUtil;

/* JADX INFO: loaded from: classes6.dex */
public class GetStartedView extends BaseIntroView {
    private IntroGetStartedBinding binding;
    ValueAnimator brandImageAnimator;
    float brandImageInitialY;
    int brandImageTranslateDistance;
    Delegate delegate;
    ValueAnimator welcomeAnimator;

    public interface Delegate {
        void initialAnimationsDone();
    }

    public ImageView getBrandImage() {
        return this.binding.brandImage;
    }

    public ImageView getWelcomeImage() {
        return this.binding.welcomeImage;
    }

    public TextView getGetStartedLabel() {
        return this.binding.getStartedLabel;
    }

    public GetStartedView(Context context) {
        super(context);
        this.brandImageTranslateDistance = 0;
        this.brandImageInitialY = 0.0f;
    }

    public GetStartedView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.brandImageTranslateDistance = 0;
        this.brandImageInitialY = 0.0f;
    }

    @Override // com.cccis.cccone.views.intro.BaseIntroView
    protected void init(AttributeSet attributeSet, int i) {
        this.addGlobalLayoutListener = false;
        super.init(attributeSet, i);
        IntroGetStartedBinding introGetStartedBindingInflate = IntroGetStartedBinding.inflate(LayoutInflater.from(getContext()), this, true);
        this.binding = introGetStartedBindingInflate;
        introGetStartedBindingInflate.brandImage.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.cccis.cccone.views.intro.GetStartedView.1
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                GetStartedView.this.configureAnimations();
                if (GetStartedView.this.animationsBeginRequested) {
                    GetStartedView.this.beginAnimations();
                }
                GetStartedView.this.binding.brandImage.removeOnLayoutChangeListener(this);
            }
        });
    }

    @Override // com.cccis.cccone.views.intro.BaseIntroView
    protected void configureAnimations() {
        if (this.didViewConfigure) {
            return;
        }
        this.brandImageInitialY = this.binding.brandImage.getY();
        this.binding.welcomeImage.setImageAlpha(0);
        this.binding.getStartedLabel.setAlpha(0.0f);
        this.didViewConfigure = true;
    }

    @Override // com.cccis.cccone.views.intro.BaseIntroView
    protected void beginAnimations() {
        if (this.didViewConfigure && !this.didAnimationsRun) {
            this.didAnimationsRun = true;
            this.animationsBeginRequested = false;
            this.brandImageTranslateDistance = ScreenUtil.getScreenSize(getContext()).getHeight() + this.binding.brandImage.getMeasuredHeight();
            this.binding.brandImage.setY(this.brandImageTranslateDistance);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.brandImageTranslateDistance, this.brandImageInitialY);
            this.brandImageAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(1750L);
            this.brandImageAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.cccis.cccone.views.intro.GetStartedView$$ExternalSyntheticLambda0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f$0.lambda$beginAnimations$0(valueAnimator);
                }
            });
            this.brandImageAnimator.addListener(new AnonymousClass2());
            this.brandImageAnimator.start();
            return;
        }
        this.animationsBeginRequested = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$beginAnimations$0(ValueAnimator valueAnimator) {
        this.binding.brandImage.setY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.intro.GetStartedView$2, reason: invalid class name */
    class AnonymousClass2 extends AnimatorListenerAdapter {
        AnonymousClass2() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            GetStartedView.this.welcomeAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
            GetStartedView.this.welcomeAnimator.setDuration(750L);
            GetStartedView.this.welcomeAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.cccis.cccone.views.intro.GetStartedView$2$$ExternalSyntheticLambda0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f$0.lambda$onAnimationEnd$0(valueAnimator);
                }
            });
            GetStartedView.this.welcomeAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.cccis.cccone.views.intro.GetStartedView.2.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator2) {
                    super.onAnimationEnd(animator2);
                    if (GetStartedView.this.delegate != null) {
                        GetStartedView.this.delegate.initialAnimationsDone();
                    }
                }
            });
            GetStartedView.this.welcomeAnimator.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAnimationEnd$0(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            GetStartedView.this.binding.getStartedLabel.setAlpha(fFloatValue);
            GetStartedView.this.binding.welcomeImage.setImageAlpha(AnimationUtil.viewAlphaToImageAlpha(fFloatValue));
        }
    }

    public void setDelegate(Delegate delegate) {
        this.delegate = delegate;
    }

    public void endAnimations() {
        ValueAnimator valueAnimator = this.brandImageAnimator;
        if (valueAnimator != null && valueAnimator.isStarted() && this.brandImageAnimator.isRunning()) {
            this.brandImageAnimator.end();
        }
        ValueAnimator valueAnimator2 = this.welcomeAnimator;
        if (valueAnimator2 != null && valueAnimator2.isStarted() && this.welcomeAnimator.isRunning()) {
            this.welcomeAnimator.end();
        }
    }
}
