package com.cccis.framework.ui.widget.alerts;

import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.ui.android.IViewController;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;

/* JADX INFO: compiled from: DialogViews.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0014\u0010\u0002\u001a\u00020\u00032\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007H&J\b\u0010\b\u001a\u00020\u0003H&J\u001a\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\b\u0010\r\u001a\u00020\nH&R\u0018\u0010\u000e\u001a\u00020\u000fX¦\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/cccis/framework/ui/widget/alerts/IBusyIndicatorView;", "", "show", "", LinkHeader.Parameters.Title, "", "viewController", "Lcom/cccis/framework/ui/android/IViewController;", "hide", "animated", "", "completion", "Lcom/cccis/framework/core/common/objectmodel/Action;", "isShowing", "minimumVisiblityDurationMs", "", "getMinimumVisiblityDurationMs", "()J", "setMinimumVisiblityDurationMs", "(J)V", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IBusyIndicatorView {
    long getMinimumVisiblityDurationMs();

    void hide();

    void hide(boolean animated, Action completion);

    boolean isShowing();

    void setMinimumVisiblityDurationMs(long j);

    void show(IViewController<?> viewController);

    void show(String title);
}
