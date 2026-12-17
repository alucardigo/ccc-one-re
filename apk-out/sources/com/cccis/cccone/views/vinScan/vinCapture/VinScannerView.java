package com.cccis.cccone.views.vinScan.vinCapture;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import androidx.appcompat.widget.SwitchCompat;
import com.cccis.cccone.databinding.VinScannerViewBinding;
import com.cccis.cccone.views.vinScan.VinScanGuidelineView;
import com.cccis.framework.camera.ui.ZoomControl;
import com.cccis.framework.ui.widget.CCCFrameLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VinScannerView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010 \u001a\u00020!H\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerView;", "Lcom/cccis/framework/ui/widget/CCCFrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/VinScannerViewBinding;", "guidelineView", "Lcom/cccis/cccone/views/vinScan/VinScanGuidelineView;", "getGuidelineView", "()Lcom/cccis/cccone/views/vinScan/VinScanGuidelineView;", "captureView", "Lcom/cccis/cccone/views/vinScan/vinCapture/CaptureView;", "getCaptureView", "()Lcom/cccis/cccone/views/vinScan/vinCapture/CaptureView;", "metricsSwitch", "Landroidx/appcompat/widget/SwitchCompat;", "getMetricsSwitch", "()Landroidx/appcompat/widget/SwitchCompat;", "previewImage", "Landroid/widget/ImageView;", "getPreviewImage", "()Landroid/widget/ImageView;", "zoomControl", "Lcom/cccis/framework/camera/ui/ZoomControl;", "getZoomControl", "()Lcom/cccis/framework/camera/ui/ZoomControl;", "onDispose", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VinScannerView extends CCCFrameLayout {
    public static final int $stable = 8;
    private final VinScannerViewBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VinScannerView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VinScannerView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VinScannerView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        VinScannerViewBinding vinScannerViewBindingInflate = VinScannerViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(vinScannerViewBindingInflate, "inflate(...)");
        this.binding = vinScannerViewBindingInflate;
        getCaptureView().getSurfaceView().setWillNotDraw(false);
        getPreviewImage().setBackgroundColor(Color.parseColor("#73FF59"));
    }

    public /* synthetic */ VinScannerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final VinScanGuidelineView getGuidelineView() {
        VinScanGuidelineView vinScanGuidelineView = this.binding.vinScanGuidelineView;
        Intrinsics.checkNotNullExpressionValue(vinScanGuidelineView, "vinScanGuidelineView");
        return vinScanGuidelineView;
    }

    public final CaptureView getCaptureView() {
        CaptureView captureView = this.binding.captureView;
        Intrinsics.checkNotNullExpressionValue(captureView, "captureView");
        return captureView;
    }

    public final SwitchCompat getMetricsSwitch() {
        SwitchCompat switch1 = this.binding.switch1;
        Intrinsics.checkNotNullExpressionValue(switch1, "switch1");
        return switch1;
    }

    public final ImageView getPreviewImage() {
        ImageView previewImage = this.binding.previewImage;
        Intrinsics.checkNotNullExpressionValue(previewImage, "previewImage");
        return previewImage;
    }

    public final ZoomControl getZoomControl() {
        ZoomControl zoomControl = this.binding.zoomControl;
        Intrinsics.checkNotNullExpressionValue(zoomControl, "zoomControl");
        return zoomControl;
    }

    @Override // com.cccis.framework.ui.widget.CCCFrameLayout
    protected void onDispose() {
        getGuidelineView().dispose();
        super.onDispose();
    }
}
