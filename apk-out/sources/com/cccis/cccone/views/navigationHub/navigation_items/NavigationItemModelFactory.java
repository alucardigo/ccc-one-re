package com.cccis.cccone.views.navigationHub.navigation_items;

import com.cccis.cccone.app.ui.NavigationTarget;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.permissions.PermissionUtil;
import com.cccis.framework.ui.R;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationItemModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemModelFactory;", "", "permissionUtil", "Lcom/cccis/cccone/permissions/PermissionUtil;", "<init>", "(Lcom/cccis/cccone/permissions/PermissionUtil;)V", "createNavigationItemModels", "Ljava/util/ArrayList;", "Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemModel;", "Lkotlin/collections/ArrayList;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigationItemModelFactory {
    public static final int $stable = 8;
    private final PermissionUtil permissionUtil;

    @Inject
    public NavigationItemModelFactory(PermissionUtil permissionUtil) {
        Intrinsics.checkNotNullParameter(permissionUtil, "permissionUtil");
        this.permissionUtil = permissionUtil;
    }

    public final ArrayList<NavigationItemModel> createNavigationItemModels() {
        ArrayList<NavigationItemModel> arrayList = new ArrayList<>();
        arrayList.add(new NavigationItemModel(EventNames.Categories.EVENT_CATEGORY_NAME_HOME, R.drawable.ic_home, false, NavigationTarget.HOME, false, 16, null));
        if (this.permissionUtil.getIsDiagnosticDashboardAllowed()) {
            arrayList.add(new NavigationItemModel(EventNames.Categories.EVENT_CATEGORY_DIAGNOSTICS, R.drawable.quick_nav_ic_diagnostic, false, NavigationTarget.DIAGNOSTICS, false, 16, null));
        }
        if (this.permissionUtil.getIsKpiAvailable()) {
            arrayList.add(new NavigationItemModel("KPIs", R.drawable.ic_path_43, false, NavigationTarget.KPIs, this.permissionUtil.getIsKpiEnabled()));
        }
        arrayList.add(new NavigationItemModel("My Account", com.cccis.cccone.R.drawable.ic_account_menu, false, NavigationTarget.ACCOUNT, false, 16, null));
        if (this.permissionUtil.isMyPayAvailable()) {
            arrayList.add(new NavigationItemModel("My Pay", com.cccis.cccone.R.drawable.ic_side_mypay, false, NavigationTarget.PAY, false, 16, null));
        }
        if (this.permissionUtil.getDoesUserHaveInvoiceAccess()) {
            arrayList.add(new NavigationItemModel("Invoice", com.cccis.cccone.R.drawable.invoice, false, NavigationTarget.INVOICES, false, 16, null));
        }
        arrayList.add(new NavigationItemModel("Carwise", com.cccis.cccone.R.drawable.ic_carwise, true, NavigationTarget.CARWISE, this.permissionUtil.isCarwiseEnabled()));
        arrayList.add(new NavigationItemModel("Help", R.drawable.ic_help, true, NavigationTarget.HELP, false, 16, null));
        return arrayList;
    }
}
