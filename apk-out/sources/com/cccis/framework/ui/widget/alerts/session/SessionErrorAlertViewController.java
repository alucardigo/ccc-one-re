package com.cccis.framework.ui.widget.alerts.session;

import android.app.Activity;
import androidx.core.content.ContextCompat;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.widget.alerts.AlertType;
import com.cccis.framework.ui.widget.alerts.IDialogViewsFactory;
import com.cccis.framework.ui.widget.alerts.ISessionErrorAlertViewController;
import com.cccis.framework.ui.widget.alerts.error.ErrorAlertView;
import com.cccis.framework.ui.widget.alerts.error.ErrorAlertViewController;
import com.google.android.gms.analytics.ecommerce.Promotion;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionErrorAlertViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b&\u0018\u0000 \u001a2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u001aB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0015\u001a\u00020\u0016H\u0014J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\b\u0010\u0018\u001a\u00020\u0016H\u0004J\b\u0010\u0019\u001a\u00020\u0016H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001b"}, d2 = {"Lcom/cccis/framework/ui/widget/alerts/session/SessionErrorAlertViewController;", "Lcom/cccis/framework/ui/widget/alerts/error/ErrorAlertViewController;", "Lcom/cccis/framework/ui/widget/alerts/ISessionErrorAlertViewController;", "Lcom/cccis/framework/ui/widget/alerts/error/ErrorAlertView;", "activity", "Landroid/app/Activity;", Promotion.ACTION_VIEW, "<init>", "(Landroid/app/Activity;Lcom/cccis/framework/ui/widget/alerts/error/ErrorAlertView;)V", "shouldNavigateToAuthentication", "", "alertType", "Lcom/cccis/framework/ui/widget/alerts/AlertType;", "getAlertType", "()Lcom/cccis/framework/ui/widget/alerts/AlertType;", "factory", "Lcom/cccis/framework/ui/widget/alerts/IDialogViewsFactory;", "getFactory", "()Lcom/cccis/framework/ui/widget/alerts/IDialogViewsFactory;", "setFactory", "(Lcom/cccis/framework/ui/widget/alerts/IDialogViewsFactory;)V", "run", "", "dismiss", "navigateToLogin", "showSessionExpired", "Companion", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SessionErrorAlertViewController extends ErrorAlertViewController implements ISessionErrorAlertViewController<ErrorAlertView> {
    public static final String RECONNECTING_TITLE = "Reconnecting to CCC ONE";
    public static final String SESSION_EXPIRED_SUBTITLE = "You'll need to log in again.";
    public static final String SESSION_EXPIRED_TITLE = "Your session expired";
    private final AlertType alertType;

    @Inject
    public IDialogViewsFactory factory;
    private boolean shouldNavigateToAuthentication;

    protected final void navigateToLogin() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionErrorAlertViewController(Activity activity, ErrorAlertView view) {
        super(activity, view);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        this.alertType = AlertType.SessionError;
    }

    @Override // com.cccis.framework.ui.widget.alerts.error.ErrorAlertViewController, com.cccis.framework.ui.widget.alerts.IErrorAlertViewController, com.cccis.framework.ui.widget.alerts.IAlertViewController
    public AlertType getAlertType() {
        return this.alertType;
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

    @Override // com.cccis.framework.ui.widget.alerts.error.ErrorAlertViewController, com.cccis.framework.ui.android.ViewController
    protected void run() throws Exception {
        super.run();
        ((ErrorAlertView) this.view).getLoadingImageContainerView().addView(getFactory().createLoadingCloudView(ContextCompat.getColor(getContext(), R.color.error_view_background_color)).getView());
        ((ErrorAlertView) this.view).getLoadingImageContainerView().setVisibility(0);
        ((ErrorAlertView) this.view).getImage().setVisibility(8);
        ((ErrorAlertView) this.view).getTitleTextView().setText("Reconnecting to CCC ONE");
        ((ErrorAlertView) this.view).getSubTitleTextView().setText("");
        ((ErrorAlertView) this.view).getDropDownImageView().setVisibility(8);
    }

    @Override // com.cccis.framework.ui.widget.alerts.error.ErrorAlertViewController, com.cccis.framework.ui.android.appDialog.IDismissable
    public void dismiss() {
        if (this.shouldNavigateToAuthentication) {
            navigateToLogin();
        }
        super.dismiss();
    }

    private final void showSessionExpired() {
        this.shouldNavigateToAuthentication = true;
        ((ErrorAlertView) this.view).getTitleTextView().setText("Your session expired");
        ((ErrorAlertView) this.view).getSubTitleTextView().setText("You'll need to log in again.");
        startAutoDismissTimer();
    }
}
