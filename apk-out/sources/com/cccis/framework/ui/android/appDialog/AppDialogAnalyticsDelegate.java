package com.cccis.framework.ui.android.appDialog;

import com.cccis.framework.ui.widget.alerts.error.ErrorAlertType;
import kotlin.Metadata;

/* JADX INFO: compiled from: AppDialogDelegates.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/ui/android/appDialog/AppDialogAnalyticsDelegate;", "", "onErrorAlertViewShown", "", "errorDescription", "", "customTitle", "type", "Lcom/cccis/framework/ui/widget/alerts/error/ErrorAlertType;", "onInvalidSession", "onNetworkError", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AppDialogAnalyticsDelegate {
    void onErrorAlertViewShown(String errorDescription, String customTitle, ErrorAlertType type);

    void onInvalidSession();

    void onNetworkError();
}
