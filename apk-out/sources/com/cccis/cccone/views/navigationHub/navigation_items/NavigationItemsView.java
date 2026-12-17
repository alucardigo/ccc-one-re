package com.cccis.cccone.views.navigationHub.navigation_items;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.cccis.cccone.databinding.NavigationItemsViewBinding;
import com.cccis.framework.ui.widget.CCCFrameLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationItemsView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u001a\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\u001c\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\u001e\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0017R\u0011\u0010 \u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006("}, d2 = {"Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemsView;", "Lcom/cccis/framework/ui/widget/CCCFrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/NavigationItemsViewBinding;", "listView", "Landroid/widget/ListView;", "getListView", "()Landroid/widget/ListView;", "buildVersionView", "Landroid/widget/TextView;", "getBuildVersionView", "()Landroid/widget/TextView;", "settingsItemView", "Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemView;", "getSettingsItemView", "()Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemView;", "feedbackItemView", "getFeedbackItemView", "legalItemView", "getLegalItemView", "logoutItemView", "getLogoutItemView", "errorLogItemView", "getErrorLogItemView", "errorLogDivider", "Landroid/view/View;", "getErrorLogDivider", "()Landroid/view/View;", "setAdapter", "", "adapter", "Landroid/widget/ListAdapter;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigationItemsView extends CCCFrameLayout {
    public static final int $stable = 8;
    private final NavigationItemsViewBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavigationItemsView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavigationItemsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationItemsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        NavigationItemsViewBinding navigationItemsViewBindingInflate = NavigationItemsViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(navigationItemsViewBindingInflate, "inflate(...)");
        this.binding = navigationItemsViewBindingInflate;
    }

    public /* synthetic */ NavigationItemsView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final ListView getListView() {
        ListView centerNavigationItems = this.binding.centerNavigationItems;
        Intrinsics.checkNotNullExpressionValue(centerNavigationItems, "centerNavigationItems");
        return centerNavigationItems;
    }

    public final TextView getBuildVersionView() {
        TextView buildVersionView = this.binding.buildVersionView;
        Intrinsics.checkNotNullExpressionValue(buildVersionView, "buildVersionView");
        return buildVersionView;
    }

    public final NavigationItemView getSettingsItemView() {
        NavigationItemView settingsItemView = this.binding.settingsItemView;
        Intrinsics.checkNotNullExpressionValue(settingsItemView, "settingsItemView");
        return settingsItemView;
    }

    public final NavigationItemView getFeedbackItemView() {
        NavigationItemView feedbackItemView = this.binding.feedbackItemView;
        Intrinsics.checkNotNullExpressionValue(feedbackItemView, "feedbackItemView");
        return feedbackItemView;
    }

    public final NavigationItemView getLegalItemView() {
        NavigationItemView legalItemView = this.binding.legalItemView;
        Intrinsics.checkNotNullExpressionValue(legalItemView, "legalItemView");
        return legalItemView;
    }

    public final NavigationItemView getLogoutItemView() {
        NavigationItemView logoutItemView = this.binding.logoutItemView;
        Intrinsics.checkNotNullExpressionValue(logoutItemView, "logoutItemView");
        return logoutItemView;
    }

    public final NavigationItemView getErrorLogItemView() {
        NavigationItemView errorLogItemView = this.binding.errorLogItemView;
        Intrinsics.checkNotNullExpressionValue(errorLogItemView, "errorLogItemView");
        return errorLogItemView;
    }

    public final View getErrorLogDivider() {
        View errorLogDivider = this.binding.errorLogDivider;
        Intrinsics.checkNotNullExpressionValue(errorLogDivider, "errorLogDivider");
        return errorLogDivider;
    }

    public final void setAdapter(ListAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        getListView().setAdapter(adapter);
    }
}
