package com.cccis.framework.ui.widget.alerts.loading;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.cccis.framework.ui.LoadingCloudView;
import com.cccis.framework.ui.databinding.LoadingViewBinding;
import com.cccis.framework.ui.widget.CCCFrameLayout;
import com.cccis.framework.ui.widget.alerts.ILoadingView;
import com.google.android.gms.analytics.ecommerce.Promotion;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadingView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u001c\u0010\u0019\u001a\u00020\u00162\b\b\u0001\u0010\u001a\u001a\u00020\b2\b\b\u0001\u0010\u001b\u001a\u00020\bH\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u001c\u001a\u00020\u0000X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/cccis/framework/ui/widget/alerts/loading/LoadingView;", "Lcom/cccis/framework/ui/widget/CCCFrameLayout;", "Lcom/cccis/framework/ui/widget/alerts/ILoadingView;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/framework/ui/databinding/LoadingViewBinding;", "titleTextView", "Landroid/widget/TextView;", "getTitleTextView", "()Landroid/widget/TextView;", "loadingCloud", "Lcom/cccis/framework/ui/LoadingCloudView;", "getLoadingCloud", "()Lcom/cccis/framework/ui/LoadingCloudView;", "setTitle", "", LinkHeader.Parameters.Title, "", "setLoadingColors", "circlesColor", "cloudTint", Promotion.ACTION_VIEW, "getView", "()Lcom/cccis/framework/ui/widget/alerts/loading/LoadingView;", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class LoadingView extends CCCFrameLayout implements ILoadingView {
    private final LoadingViewBinding binding;
    private final LoadingCloudView loadingCloud;
    private final TextView titleTextView;
    private final LoadingView view;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoadingView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoadingView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        LoadingViewBinding loadingViewBindingInflate = LoadingViewBinding.inflate(LayoutInflater.from(ctx), this, true);
        Intrinsics.checkNotNullExpressionValue(loadingViewBindingInflate, "inflate(...)");
        this.binding = loadingViewBindingInflate;
        TextView alertTitle = loadingViewBindingInflate.alertTitle;
        Intrinsics.checkNotNullExpressionValue(alertTitle, "alertTitle");
        this.titleTextView = alertTitle;
        LoadingCloudView loadingCloudView = loadingViewBindingInflate.loadingCloudView;
        Intrinsics.checkNotNullExpressionValue(loadingCloudView, "loadingCloudView");
        this.loadingCloud = loadingCloudView;
        this.view = this;
    }

    public /* synthetic */ LoadingView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final TextView getTitleTextView() {
        return this.titleTextView;
    }

    public LoadingCloudView getLoadingCloud() {
        return this.loadingCloud;
    }

    @Override // com.cccis.framework.ui.widget.alerts.ILoadingView
    public void setTitle(String title) {
        this.titleTextView.setText(title);
    }

    @Override // com.cccis.framework.ui.widget.alerts.ILoadingView
    public void setLoadingColors(int circlesColor, int cloudTint) {
        getLoadingCloud().setLoadingColor(ContextCompat.getColor(getContext(), circlesColor));
        getLoadingCloud().getCloudImage().setColorFilter(ContextCompat.getColor(getContext(), cloudTint));
    }

    @Override // com.cccis.framework.ui.widget.alerts.ILoadingView
    public LoadingView getView() {
        return this.view;
    }
}
