package com.cccis.framework.ui.widget.alerts;

import android.content.Context;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;

/* JADX INFO: compiled from: DialogViews.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J&\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00072\b\b\u0003\u0010\b\u001a\u00020\u0007H&J\b\u0010\t\u001a\u00020\nH&J\u0012\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u000b\u001a\u00020\u0007H&J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0016\u001a\u00020\u0011H&R\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u0011X¦\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0017\u001a\u00020\u0018X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/ui/widget/alerts/IDialogViewsFactory;", "", "createLoadingView", "Lcom/cccis/framework/ui/widget/alerts/ILoadingView;", LinkHeader.Parameters.Title, "", "circlesColor", "", "cloudTint", "createLoadingCloudView", "Lcom/cccis/framework/ui/widget/alerts/ILoadingCloudView;", TypedValues.Custom.S_COLOR, "createOverlayView", "Lcom/cccis/framework/ui/widget/alerts/IOverlayView;", "createBusyIndicator", "Lcom/cccis/framework/ui/widget/alerts/IBusyIndicatorView;", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "requireContext", "isContextValid", "", "()Z", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IDialogViewsFactory {
    IBusyIndicatorView createBusyIndicator();

    ILoadingCloudView createLoadingCloudView();

    ILoadingCloudView createLoadingCloudView(int color);

    ILoadingView createLoadingView();

    ILoadingView createLoadingView(String title, int circlesColor, int cloudTint);

    IOverlayView createOverlayView();

    Context getContext();

    boolean isContextValid();

    Context requireContext();

    void setContext(Context context);

    /* JADX INFO: compiled from: DialogViews.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ ILoadingView createLoadingView$default(IDialogViewsFactory iDialogViewsFactory, String str, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLoadingView");
        }
        if ((i3 & 1) != 0) {
            str = "";
        }
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        return iDialogViewsFactory.createLoadingView(str, i, i2);
    }
}
