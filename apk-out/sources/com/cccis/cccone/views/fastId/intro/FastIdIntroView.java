package com.cccis.cccone.views.fastId.intro;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.ViewPager;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.SlidingTabView;
import com.cccis.cccone.databinding.FastidIntroViewBinding;
import com.cccis.framework.ui.widget.PulsatingPageIndicatorView;
import com.cccis.framework.ui.widget.SlidingTabLayout;
import com.cccis.framework.ui.widget.SlidingTabStrip;
import com.cccis.framework.ui.widget.ViewPagerEx;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FastIdIntroView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u001a\u0010\u001f\u001a\u00020 2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010!\u001a\u00020\u0007H\u0014J\u000e\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020\u0007R\u0016\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0016\u0010\u000f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\u0007X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u0014\u0010\u0013\u001a\u00020\u0007X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\fR\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u0011\u0010\u001b\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006$"}, d2 = {"Lcom/cccis/cccone/views/fastId/intro/FastIdIntroView;", "Lcom/cccis/cccone/app/ui/SlidingTabView;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "pulsateColor", "getPulsateColor", "()I", "selectedColor", "getSelectedColor", "unselectedColor", "getUnselectedColor", "ICON_DIAMETER_DP", "getICON_DIAMETER_DP", "ICON_PADDING_DP", "getICON_PADDING_DP", "binding", "Lcom/cccis/cccone/databinding/FastidIntroViewBinding;", "getSlidingTabLayout", "Lcom/cccis/framework/ui/widget/SlidingTabLayout;", "getViewPager", "Landroidx/viewpager/widget/ViewPager;", "pageIndicatorView", "Lcom/cccis/framework/ui/widget/PulsatingPageIndicatorView;", "getPageIndicatorView", "()Lcom/cccis/framework/ui/widget/PulsatingPageIndicatorView;", "init", "", "defStyleAttr", "setupIcons", "numIcons", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class FastIdIntroView extends SlidingTabView {
    public static final int $stable = 8;
    private final int ICON_DIAMETER_DP;
    private final int ICON_PADDING_DP;
    private FastidIntroViewBinding binding;
    private final int pulsateColor;
    private final int selectedColor;
    private final int unselectedColor;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FastIdIntroView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FastIdIntroView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FastIdIntroView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.pulsateColor = R.color.primaryBlue;
        this.selectedColor = R.color.midGrey;
        this.unselectedColor = R.color.divider_grey;
        this.ICON_DIAMETER_DP = 6;
        this.ICON_PADDING_DP = 10;
    }

    public /* synthetic */ FastIdIntroView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final int getPulsateColor() {
        return this.pulsateColor;
    }

    public final int getSelectedColor() {
        return this.selectedColor;
    }

    public final int getUnselectedColor() {
        return this.unselectedColor;
    }

    public final int getICON_DIAMETER_DP() {
        return this.ICON_DIAMETER_DP;
    }

    public final int getICON_PADDING_DP() {
        return this.ICON_PADDING_DP;
    }

    @Override // com.cccis.cccone.app.ui.SlidingTabView
    public SlidingTabLayout getSlidingTabLayout() {
        FastidIntroViewBinding fastidIntroViewBinding = this.binding;
        if (fastidIntroViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fastidIntroViewBinding = null;
        }
        SlidingTabLayout slidingTabLayout = fastidIntroViewBinding.slidingTabLayout;
        Intrinsics.checkNotNullExpressionValue(slidingTabLayout, "slidingTabLayout");
        return slidingTabLayout;
    }

    @Override // com.cccis.cccone.app.ui.SlidingTabView
    public ViewPager getViewPager() {
        FastidIntroViewBinding fastidIntroViewBinding = this.binding;
        if (fastidIntroViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fastidIntroViewBinding = null;
        }
        ViewPagerEx viewPager = fastidIntroViewBinding.viewPager;
        Intrinsics.checkNotNullExpressionValue(viewPager, "viewPager");
        return viewPager;
    }

    public final PulsatingPageIndicatorView getPageIndicatorView() {
        FastidIntroViewBinding fastidIntroViewBinding = this.binding;
        if (fastidIntroViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fastidIntroViewBinding = null;
        }
        PulsatingPageIndicatorView pageIndicatorView = fastidIntroViewBinding.pageIndicatorView;
        Intrinsics.checkNotNullExpressionValue(pageIndicatorView, "pageIndicatorView");
        return pageIndicatorView;
    }

    @Override // com.cccis.cccone.app.ui.SlidingTabView
    protected void init(AttributeSet attrs, int defStyleAttr) {
        FastidIntroViewBinding fastidIntroViewBindingInflate = FastidIntroViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(fastidIntroViewBindingInflate, "inflate(...)");
        this.binding = fastidIntroViewBindingInflate;
        if (fastidIntroViewBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fastidIntroViewBindingInflate = null;
        }
        SlidingTabStrip tabStrip = fastidIntroViewBindingInflate.slidingTabLayout.getTabStrip();
        ViewParent parent = tabStrip.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) parent).removeView(tabStrip);
    }

    public final void setupIcons(int numIcons) {
        FastidIntroViewBinding fastidIntroViewBinding = this.binding;
        if (fastidIntroViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fastidIntroViewBinding = null;
        }
        fastidIntroViewBinding.pageIndicatorView.setupIcons(numIcons, this.ICON_DIAMETER_DP, this.ICON_PADDING_DP, this.selectedColor, this.unselectedColor, this.pulsateColor);
    }
}
