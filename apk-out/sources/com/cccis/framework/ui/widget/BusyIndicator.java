package com.cccis.framework.ui.widget;

import android.content.Context;
import android.view.View;
import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.ui.android.IViewController;
import com.cccis.framework.ui.widget.alerts.IBusyIndicatorView;
import com.cccis.framework.ui.widget.alerts.IDialogViewsFactory;
import com.cccis.framework.ui.widget.alerts.IOverlayView;
import io.ktor.http.LinkHeader;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BusyIndicator.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0014\u0010\u0010\u001a\u00020\u00112\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0011H\u0016J\u001a\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/cccis/framework/ui/widget/BusyIndicator;", "Lcom/cccis/framework/ui/widget/alerts/IBusyIndicatorView;", "context", "Landroid/content/Context;", "factory", "Lcom/cccis/framework/ui/widget/alerts/IDialogViewsFactory;", "<init>", "(Landroid/content/Context;Lcom/cccis/framework/ui/widget/alerts/IDialogViewsFactory;)V", "minimumVisiblityDurationMs", "", "getMinimumVisiblityDurationMs", "()J", "setMinimumVisiblityDurationMs", "(J)V", "overlay", "Lcom/cccis/framework/ui/widget/alerts/IOverlayView;", "show", "", LinkHeader.Parameters.Title, "", "viewController", "Lcom/cccis/framework/ui/android/IViewController;", "showInternal", "contentView", "Landroid/view/View;", "hide", "animated", "", "completion", "Lcom/cccis/framework/core/common/objectmodel/Action;", "isShowing", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BusyIndicator implements IBusyIndicatorView {
    private final Context context;
    private final IDialogViewsFactory factory;
    private long minimumVisiblityDurationMs;
    private IOverlayView overlay;

    @Inject
    public BusyIndicator(Context context, IDialogViewsFactory factory) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.context = context;
        this.factory = factory;
    }

    @Override // com.cccis.framework.ui.widget.alerts.IBusyIndicatorView
    public long getMinimumVisiblityDurationMs() {
        return this.minimumVisiblityDurationMs;
    }

    @Override // com.cccis.framework.ui.widget.alerts.IBusyIndicatorView
    public void setMinimumVisiblityDurationMs(long j) {
        this.minimumVisiblityDurationMs = j;
    }

    @Override // com.cccis.framework.ui.widget.alerts.IBusyIndicatorView
    public void show(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        showInternal(new BusyIndicatorView(this.context, title));
    }

    @Override // com.cccis.framework.ui.widget.alerts.IBusyIndicatorView
    public void show(IViewController<?> viewController) {
        Intrinsics.checkNotNullParameter(viewController, "viewController");
        viewController.execute();
        showInternal(viewController.getViewContent());
    }

    private final void showInternal(View contentView) {
        if (this.overlay == null) {
            IOverlayView iOverlayViewCreateOverlayView = this.factory.createOverlayView();
            iOverlayViewCreateOverlayView.setContentView(contentView);
            iOverlayViewCreateOverlayView.setMinimumVisiblityDurationMs(getMinimumVisiblityDurationMs());
            this.overlay = iOverlayViewCreateOverlayView;
        }
        IOverlayView iOverlayView = this.overlay;
        if (iOverlayView == null || iOverlayView.isShowing()) {
            return;
        }
        iOverlayView.show();
    }

    @Override // com.cccis.framework.ui.widget.alerts.IBusyIndicatorView
    public void hide() {
        hide(true, null);
    }

    @Override // com.cccis.framework.ui.widget.alerts.IBusyIndicatorView
    public void hide(boolean animated, Action completion) {
        IOverlayView iOverlayView = this.overlay;
        if (iOverlayView != null) {
            iOverlayView.dismiss(animated, completion);
        }
    }

    @Override // com.cccis.framework.ui.widget.alerts.IBusyIndicatorView
    public boolean isShowing() {
        IOverlayView iOverlayView = this.overlay;
        return iOverlayView != null && iOverlayView.isShowing();
    }
}
