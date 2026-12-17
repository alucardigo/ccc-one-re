package com.cccis.framework.ui.widget.alerts;

import android.view.View;
import com.cccis.framework.ui.android.appDialog.IDismissable;
import com.cccis.framework.ui.android.appDialog.ISupportDismissableDelegate;
import com.cccis.framework.ui.widget.alerts.error.ErrorAlertType;
import kotlin.Metadata;

/* JADX INFO: compiled from: AlertTypes.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u00020\u00042\u00020\u0005R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\u00020\u000bX¦\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0012\u0010\u0016\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/ui/widget/alerts/IErrorAlertViewController;", "TView", "Landroid/view/View;", "Lcom/cccis/framework/ui/widget/alerts/IAlertViewController;", "Lcom/cccis/framework/ui/android/appDialog/IDismissable;", "Lcom/cccis/framework/ui/android/appDialog/ISupportDismissableDelegate;", "alertType", "Lcom/cccis/framework/ui/widget/alerts/AlertType;", "getAlertType", "()Lcom/cccis/framework/ui/widget/alerts/AlertType;", "shouldAutoDismiss", "", "getShouldAutoDismiss", "()Z", "setShouldAutoDismiss", "(Z)V", "errorDescription", "", "getErrorDescription", "()Ljava/lang/String;", "customTitle", "getCustomTitle", "type", "Lcom/cccis/framework/ui/widget/alerts/error/ErrorAlertType;", "getType", "()Lcom/cccis/framework/ui/widget/alerts/error/ErrorAlertType;", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IErrorAlertViewController<TView extends View> extends IAlertViewController<TView>, IDismissable, ISupportDismissableDelegate {
    String getCustomTitle();

    String getErrorDescription();

    boolean getShouldAutoDismiss();

    ErrorAlertType getType();

    void setShouldAutoDismiss(boolean z);

    /* JADX INFO: compiled from: AlertTypes.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static <TView extends View> AlertType getAlertType(IErrorAlertViewController<TView> iErrorAlertViewController) {
            return IErrorAlertViewController.super.getAlertType();
        }
    }

    @Override // com.cccis.framework.ui.widget.alerts.IAlertViewController
    default AlertType getAlertType() {
        return AlertType.Error;
    }
}
