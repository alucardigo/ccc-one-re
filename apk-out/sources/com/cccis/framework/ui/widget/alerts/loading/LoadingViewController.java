package com.cccis.framework.ui.widget.alerts.loading;

import android.app.Activity;
import android.content.Context;
import com.cccis.framework.core.android.tools.ContextUtil;
import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.ui.android.ActivityViewController;
import com.cccis.framework.ui.widget.alerts.AlertType;
import com.cccis.framework.ui.widget.alerts.IBusyIndicatorView;
import com.cccis.framework.ui.widget.alerts.IDialogViewsFactory;
import com.cccis.framework.ui.widget.alerts.ILoadingAlertViewController;
import com.google.android.gms.analytics.ecommerce.Promotion;
import io.ktor.http.LinkHeader;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadingViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0012\u0004\u0012\u00020\u00030\u0004B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0017\u001a\u00020\u0018H\u0015J\b\u0010\u0019\u001a\u00020\u001aH\u0014J\u0012\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0012\u0010\u001e\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001aH\u0016J\b\u0010\u001f\u001a\u00020\u001aH\u0016J\u0010\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020!H\u0016J\u001a\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u00182\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\b\u0010#\u001a\u00020\u0018H\u0016R\u001a\u0010\t\u001a\u00020\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0014\u0010$\u001a\u00020%X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/cccis/framework/ui/widget/alerts/loading/LoadingViewController;", "Lcom/cccis/framework/ui/android/ActivityViewController;", "Landroid/app/Activity;", "Lcom/cccis/framework/ui/widget/alerts/loading/LoadingView;", "Lcom/cccis/framework/ui/widget/alerts/ILoadingAlertViewController;", "activity", Promotion.ACTION_VIEW, "<init>", "(Landroid/app/Activity;Lcom/cccis/framework/ui/widget/alerts/loading/LoadingView;)V", "minimumVisiblityDurationMs", "", "getMinimumVisiblityDurationMs", "()J", "setMinimumVisiblityDurationMs", "(J)V", "busyIndicator", "Lcom/cccis/framework/ui/widget/alerts/IBusyIndicatorView;", "factory", "Lcom/cccis/framework/ui/widget/alerts/IDialogViewsFactory;", "getFactory", "()Lcom/cccis/framework/ui/widget/alerts/IDialogViewsFactory;", "setFactory", "(Lcom/cccis/framework/ui/widget/alerts/IDialogViewsFactory;)V", "onPreExecute", "", "run", "", "setTitle", LinkHeader.Parameters.Title, "", "show", "hide", "completion", "Lcom/cccis/framework/core/common/objectmodel/Action;", "animated", "isShowing", "alertType", "Lcom/cccis/framework/ui/widget/alerts/AlertType;", "getAlertType", "()Lcom/cccis/framework/ui/widget/alerts/AlertType;", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LoadingViewController extends ActivityViewController<Activity, LoadingView> implements ILoadingAlertViewController<LoadingView> {
    private final AlertType alertType;
    private IBusyIndicatorView busyIndicator;

    @Inject
    public IDialogViewsFactory factory;
    private long minimumVisiblityDurationMs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingViewController(Activity activity, LoadingView view) {
        super(activity, view, null, null, null, 28, null);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        this.alertType = AlertType.Loading;
    }

    @Override // com.cccis.framework.ui.widget.alerts.ILoadingAlertViewController
    public long getMinimumVisiblityDurationMs() {
        return this.minimumVisiblityDurationMs;
    }

    @Override // com.cccis.framework.ui.widget.alerts.ILoadingAlertViewController
    public void setMinimumVisiblityDurationMs(long j) {
        this.minimumVisiblityDurationMs = j;
    }

    public final IDialogViewsFactory getFactory() {
        IDialogViewsFactory iDialogViewsFactory = this.factory;
        if (iDialogViewsFactory != null) {
            return iDialogViewsFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("factory");
        return null;
    }

    public final void setFactory(IDialogViewsFactory iDialogViewsFactory) {
        Intrinsics.checkNotNullParameter(iDialogViewsFactory, "<set-?>");
        this.factory = iDialogViewsFactory;
    }

    @Override // com.cccis.framework.ui.android.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected boolean onPreExecute() {
        buildObjectGraph();
        this.isPreExecuted = true;
        return true;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() throws Exception {
        ((LoadingView) this.view).getLoadingCloud().getCloudImage().setColorFilter(-1);
        ((LoadingView) this.view).getLoadingCloud().setLoadingCirclesColor(-1);
    }

    @Override // com.cccis.framework.ui.android.ActivityViewController, com.cccis.framework.ui.android.ViewController
    public void setTitle(String title) {
        ((LoadingView) this.view).setTitle(title);
    }

    @Override // com.cccis.framework.ui.widget.alerts.ILoadingAlertViewController
    public void show(String title) {
        setTitle(title);
        show();
    }

    @Override // com.cccis.framework.ui.widget.alerts.ILoadingAlertViewController
    public void show() {
        execute();
        Context context = getContext();
        if (ContextUtil.isContextValid(context)) {
            if (this.busyIndicator == null) {
                getFactory().setContext(context);
                IBusyIndicatorView iBusyIndicatorViewCreateBusyIndicator = getFactory().createBusyIndicator();
                iBusyIndicatorViewCreateBusyIndicator.setMinimumVisiblityDurationMs(getMinimumVisiblityDurationMs());
                this.busyIndicator = iBusyIndicatorViewCreateBusyIndicator;
            }
            IBusyIndicatorView iBusyIndicatorView = this.busyIndicator;
            Intrinsics.checkNotNull(iBusyIndicatorView);
            iBusyIndicatorView.show(this);
        }
    }

    @Override // com.cccis.framework.ui.widget.alerts.ILoadingAlertViewController
    public void hide() {
        hide(true, null);
    }

    @Override // com.cccis.framework.ui.widget.alerts.ILoadingAlertViewController
    public void hide(Action completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        hide(true, completion);
    }

    @Override // com.cccis.framework.ui.widget.alerts.ILoadingAlertViewController
    public void hide(boolean animated, Action completion) {
        IBusyIndicatorView iBusyIndicatorView = this.busyIndicator;
        if (iBusyIndicatorView != null) {
            iBusyIndicatorView.hide(animated, completion);
        }
    }

    @Override // com.cccis.framework.ui.widget.alerts.ILoadingAlertViewController
    public boolean isShowing() {
        IBusyIndicatorView iBusyIndicatorView = this.busyIndicator;
        return iBusyIndicatorView != null && iBusyIndicatorView.isShowing();
    }

    @Override // com.cccis.framework.ui.widget.alerts.ILoadingAlertViewController, com.cccis.framework.ui.widget.alerts.IAlertViewController
    public AlertType getAlertType() {
        return this.alertType;
    }
}
