package com.cccis.cccone.views.workFile.areas.vehicle.controls;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.VehiclePoiControlBinding;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: VehiclePoiLayout.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010;\u001a\u0010\u0012\f\u0012\n >*\u0004\u0018\u00010=0=0<*\u00020?H\u0002J\u0010\u0010@\u001a\u00020A2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010B\u001a\u00020A2\u0006\u0010C\u001a\u00020\bJ\u0018\u0010D\u001a\u00020A2\u0006\u0010E\u001a\u00020\u00112\b\b\u0001\u0010F\u001a\u00020\bJ\u000e\u0010G\u001a\u00020A2\u0006\u0010E\u001a\u00020\u0011J\u0010\u0010H\u001a\u00020A2\u0006\u0010I\u001a\u00020JH\u0016J\u0010\u0010K\u001a\u00020A2\u0006\u0010L\u001a\u00020=H\u0016J\f\u0010G\u001a\u00020A*\u00020\u0012H\u0002J\u0016\u0010M\u001a\u00020A*\u00020N2\b\b\u0001\u0010O\u001a\u00020\bH\u0002J\u000e\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00110\u0018H\u0002J\u0014\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010H\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R'\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R!\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\"R\u0014\u0010%\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\"R\u0014\u0010'\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\"R\u0014\u0010)\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\"R\u0014\u0010+\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\"R\u0014\u0010-\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\"R\u0014\u0010/\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\"R\u0014\u00101\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\"R\u0014\u00103\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\"R\u0014\u00105\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\"R\u0014\u00107\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u0010\"R\u0014\u00109\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\"¨\u0006R"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/VehiclePoiLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/view/View$OnClickListener;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/VehiclePoiControlBinding;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/OnPoiSelectedListener;", "viewMap", "", "Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/PointOfImpactIndicator;", "Lcom/google/android/material/floatingactionbutton/FloatingActionButton;", "getViewMap", "()Ljava/util/Map;", "viewMap$delegate", "Lkotlin/Lazy;", "poiMap", "Landroid/util/SparseArray;", "getPoiMap", "()Landroid/util/SparseArray;", "poiMap$delegate", "vehicleImage", "Landroid/widget/ImageView;", "getVehicleImage", "()Landroid/widget/ImageView;", "frontRight", "getFrontRight", "()Lcom/google/android/material/floatingactionbutton/FloatingActionButton;", "pillarRight", "getPillarRight", "sideRight", "getSideRight", "qpRight", "getQpRight", "rearRight", "getRearRight", "rear", "getRear", "rearLeft", "getRearLeft", "qpLeft", "getQpLeft", "sideLeft", "getSideLeft", "pillarLeft", "getPillarLeft", "frontLeft", "getFrontLeft", "front", "getFront", "roof", "getRoof", "children", "Lkotlin/sequences/Sequence;", "Landroid/view/View;", "kotlin.jvm.PlatformType", "Landroid/view/ViewGroup;", "setOnPoiSelectedListener", "", "setVehicleImageResId", "imageResourceId", "select", "poi", "resId", "deselect", "setEnabled", "enabled", "", "onClick", "v", "tint", "Landroid/graphics/drawable/Drawable;", TypedValues.Custom.S_COLOR, "initializeSparseArray", "initializeMap", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VehiclePoiLayout extends ConstraintLayout implements View.OnClickListener {
    public static final int $stable = 8;
    private final VehiclePoiControlBinding binding;
    private OnPoiSelectedListener listener;

    /* JADX INFO: renamed from: poiMap$delegate, reason: from kotlin metadata */
    private final Lazy poiMap;

    /* JADX INFO: renamed from: viewMap$delegate, reason: from kotlin metadata */
    private final Lazy viewMap;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VehiclePoiLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VehiclePoiLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        VehiclePoiLayout vehiclePoiLayout = this;
        VehiclePoiControlBinding vehiclePoiControlBindingInflate = VehiclePoiControlBinding.inflate(LayoutInflater.from(context), vehiclePoiLayout);
        Intrinsics.checkNotNullExpressionValue(vehiclePoiControlBindingInflate, "inflate(...)");
        this.binding = vehiclePoiControlBindingInflate;
        this.viewMap = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.controls.VehiclePoiLayout$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.initializeMap();
            }
        });
        this.poiMap = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.controls.VehiclePoiLayout$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.initializeSparseArray();
            }
        });
        for (FloatingActionButton floatingActionButton : SequencesKt.map(SequencesKt.filter(children(vehiclePoiLayout), new Function1() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.controls.VehiclePoiLayout$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(VehiclePoiLayout._init_$lambda$0((View) obj));
            }
        }), new Function1() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.controls.VehiclePoiLayout$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VehiclePoiLayout._init_$lambda$1((View) obj);
            }
        })) {
            floatingActionButton.setOnClickListener(this);
            Drawable contentBackground = floatingActionButton.getContentBackground();
            if (contentBackground != null) {
                tint(contentBackground, R.color.white);
            }
        }
    }

    public /* synthetic */ VehiclePoiLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final Map<PointOfImpactIndicator, FloatingActionButton> getViewMap() {
        return (Map) this.viewMap.getValue();
    }

    private final SparseArray<PointOfImpactIndicator> getPoiMap() {
        return (SparseArray) this.poiMap.getValue();
    }

    private final ImageView getVehicleImage() {
        ImageView vehicleImage = this.binding.vehicleImage;
        Intrinsics.checkNotNullExpressionValue(vehicleImage, "vehicleImage");
        return vehicleImage;
    }

    private final FloatingActionButton getFrontRight() {
        FloatingActionButton frontRight = this.binding.frontRight;
        Intrinsics.checkNotNullExpressionValue(frontRight, "frontRight");
        return frontRight;
    }

    private final FloatingActionButton getPillarRight() {
        FloatingActionButton pillarRight = this.binding.pillarRight;
        Intrinsics.checkNotNullExpressionValue(pillarRight, "pillarRight");
        return pillarRight;
    }

    private final FloatingActionButton getSideRight() {
        FloatingActionButton sideRight = this.binding.sideRight;
        Intrinsics.checkNotNullExpressionValue(sideRight, "sideRight");
        return sideRight;
    }

    private final FloatingActionButton getQpRight() {
        FloatingActionButton qpRight = this.binding.qpRight;
        Intrinsics.checkNotNullExpressionValue(qpRight, "qpRight");
        return qpRight;
    }

    private final FloatingActionButton getRearRight() {
        FloatingActionButton rearRight = this.binding.rearRight;
        Intrinsics.checkNotNullExpressionValue(rearRight, "rearRight");
        return rearRight;
    }

    private final FloatingActionButton getRear() {
        FloatingActionButton rear = this.binding.rear;
        Intrinsics.checkNotNullExpressionValue(rear, "rear");
        return rear;
    }

    private final FloatingActionButton getRearLeft() {
        FloatingActionButton rearLeft = this.binding.rearLeft;
        Intrinsics.checkNotNullExpressionValue(rearLeft, "rearLeft");
        return rearLeft;
    }

    private final FloatingActionButton getQpLeft() {
        FloatingActionButton qpLeft = this.binding.qpLeft;
        Intrinsics.checkNotNullExpressionValue(qpLeft, "qpLeft");
        return qpLeft;
    }

    private final FloatingActionButton getSideLeft() {
        FloatingActionButton sideLeft = this.binding.sideLeft;
        Intrinsics.checkNotNullExpressionValue(sideLeft, "sideLeft");
        return sideLeft;
    }

    private final FloatingActionButton getPillarLeft() {
        FloatingActionButton pillarLeft = this.binding.pillarLeft;
        Intrinsics.checkNotNullExpressionValue(pillarLeft, "pillarLeft");
        return pillarLeft;
    }

    private final FloatingActionButton getFrontLeft() {
        FloatingActionButton frontLeft = this.binding.frontLeft;
        Intrinsics.checkNotNullExpressionValue(frontLeft, "frontLeft");
        return frontLeft;
    }

    private final FloatingActionButton getFront() {
        FloatingActionButton front = this.binding.front;
        Intrinsics.checkNotNullExpressionValue(front, "front");
        return front;
    }

    private final FloatingActionButton getRoof() {
        FloatingActionButton roof = this.binding.roof;
        Intrinsics.checkNotNullExpressionValue(roof, "roof");
        return roof;
    }

    static final boolean _init_$lambda$0(View view) {
        return view instanceof FloatingActionButton;
    }

    static final FloatingActionButton _init_$lambda$1(View view) {
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.google.android.material.floatingactionbutton.FloatingActionButton");
        return (FloatingActionButton) view;
    }

    private final Sequence<View> children(ViewGroup viewGroup) {
        IntRange intRangeUntil = RangesKt.until(0, viewGroup.getChildCount());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(viewGroup.getChildAt(((IntIterator) it).nextInt()));
        }
        return CollectionsKt.asSequence(arrayList);
    }

    public final void setOnPoiSelectedListener(OnPoiSelectedListener listener) {
        this.listener = listener;
    }

    public final void setVehicleImageResId(int imageResourceId) {
        getVehicleImage().setImageResource(imageResourceId);
    }

    public final void select(PointOfImpactIndicator poi, int resId) {
        Drawable contentBackground;
        Intrinsics.checkNotNullParameter(poi, "poi");
        FloatingActionButton floatingActionButton = getViewMap().get(poi);
        if (floatingActionButton == null || (contentBackground = floatingActionButton.getContentBackground()) == null) {
            return;
        }
        tint(contentBackground, resId);
    }

    public final void deselect(PointOfImpactIndicator poi) {
        Intrinsics.checkNotNullParameter(poi, "poi");
        FloatingActionButton floatingActionButton = getViewMap().get(poi);
        if (floatingActionButton != null) {
            deselect(floatingActionButton);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        Iterator<View> it = children(this).iterator();
        while (it.hasNext()) {
            it.next().setEnabled(enabled);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        OnPoiSelectedListener onPoiSelectedListener;
        Intrinsics.checkNotNullParameter(v, "v");
        PointOfImpactIndicator pointOfImpactIndicator = getPoiMap().get(v.getId());
        if (pointOfImpactIndicator == null || (onPoiSelectedListener = this.listener) == null) {
            return;
        }
        onPoiSelectedListener.onSelected(pointOfImpactIndicator);
    }

    private final void deselect(FloatingActionButton floatingActionButton) {
        Drawable contentBackground = floatingActionButton.getContentBackground();
        if (contentBackground != null) {
            tint(contentBackground, R.color.white);
        }
    }

    private final void tint(Drawable drawable, int i) {
        DrawableCompat.setTint(drawable, ContextCompat.getColor(getContext(), i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SparseArray<PointOfImpactIndicator> initializeSparseArray() {
        SparseArray<PointOfImpactIndicator> sparseArray = new SparseArray<>();
        sparseArray.append(getFrontRight().getId(), PointOfImpactIndicator.FrontRight);
        sparseArray.append(getPillarRight().getId(), PointOfImpactIndicator.PillarRight);
        sparseArray.append(getSideRight().getId(), PointOfImpactIndicator.SideRight);
        sparseArray.append(getQpRight().getId(), PointOfImpactIndicator.QPRight);
        sparseArray.append(getRearRight().getId(), PointOfImpactIndicator.RearRight);
        sparseArray.append(getRear().getId(), PointOfImpactIndicator.Rear);
        sparseArray.append(getRearLeft().getId(), PointOfImpactIndicator.RearLeft);
        sparseArray.append(getQpLeft().getId(), PointOfImpactIndicator.QPLeft);
        sparseArray.append(getSideLeft().getId(), PointOfImpactIndicator.SideLeft);
        sparseArray.append(getPillarLeft().getId(), PointOfImpactIndicator.PillarLeft);
        sparseArray.append(getFrontLeft().getId(), PointOfImpactIndicator.FrontLeft);
        sparseArray.append(getFront().getId(), PointOfImpactIndicator.Front);
        sparseArray.append(getRoof().getId(), PointOfImpactIndicator.Roof);
        return sparseArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<PointOfImpactIndicator, FloatingActionButton> initializeMap() {
        return MapsKt.mapOf(TuplesKt.to(PointOfImpactIndicator.FrontRight, getFrontRight()), TuplesKt.to(PointOfImpactIndicator.PillarRight, getPillarRight()), TuplesKt.to(PointOfImpactIndicator.SideRight, getSideRight()), TuplesKt.to(PointOfImpactIndicator.QPRight, getQpRight()), TuplesKt.to(PointOfImpactIndicator.RearRight, getRearRight()), TuplesKt.to(PointOfImpactIndicator.Rear, getRear()), TuplesKt.to(PointOfImpactIndicator.RearLeft, getRearLeft()), TuplesKt.to(PointOfImpactIndicator.QPLeft, getQpLeft()), TuplesKt.to(PointOfImpactIndicator.SideLeft, getSideLeft()), TuplesKt.to(PointOfImpactIndicator.PillarLeft, getPillarLeft()), TuplesKt.to(PointOfImpactIndicator.FrontLeft, getFrontLeft()), TuplesKt.to(PointOfImpactIndicator.Front, getFront()), TuplesKt.to(PointOfImpactIndicator.Roof, getRoof()));
    }
}
