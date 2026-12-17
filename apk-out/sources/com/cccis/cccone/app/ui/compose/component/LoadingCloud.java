package com.cccis.cccone.app.ui.compose.component;

import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.CalibrateLoadingCloudViewBinding;
import com.cccis.framework.ui.widget.CCCFrameLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FullScreenLoadingCloudView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0016\u001a\u00020\u0017H\u0014J\b\u0010\u0018\u001a\u00020\u0017H\u0014J\b\u0010\u0019\u001a\u00020\u0017H\u0002J\b\u0010\u001a\u001a\u00020\u0017H\u0002J\b\u0010\u001b\u001a\u00020\u0017H\u0014R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/cccis/cccone/app/ui/compose/component/LoadingCloud;", "Lcom/cccis/framework/ui/widget/CCCFrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "animatorSet", "Landroid/animation/AnimatorSet;", "topBinding", "Lcom/cccis/cccone/databinding/CalibrateLoadingCloudViewBinding;", "circle1", "Landroid/view/View;", "getCircle1", "()Landroid/view/View;", "circle2", "getCircle2", "circle3", "getCircle3", "onAttachedToWindow", "", "onDetachedFromWindow", "clearAllAnimations", "startAnimations", "onDispose", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LoadingCloud extends CCCFrameLayout {
    private static final float DEFAULT_ALPHA = 0.35f;
    private AnimatorSet animatorSet;
    private final CalibrateLoadingCloudViewBinding topBinding;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoadingCloud(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoadingCloud(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingCloud(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        LayoutInflater.from(ctx).inflate(R.layout.calibrate_loading_cloud_view, this);
        CalibrateLoadingCloudViewBinding calibrateLoadingCloudViewBindingBind = CalibrateLoadingCloudViewBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(calibrateLoadingCloudViewBindingBind, "bind(...)");
        this.topBinding = calibrateLoadingCloudViewBindingBind;
        getCircle1().setAlpha(DEFAULT_ALPHA);
        getCircle2().setAlpha(DEFAULT_ALPHA);
        getCircle3().setAlpha(DEFAULT_ALPHA);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor("#D3D3D3"));
        GradientDrawable gradientDrawable2 = gradientDrawable;
        getCircle1().setBackground(gradientDrawable2);
        getCircle2().setBackground(gradientDrawable2);
        getCircle3().setBackground(gradientDrawable2);
    }

    public /* synthetic */ LoadingCloud(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final View getCircle1() {
        View circle1View = this.topBinding.circle1View;
        Intrinsics.checkNotNullExpressionValue(circle1View, "circle1View");
        return circle1View;
    }

    private final View getCircle2() {
        View circle2View = this.topBinding.circle2View;
        Intrinsics.checkNotNullExpressionValue(circle2View, "circle2View");
        return circle2View;
    }

    private final View getCircle3() {
        View circle3View = this.topBinding.circle3View;
        Intrinsics.checkNotNullExpressionValue(circle3View, "circle3View");
        return circle3View;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        startAnimations();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        clearAllAnimations();
    }

    private final void clearAllAnimations() {
        getCircle1().clearAnimation();
        getCircle2().clearAnimation();
        getCircle3().clearAnimation();
        AnimatorSet animatorSet = this.animatorSet;
        if (animatorSet != null) {
            animatorSet.setTarget(null);
            animatorSet.cancel();
        }
    }

    private final void startAnimations() {
        PropertyValuesHolder propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe("alpha", Keyframe.ofFloat(0.0f, DEFAULT_ALPHA), Keyframe.ofFloat(0.25f, DEFAULT_ALPHA), Keyframe.ofFloat(0.5f, 0.65f), Keyframe.ofFloat(0.75f, 1.0f), Keyframe.ofFloat(0.975f, DEFAULT_ALPHA));
        AnimatorSet animatorSet = new AnimatorSet();
        Companion companion = INSTANCE;
        View circle1 = getCircle1();
        Intrinsics.checkNotNull(propertyValuesHolderOfKeyframe);
        animatorSet.playTogether(companion.createAnimator(circle1, propertyValuesHolderOfKeyframe, 500), companion.createAnimator(getCircle2(), propertyValuesHolderOfKeyframe, 1000), companion.createAnimator(getCircle3(), propertyValuesHolderOfKeyframe, 1500));
        animatorSet.setDuration(2000L);
        animatorSet.start();
        this.animatorSet = animatorSet;
    }

    @Override // com.cccis.framework.ui.widget.CCCFrameLayout
    protected void onDispose() {
        super.onDispose();
        clearAllAnimations();
    }

    /* JADX INFO: compiled from: FullScreenLoadingCloudView.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/app/ui/compose/component/LoadingCloud$Companion;", "", "<init>", "()V", "DEFAULT_ALPHA", "", "createAnimator", "Landroid/animation/ObjectAnimator;", TypedValues.AttributesType.S_TARGET, "Landroid/view/View;", "valuesHolder", "Landroid/animation/PropertyValuesHolder;", "startDelayMs", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ObjectAnimator createAnimator(View target, PropertyValuesHolder valuesHolder, int startDelayMs) {
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(target, valuesHolder);
            objectAnimatorOfPropertyValuesHolder.setStartDelay(startDelayMs);
            objectAnimatorOfPropertyValuesHolder.setRepeatCount(-1);
            objectAnimatorOfPropertyValuesHolder.setRepeatMode(1);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "apply(...)");
            return objectAnimatorOfPropertyValuesHolder;
        }
    }
}
