package com.cccis.framework.camera.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RotateDrawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.ui.drawable.TextDrawable;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ZoomControl.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0017\u001a\u00020\bH\u0002J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0002J\"\u0010#\u001a\u00020\u001e2\b\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020\"H\u0002J\u0012\u0010*\u001a\u00020\u001e2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u0012\u0010+\u001a\u00020\u001e2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016R4\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/cccis/framework/camera/ui/ZoomControl;", "Landroidx/appcompat/widget/AppCompatSeekBar;", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "value", "", "Lcom/cccis/framework/camera/ui/ZoomDisplayItem;", "zoomDisplayMap", "getZoomDisplayMap", "()Ljava/util/List;", "setZoomDisplayMap", "(Ljava/util/List;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/cccis/framework/camera/ui/IZoomListener;", "thumbTextDrawable", "Lcom/cccis/framework/ui/drawable/TextDrawable;", "getCurrentRotation", "createRotatedDrawable", "Landroid/graphics/drawable/RotateDrawable;", "degrees", "childDrawable", "Landroid/graphics/drawable/Drawable;", "setZoomListener", "", "getCurrentZoomText", "", "zoomLevel", "", "onProgressChanged", "seekBar", "Landroid/widget/SeekBar;", "progress", "fromUser", "", "getZoomLevel", "onStartTrackingTouch", "onStopTrackingTouch", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ZoomControl extends AppCompatSeekBar implements SeekBar.OnSeekBarChangeListener {
    private IZoomListener listener;
    private TextDrawable thumbTextDrawable;
    private List<ZoomDisplayItem> zoomDisplayMap;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ZoomControl(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ZoomControl(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int getCurrentRotation() {
        return 2500;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZoomControl(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setMax(1);
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        this.thumbTextDrawable = new TextDrawable(resources, "");
        int currentRotation = getCurrentRotation();
        TextDrawable textDrawable = this.thumbTextDrawable;
        Intrinsics.checkNotNull(textDrawable);
        setThumb(new LayerDrawable(new Drawable[]{getThumb(), createRotatedDrawable(currentRotation, textDrawable)}));
        setOnSeekBarChangeListener(this);
    }

    public /* synthetic */ ZoomControl(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final List<ZoomDisplayItem> getZoomDisplayMap() {
        return this.zoomDisplayMap;
    }

    public final void setZoomDisplayMap(List<ZoomDisplayItem> list) {
        TextDrawable textDrawable;
        this.zoomDisplayMap = list;
        if (list == null || (textDrawable = this.thumbTextDrawable) == null) {
            return;
        }
        textDrawable.setText(getCurrentZoomText(getZoomLevel()));
    }

    private final RotateDrawable createRotatedDrawable(int degrees, Drawable childDrawable) {
        RotateDrawable rotateDrawable = new RotateDrawable();
        rotateDrawable.setFromDegrees(0.0f);
        rotateDrawable.setToDegrees(360.0f);
        rotateDrawable.setPivotX(0.525f);
        rotateDrawable.setPivotY(0.55f);
        rotateDrawable.setLevel(degrees);
        rotateDrawable.setDrawable(childDrawable);
        return rotateDrawable;
    }

    public final void setZoomListener(IZoomListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    private final String getCurrentZoomText(float zoomLevel) {
        ZoomDisplayItem zoomDisplayItem;
        String zoomText;
        List<ZoomDisplayItem> list = this.zoomDisplayMap;
        if (list != null && (zoomDisplayItem = (ZoomDisplayItem) CollectionsKt.getOrNull(list, (int) zoomLevel)) != null && (zoomText = zoomDisplayItem.getZoomText()) != null) {
            return zoomText;
        }
        return ((int) zoomLevel) + "x";
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        float zoomLevel = getZoomLevel();
        IZoomListener iZoomListener = this.listener;
        String strOnZoomChanged = iZoomListener != null ? iZoomListener.onZoomChanged(zoomLevel) : null;
        Tracer.traceDebug("Zoom TextOverride = " + strOnZoomChanged, new Object[0]);
        TextDrawable textDrawable = this.thumbTextDrawable;
        if (textDrawable != null) {
            if (strOnZoomChanged == null) {
                strOnZoomChanged = getCurrentZoomText(zoomLevel);
            }
            textDrawable.setText(strOnZoomChanged);
        }
    }

    private final float getZoomLevel() {
        return getProgress();
    }
}
