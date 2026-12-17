package com.cccis.cccone.views.navigationHub.navigation_items;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import com.cccis.cccone.app.ui.NavigationTarget;
import com.cccis.cccone.views.kpi.IKPIPermissionsHelper;
import com.cccis.cccone.views.kpi.PermissionsErrorText;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationItemsViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\"\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0018\u001a\u00020\u0019H\u0016R\u001c\u0010\r\u001a\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\b0\b0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemsAdapter;", "Landroid/widget/ArrayAdapter;", "Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemModel;", "context", "Landroid/content/Context;", FirebaseAnalytics.Param.ITEMS, "Ljava/util/ArrayList;", "delegate", "Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemView$NavigationItemDelegate;", "kpiPermissionsHelper", "Lcom/cccis/cccone/views/kpi/IKPIPermissionsHelper;", "<init>", "(Landroid/content/Context;Ljava/util/ArrayList;Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemView$NavigationItemDelegate;Lcom/cccis/cccone/views/kpi/IKPIPermissionsHelper;)V", "delegateRef", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "carwiseErrorText", "Lcom/cccis/cccone/views/kpi/PermissionsErrorText;", "kpiErrorText", "getView", "Landroid/view/View;", "position", "", "convertView", "parent", "Landroid/view/ViewGroup;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigationItemsAdapter extends ArrayAdapter<NavigationItemModel> {
    public static final int $stable = 8;
    private final PermissionsErrorText carwiseErrorText;
    private final WeakReference<NavigationItemView.NavigationItemDelegate> delegateRef;
    private final PermissionsErrorText kpiErrorText;

    /* JADX INFO: compiled from: NavigationItemsViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NavigationTarget.values().length];
            try {
                iArr[NavigationTarget.CARWISE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NavigationTarget.KPIs.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationItemsAdapter(Context context, ArrayList<? extends NavigationItemModel> items, NavigationItemView.NavigationItemDelegate delegate, IKPIPermissionsHelper kpiPermissionsHelper) {
        super(context, 0, items);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(kpiPermissionsHelper, "kpiPermissionsHelper");
        this.delegateRef = new WeakReference<>(delegate);
        this.carwiseErrorText = new PermissionsErrorText("Carwise disabled", "Carwise is disabled in your shop profile.");
        this.kpiErrorText = kpiPermissionsHelper.noPermissionsMessage();
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        NavigationItemModel item = getItem(position);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        NavigationItemView navigationItemView = new NavigationItemView(context, null, 0, 6, null);
        if (item != null) {
            PermissionsErrorText permissionsErrorText = null;
            if (!item.isEnabled()) {
                int i = WhenMappings.$EnumSwitchMapping$0[item.getNavigationTarget().ordinal()];
                if (i == 1) {
                    permissionsErrorText = this.carwiseErrorText;
                } else if (i == 2) {
                    permissionsErrorText = this.kpiErrorText;
                }
            }
            navigationItemView.injectModel(item, this.delegateRef.get(), permissionsErrorText);
        }
        return navigationItemView;
    }
}
