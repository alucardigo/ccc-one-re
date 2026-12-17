package com.cccis.framework.ui.widget.alerts.error;

import android.app.Activity;
import android.text.TextUtils;
import com.cccis.framework.core.android.async.UIThreadExecutor;
import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.ui.android.ActivityViewController;
import com.cccis.framework.ui.android.appDialog.IDismissable;
import com.cccis.framework.ui.widget.alerts.AlertType;
import com.cccis.framework.ui.widget.alerts.IErrorAlertViewController;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ErrorAlertViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 -2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0012\u0004\u0012\u00020\u00030\u0004:\u0001-B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010 \u001a\u00020!H\u0014J\b\u0010\"\u001a\u00020!H\u0004J\b\u0010#\u001a\u00020!H\u0016J\u0012\u0010#\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u001a\u0010#\u001a\u00020!2\u0006\u0010&\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u0012\u0010'\u001a\u00020!2\b\u0010(\u001a\u0004\u0018\u00010\nH\u0016R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0018X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\u0014\u0010)\u001a\u00020*X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/cccis/framework/ui/widget/alerts/error/ErrorAlertViewController;", "Lcom/cccis/framework/ui/android/ActivityViewController;", "Landroid/app/Activity;", "Lcom/cccis/framework/ui/widget/alerts/error/ErrorAlertView;", "Lcom/cccis/framework/ui/widget/alerts/IErrorAlertViewController;", "activity", Promotion.ACTION_VIEW, "<init>", "(Landroid/app/Activity;Lcom/cccis/framework/ui/widget/alerts/error/ErrorAlertView;)V", "dismissDelegate", "Lcom/cccis/framework/ui/android/appDialog/IDismissable;", "shouldAutoDismiss", "", "getShouldAutoDismiss", "()Z", "setShouldAutoDismiss", "(Z)V", "type", "Lcom/cccis/framework/ui/widget/alerts/error/ErrorAlertType;", "getType", "()Lcom/cccis/framework/ui/widget/alerts/error/ErrorAlertType;", "setType", "(Lcom/cccis/framework/ui/widget/alerts/error/ErrorAlertType;)V", "customTitle", "", "getCustomTitle", "()Ljava/lang/String;", "setCustomTitle", "(Ljava/lang/String;)V", "errorDescription", "getErrorDescription", "setErrorDescription", "run", "", "startAutoDismissTimer", "dismiss", "completion", "Lcom/cccis/framework/core/common/objectmodel/Action;", "animated", "setDismissableDelegate", "dismissable", "alertType", "Lcom/cccis/framework/ui/widget/alerts/AlertType;", "getAlertType", "()Lcom/cccis/framework/ui/widget/alerts/AlertType;", "Companion", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ErrorAlertViewController extends ActivityViewController<Activity, ErrorAlertView> implements IErrorAlertViewController<ErrorAlertView> {
    private static final long AUTO_DISMISS_DURATION = 5000;
    public static final String DEFAULT_ERROR_DESCRIPTION = "Please try again.";
    private final AlertType alertType;
    private String customTitle;
    private IDismissable dismissDelegate;
    private String errorDescription;
    private boolean shouldAutoDismiss;
    private ErrorAlertType type;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ErrorAlertViewController(Activity activity, ErrorAlertView view) {
        super(activity, view, null, null, null, 28, null);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        this.shouldAutoDismiss = true;
        this.type = ErrorAlertType.Generic;
        this.alertType = AlertType.Error;
    }

    @Override // com.cccis.framework.ui.widget.alerts.IErrorAlertViewController
    public boolean getShouldAutoDismiss() {
        return this.shouldAutoDismiss;
    }

    @Override // com.cccis.framework.ui.widget.alerts.IErrorAlertViewController
    public void setShouldAutoDismiss(boolean z) {
        this.shouldAutoDismiss = z;
    }

    @Override // com.cccis.framework.ui.widget.alerts.IErrorAlertViewController
    public ErrorAlertType getType() {
        return this.type;
    }

    public void setType(ErrorAlertType errorAlertType) {
        Intrinsics.checkNotNullParameter(errorAlertType, "<set-?>");
        this.type = errorAlertType;
    }

    @Override // com.cccis.framework.ui.widget.alerts.IErrorAlertViewController
    public String getCustomTitle() {
        return this.customTitle;
    }

    public void setCustomTitle(String str) {
        this.customTitle = str;
    }

    @Override // com.cccis.framework.ui.widget.alerts.IErrorAlertViewController
    public String getErrorDescription() {
        return this.errorDescription;
    }

    public void setErrorDescription(String str) {
        this.errorDescription = str;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() throws Exception {
        ((ErrorAlertView) this.view).getTitleTextView().setText(TextUtils.isEmpty(getCustomTitle()) ? getType().toString() : getCustomTitle());
        ((ErrorAlertView) this.view).getSubTitleTextView().setText(TextUtils.isEmpty(getErrorDescription()) ? "Please try again." : getErrorDescription());
        if (getShouldAutoDismiss()) {
            startAutoDismissTimer();
        }
    }

    protected final void startAutoDismissTimer() {
        UIThreadExecutor.execute(new Runnable() { // from class: com.cccis.framework.ui.widget.alerts.error.ErrorAlertViewController$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.dismiss();
            }
        }, 5000L);
    }

    @Override // com.cccis.framework.ui.android.appDialog.IDismissable
    public void dismiss() {
        dismiss(null);
    }

    @Override // com.cccis.framework.ui.android.appDialog.IDismissable
    public void dismiss(Action completion) {
        dismiss(true, completion);
    }

    @Override // com.cccis.framework.ui.android.appDialog.IDismissable
    public void dismiss(boolean animated, Action completion) {
        IDismissable iDismissable = this.dismissDelegate;
        if (iDismissable != null) {
            iDismissable.dismiss(completion);
        }
        this.dismissDelegate = null;
        dispose();
    }

    @Override // com.cccis.framework.ui.android.appDialog.ISupportDismissableDelegate
    public void setDismissableDelegate(IDismissable dismissable) {
        this.dismissDelegate = dismissable;
    }

    @Override // com.cccis.framework.ui.widget.alerts.IErrorAlertViewController, com.cccis.framework.ui.widget.alerts.IAlertViewController
    public AlertType getAlertType() {
        return this.alertType;
    }
}
