package com.cccis.cccone.views.intro;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.cccis.cccone.databinding.IntroManageRepairsBinding;

/* JADX INFO: loaded from: classes6.dex */
public class ManageRepairsIntroView extends BaseIntroView {
    private ValueAnimator autoSparkleImageAnimator;
    private IntroManageRepairsBinding binding;

    public ManageRepairsIntroView(Context context) {
        super(context);
    }

    public ManageRepairsIntroView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.cccis.cccone.views.intro.BaseIntroView
    protected void init(AttributeSet attributeSet, int i) {
        super.init(attributeSet, i);
        this.binding = IntroManageRepairsBinding.inflate(LayoutInflater.from(getContext()), this, true);
    }

    @Override // com.cccis.cccone.views.intro.BaseIntroView
    public void configureAnimations() {
        if (this.didViewConfigure) {
            return;
        }
        this.binding.manageRepairsAutoSparkle.setImageAlpha(0);
        this.didViewConfigure = true;
    }

    @Override // com.cccis.cccone.views.intro.BaseIntroView
    public void beginAnimations() {
        if (this.didViewConfigure && !this.didAnimationsRun) {
            this.didAnimationsRun = true;
            this.animationsBeginRequested = false;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 255.0f);
            this.autoSparkleImageAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(1750L);
            this.autoSparkleImageAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.cccis.cccone.views.intro.ManageRepairsIntroView$$ExternalSyntheticLambda0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f$0.lambda$beginAnimations$0(valueAnimator);
                }
            });
            this.autoSparkleImageAnimator.start();
            return;
        }
        this.animationsBeginRequested = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$beginAnimations$0(ValueAnimator valueAnimator) {
        this.binding.manageRepairsAutoSparkle.setImageAlpha((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public void endAnimations() {
        ValueAnimator valueAnimator = this.autoSparkleImageAnimator;
        if (valueAnimator != null && valueAnimator.isStarted() && this.autoSparkleImageAnimator.isRunning()) {
            this.autoSparkleImageAnimator.end();
        }
    }
}
