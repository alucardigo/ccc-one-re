package com.cccis.framework.ui;

import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import com.cccis.framework.ui.databinding.LoadingCloudViewBinding;
import com.cccis.framework.ui.widget.CCCFrameLayout;
import com.cccis.framework.ui.widget.alerts.ILoadingCloudView;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadingCloudView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\f\b\u0016\u0018\u0000 52\u00020\u00012\u00020\u0002:\u00015B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010)\u001a\u00020*2\b\b\u0001\u0010+\u001a\u00020\bJ\u0010\u0010,\u001a\u00020*2\b\b\u0001\u0010-\u001a\u00020\bJ\u0012\u0010.\u001a\u00020*2\b\b\u0001\u0010+\u001a\u00020\bH\u0016J\u0010\u0010/\u001a\u00020*2\b\b\u0001\u0010+\u001a\u00020\bJ\b\u00100\u001a\u00020*H\u0014J\b\u00101\u001a\u00020*H\u0014J\b\u00102\u001a\u00020*H\u0004J\b\u00103\u001a\u00020*H\u0004J\b\u00104\u001a\u00020*H\u0014R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00188DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00188DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00188DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020#X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020\u0000X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u00066"}, d2 = {"Lcom/cccis/framework/ui/LoadingCloudView;", "Lcom/cccis/framework/ui/widget/CCCFrameLayout;", "Lcom/cccis/framework/ui/widget/alerts/ILoadingCloudView;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "cloudStyle", "Lcom/cccis/framework/ui/LoadingCloudStyle;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;ILcom/cccis/framework/ui/LoadingCloudStyle;)V", "animatorSet", "Landroid/animation/AnimatorSet;", "getAnimatorSet", "()Landroid/animation/AnimatorSet;", "setAnimatorSet", "(Landroid/animation/AnimatorSet;)V", "cloudImage", "Landroid/widget/ImageView;", "getCloudImage", "()Landroid/widget/ImageView;", "circle1", "Landroid/view/View;", "getCircle1", "()Landroid/view/View;", "circle2", "getCircle2", "circle3", "getCircle3", "layoutRes", "getLayoutRes", "()I", "topBinding", "Lcom/cccis/framework/ui/databinding/LoadingCloudViewBinding;", "getTopBinding", "()Lcom/cccis/framework/ui/databinding/LoadingCloudViewBinding;", Promotion.ACTION_VIEW, "getView", "()Lcom/cccis/framework/ui/LoadingCloudView;", "setCloudImageTint", "", TypedValues.Custom.S_COLOR, "setLoadingCirclesColorRes", "colorRes", "setLoadingColor", "setLoadingCirclesColor", "onAttachedToWindow", "onDetachedFromWindow", "clearAllAnimations", "startAnimations", "onDispose", "Companion", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class LoadingCloudView extends CCCFrameLayout implements ILoadingCloudView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final float DEFAULT_ALPHA = 0.35f;
    private AnimatorSet animatorSet;
    private final LoadingCloudViewBinding topBinding;
    private final LoadingCloudView view;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoadingCloudView(Context ctx) {
        this(ctx, null, 0, null, 14, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoadingCloudView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, null, 12, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoadingCloudView(Context ctx, AttributeSet attributeSet, int i) {
        this(ctx, attributeSet, i, null, 8, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingCloudView(Context ctx, AttributeSet attributeSet, int i, LoadingCloudStyle cloudStyle) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(cloudStyle, "cloudStyle");
        LayoutInflater.from(ctx).inflate(getLayoutRes(), this);
        LoadingCloudViewBinding loadingCloudViewBindingBind = LoadingCloudViewBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(loadingCloudViewBindingBind, "bind(...)");
        this.topBinding = loadingCloudViewBindingBind;
        getCircle1().setAlpha(DEFAULT_ALPHA);
        getCircle2().setAlpha(DEFAULT_ALPHA);
        getCircle3().setAlpha(DEFAULT_ALPHA);
        if (cloudStyle == LoadingCloudStyle.Outlined) {
            loadingCloudViewBindingBind.imageView.setImageDrawable(ResourcesCompat.getDrawable(ctx.getResources(), R.drawable.ic_cloud_outlined, null));
        }
        this.view = this;
    }

    public /* synthetic */ LoadingCloudView(Context context, AttributeSet attributeSet, int i, LoadingCloudStyle loadingCloudStyle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? LoadingCloudStyle.Outlined : loadingCloudStyle);
    }

    protected final AnimatorSet getAnimatorSet() {
        return this.animatorSet;
    }

    protected final void setAnimatorSet(AnimatorSet animatorSet) {
        this.animatorSet = animatorSet;
    }

    public final ImageView getCloudImage() {
        ImageView imageView = this.topBinding.imageView;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        return imageView;
    }

    protected final View getCircle1() {
        View circle1View = this.topBinding.circle1View;
        Intrinsics.checkNotNullExpressionValue(circle1View, "circle1View");
        return circle1View;
    }

    protected final View getCircle2() {
        View circle2View = this.topBinding.circle2View;
        Intrinsics.checkNotNullExpressionValue(circle2View, "circle2View");
        return circle2View;
    }

    protected final View getCircle3() {
        View circle3View = this.topBinding.circle3View;
        Intrinsics.checkNotNullExpressionValue(circle3View, "circle3View");
        return circle3View;
    }

    public int getLayoutRes() {
        return R.layout.loading_cloud_view;
    }

    protected final LoadingCloudViewBinding getTopBinding() {
        return this.topBinding;
    }

    @Override // com.cccis.framework.ui.widget.alerts.ILoadingCloudView
    public LoadingCloudView getView() {
        return this.view;
    }

    public final void setCloudImageTint(int color) {
        this.topBinding.imageView.setColorFilter(color);
    }

    public final void setLoadingCirclesColorRes(int colorRes) {
        setLoadingCirclesColor(ContextCompat.getColor(getContext(), colorRes));
    }

    @Override // com.cccis.framework.ui.widget.alerts.ILoadingCloudView
    public void setLoadingColor(int color) {
        setLoadingCirclesColor(color);
    }

    public final void setLoadingCirclesColor(int color) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(color);
        GradientDrawable gradientDrawable2 = gradientDrawable;
        getCircle1().setBackground(gradientDrawable2);
        getCircle2().setBackground(gradientDrawable2);
        getCircle3().setBackground(gradientDrawable2);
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

    protected final void clearAllAnimations() {
        getCircle1().clearAnimation();
        getCircle2().clearAnimation();
        getCircle3().clearAnimation();
        AnimatorSet animatorSet = this.animatorSet;
        if (animatorSet != null) {
            animatorSet.setTarget(null);
            animatorSet.cancel();
        }
    }

    protected final void startAnimations() {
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

    /* JADX INFO: compiled from: LoadingCloudView.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/cccis/framework/ui/LoadingCloudView$Companion;", "", "<init>", "()V", "DEFAULT_ALPHA", "", "createAnimator", "Landroid/animation/ObjectAnimator;", TypedValues.AttributesType.S_TARGET, "Landroid/view/View;", "valuesHolder", "Landroid/animation/PropertyValuesHolder;", "startDelayMs", "", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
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
