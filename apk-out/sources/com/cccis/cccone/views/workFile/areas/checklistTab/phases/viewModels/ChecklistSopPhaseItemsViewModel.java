package com.cccis.cccone.views.workFile.areas.checklistTab.phases.viewModels;

import com.cccis.cccone.p002domainobjects.WorkFileSopItem;
import com.cccis.cccone.p002domainobjects.WorkFileSopPhase;
import com.cccis.cccone.services.authorization.AuthorizationService;
import com.cccis.cccone.views.workFile.areas.checklistTab.AlternateLanguageHandler;
import com.cccis.cccone.views.workFile.areas.checklistTab.filter.ChecklistFilterType;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.ChecklistSopItemModel;
import com.cccis.cccone.views.workFile.models.ImmutableVehicle;
import com.cccis.framework.core.android.tools.ITimeFormatProvider;
import com.cccis.framework.core.common.collections.CollectionExtensionsKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChecklistSopPhaseItemsViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00010\u00042\u00020\u0005B/\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016J\u001a\u0010%\u001a\u00020\u00182\u000e\u0010&\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001H\u0096\u0082\u0004J\b\u0010'\u001a\u00020\"H\u0016R\u0011\u0010\u0006\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u001cX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u001cX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001e¨\u0006("}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/phases/viewModels/ChecklistSopPhaseItemsViewModel;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/phases/viewModels/ChecklistItemsViewModelBase;", "Lcom/cccis/cccone/domainobjects/WorkFileSopPhase;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/ChecklistSopItemModel;", "", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/AlternateLanguageHandler;", "sopPhase", "vehicle", "Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;", "authorizationService", "Lcom/cccis/cccone/services/authorization/AuthorizationService;", "timeFormatProvider", "Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;", "alternateLanguageEnabled", "", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkFileSopPhase;Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;Lcom/cccis/cccone/services/authorization/AuthorizationService;Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;Z)V", "getSopPhase", "()Lcom/cccis/cccone/domainobjects/WorkFileSopPhase;", "name", "", "getName", "()Ljava/lang/String;", "sequence", "", "getSequence", "()I", "filteredItems", "", "getFilteredItems", "()Ljava/util/List;", FirebaseAnalytics.Param.ITEMS, "getItems", "applyFilter", "", "filterType", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/filter/ChecklistFilterType;", "compareTo", "other", "enableNewLanguage", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ChecklistSopPhaseItemsViewModel extends ChecklistItemsViewModelBase<WorkFileSopPhase, ChecklistSopItemModel> implements Comparable<ChecklistItemsViewModelBase<?, ?>>, AlternateLanguageHandler {
    public static final int $stable = 8;
    private final List<ChecklistSopItemModel> filteredItems;
    private final List<ChecklistSopItemModel> items;

    /* JADX INFO: compiled from: ChecklistSopPhaseItemsViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChecklistFilterType.values().length];
            try {
                iArr[ChecklistFilterType.All.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChecklistFilterType.Incomplete.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChecklistFilterType.Complete.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChecklistSopPhaseItemsViewModel(WorkFileSopPhase sopPhase, final ImmutableVehicle vehicle, final AuthorizationService authorizationService, final ITimeFormatProvider timeFormatProvider, final boolean z) {
        super(sopPhase);
        Intrinsics.checkNotNullParameter(sopPhase, "sopPhase");
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Intrinsics.checkNotNullParameter(authorizationService, "authorizationService");
        Intrinsics.checkNotNullParameter(timeFormatProvider, "timeFormatProvider");
        List<WorkFileSopItem> items = sopPhase.items;
        Intrinsics.checkNotNullExpressionValue(items, "items");
        this.items = CollectionExtensionsKt.sortedByMutable(CollectionExtensionsKt.mapMutable(items, new Function1() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.phases.viewModels.ChecklistSopPhaseItemsViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChecklistSopPhaseItemsViewModel._init_$lambda$0(vehicle, authorizationService, timeFormatProvider, z, (WorkFileSopItem) obj);
            }
        }), new Function1() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.phases.viewModels.ChecklistSopPhaseItemsViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChecklistSopPhaseItemsViewModel._init_$lambda$1((ChecklistSopItemModel) obj);
            }
        });
        this.filteredItems = new ArrayList(getItems());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final WorkFileSopPhase getSopPhase() {
        T t = this.domainObject;
        if (t != 0) {
            return (WorkFileSopPhase) t;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.phases.viewModels.ChecklistItemsViewModelBase
    public String getName() {
        String sopPhaseName = getSopPhase().sopPhaseName;
        Intrinsics.checkNotNullExpressionValue(sopPhaseName, "sopPhaseName");
        return sopPhaseName;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.phases.viewModels.ChecklistItemsViewModelBase
    public int getSequence() {
        return getSopPhase().sequence;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.phases.viewModels.ChecklistItemsViewModelBase
    public List<ChecklistSopItemModel> getFilteredItems() {
        return this.filteredItems;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.phases.viewModels.ChecklistItemsViewModelBase
    public List<ChecklistSopItemModel> getItems() {
        return this.items;
    }

    static final ChecklistSopItemModel _init_$lambda$0(ImmutableVehicle immutableVehicle, AuthorizationService authorizationService, ITimeFormatProvider iTimeFormatProvider, boolean z, WorkFileSopItem workFileSopItem) {
        return new ChecklistSopItemModel(workFileSopItem, immutableVehicle, authorizationService, iTimeFormatProvider, z);
    }

    static final Integer _init_$lambda$1(ChecklistSopItemModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getSequence());
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.phases.viewModels.ChecklistItemsViewModelBase
    public void applyFilter(ChecklistFilterType filterType) {
        Intrinsics.checkNotNullParameter(filterType, "filterType");
        getFilteredItems().clear();
        int i = WhenMappings.$EnumSwitchMapping$0[filterType.ordinal()];
        if (i == 1) {
            getFilteredItems().addAll(getItems());
        } else if (i == 2) {
            List<ChecklistSopItemModel> filteredItems = getFilteredItems();
            List<ChecklistSopItemModel> items = getItems();
            ArrayList arrayList = new ArrayList();
            for (Object obj : items) {
                if (!((ChecklistSopItemModel) obj).isComplete()) {
                    arrayList.add(obj);
                }
            }
            filteredItems.addAll(arrayList);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            List<ChecklistSopItemModel> filteredItems2 = getFilteredItems();
            List<ChecklistSopItemModel> items2 = getItems();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : items2) {
                if (((ChecklistSopItemModel) obj2).isComplete()) {
                    arrayList2.add(obj2);
                }
            }
            filteredItems2.addAll(arrayList2);
        }
        if (getFilteredItems().size() == 0) {
            getFilteredItems().add(new EmptyChecklistSopItemViewModel());
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(ChecklistItemsViewModelBase<?, ?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return Intrinsics.compare(getSequence(), other.getSequence());
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.AlternateLanguageHandler
    public void enableNewLanguage() {
        Iterator<T> it = getItems().iterator();
        while (it.hasNext()) {
            ((ChecklistSopItemModel) it.next()).enableAlternateLanguage();
        }
    }
}
