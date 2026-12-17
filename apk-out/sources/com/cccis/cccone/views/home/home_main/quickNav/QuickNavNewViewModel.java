package com.cccis.cccone.views.home.home_main.quickNav;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.NavigationTarget;
import com.cccis.cccone.permissions.PermissionUtil;
import com.cccis.cccone.views.common.ViewScope;
import com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditItemViewModel;
import com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditViewModel;
import com.cccis.cccone.views.home.viewModels.TileViewModel;
import com.cccis.cccone.views.kpi.IKPIPermissionsHelper;
import com.cccis.cccone.views.kpi.PermissionsErrorText;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.tools.ScreenUtil;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuickNavNewViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@ViewScope
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0015\u001a\u00020\u0016J\u0016\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0014J\"\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u000f2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/quickNav/QuickNavNewViewModel;", "Lcom/cccis/cccone/views/home/viewModels/TileViewModel;", "Lcom/cccis/cccone/views/home/home_main/quickNav/DiagnosticQuickNavItemHandler;", "itemModelFactory", "Lcom/cccis/cccone/views/home/home_main/quickNav/QuickNavItemModelFactory;", "kpiPermissionsHelper", "Lcom/cccis/cccone/views/kpi/IKPIPermissionsHelper;", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "permissionUtil", "Lcom/cccis/cccone/permissions/PermissionUtil;", "<init>", "(Lcom/cccis/cccone/views/home/home_main/quickNav/QuickNavItemModelFactory;Lcom/cccis/cccone/views/kpi/IKPIPermissionsHelper;Lcom/cccis/framework/core/android/configuration/UserSettingsService;Lcom/cccis/cccone/permissions/PermissionUtil;)V", "itemModels", "", "Lcom/cccis/cccone/views/home/home_main/quickNav/QuickNavItemModel;", "getItemModels", "()Ljava/util/List;", "delegateRef", "Ljava/lang/ref/WeakReference;", "Lcom/cccis/cccone/views/home/home_main/quickNav/QuickNavClickDelegate;", "configureQuickNavSetting", "", "configureButtons", Promotion.ACTION_VIEW, "Lcom/cccis/cccone/views/home/home_main/quickNav/QuickNavNewView;", "delegate", "onItemClicked", "sender", "Lcom/cccis/cccone/views/home/home_main/quickNav/QuickNavItemView;", "model", "editItemModel", "Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavEditItemViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class QuickNavNewViewModel extends TileViewModel implements DiagnosticQuickNavItemHandler {
    public static final int $stable = 8;
    private WeakReference<QuickNavClickDelegate> delegateRef;
    private final QuickNavItemModelFactory itemModelFactory;
    private final IKPIPermissionsHelper kpiPermissionsHelper;
    private final PermissionUtil permissionUtil;
    private final UserSettingsService userSettingsService;

    /* JADX INFO: compiled from: QuickNavNewViewModel.kt */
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
            try {
                iArr[NavigationTarget.VIN_SCAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public QuickNavNewViewModel(QuickNavItemModelFactory itemModelFactory, IKPIPermissionsHelper kpiPermissionsHelper, UserSettingsService userSettingsService, PermissionUtil permissionUtil) {
        Intrinsics.checkNotNullParameter(itemModelFactory, "itemModelFactory");
        Intrinsics.checkNotNullParameter(kpiPermissionsHelper, "kpiPermissionsHelper");
        Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
        Intrinsics.checkNotNullParameter(permissionUtil, "permissionUtil");
        this.itemModelFactory = itemModelFactory;
        this.kpiPermissionsHelper = kpiPermissionsHelper;
        this.userSettingsService = userSettingsService;
        this.permissionUtil = permissionUtil;
    }

    private final List<QuickNavItemModel> getItemModels() {
        return this.itemModelFactory.quickNavNewModels();
    }

    public final void configureQuickNavSetting() {
        this.itemModelFactory.configureSettings();
    }

    public final void configureButtons(QuickNavNewView view, QuickNavClickDelegate delegate) {
        Object next;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegateRef = new WeakReference<>(delegate);
        ((LinearLayout) view.findViewById(R.id.quick_nav_content)).removeAllViews();
        QuickNavEditViewModel quickNavEditViewModelCreate = QuickNavEditViewModel.INSTANCE.create(this.userSettingsService, this.permissionUtil);
        int iConvertDipToPixel = (int) ScreenUtil.convertDipToPixel(view.getContext(), 6.5f);
        int i = 0;
        for (Object obj : getItemModels()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            QuickNavItemModel quickNavItemModel = (QuickNavItemModel) obj;
            Iterator<T> it = quickNavEditViewModelCreate.getItemsFlow().getValue().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((QuickNavEditItemViewModel) next).getModel().getTitle(), quickNavItemModel.getTitle()));
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            QuickNavItemView quickNavItemView = new QuickNavItemView(context, null, 0, 6, null);
            quickNavItemView.configureView(quickNavItemModel, (QuickNavEditItemViewModel) next, this, iConvertDipToPixel);
            ((LinearLayout) view.findViewById(R.id.quick_nav_content)).addView(quickNavItemView);
            if (i == 0) {
                ViewGroup.LayoutParams layoutParams = quickNavItemView.getLayoutParams();
                LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    layoutParams2.setMarginStart(0);
                }
            }
            i = i2;
        }
    }

    @Override // com.cccis.cccone.views.home.home_main.quickNav.DiagnosticQuickNavItemHandler
    public void onItemClicked(QuickNavItemView sender, QuickNavItemModel model, QuickNavEditItemViewModel editItemModel) {
        PermissionsErrorText permissionsErrorText;
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(model, "model");
        WeakReference<QuickNavClickDelegate> weakReference = this.delegateRef;
        QuickNavClickDelegate quickNavClickDelegate = weakReference != null ? weakReference.get() : null;
        if (quickNavClickDelegate == null) {
            throw new IllegalArgumentException("missing quick-nav delegate".toString());
        }
        if (model.getIsNew()) {
            model.setNew(false);
            if (editItemModel != null) {
                QuickNavEditViewModel.INSTANCE.updateItem(editItemModel.getModel().getType(), false, this.userSettingsService, this.permissionUtil);
            }
            sender.configureBadge(model);
        }
        if (model.getIsEnabled()) {
            quickNavClickDelegate.navTo(model.getNavigationTarget());
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[model.getNavigationTarget().ordinal()];
        if (i == 1) {
            permissionsErrorText = new PermissionsErrorText("Carwise disabled", "Carwise is disabled in your shop profile.");
        } else if (i == 2) {
            permissionsErrorText = this.kpiPermissionsHelper.noPermissionsMessage();
            if (permissionsErrorText == null) {
                throw new IllegalArgumentException("missing kpi-helper error message".toString());
            }
        } else if (i == 3) {
            permissionsErrorText = new PermissionsErrorText("Unable to Scan", "You don't have permission to scan VINs.");
        } else {
            throw new IllegalStateException("no error message for " + model.getNavigationTarget());
        }
        quickNavClickDelegate.onDisabledItemSelection(permissionsErrorText);
    }
}
