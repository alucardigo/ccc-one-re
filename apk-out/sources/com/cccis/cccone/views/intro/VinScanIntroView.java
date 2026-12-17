package com.cccis.cccone.views.intro;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.cccis.cccone.databinding.IntroVinScanBinding;

/* JADX INFO: loaded from: classes6.dex */
public class VinScanIntroView extends BaseIntroView {
    private IntroVinScanBinding binding;
    private ValueAnimator photoPhoneAnimator;
    private float photoPhoneInitialY;
    private int photoPhoneTranslateDistance;
    private ValueAnimator photoPhoneVinScanAnimator;
    private float photoPhoneVinScanInitialY;
    private int photoPhoneVinScanTranslateDistance;

    public VinScanIntroView(Context context) {
        super(context);
        this.photoPhoneInitialY = 0.0f;
        this.photoPhoneVinScanInitialY = 0.0f;
    }

    public VinScanIntroView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.photoPhoneInitialY = 0.0f;
        this.photoPhoneVinScanInitialY = 0.0f;
    }

    @Override // com.cccis.cccone.views.intro.BaseIntroView
    protected void init(AttributeSet attributeSet, int i) {
        super.init(attributeSet, i);
        this.binding = IntroVinScanBinding.inflate(LayoutInflater.from(getContext()), this, true);
    }

    @Override // com.cccis.cccone.views.intro.BaseIntroView
    public void configureAnimations() {
        if (this.didViewConfigure) {
            return;
        }
        this.photoPhoneInitialY = this.binding.vinScanPhotoPhone.getY();
        this.photoPhoneVinScanInitialY = this.binding.vinScanPhotoImage.getY();
        int height = this.screenSize.getHeight() + this.binding.vinScanPhotoPhone.getMeasuredHeight();
        this.photoPhoneTranslateDistance = height;
        this.photoPhoneVinScanTranslateDistance = height;
        beginPreAnimations();
        this.didViewConfigure = true;
    }

    public void beginPreAnimations() {
        this.binding.vinScanPhotoPhone.setY(this.photoPhoneTranslateDistance);
        this.binding.vinScanPhotoImage.setY(this.photoPhoneVinScanTranslateDistance);
    }

    @Override // com.cccis.cccone.views.intro.BaseIntroView
    public void beginAnimations() {
        if (this.didViewConfigure && !this.didAnimationsRun) {
            this.didAnimationsRun = true;
            this.animationsBeginRequested = false;
            this.photoPhoneAnimator = ValueAnimator.ofFloat(this.photoPhoneTranslateDistance, this.photoPhoneInitialY);
            this.photoPhoneVinScanAnimator = ValueAnimator.ofFloat(this.photoPhoneVinScanTranslateDistance, this.photoPhoneVinScanInitialY);
            this.photoPhoneAnimator.setDuration(1500L);
            this.photoPhoneVinScanAnimator.setDuration(1500L);
            this.photoPhoneAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.cccis.cccone.views.intro.VinScanIntroView$$ExternalSyntheticLambda0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f$0.lambda$beginAnimations$0(valueAnimator);
                }
            });
            this.photoPhoneVinScanAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.cccis.cccone.views.intro.VinScanIntroView$$ExternalSyntheticLambda1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f$0.lambda$beginAnimations$1(valueAnimator);
                }
            });
            this.photoPhoneAnimator.start();
            this.photoPhoneVinScanAnimator.start();
            return;
        }
        this.animationsBeginRequested = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$beginAnimations$0(ValueAnimator valueAnimator) {
        this.binding.vinScanPhotoPhone.setY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$beginAnimations$1(ValueAnimator valueAnimator) {
        this.binding.vinScanPhotoImage.setY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public void endAnimations() {
        ValueAnimator valueAnimator = this.photoPhoneAnimator;
        if (valueAnimator != null && valueAnimator.isStarted() && this.photoPhoneAnimator.isRunning()) {
            this.photoPhoneAnimator.end();
        }
        ValueAnimator valueAnimator2 = this.photoPhoneVinScanAnimator;
        if (valueAnimator2 != null && valueAnimator2.isStarted() && this.photoPhoneVinScanAnimator.isRunning()) {
            this.photoPhoneVinScanAnimator.end();
        }
    }
}
