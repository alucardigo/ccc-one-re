package com.cccis.framework.ui.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PulsatingPageIndicatorView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0016\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u001f\u001a\u00020 H\u0015J<\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00072\b\b\u0001\u0010%\u001a\u00020\u00072\b\b\u0001\u0010&\u001a\u00020\u00072\b\b\u0001\u0010'\u001a\u00020\u0007J4\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00072\b\b\u0001\u0010(\u001a\u00020\u00072\b\b\u0001\u0010)\u001a\u00020\u0007H\u0016J\b\u0010*\u001a\u00020 H\u0002J\b\u0010+\u001a\u00020 H\u0002J\u0010\u0010,\u001a\u00020 2\u0006\u0010-\u001a\u00020\u0007H\u0016R\u001e\u0010\u000b\u001a\u00020\u00078\u0004@\u0004X\u0085\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0011X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\u001aX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/cccis/framework/ui/widget/PulsatingPageIndicatorView;", "Lcom/cccis/framework/ui/widget/PageIndicatorView;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "pulsateColor", "getPulsateColor", "()I", "setPulsateColor", "(I)V", "accelerateAnimator", "Landroid/animation/ValueAnimator;", "getAccelerateAnimator", "()Landroid/animation/ValueAnimator;", "setAccelerateAnimator", "(Landroid/animation/ValueAnimator;)V", "decelerateAnimator", "getDecelerateAnimator", "setDecelerateAnimator", "isPulsating", "", "()Z", "setPulsating", "(Z)V", "firstSwipe", "setupIconDrawables", "", "setupIcons", "numPages", "iconDiameter", "iconPaddingDp", "selectedColorRes", "unselectedColorRes", "pulsateColorRes", "selectedColor", "unselectedColor", "endPulsate", "resetFirstIcon", "setSelectedIcon", "iconIndex", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class PulsatingPageIndicatorView extends PageIndicatorView {
    private ValueAnimator accelerateAnimator;
    private ValueAnimator decelerateAnimator;
    private boolean firstSwipe;
    private boolean isPulsating;
    private int pulsateColor;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PulsatingPageIndicatorView(Context ctx) {
        this(ctx, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PulsatingPageIndicatorView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PulsatingPageIndicatorView(Context ctx, AttributeSet attributeSet, int i) {
        this(ctx, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PulsatingPageIndicatorView(Context ctx, AttributeSet attributeSet, int i, int i2) {
        super(ctx, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "ofInt(...)");
        this.accelerateAnimator = valueAnimatorOfInt;
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, 0);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt2, "ofInt(...)");
        this.decelerateAnimator = valueAnimatorOfInt2;
        this.isPulsating = true;
        this.firstSwipe = true;
    }

    public /* synthetic */ PulsatingPageIndicatorView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    protected final int getPulsateColor() {
        return this.pulsateColor;
    }

    protected final void setPulsateColor(int i) {
        this.pulsateColor = i;
    }

    protected final ValueAnimator getAccelerateAnimator() {
        return this.accelerateAnimator;
    }

    protected final void setAccelerateAnimator(ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "<set-?>");
        this.accelerateAnimator = valueAnimator;
    }

    protected final ValueAnimator getDecelerateAnimator() {
        return this.decelerateAnimator;
    }

    protected final void setDecelerateAnimator(ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "<set-?>");
        this.decelerateAnimator = valueAnimator;
    }

    /* JADX INFO: renamed from: isPulsating, reason: from getter */
    protected final boolean getIsPulsating() {
        return this.isPulsating;
    }

    protected final void setPulsating(boolean z) {
        this.isPulsating = z;
    }

    @Override // com.cccis.framework.ui.widget.PageIndicatorView
    protected void setupIconDrawables() {
        super.setupIconDrawables();
        GradientDrawable gradientDrawable = getTabIcons().get(0);
        Intrinsics.checkNotNullExpressionValue(gradientDrawable, "get(...)");
        final GradientDrawable gradientDrawable2 = gradientDrawable;
        ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(this.pulsateColor, getUnselectedColor());
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfArgb, "ofArgb(...)");
        this.accelerateAnimator = valueAnimatorOfArgb;
        ValueAnimator valueAnimatorOfArgb2 = ValueAnimator.ofArgb(getUnselectedColor(), this.pulsateColor);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfArgb2, "ofArgb(...)");
        this.decelerateAnimator = valueAnimatorOfArgb2;
        this.accelerateAnimator.setDuration(500L);
        this.decelerateAnimator.setDuration(500L);
        final Function1 function1 = new Function1() { // from class: com.cccis.framework.ui.widget.PulsatingPageIndicatorView$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PulsatingPageIndicatorView.setupIconDrawables$lambda$0(this.f$0, gradientDrawable2, (ValueAnimator) obj);
            }
        };
        this.accelerateAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.cccis.framework.ui.widget.PulsatingPageIndicatorView$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                PulsatingPageIndicatorView.setupIconDrawables$lambda$1(function1, valueAnimator);
            }
        });
        this.decelerateAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.cccis.framework.ui.widget.PulsatingPageIndicatorView$$ExternalSyntheticLambda2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                PulsatingPageIndicatorView.setupIconDrawables$lambda$2(function1, valueAnimator);
            }
        });
        this.accelerateAnimator.addListener(new Animator.AnimatorListener() { // from class: com.cccis.framework.ui.widget.PulsatingPageIndicatorView.setupIconDrawables.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (PulsatingPageIndicatorView.this.getIsPulsating()) {
                    PulsatingPageIndicatorView.this.getDecelerateAnimator().start();
                }
            }
        });
        this.decelerateAnimator.addListener(new Animator.AnimatorListener() { // from class: com.cccis.framework.ui.widget.PulsatingPageIndicatorView.setupIconDrawables.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (PulsatingPageIndicatorView.this.getIsPulsating()) {
                    PulsatingPageIndicatorView.this.getAccelerateAnimator().start();
                }
            }
        });
        this.accelerateAnimator.start();
    }

    static final Unit setupIconDrawables$lambda$0(PulsatingPageIndicatorView pulsatingPageIndicatorView, GradientDrawable gradientDrawable, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (pulsatingPageIndicatorView.isPulsating) {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            gradientDrawable.setColorFilter(new PorterDuffColorFilter(((Integer) animatedValue).intValue(), PorterDuff.Mode.SRC));
        } else {
            pulsatingPageIndicatorView.endPulsate();
        }
        return Unit.INSTANCE;
    }

    static final void setupIconDrawables$lambda$1(Function1 function1, ValueAnimator p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        function1.invoke(p0);
    }

    static final void setupIconDrawables$lambda$2(Function1 function1, ValueAnimator p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        function1.invoke(p0);
    }

    public final void setupIcons(int numPages, int iconDiameter, int iconPaddingDp, int selectedColorRes, int unselectedColorRes, int pulsateColorRes) {
        this.pulsateColor = ContextCompat.getColor(getContext(), pulsateColorRes);
        super.setupIcons(numPages, iconDiameter, iconPaddingDp, selectedColorRes, unselectedColorRes);
        getTabIcons().get(0).setColorFilter(new PorterDuffColorFilter(this.pulsateColor, PorterDuff.Mode.SRC));
    }

    @Override // com.cccis.framework.ui.widget.PageIndicatorView
    public void setupIcons(int numPages, int iconDiameter, int iconPaddingDp, int selectedColor, int unselectedColor) {
        setupIcons(numPages, iconDiameter, iconPaddingDp, selectedColor, unselectedColor, 0);
    }

    private final void endPulsate() {
        if (this.isPulsating) {
            this.isPulsating = false;
            this.accelerateAnimator.cancel();
            this.decelerateAnimator.cancel();
            this.accelerateAnimator.end();
            this.decelerateAnimator.end();
            resetFirstIcon();
        }
    }

    private final void resetFirstIcon() {
        getTabIcons().get(0).setColorFilter(new PorterDuffColorFilter(getUnselectedColor(), PorterDuff.Mode.SRC));
    }

    @Override // com.cccis.framework.ui.widget.PageIndicatorView
    public void setSelectedIcon(int iconIndex) {
        if (this.firstSwipe) {
            this.firstSwipe = false;
            return;
        }
        this.isPulsating = false;
        super.setSelectedIcon(iconIndex);
        endPulsate();
    }
}
