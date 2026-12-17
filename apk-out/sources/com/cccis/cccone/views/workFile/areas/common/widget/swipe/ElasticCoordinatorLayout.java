package com.cccis.cccone.views.workFile.areas.common.widget.swipe;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.cccis.cccone.R;
import com.cccis.framework.core.android.objectModel.IDisposable;
import com.cccis.framework.core.android.tools.ScreenUtil;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.xenione.libs.swipemaker.SwipeLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ElasticCoordinatorLayout.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u001eH\u0016J\u0012\u0010 \u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J \u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u0015H\u0016J\b\u0010'\u001a\u00020\fH\u0016J\b\u0010(\u001a\u00020\u001eH\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\u000e\u0010'\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/common/widget/swipe/ElasticCoordinatorLayout;", "Lcom/cccis/cccone/views/workFile/areas/common/widget/swipe/CCCAbsCoordinatorLayout;", "Lcom/cccis/framework/core/android/objectModel/IDisposable;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "isDragging", "", "isTouchDown", "didInitializeAnchors", "value", "Lcom/cccis/cccone/views/workFile/areas/common/widget/swipe/SwipeLayoutEx;", "swipeLayout", "getSwipeLayout", "()Lcom/cccis/cccone/views/workFile/areas/common/widget/swipe/SwipeLayoutEx;", "additionalContentWidth", "", "getAdditionalContentWidth", "()F", "setAdditionalContentWidth", "(F)V", "startXOffset", "getStartXOffset", "setStartXOffset", "configureInitialAnchors", "", "doInitialViewsLocation", "dispatchTouchEvent", "ev", "Landroid/view/MotionEvent;", "onTranslateChange", "globalPercent", FirebaseAnalytics.Param.INDEX, "relativePercent", "isDisposed", "dispose", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ElasticCoordinatorLayout extends CCCAbsCoordinatorLayout implements IDisposable {
    public static final int $stable = 8;
    private float additionalContentWidth;
    private boolean didInitializeAnchors;
    private boolean isDisposed;
    private boolean isDragging;
    private boolean isTouchDown;
    private float startXOffset;
    private SwipeLayoutEx swipeLayout;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ElasticCoordinatorLayout(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ElasticCoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ElasticCoordinatorLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ElasticCoordinatorLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final SwipeLayoutEx getSwipeLayout() {
        return this.swipeLayout;
    }

    public final float getAdditionalContentWidth() {
        return this.additionalContentWidth;
    }

    public final void setAdditionalContentWidth(float f) {
        this.additionalContentWidth = f;
    }

    public final float getStartXOffset() {
        return this.startXOffset;
    }

    public final void setStartXOffset(float f) {
        this.startXOffset = f;
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.widget.swipe.CCCAbsCoordinatorLayout
    public void configureInitialAnchors() {
        SwipeLayout swipeLayout;
        if (this.didInitializeAnchors || (swipeLayout = (SwipeLayout) findViewById(R.id.foregroundView)) == null) {
            return;
        }
        swipeLayout.anchor(0, 0);
    }

    @Override // com.xenione.libs.swipemaker.AbsCoordinatorLayout
    public void doInitialViewsLocation() {
        SwipeLayoutEx swipeLayoutEx = (SwipeLayoutEx) findViewById(R.id.foregroundView);
        this.swipeLayout = swipeLayoutEx;
        if (swipeLayoutEx != null) {
            swipeLayoutEx.anchor(Integer.valueOf(-((int) ScreenUtil.convertDipToPixel(getContext(), this.additionalContentWidth))), 0, Integer.valueOf(-((int) ScreenUtil.convertDipToPixel(getContext(), this.startXOffset))));
            this.didInitializeAnchors = true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev) {
        Integer numValueOf = ev != null ? Integer.valueOf(ev.getActionMasked()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            this.isTouchDown = true;
        } else if (numValueOf != null && numValueOf.intValue() == 2) {
            this.isDragging = this.isTouchDown;
        } else if ((numValueOf != null && numValueOf.intValue() == 3) || ((numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 4))) {
            this.isDragging = false;
            this.isTouchDown = false;
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.xenione.libs.swipemaker.SwipeLayout.OnTranslateChangeListener
    public void onTranslateChange(float globalPercent, int index, float relativePercent) {
        SwipeLayoutEx swipeLayoutEx;
        if (this.isTouchDown || this.isDragging) {
            return;
        }
        if (!((globalPercent == 0.0f && relativePercent == 0.0f) || (globalPercent == 1.0f && relativePercent == 1.0f)) || (swipeLayoutEx = this.swipeLayout) == null) {
            return;
        }
        swipeLayoutEx.notifyOnTouchUpOrCancel();
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    /* JADX INFO: renamed from: isDisposed, reason: from getter */
    public boolean getIsDisposed() {
        return this.isDisposed;
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    public void dispose() {
        if (this.isDisposed) {
            return;
        }
        this.isDisposed = true;
        SwipeLayoutEx swipeLayoutEx = this.swipeLayout;
        if (swipeLayoutEx != null) {
            swipeLayoutEx.dispose();
        }
    }
}
