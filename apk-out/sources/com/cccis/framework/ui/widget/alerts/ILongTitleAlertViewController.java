package com.cccis.framework.ui.widget.alerts;

import android.view.View;
import com.cccis.framework.ui.android.appDialog.IDismissable;
import com.cccis.framework.ui.android.appDialog.ISupportDismissableDelegate;
import kotlin.Metadata;

/* JADX INFO: compiled from: AlertTypes.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u00020\u00042\u00020\u0005R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/ui/widget/alerts/ILongTitleAlertViewController;", "TView", "Landroid/view/View;", "Lcom/cccis/framework/ui/widget/alerts/IAlertViewController;", "Lcom/cccis/framework/ui/android/appDialog/IDismissable;", "Lcom/cccis/framework/ui/android/appDialog/ISupportDismissableDelegate;", "alertType", "Lcom/cccis/framework/ui/widget/alerts/AlertType;", "getAlertType", "()Lcom/cccis/framework/ui/widget/alerts/AlertType;", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ILongTitleAlertViewController<TView extends View> extends IAlertViewController<TView>, IDismissable, ISupportDismissableDelegate {

    /* JADX INFO: compiled from: AlertTypes.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static <TView extends View> AlertType getAlertType(ILongTitleAlertViewController<TView> iLongTitleAlertViewController) {
            return ILongTitleAlertViewController.super.getAlertType();
        }
    }

    @Override // com.cccis.framework.ui.widget.alerts.IAlertViewController
    default AlertType getAlertType() {
        return AlertType.LongTitle;
    }
}
