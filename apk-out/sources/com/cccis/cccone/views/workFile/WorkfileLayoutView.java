package com.cccis.cccone.views.workFile;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.cccis.cccone.databinding.WorkfileLayoutViewBinding;
import com.cccis.cccone.views.workFile.menu.IOverlayDismissDelegate;
import com.cccis.cccone.views.workFile.menu.WorkfileMenuView;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.android.Overlay;
import com.cccis.framework.ui.widget.CCCCoordinatorLayout;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileLayoutView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\"\u001a\u00020#J\u0006\u0010$\u001a\u00020#J\b\u0010%\u001a\u00020#H\u0016J\b\u0010&\u001a\u00020#H\u0014R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0010\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\u00040\u00040\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001f¨\u0006'"}, d2 = {"Lcom/cccis/cccone/views/workFile/WorkfileLayoutView;", "Lcom/cccis/framework/ui/widget/CCCCoordinatorLayout;", "Lcom/cccis/cccone/views/workFile/menu/IOverlayDismissDelegate;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/WorkfileLayoutViewBinding;", "workfileMenu", "Lcom/cccis/cccone/views/workFile/menu/WorkfileMenuView;", "getWorkfileMenu", "()Lcom/cccis/cccone/views/workFile/menu/WorkfileMenuView;", "contextRef", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "rootLayout", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "getRootLayout", "()Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "contentFrame", "Landroid/widget/FrameLayout;", "getContentFrame", "()Landroid/widget/FrameLayout;", "overlay", "Lcom/cccis/framework/ui/android/Overlay;", "getOverlay", "()Lcom/cccis/framework/ui/android/Overlay;", "overlay$delegate", "Lkotlin/Lazy;", "showMenu", "", "hideMenu", "dismissOverlay", "onDispose", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileLayoutView extends CCCCoordinatorLayout implements IOverlayDismissDelegate {
    public static final int $stable = 8;
    private final WorkfileLayoutViewBinding binding;
    private final WeakReference<Context> contextRef;

    /* JADX INFO: renamed from: overlay$delegate, reason: from kotlin metadata */
    private final Lazy overlay;
    private final WorkfileMenuView workfileMenu;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WorkfileLayoutView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WorkfileLayoutView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfileLayoutView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        WorkfileLayoutViewBinding workfileLayoutViewBindingInflate = WorkfileLayoutViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(workfileLayoutViewBindingInflate, "inflate(...)");
        this.binding = workfileLayoutViewBindingInflate;
        WorkfileMenuView workfileMenuView = new WorkfileMenuView(ctx, null, 0, 6, null);
        workfileMenuView.setOverlayDismissDelegate(this);
        this.workfileMenu = workfileMenuView;
        this.contextRef = new WeakReference<>(ctx);
        this.overlay = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.WorkfileLayoutView$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkfileLayoutView.overlay_delegate$lambda$0(this.f$0);
            }
        });
    }

    public /* synthetic */ WorkfileLayoutView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final WorkfileMenuView getWorkfileMenu() {
        return this.workfileMenu;
    }

    public final CoordinatorLayout getRootLayout() {
        CoordinatorLayout rootLayout = this.binding.rootLayout;
        Intrinsics.checkNotNullExpressionValue(rootLayout, "rootLayout");
        return rootLayout;
    }

    public final FrameLayout getContentFrame() {
        FrameLayout contentFrame = this.binding.contentFrame;
        Intrinsics.checkNotNullExpressionValue(contentFrame, "contentFrame");
        return contentFrame;
    }

    private final Overlay getOverlay() {
        return (Overlay) this.overlay.getValue();
    }

    static final Overlay overlay_delegate$lambda$0(WorkfileLayoutView workfileLayoutView) {
        Context context = workfileLayoutView.contextRef.get();
        if (context == null) {
            return null;
        }
        Overlay overlay = new Overlay(context);
        overlay.setContentView(workfileLayoutView.workfileMenu);
        overlay.setTapToDismiss(true);
        overlay.setShouldHideActionBar(false);
        overlay.setFullScreen(false);
        overlay.setEntranceAnimation(R.anim.slide_in_bottom);
        overlay.setExitAnimation(R.anim.slide_out_bottom);
        return overlay;
    }

    public final void showMenu() {
        Overlay overlay = getOverlay();
        if (overlay != null) {
            overlay.show();
        }
    }

    public final void hideMenu() {
        Overlay overlay = getOverlay();
        if (overlay != null) {
            overlay.dismiss();
        }
    }

    @Override // com.cccis.cccone.views.workFile.menu.IOverlayDismissDelegate
    public void dismissOverlay() {
        Overlay overlay = getOverlay();
        if (overlay != null) {
            overlay.dismiss();
        }
    }

    @Override // com.cccis.framework.ui.widget.CCCCoordinatorLayout
    protected void onDispose() {
        super.onDispose();
        this.workfileMenu.dispose();
    }
}
