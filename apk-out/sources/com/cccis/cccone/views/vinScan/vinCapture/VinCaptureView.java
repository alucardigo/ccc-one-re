package com.cccis.cccone.views.vinScan.vinCapture;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;
import androidx.window.reflection.WindowExtensionsConstants;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.SlidingTabView;
import com.cccis.cccone.databinding.VinCaptureViewBinding;
import com.cccis.framework.ui.widget.SlidingTabLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VinCaptureView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u001a\u0010\u0010\u001a\u00020\u00112\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u0007H\u0014J\u0010\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\rH\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/views/vinScan/vinCapture/VinCaptureView;", "Lcom/cccis/cccone/app/ui/SlidingTabView;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/VinCaptureViewBinding;", "getSlidingTabLayout", "Lcom/cccis/framework/ui/widget/SlidingTabLayout;", "getViewPager", "Landroidx/viewpager/widget/ViewPager;", "init", "", "defStyleAttr", "customizeTabs", WindowExtensionsConstants.LAYOUT_PACKAGE, "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VinCaptureView extends SlidingTabView {
    public static final int $stable = 8;
    private VinCaptureViewBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VinCaptureView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VinCaptureView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VinCaptureView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    public /* synthetic */ VinCaptureView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // com.cccis.cccone.app.ui.SlidingTabView
    public SlidingTabLayout getSlidingTabLayout() {
        VinCaptureViewBinding vinCaptureViewBinding = this.binding;
        if (vinCaptureViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vinCaptureViewBinding = null;
        }
        SlidingTabLayout slidingTabLayout = vinCaptureViewBinding.slidingTabLayout;
        Intrinsics.checkNotNullExpressionValue(slidingTabLayout, "slidingTabLayout");
        return slidingTabLayout;
    }

    @Override // com.cccis.cccone.app.ui.SlidingTabView
    public ViewPager getViewPager() {
        VinCaptureViewBinding vinCaptureViewBinding = this.binding;
        if (vinCaptureViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vinCaptureViewBinding = null;
        }
        ViewPager viewPager = vinCaptureViewBinding.viewPager;
        Intrinsics.checkNotNullExpressionValue(viewPager, "viewPager");
        return viewPager;
    }

    @Override // com.cccis.cccone.app.ui.SlidingTabView
    protected void init(AttributeSet attrs, int defStyleAttr) {
        VinCaptureViewBinding vinCaptureViewBindingInflate = VinCaptureViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(vinCaptureViewBindingInflate, "inflate(...)");
        this.binding = vinCaptureViewBindingInflate;
    }

    @Override // com.cccis.cccone.app.ui.SlidingTabView
    protected void customizeTabs(SlidingTabLayout layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        layout.setDistributeEvenly(true);
        layout.setCustomTabView(R.layout.vin_capture_tab, R.id.captureTabText);
        layout.setCustomTabColorizer(new SlidingTabLayout.TabColorizer() { // from class: com.cccis.cccone.views.vinScan.vinCapture.VinCaptureView$$ExternalSyntheticLambda0
            @Override // com.cccis.framework.ui.widget.SlidingTabLayout.TabColorizer
            public final int getIndicatorColor(int i) {
                return ContextCompat.getColor(this.f$0.getContext(), android.R.color.white);
            }
        });
    }
}
