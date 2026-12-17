package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damagePoints;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.cccis.cccone.databinding.DamagePointSelectorViewBinding;
import com.cccis.cccone.p002domainobjects.DamagePoint;
import com.cccis.cccone.p002domainobjects.DamageType;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damagePanel.DamagePanelImageUtil;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damageTypeList.DamageTypeColorUtil;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damageTypeList.DamageTypeListView;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damageTypeList.DamageTypeTitleUtil;
import com.cccis.framework.core.android.tools.ScreenUtil;
import com.cccis.framework.core.android.tools.ViewUtil;
import com.cccis.framework.core.common.api.Tracer;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DamagePointViews.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0018H\u0007J\u0010\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"H\u0002J\u0006\u0010#\u001a\u00020\u001eJ\u0010\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020&H\u0002J\u0006\u0010'\u001a\u00020\u001eJ\u0018\u0010(\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020&2\u0006\u0010)\u001a\u00020*H\u0002J\u0010\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020&H\u0002J\u0010\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0010H\u0002J\u0010\u00100\u001a\u00020,2\u0006\u00101\u001a\u00020,H\u0002J\u0018\u00102\u001a\u00020,2\u0006\u00103\u001a\u00020,2\u0006\u00104\u001a\u00020.H\u0002J\u0018\u00105\u001a\u00020*2\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006:"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePoints/DamagePointSelectorView;", "Landroid/widget/FrameLayout;", "Landroid/view/View$OnTouchListener;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/DamagePointSelectorViewBinding;", "damageTypeColorUtil", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damageTypeList/DamageTypeColorUtil;", "mainVehicleImage", "Landroid/widget/ImageView;", "getMainVehicleImage", "()Landroid/widget/ImageView;", "imageContainer", "Landroid/view/ViewGroup;", "damageTypeListView", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damageTypeList/DamageTypeListView;", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePoints/DamagePointSelectorViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePoints/DamagePointSelectorViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePoints/DamagePointSelectorViewModel;)V", "initView", "", "vm", "onDamagePointTapped", "damagePointView", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePoints/DamagePointView;", "clearDamagePoints", "removeDamagePoint", "damagePoint", "Lcom/cccis/cccone/domainobjects/DamagePoint;", "renderDamagePoints", "renderDamagePoint", "animate", "", "convertDamagePointToImagePoint", "Landroid/graphics/PointF;", "getScaledImageBounds", "Landroid/graphics/RectF;", "imageView", "convertToImageViewPoint", "imagePoint", "convertImageViewPointToImagePoint", "point", "imageBounds", "onTouch", "v", "Landroid/view/View;", "event", "Landroid/view/MotionEvent;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DamagePointSelectorView extends FrameLayout implements View.OnTouchListener {
    public static final int $stable = 8;
    private final DamagePointSelectorViewBinding binding;
    private final DamageTypeColorUtil damageTypeColorUtil;
    private final DamageTypeListView damageTypeListView;
    private final ViewGroup imageContainer;
    private final ImageView mainVehicleImage;
    public DamagePointSelectorViewModel viewModel;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DamagePointSelectorView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DamagePointSelectorView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DamagePointSelectorView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        DamagePointSelectorViewBinding damagePointSelectorViewBindingInflate = DamagePointSelectorViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(damagePointSelectorViewBindingInflate, "inflate(...)");
        this.binding = damagePointSelectorViewBindingInflate;
        this.damageTypeColorUtil = new DamageTypeColorUtil(ctx);
        ImageView mainVehicleView = damagePointSelectorViewBindingInflate.mainVehicleView;
        Intrinsics.checkNotNullExpressionValue(mainVehicleView, "mainVehicleView");
        this.mainVehicleImage = mainVehicleView;
        FrameLayout mainVehicleContainer = damagePointSelectorViewBindingInflate.mainVehicleContainer;
        Intrinsics.checkNotNullExpressionValue(mainVehicleContainer, "mainVehicleContainer");
        this.imageContainer = mainVehicleContainer;
        DamageTypeListView damageTypeListView = damagePointSelectorViewBindingInflate.damageTypeListView;
        Intrinsics.checkNotNullExpressionValue(damageTypeListView, "damageTypeListView");
        this.damageTypeListView = damageTypeListView;
    }

    public /* synthetic */ DamagePointSelectorView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final ImageView getMainVehicleImage() {
        return this.mainVehicleImage;
    }

    public final DamagePointSelectorViewModel getViewModel() {
        DamagePointSelectorViewModel damagePointSelectorViewModel = this.viewModel;
        if (damagePointSelectorViewModel != null) {
            return damagePointSelectorViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(DamagePointSelectorViewModel damagePointSelectorViewModel) {
        Intrinsics.checkNotNullParameter(damagePointSelectorViewModel, "<set-?>");
        this.viewModel = damagePointSelectorViewModel;
    }

    public final void initView(DamagePointSelectorViewModel vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        setViewModel(vm);
        this.damageTypeListView.initView(getViewModel().getDamageTypeListModel());
        ImageView imageView = this.mainVehicleImage;
        DamagePanelImageUtil damagePanelImageUtil = DamagePanelImageUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        imageView.setImageDrawable(damagePanelImageUtil.getVehicleImageDrawable(context, getViewModel().getSelectedPanel().getDamagePanel(), getViewModel().getVehicle()));
        this.mainVehicleImage.setOnTouchListener(this);
    }

    private final void onDamagePointTapped(DamagePointView damagePointView) {
        removeDamagePoint(damagePointView.getDamagePoint());
        this.imageContainer.removeView(damagePointView);
    }

    public final void clearDamagePoints() {
        ArrayList arrayList = new ArrayList();
        int childCount = this.imageContainer.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.imageContainer.getChildAt(i);
            if (childAt != this.mainVehicleImage) {
                arrayList.add(childAt);
            }
        }
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            try {
                this.imageContainer.removeView((View) next);
            } catch (Exception e) {
                Tracer.traceError(e, "Failed to clear one or more damage points", new Object[0]);
            }
        }
    }

    private final void removeDamagePoint(DamagePoint damagePoint) {
        getViewModel().getDamagePoints().remove(damagePoint);
    }

    public final void renderDamagePoints() {
        ArrayList<DamagePoint> damagePoints = getViewModel().getDamagePoints();
        ArrayList arrayList = new ArrayList();
        for (Object obj : damagePoints) {
            if (((DamagePoint) obj).damagePanel == getViewModel().getSelectedPanel().getDamagePanel()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            renderDamagePoint((DamagePoint) it.next(), false);
        }
    }

    private final void renderDamagePoint(DamagePoint damagePoint, boolean animate) {
        Context context = getContext();
        PointF pointFConvertToImageViewPoint = convertToImageViewPoint(convertDamagePointToImagePoint(damagePoint));
        float f = pointFConvertToImageViewPoint.x - 10.0f;
        float f2 = pointFConvertToImageViewPoint.y - 10.0f;
        float fConvertDipToPixel = ScreenUtil.convertDipToPixel(context, 20);
        RectF rectF = new RectF(f, f2, f + fConvertDipToPixel, fConvertDipToPixel + f2);
        Intrinsics.checkNotNull(context);
        DamagePointView damagePointView = new DamagePointView(context, null, 0, 6, null);
        damagePointView.setLayoutParams(new FrameLayout.LayoutParams((int) rectF.width(), (int) rectF.height()));
        damagePointView.setX(rectF.left);
        damagePointView.setY(rectF.top);
        damagePointView.setDamagePoint(damagePoint);
        DamageTypeColorUtil damageTypeColorUtil = this.damageTypeColorUtil;
        DamageType damageType = damagePoint.damageType;
        Intrinsics.checkNotNullExpressionValue(damageType, "damageType");
        damagePointView.setDamagePointColor(damageTypeColorUtil.colorForDamageType(damageType));
        DamageTypeTitleUtil damageTypeTitleUtil = DamageTypeTitleUtil.INSTANCE;
        DamageType damageType2 = damagePoint.damageType;
        Intrinsics.checkNotNullExpressionValue(damageType2, "damageType");
        damagePointView.setDamagePointLabel(damageTypeTitleUtil.getDamageTypeString(damageType2, true));
        this.imageContainer.addView(damagePointView);
        if (animate) {
            damagePointView.setAlpha(0.0f);
            damagePointView.setScaleX(2.0f);
            damagePointView.setScaleY(2.0f);
            damagePointView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f);
        }
    }

    private final PointF convertDamagePointToImagePoint(DamagePoint damagePoint) {
        RectF scaledImageBounds = getScaledImageBounds(this.mainVehicleImage);
        return new PointF(damagePoint.x * scaledImageBounds.width(), damagePoint.y * scaledImageBounds.height());
    }

    private final RectF getScaledImageBounds(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        float fMin = Math.min(imageView.getWidth() / intrinsicWidth, imageView.getHeight() / intrinsicHeight);
        float f = intrinsicWidth * fMin;
        float f2 = fMin * intrinsicHeight;
        float width = (int) ((imageView.getWidth() - f) / 2.0f);
        float height = (int) ((imageView.getHeight() - f2) / 2.0f);
        return new RectF(width, height, f + width, f2 + height);
    }

    private final PointF convertToImageViewPoint(PointF imagePoint) {
        RectF scaledImageBounds = getScaledImageBounds(this.mainVehicleImage);
        return new PointF(scaledImageBounds.left + imagePoint.x, scaledImageBounds.top + imagePoint.y);
    }

    private final PointF convertImageViewPointToImagePoint(PointF point, RectF imageBounds) {
        return new PointF(point.x - imageBounds.left, point.y - imageBounds.top);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.mainVehicleImage.getDrawable() == null || v != this.mainVehicleImage) {
            return false;
        }
        if (event.getAction() != 1) {
            return true;
        }
        PointF pointF = new PointF(event.getX(), event.getY());
        PointF pointF2 = new PointF(event.getRawX(), event.getRawY());
        RectF scaledImageBounds = getScaledImageBounds(this.mainVehicleImage);
        PointF pointFConvertImageViewPointToImagePoint = convertImageViewPointToImagePoint(pointF, scaledImageBounds);
        View viewFindViewFromScreenPoint = ViewUtil.findViewFromScreenPoint(this.imageContainer, pointF2, this.mainVehicleImage);
        if (viewFindViewFromScreenPoint != null && viewFindViewFromScreenPoint != this.mainVehicleImage && (viewFindViewFromScreenPoint instanceof DamagePointView)) {
            onDamagePointTapped((DamagePointView) viewFindViewFromScreenPoint);
            return true;
        }
        if (!scaledImageBounds.contains(pointF.x, pointF.y)) {
            Object systemService = getContext().getSystemService("vibrator");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
            ((Vibrator) systemService).vibrate(500L);
            return false;
        }
        RectF rectF = new RectF(pointFConvertImageViewPointToImagePoint.x, pointFConvertImageViewPointToImagePoint.y, 20.0f, 20.0f);
        PointF normalizedPoint = DamagePoint.getNormalizedPoint(new PointF(rectF.left, rectF.top), scaledImageBounds);
        Intrinsics.checkNotNullExpressionValue(normalizedPoint, "getNormalizedPoint(...)");
        DamagePoint damagePoint = new DamagePoint(normalizedPoint.x, normalizedPoint.y);
        damagePoint.damagePanel = getViewModel().getSelectedPanel().getDamagePanel();
        damagePoint.damageType = getViewModel().getSelectedType().getDamageType();
        getViewModel().addDamagePoint(damagePoint);
        renderDamagePoint(damagePoint, true);
        return true;
    }
}
