package com.cccis.framework.ui.widget.alerts;

import android.view.View;
import com.google.android.gms.analytics.ecommerce.Promotion;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;

/* JADX INFO: compiled from: DialogViews.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0005H&J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\tH&R\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/ui/widget/alerts/ILoadingView;", "", "setLoadingColors", "", "circlesColor", "", "cloudTint", "setTitle", LinkHeader.Parameters.Title, "", Promotion.ACTION_VIEW, "Landroid/view/View;", "getView", "()Landroid/view/View;", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ILoadingView {
    View getView();

    void setLoadingColors(int circlesColor, int cloudTint);

    void setTitle(String title);
}
