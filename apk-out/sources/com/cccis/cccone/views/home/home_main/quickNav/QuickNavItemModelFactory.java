package com.cccis.cccone.views.home.home_main.quickNav;

import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.NavigationTarget;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.permissions.PermissionUtil;
import com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditViewModel;
import com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavSettingModel;
import com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavSettingType;
import com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavSettings;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuickNavItemModels.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0002J$\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\f2\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0013H\u0002J\u001c\u0010\u0016\u001a\u0004\u0018\u00010\n*\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0006\u0010\u001d\u001a\u00020\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000e8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u00020\u000e8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/quickNav/QuickNavItemModelFactory;", "", "permissionUtil", "Lcom/cccis/cccone/permissions/PermissionUtil;", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "<init>", "(Lcom/cccis/cccone/permissions/PermissionUtil;Lcom/cccis/framework/core/android/configuration/UserSettingsService;)V", "quickNavNewModels", "", "Lcom/cccis/cccone/views/home/home_main/quickNav/QuickNavItemModel;", "getAllAvailableNavModels", "", "enabledIconBgColor", "", "disabledIconBgColor", "editQuickNavItemModel", "mapSettingsToQuickNavItemModel", "settings", "Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavSettings;", "allModels", "loadSettings", "getQuickNavItemModelForSetting", "settingModel", "Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavSettingModel;", "getNavTargetForSettingType", "Lcom/cccis/cccone/app/ui/NavigationTarget;", "settingType", "Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavSettingType;", "configureSettings", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class QuickNavItemModelFactory {
    public static final int $stable = 8;
    private final int disabledIconBgColor;
    private final QuickNavItemModel editQuickNavItemModel;
    private final int enabledIconBgColor;
    private final PermissionUtil permissionUtil;
    private final UserSettingsService userSettingsService;

    /* JADX INFO: compiled from: QuickNavItemModels.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QuickNavSettingType.values().length];
            try {
                iArr[QuickNavSettingType.Scan.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QuickNavSettingType.FastID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[QuickNavSettingType.Diagnostics.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[QuickNavSettingType.MyPay.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[QuickNavSettingType.KPIs.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[QuickNavSettingType.Invoices.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public QuickNavItemModelFactory(PermissionUtil permissionUtil, UserSettingsService userSettingsService) {
        Intrinsics.checkNotNullParameter(permissionUtil, "permissionUtil");
        Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
        this.permissionUtil = permissionUtil;
        this.userSettingsService = userSettingsService;
        this.enabledIconBgColor = R.color.primaryBlue;
        this.disabledIconBgColor = R.color.grey68;
        this.editQuickNavItemModel = new QuickNavItemModel(NavigationTarget.EDIT, "Edit", R.drawable.ic_quick_edit, R.color.primaryBlue, R.color.white, false, false, 96, null);
    }

    public final List<QuickNavItemModel> quickNavNewModels() {
        List<QuickNavItemModel> listMapSettingsToQuickNavItemModel;
        List<QuickNavSettingModel> items;
        ArrayList allAvailableNavModels = getAllAvailableNavModels();
        QuickNavSettings quickNavSettingsLoadSettings = loadSettings();
        if (quickNavSettingsLoadSettings != null) {
            QuickNavUtil.INSTANCE.configureSettingItems(quickNavSettingsLoadSettings.getItems(), this.permissionUtil);
            listMapSettingsToQuickNavItemModel = mapSettingsToQuickNavItemModel(quickNavSettingsLoadSettings, allAvailableNavModels);
        } else {
            listMapSettingsToQuickNavItemModel = allAvailableNavModels;
        }
        if (quickNavSettingsLoadSettings != null && (items = quickNavSettingsLoadSettings.getItems()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : items) {
                if (((QuickNavSettingModel) obj).isAvailable()) {
                    arrayList.add(obj);
                }
            }
            allAvailableNavModels = arrayList;
        }
        if (allAvailableNavModels.size() <= 4 && !listMapSettingsToQuickNavItemModel.isEmpty()) {
            return listMapSettingsToQuickNavItemModel;
        }
        listMapSettingsToQuickNavItemModel.add(this.editQuickNavItemModel);
        return listMapSettingsToQuickNavItemModel;
    }

    private final List<QuickNavItemModel> getAllAvailableNavModels() {
        ArrayList arrayList = new ArrayList();
        if (this.permissionUtil.getUserCanVinScan()) {
            arrayList.add(new QuickNavItemModel(NavigationTarget.VIN_SCAN, "Scan", R.drawable.diag_quicknav_ic_vinscan, R.color.white, this.enabledIconBgColor, true, false, 64, null));
        } else {
            arrayList.add(new QuickNavItemModel(NavigationTarget.VIN_SCAN, "Scan", R.drawable.diag_quicknav_ic_vinscan, R.color.white, this.disabledIconBgColor, false, false, 64, null));
        }
        if (this.permissionUtil.getIsFastIdEnabled()) {
            arrayList.add(new QuickNavItemModel(NavigationTarget.FAST_ID, EventNames.Categories.EVENT_CATEGORY_FASTID, R.drawable.diag_quicknav_ic_fastid, R.color.white, R.color.primaryBlue, false, false, 96, null));
        }
        if (this.permissionUtil.getIsDiagnosticDashboardAllowed()) {
            arrayList.add(new QuickNavItemModel(NavigationTarget.DIAGNOSTICS, EventNames.Categories.EVENT_CATEGORY_DIAGNOSTICS, R.drawable.diag_quicknav_ic_diagnostics, R.color.white, R.color.primaryBlue, false, false, 96, null));
        }
        if (this.permissionUtil.getDoesUserHaveInvoiceAccess()) {
            arrayList.add(new QuickNavItemModel(NavigationTarget.INVOICES, "Invoice", R.drawable.ic_quick_invoice, R.color.white, R.color.primaryBlue, false, true, 32, null));
        }
        if (this.permissionUtil.isMyPayAvailable()) {
            arrayList.add(new QuickNavItemModel(NavigationTarget.PAY, "My Pay", R.drawable.ic_quick_mypay, R.color.white, R.color.primaryBlue, false, false, 96, null));
        }
        if (this.permissionUtil.getIsKpiAvailable()) {
            arrayList.add(new QuickNavItemModel(NavigationTarget.KPIs, "KPIs", R.drawable.diag_quicknav_ic_kpi, R.color.white, this.permissionUtil.getIsKpiEnabled() ? this.enabledIconBgColor : this.disabledIconBgColor, this.permissionUtil.getIsKpiEnabled(), false, 64, null));
        }
        return arrayList;
    }

    private final List<QuickNavItemModel> mapSettingsToQuickNavItemModel(QuickNavSettings settings, List<? extends QuickNavItemModel> allModels) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = settings.getItems().iterator();
        while (it.hasNext()) {
            QuickNavItemModel quickNavItemModelForSetting = getQuickNavItemModelForSetting(allModels, (QuickNavSettingModel) it.next());
            if (quickNavItemModelForSetting != null && quickNavItemModelForSetting.getIsEnabled()) {
                arrayList.add(quickNavItemModelForSetting);
            }
        }
        return arrayList;
    }

    private final QuickNavSettings loadSettings() {
        return QuickNavEditViewModel.INSTANCE.loadSavedSettings(this.userSettingsService);
    }

    private final QuickNavItemModel getQuickNavItemModelForSetting(List<? extends QuickNavItemModel> list, QuickNavSettingModel quickNavSettingModel) {
        NavigationTarget navTargetForSettingType = getNavTargetForSettingType(quickNavSettingModel.getType());
        Iterator<? extends QuickNavItemModel> it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (it.next().getNavigationTarget() == navTargetForSettingType) {
                break;
            }
            i++;
        }
        if (i == -1) {
            return null;
        }
        QuickNavItemModel quickNavItemModel = list.get(i);
        quickNavItemModel.setNew(quickNavSettingModel.isNew());
        quickNavItemModel.setEnabled(quickNavSettingModel.isFavorite());
        return quickNavItemModel;
    }

    private final NavigationTarget getNavTargetForSettingType(QuickNavSettingType settingType) {
        switch (WhenMappings.$EnumSwitchMapping$0[settingType.ordinal()]) {
            case 1:
                return NavigationTarget.VIN_SCAN;
            case 2:
                return NavigationTarget.FAST_ID;
            case 3:
                return NavigationTarget.DIAGNOSTICS;
            case 4:
                return NavigationTarget.PAY;
            case 5:
                return NavigationTarget.KPIs;
            case 6:
                return NavigationTarget.INVOICES;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void configureSettings() {
        QuickNavEditViewModel.INSTANCE.save(QuickNavEditViewModel.INSTANCE.configureSettings(this.userSettingsService, this.permissionUtil), this.userSettingsService);
    }
}
