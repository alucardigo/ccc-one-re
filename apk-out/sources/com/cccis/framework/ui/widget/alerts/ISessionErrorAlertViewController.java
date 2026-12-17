package com.cccis.framework.ui.widget.alerts;

import android.view.View;
import kotlin.Metadata;

/* JADX INFO: compiled from: AlertTypes.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/ui/widget/alerts/ISessionErrorAlertViewController;", "TView", "Landroid/view/View;", "Lcom/cccis/framework/ui/widget/alerts/IErrorAlertViewController;", "alertType", "Lcom/cccis/framework/ui/widget/alerts/AlertType;", "getAlertType", "()Lcom/cccis/framework/ui/widget/alerts/AlertType;", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ISessionErrorAlertViewController<TView extends View> extends IErrorAlertViewController<TView> {

    /* JADX INFO: compiled from: AlertTypes.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static <TView extends View> AlertType getAlertType(ISessionErrorAlertViewController<TView> iSessionErrorAlertViewController) {
            return ISessionErrorAlertViewController.super.getAlertType();
        }
    }

    @Override // com.cccis.framework.ui.widget.alerts.IErrorAlertViewController, com.cccis.framework.ui.widget.alerts.IAlertViewController
    default AlertType getAlertType() {
        return AlertType.SessionError;
    }
}
