package com.cccis.framework.ui.widget.alerts;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import androidx.navigation.compose.DialogNavigator;
import com.cccis.framework.ui.android.appDialog.IDismissable;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;

/* JADX INFO: compiled from: DialogViews.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0012\u0010\n\u001a\u00020\u00032\b\b\u0001\u0010\u000b\u001a\u00020\fH&J\u0012\u0010\r\u001a\u00020\u00032\b\b\u0001\u0010\u000b\u001a\u00020\fH&R\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010R\u0012\u0010\u0011\u001a\u00020\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\u00020\u0016X¦\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001b\u001a\u00020\u000fX¦\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u0010\"\u0004\b\u001d\u0010\u001e¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/ui/widget/alerts/IOverlayView;", "Lcom/cccis/framework/ui/android/appDialog/IDismissable;", "setContentView", "", "contentView", "Landroid/view/View;", "show", "setOnDismissListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/content/DialogInterface$OnDismissListener;", "setEntranceAnimation", "animationId", "", "setExitAnimation", "isShowing", "", "()Z", DialogNavigator.NAME, "Landroid/app/Dialog;", "getDialog", "()Landroid/app/Dialog;", "minimumVisiblityDurationMs", "", "getMinimumVisiblityDurationMs", "()J", "setMinimumVisiblityDurationMs", "(J)V", "tapToDismiss", "getTapToDismiss", "setTapToDismiss", "(Z)V", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IOverlayView extends IDismissable {
    Dialog getDialog();

    long getMinimumVisiblityDurationMs();

    boolean getTapToDismiss();

    boolean isShowing();

    void setContentView(View contentView);

    void setEntranceAnimation(int animationId);

    void setExitAnimation(int animationId);

    void setMinimumVisiblityDurationMs(long j);

    void setOnDismissListener(DialogInterface.OnDismissListener listener);

    void setTapToDismiss(boolean z);

    void show();
}
