package com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit;

import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.permissions.PermissionUtil;
import com.cccis.cccone.views.home.home_main.quickNav.QuickNavUtil;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.common.collections.CollectionExtensionsKt;
import com.cccis.framework.core.common.serialization.JsonSerializer;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: QuickNavEditViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavEditViewModel;", "", FirebaseAnalytics.Param.ITEMS, "", "Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavEditItemViewModel;", "<init>", "(Ljava/util/List;)V", "settings", "Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavSettings;", "getSettings", "()Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavSettings;", "_itemsFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "itemsFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getItemsFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "swap", "", "fromIndex", "", "toIndex", "Factory", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class QuickNavEditViewModel {
    private static final String QUICK_NAV_SETTINGS_KEY = "QuickNavSettingsKey";
    private final MutableStateFlow<List<QuickNavEditItemViewModel>> _itemsFlow;
    private List<QuickNavEditItemViewModel> items;
    private final StateFlow<List<QuickNavEditItemViewModel>> itemsFlow;

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public QuickNavEditViewModel(List<QuickNavEditItemViewModel> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
        MutableStateFlow<List<QuickNavEditItemViewModel>> MutableStateFlow = StateFlowKt.MutableStateFlow(items);
        this._itemsFlow = MutableStateFlow;
        this.itemsFlow = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final QuickNavSettings getSettings() {
        List<QuickNavEditItemViewModel> list = this.items;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((QuickNavEditItemViewModel) obj).getModel().isAvailable()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((QuickNavEditItemViewModel) it.next()).getModel());
        }
        return new QuickNavSettings(arrayList3);
    }

    public final StateFlow<List<QuickNavEditItemViewModel>> getItemsFlow() {
        return this.itemsFlow;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditViewModel$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: QuickNavEditViewModel.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tJ&\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0016\u0010\u0019\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavEditViewModel$Factory;", "", "<init>", "()V", "QUICK_NAV_SETTINGS_KEY", "", "create", "Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavEditViewModel;", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "permissionUtil", "Lcom/cccis/cccone/permissions/PermissionUtil;", "loadSavedSettings", "Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavSettings;", EventNames.EVENT_NAME_SAVE_MY_ACCOUNT, "", FirebaseAnalytics.Param.ITEMS, "updateItem", "itemType", "Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavSettingType;", "isNew", "", "getAllDefaultItems", "", "Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavEditItemViewModel;", "configureSettings", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditViewModel$Factory$WhenMappings */
        /* JADX INFO: compiled from: QuickNavEditViewModel.kt */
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

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final QuickNavEditViewModel create(UserSettingsService userSettingsService, PermissionUtil permissionUtil) {
            Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
            Intrinsics.checkNotNullParameter(permissionUtil, "permissionUtil");
            QuickNavSettings quickNavSettingsLoadSavedSettings = loadSavedSettings(userSettingsService);
            if (quickNavSettingsLoadSavedSettings != null) {
                QuickNavUtil.INSTANCE.configureSettingItems(quickNavSettingsLoadSavedSettings.getItems(), permissionUtil);
                List<QuickNavSettingModel> items = quickNavSettingsLoadSavedSettings.getItems();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
                Iterator<T> it = items.iterator();
                while (it.hasNext()) {
                    arrayList.add(new QuickNavEditItemViewModel((QuickNavSettingModel) it.next()));
                }
                return new QuickNavEditViewModel(arrayList);
            }
            return new QuickNavEditViewModel(getAllDefaultItems(permissionUtil));
        }

        public final QuickNavSettings loadSavedSettings(UserSettingsService userSettingsService) {
            Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
            String str = (String) userSettingsService.getSetting(QuickNavEditViewModel.QUICK_NAV_SETTINGS_KEY);
            String str2 = str;
            if (str2 == null || StringsKt.isBlank(str2)) {
                return null;
            }
            return (QuickNavSettings) new JsonSerializer().deserialize(str, QuickNavSettings.class);
        }

        public final void save(QuickNavSettings items, UserSettingsService userSettingsService) {
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
            userSettingsService.setSetting(QuickNavEditViewModel.QUICK_NAV_SETTINGS_KEY, new JsonSerializer().serialize(items));
        }

        public final void updateItem(QuickNavSettingType itemType, boolean isNew, UserSettingsService userSettingsService, PermissionUtil permissionUtil) {
            Object next;
            Intrinsics.checkNotNullParameter(itemType, "itemType");
            Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
            Intrinsics.checkNotNullParameter(permissionUtil, "permissionUtil");
            QuickNavEditViewModel quickNavEditViewModelCreate = create(userSettingsService, permissionUtil);
            Iterator<T> it = quickNavEditViewModelCreate.getSettings().getItems().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((QuickNavSettingModel) next).getType() != itemType);
            QuickNavSettingModel quickNavSettingModel = (QuickNavSettingModel) next;
            if (quickNavSettingModel != null) {
                quickNavSettingModel.setNew(isNew);
            }
            save(quickNavEditViewModelCreate.getSettings(), userSettingsService);
        }

        private final List<QuickNavEditItemViewModel> getAllDefaultItems(PermissionUtil permissionUtil) {
            return CollectionExtensionsKt.compactMap(CollectionsKt.listOf((Object[]) new QuickNavSettingModel[]{new QuickNavSettingModel(QuickNavSettingType.Scan, "Scan", permissionUtil.getUserCanVinScan(), permissionUtil.getUserCanVinScan(), false, false, 48, null), new QuickNavSettingModel(QuickNavSettingType.FastID, EventNames.Categories.EVENT_CATEGORY_FASTID, permissionUtil.getIsFastIdEnabled(), false, permissionUtil.getIsFastIdEnabled(), false, 40, null), new QuickNavSettingModel(QuickNavSettingType.Diagnostics, EventNames.Categories.EVENT_CATEGORY_DIAGNOSTICS, permissionUtil.getIsDiagnosticDashboardAllowed(), false, permissionUtil.getIsDiagnosticDashboardAllowed(), false, 40, null), new QuickNavSettingModel(QuickNavSettingType.Invoices, "Invoice", permissionUtil.getDoesUserHaveInvoiceAccess(), false, permissionUtil.getDoesUserHaveInvoiceAccess(), false, 40, null), new QuickNavSettingModel(QuickNavSettingType.MyPay, "My Pay", permissionUtil.isMyPayAvailable(), false, permissionUtil.isMyPayAvailable(), false, 40, null), new QuickNavSettingModel(QuickNavSettingType.KPIs, "KPIs", permissionUtil.getIsKpiAvailable(), permissionUtil.getIsKpiEnabled(), permissionUtil.getIsKpiAvailable(), false, 32, null)}), new Function1() { // from class: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditViewModel$Factory$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return QuickNavEditViewModel.Companion.getAllDefaultItems$lambda$0((QuickNavSettingModel) obj);
                }
            });
        }

        static final QuickNavEditItemViewModel getAllDefaultItems$lambda$0(QuickNavSettingModel it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.isAvailable()) {
                return new QuickNavEditItemViewModel(it);
            }
            return null;
        }

        public final QuickNavSettings configureSettings(UserSettingsService userSettingsService, PermissionUtil permissionUtil) {
            List<QuickNavSettingType> listListOf;
            int iNextIndex;
            Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
            Intrinsics.checkNotNullParameter(permissionUtil, "permissionUtil");
            QuickNavSettings quickNavSettingsLoadSavedSettings = loadSavedSettings(userSettingsService);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i = 0;
            if (quickNavSettingsLoadSavedSettings == null || quickNavSettingsLoadSavedSettings.getItems().isEmpty()) {
                listListOf = CollectionsKt.listOf((Object[]) new QuickNavSettingType[]{QuickNavSettingType.Scan, QuickNavSettingType.FastID, QuickNavSettingType.Diagnostics, QuickNavSettingType.Invoices, QuickNavSettingType.MyPay, QuickNavSettingType.KPIs});
            } else {
                List<QuickNavSettingModel> items = quickNavSettingsLoadSavedSettings.getItems();
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
                Iterator<T> it = items.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((QuickNavSettingModel) it.next()).getType());
                }
                listListOf = CollectionsKt.toMutableList((Collection) arrayList3);
                List list = listListOf;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    do {
                        if (!it2.hasNext()) {
                            listListOf.add(QuickNavSettingType.Invoices);
                            break;
                        }
                    } while (((QuickNavSettingType) it2.next()) != QuickNavSettingType.Invoices);
                } else {
                    listListOf.add(QuickNavSettingType.Invoices);
                    break;
                }
            }
            for (QuickNavSettingType quickNavSettingType : listListOf) {
                switch (WhenMappings.$EnumSwitchMapping$0[quickNavSettingType.ordinal()]) {
                    case 1:
                        configureSettings$handleItem(quickNavSettingsLoadSavedSettings, arrayList, arrayList2, quickNavSettingType, permissionUtil.getUserCanVinScan(), false, true);
                        break;
                    case 2:
                        configureSettings$handleItem(quickNavSettingsLoadSavedSettings, arrayList, arrayList2, quickNavSettingType, true, false, permissionUtil.getIsFastIdEnabled());
                        break;
                    case 3:
                        configureSettings$handleItem(quickNavSettingsLoadSavedSettings, arrayList, arrayList2, quickNavSettingType, true, false, permissionUtil.getIsDiagnosticDashboardAllowed());
                        break;
                    case 4:
                        configureSettings$handleItem(quickNavSettingsLoadSavedSettings, arrayList, arrayList2, quickNavSettingType, true, false, permissionUtil.isMyPayAvailable());
                        break;
                    case 5:
                        configureSettings$handleItem(quickNavSettingsLoadSavedSettings, arrayList, arrayList2, quickNavSettingType, permissionUtil.getIsKpiEnabled(), false, permissionUtil.getIsKpiAvailable());
                        break;
                    case 6:
                        configureSettings$handleItem(quickNavSettingsLoadSavedSettings, arrayList, arrayList2, quickNavSettingType, true, true, permissionUtil.getDoesUserHaveInvoiceAccess());
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
            ArrayList arrayList4 = arrayList2;
            if (!arrayList4.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                for (Object obj : arrayList) {
                    if (((QuickNavSettingModel) obj).isFavorite()) {
                        arrayList5.add(obj);
                    }
                }
                ArrayList arrayList6 = arrayList5;
                int i2 = -1;
                if (arrayList6.size() >= 4) {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        if (((QuickNavSettingModel) it3.next()).getType() == ((QuickNavSettingModel) arrayList6.get(3)).getType()) {
                            i2 = i;
                            arrayList.addAll(i2, arrayList4);
                        } else {
                            i++;
                        }
                    }
                    arrayList.addAll(i2, arrayList4);
                } else {
                    ListIterator listIterator = arrayList.listIterator(arrayList.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            iNextIndex = -1;
                        } else if (((QuickNavSettingModel) listIterator.previous()).isFavorite()) {
                            iNextIndex = listIterator.nextIndex();
                        }
                    }
                    if (iNextIndex != -1) {
                        arrayList.addAll(iNextIndex + 1, arrayList4);
                    } else {
                        arrayList.addAll(arrayList4);
                    }
                }
            }
            return new QuickNavSettings(arrayList);
        }

        private static final void configureSettings$handleItem(QuickNavSettings quickNavSettings, List<QuickNavSettingModel> list, List<QuickNavSettingModel> list2, QuickNavSettingType quickNavSettingType, boolean z, boolean z2, boolean z3) {
            Object next;
            if (quickNavSettings == null || quickNavSettings.getItems().isEmpty()) {
                list.add(new QuickNavSettingModel(quickNavSettingType, quickNavSettingType.getTitle(), true, z, z3, z2));
                return;
            }
            Iterator<T> it = quickNavSettings.getItems().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((QuickNavSettingModel) next).getType() != quickNavSettingType);
            QuickNavSettingModel quickNavSettingModel = (QuickNavSettingModel) next;
            if (quickNavSettingModel != null) {
                list.add(QuickNavSettingModel.copy$default(quickNavSettingModel, null, null, (quickNavSettingModel.isAvailable() || !z3) ? quickNavSettingModel.isFavorite() : true, false, z3, false, 43, null));
            } else {
                list2.add(new QuickNavSettingModel(quickNavSettingType, quickNavSettingType.getTitle(), z3, z, z3, z2));
            }
        }
    }

    public final void swap(int fromIndex, int toIndex) {
        List<QuickNavEditItemViewModel> value;
        List<QuickNavEditItemViewModel> mutableList;
        MutableStateFlow<List<QuickNavEditItemViewModel>> mutableStateFlow = this._itemsFlow;
        do {
            value = mutableStateFlow.getValue();
            List<QuickNavEditItemViewModel> list = value;
            List mutableList2 = CollectionsKt.toMutableList((Collection) list);
            QuickNavEditItemViewModel quickNavEditItemViewModelCopy$default = QuickNavEditItemViewModel.copy$default(list.get(fromIndex), null, 1, null);
            QuickNavEditItemViewModel quickNavEditItemViewModelCopy$default2 = QuickNavEditItemViewModel.copy$default(list.get(toIndex), null, 1, null);
            mutableList2.set(toIndex, quickNavEditItemViewModelCopy$default);
            mutableList2.set(fromIndex, quickNavEditItemViewModelCopy$default2);
            mutableList = CollectionsKt.toMutableList((Collection) this.items);
            mutableList.clear();
            mutableList.addAll(mutableList2);
            this.items = mutableList;
        } while (!mutableStateFlow.compareAndSet(value, mutableList));
    }
}
