package com.cccis.cccone.views.vinScan;

import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.cccis.cccone.databinding.VinScanGuidelineViewBinding;
import com.cccis.framework.core.android.tools.ScreenUtil;
import com.cccis.framework.ui.widget.CCCFrameLayout;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VinScanGuidelineView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001+B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!J\u0010\u0010\"\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!J0\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0007H\u0002J\b\u0010*\u001a\u00020\u001fH\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006,"}, d2 = {"Lcom/cccis/cccone/views/vinScan/VinScanGuidelineView;", "Lcom/cccis/framework/ui/widget/CCCFrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/VinScanGuidelineViewBinding;", "bottomLeft", "Landroid/widget/ImageView;", "getBottomLeft", "()Landroid/widget/ImageView;", "bottomRight", "getBottomRight", "topLeft", "getTopLeft", "topRight", "getTopRight", "statusLabel", "Landroid/widget/TextView;", "getStatusLabel", "()Landroid/widget/TextView;", "guidelineBounds", "Landroid/graphics/Rect;", "getGuidelineBounds", "()Landroid/graphics/Rect;", "setupForBarCode", "", "interpolatedDuration", "", "setupForQrCode", "updateLayoutParams", Promotion.ACTION_VIEW, "Landroid/view/View;", "left", "top", "right", "bottom", "onDispose", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VinScanGuidelineView extends CCCFrameLayout {
    public static final float DURATION = 1.0f;
    private final VinScanGuidelineViewBinding binding;
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VinScanGuidelineView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VinScanGuidelineView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VinScanGuidelineView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        VinScanGuidelineViewBinding vinScanGuidelineViewBindingInflate = VinScanGuidelineViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(vinScanGuidelineViewBindingInflate, "inflate(...)");
        this.binding = vinScanGuidelineViewBindingInflate;
    }

    public /* synthetic */ VinScanGuidelineView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final ImageView getBottomLeft() {
        ImageView scanGuideBottomLeft = this.binding.scanGuideBottomLeft;
        Intrinsics.checkNotNullExpressionValue(scanGuideBottomLeft, "scanGuideBottomLeft");
        return scanGuideBottomLeft;
    }

    private final ImageView getBottomRight() {
        ImageView scanGuideBottomRight = this.binding.scanGuideBottomRight;
        Intrinsics.checkNotNullExpressionValue(scanGuideBottomRight, "scanGuideBottomRight");
        return scanGuideBottomRight;
    }

    private final ImageView getTopLeft() {
        ImageView scanGuideTopLeft = this.binding.scanGuideTopLeft;
        Intrinsics.checkNotNullExpressionValue(scanGuideTopLeft, "scanGuideTopLeft");
        return scanGuideTopLeft;
    }

    private final ImageView getTopRight() {
        ImageView scanGuideTopRight = this.binding.scanGuideTopRight;
        Intrinsics.checkNotNullExpressionValue(scanGuideTopRight, "scanGuideTopRight");
        return scanGuideTopRight;
    }

    public final TextView getStatusLabel() {
        View viewFindViewById = this.binding.getRoot().findViewById(R.id.text1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        return (TextView) viewFindViewById;
    }

    public final Rect getGuidelineBounds() {
        return new Rect(getTopLeft().getLeft(), getTopLeft().getTop(), getTopRight().getRight(), getBottomRight().getBottom());
    }

    public static /* synthetic */ void setupForBarCode$default(VinScanGuidelineView vinScanGuidelineView, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        vinScanGuidelineView.setupForBarCode(f);
    }

    public final void setupForBarCode(float interpolatedDuration) {
        int i = (int) (70.0f * interpolatedDuration);
        updateLayoutParams(getTopLeft(), -50, i, 0, 0);
        updateLayoutParams(getTopRight(), 0, i, -50, 0);
        updateLayoutParams(getBottomLeft(), -50, 0, 0, i);
        updateLayoutParams(getBottomRight(), 0, 0, -50, i);
    }

    public static /* synthetic */ void setupForQrCode$default(VinScanGuidelineView vinScanGuidelineView, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        vinScanGuidelineView.setupForQrCode(f);
    }

    public final void setupForQrCode(float interpolatedDuration) {
        int i = (int) (210.0f * interpolatedDuration);
        updateLayoutParams(getTopLeft(), -85, i, 0, 0);
        updateLayoutParams(getTopRight(), 0, i, -85, 0);
        updateLayoutParams(getBottomLeft(), -85, 0, 0, i);
        updateLayoutParams(getBottomRight(), 0, 0, -85, i);
    }

    private final void updateLayoutParams(View view, int left, int top, int right, int bottom) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((FrameLayout.LayoutParams) layoutParams);
        layoutParams2.setMargins((int) ScreenUtil.convertDipToPixel(getContext(), left), (int) ScreenUtil.convertDipToPixel(getContext(), top), (int) ScreenUtil.convertDipToPixel(getContext(), right), (int) ScreenUtil.convertDipToPixel(getContext(), bottom));
        view.setLayoutParams(layoutParams2);
    }

    @Override // com.cccis.framework.ui.widget.CCCFrameLayout
    protected void onDispose() {
        ImageView[] imageViewArr = {getBottomLeft(), getBottomRight(), getTopLeft(), getTopRight()};
        for (int i = 0; i < 4; i++) {
            ImageView imageView = imageViewArr[i];
            imageView.setImageDrawable(null);
            imageView.setImageBitmap(null);
        }
        super.onDispose();
    }
}
