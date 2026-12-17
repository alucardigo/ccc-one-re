package com.cccis.cccone.views.workFile.menu;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.cccis.cccone.databinding.WorkfileMenuBinding;
import com.cccis.framework.core.android.objectModel.IDisposable;
import com.cccis.framework.ui.widget.CCCFrameLayout;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileMenuView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\b\u0010\u001b\u001a\u00020\u0018H\u0014J\u0012\u0010\u001c\u001a\u00020\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0018\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020$H\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/cccis/cccone/views/workFile/menu/WorkfileMenuView;", "Lcom/cccis/framework/ui/widget/CCCFrameLayout;", "Lcom/cccis/framework/core/android/objectModel/IDisposable;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/WorkfileMenuBinding;", "workfileMenuList", "Landroid/widget/ListView;", "viewIsBound", "", "overlayDismissDelegate", "Lcom/cccis/cccone/views/workFile/menu/IOverlayDismissDelegate;", "getOverlayDismissDelegate", "()Lcom/cccis/cccone/views/workFile/menu/IOverlayDismissDelegate;", "setOverlayDismissDelegate", "(Lcom/cccis/cccone/views/workFile/menu/IOverlayDismissDelegate;)V", "bindData", "", "dataSource", "Lcom/cccis/cccone/views/workFile/menu/WorkfileMenuDataSource;", "onDispose", "dispatchTouchEvent", "ev", "Landroid/view/MotionEvent;", "measuringRect", "Landroid/graphics/Rect;", "isEventOnTopOfView", "event", Promotion.ACTION_VIEW, "Landroid/view/View;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileMenuView extends CCCFrameLayout implements IDisposable {
    public static final int $stable = 8;
    private final WorkfileMenuBinding binding;
    private final Rect measuringRect;
    private IOverlayDismissDelegate overlayDismissDelegate;
    private boolean viewIsBound;
    private final ListView workfileMenuList;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WorkfileMenuView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WorkfileMenuView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfileMenuView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        WorkfileMenuBinding workfileMenuBindingInflate = WorkfileMenuBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(workfileMenuBindingInflate, "inflate(...)");
        this.binding = workfileMenuBindingInflate;
        ListView workfileMenuList = workfileMenuBindingInflate.workfileMenuList;
        Intrinsics.checkNotNullExpressionValue(workfileMenuList, "workfileMenuList");
        this.workfileMenuList = workfileMenuList;
        this.viewIsBound = true;
        this.measuringRect = new Rect();
    }

    public /* synthetic */ WorkfileMenuView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final IOverlayDismissDelegate getOverlayDismissDelegate() {
        return this.overlayDismissDelegate;
    }

    public final void setOverlayDismissDelegate(IOverlayDismissDelegate iOverlayDismissDelegate) {
        this.overlayDismissDelegate = iOverlayDismissDelegate;
    }

    public final void bindData(WorkfileMenuDataSource dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.workfileMenuList.setAdapter((ListAdapter) dataSource);
        this.workfileMenuList.setOnItemClickListener(dataSource);
        this.workfileMenuList.invalidate();
        invalidate();
    }

    @Override // com.cccis.framework.ui.widget.CCCFrameLayout
    protected void onDispose() {
        super.onDispose();
        if (this.viewIsBound) {
            this.workfileMenuList.setAdapter((ListAdapter) null);
            this.overlayDismissDelegate = null;
            this.viewIsBound = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev) {
        IOverlayDismissDelegate iOverlayDismissDelegate;
        if (ev != null && ev.getAction() == 0 && !isEventOnTopOfView(ev, this.workfileMenuList) && (iOverlayDismissDelegate = this.overlayDismissDelegate) != null) {
            iOverlayDismissDelegate.dismissOverlay();
        }
        return super.dispatchTouchEvent(ev);
    }

    private final boolean isEventOnTopOfView(MotionEvent event, View view) {
        view.getGlobalVisibleRect(this.measuringRect);
        return this.measuringRect.contains((int) event.getRawX(), (int) event.getRawY());
    }
}
