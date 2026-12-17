package com.cccis.cccone.views.intro;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.cccis.cccone.databinding.IntroCapturePhotosBinding;

/* JADX INFO: loaded from: classes6.dex */
public class CapturePhotosIntroView extends BaseIntroView {
    private IntroCapturePhotosBinding binding;
    private ValueAnimator photoPhoneAnimator;
    private ValueAnimator photoPhoneDentedCarAnimator;
    private float photoPhoneDentedCarInitialY;
    private int photoPhoneDentedCarTranslateDistance;
    private float photoPhoneInitialY;
    private int photoPhoneTranslateDistance;

    public CapturePhotosIntroView(Context context) {
        super(context);
        this.photoPhoneInitialY = 0.0f;
        this.photoPhoneDentedCarInitialY = 0.0f;
    }

    public CapturePhotosIntroView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.photoPhoneInitialY = 0.0f;
        this.photoPhoneDentedCarInitialY = 0.0f;
    }

    @Override // com.cccis.cccone.views.intro.BaseIntroView
    protected void init(AttributeSet attributeSet, int i) {
        super.init(attributeSet, i);
        this.binding = IntroCapturePhotosBinding.inflate(LayoutInflater.from(getContext()), this, true);
    }

    @Override // com.cccis.cccone.views.intro.BaseIntroView
    public void configureAnimations() {
        if (this.didViewConfigure) {
            return;
        }
        this.didViewConfigure = true;
        this.photoPhoneInitialY = this.binding.capturePhotoPhone.getY();
        this.photoPhoneDentedCarInitialY = this.binding.capturePhotoDentedCar.getY();
        int height = this.screenSize.getHeight() + this.binding.capturePhotoPhone.getMeasuredHeight();
        this.photoPhoneTranslateDistance = height;
        this.photoPhoneDentedCarTranslateDistance = height;
        preAnimations();
    }

    public void preAnimations() {
        this.binding.capturePhotoPhone.setY(this.photoPhoneTranslateDistance);
        this.binding.capturePhotoDentedCar.setY(this.photoPhoneDentedCarTranslateDistance);
    }

    @Override // com.cccis.cccone.views.intro.BaseIntroView
    public void beginAnimations() {
        if (this.didViewConfigure && !this.didAnimationsRun) {
            this.didAnimationsRun = true;
            this.animationsBeginRequested = false;
            this.photoPhoneAnimator = ValueAnimator.ofFloat(this.photoPhoneTranslateDistance, this.photoPhoneInitialY);
            this.photoPhoneDentedCarAnimator = ValueAnimator.ofFloat(this.photoPhoneDentedCarTranslateDistance, this.photoPhoneDentedCarInitialY);
            this.photoPhoneAnimator.setDuration(1500L);
            this.photoPhoneDentedCarAnimator.setDuration(1500L);
            this.photoPhoneAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.cccis.cccone.views.intro.CapturePhotosIntroView$$ExternalSyntheticLambda0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f$0.lambda$beginAnimations$0(valueAnimator);
                }
            });
            this.photoPhoneDentedCarAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.cccis.cccone.views.intro.CapturePhotosIntroView$$ExternalSyntheticLambda1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f$0.lambda$beginAnimations$1(valueAnimator);
                }
            });
            this.photoPhoneAnimator.start();
            this.photoPhoneDentedCarAnimator.start();
            return;
        }
        this.animationsBeginRequested = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$beginAnimations$0(ValueAnimator valueAnimator) {
        this.binding.capturePhotoPhone.setY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$beginAnimations$1(ValueAnimator valueAnimator) {
        this.binding.capturePhotoDentedCar.setY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public void endAnimations() {
        ValueAnimator valueAnimator = this.photoPhoneAnimator;
        if (valueAnimator != null && valueAnimator.isStarted() && this.photoPhoneAnimator.isRunning()) {
            this.photoPhoneAnimator.end();
        }
        ValueAnimator valueAnimator2 = this.photoPhoneDentedCarAnimator;
        if (valueAnimator2 != null && valueAnimator2.isStarted() && this.photoPhoneDentedCarAnimator.isRunning()) {
            this.photoPhoneDentedCarAnimator.end();
        }
    }
}
