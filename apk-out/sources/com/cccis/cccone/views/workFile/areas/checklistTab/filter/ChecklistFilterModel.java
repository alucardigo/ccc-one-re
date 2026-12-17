package com.cccis.cccone.views.workFile.areas.checklistTab.filter;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.otto.Bus;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChecklistFilterModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010 \u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\r\"\u0004\b\u001a\u0010\u001b¨\u0006!"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/filter/ChecklistFilterModel;", "", "<init>", "()V", "eventBus", "Lcom/squareup/otto/Bus;", "getEventBus", "()Lcom/squareup/otto/Bus;", "setEventBus", "(Lcom/squareup/otto/Bus;)V", "completeFilterItem", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/filter/ChecklistFilterItemModel;", "getCompleteFilterItem", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/filter/ChecklistFilterItemModel;", "incompleteFilterItem", "getIncompleteFilterItem", "allFilterItem", "getAllFilterItem", FirebaseAnalytics.Param.ITEMS, "", "getItems", "()Ljava/util/List;", "_selectedFilterViewModel", "value", "selectedFilterViewModel", "getSelectedFilterViewModel", "setSelectedFilterViewModel", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/filter/ChecklistFilterItemModel;)V", "setSelectedFilter", "", "type", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/filter/ChecklistFilterType;", "getChecklistFilterItemViewModel", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ChecklistFilterModel {
    public static final int $stable = 8;
    private ChecklistFilterItemModel _selectedFilterViewModel;
    private final ChecklistFilterItemModel allFilterItem;
    private final ChecklistFilterItemModel completeFilterItem;

    @Inject
    public Bus eventBus;
    private final ChecklistFilterItemModel incompleteFilterItem;
    private final List<ChecklistFilterItemModel> items;

    /* JADX INFO: compiled from: ChecklistFilterModel.kt */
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

    @Inject
    public ChecklistFilterModel() {
        ChecklistFilterItemModel checklistFilterItemModel = new ChecklistFilterItemModel("Complete", ChecklistFilterType.Complete, false, 4, null);
        this.completeFilterItem = checklistFilterItemModel;
        ChecklistFilterItemModel checklistFilterItemModel2 = new ChecklistFilterItemModel("Incomplete", ChecklistFilterType.Incomplete, true);
        this.incompleteFilterItem = checklistFilterItemModel2;
        ChecklistFilterItemModel checklistFilterItemModel3 = new ChecklistFilterItemModel("All", ChecklistFilterType.All, false, 4, null);
        this.allFilterItem = checklistFilterItemModel3;
        this.items = CollectionsKt.listOf((Object[]) new ChecklistFilterItemModel[]{checklistFilterItemModel3, checklistFilterItemModel2, checklistFilterItemModel});
        this._selectedFilterViewModel = checklistFilterItemModel2;
    }

    public final Bus getEventBus() {
        Bus bus = this.eventBus;
        if (bus != null) {
            return bus;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventBus");
        return null;
    }

    public final void setEventBus(Bus bus) {
        Intrinsics.checkNotNullParameter(bus, "<set-?>");
        this.eventBus = bus;
    }

    public final ChecklistFilterItemModel getCompleteFilterItem() {
        return this.completeFilterItem;
    }

    public final ChecklistFilterItemModel getIncompleteFilterItem() {
        return this.incompleteFilterItem;
    }

    public final ChecklistFilterItemModel getAllFilterItem() {
        return this.allFilterItem;
    }

    public List<ChecklistFilterItemModel> getItems() {
        return this.items;
    }

    /* JADX INFO: renamed from: getSelectedFilterViewModel, reason: from getter */
    public final ChecklistFilterItemModel get_selectedFilterViewModel() {
        return this._selectedFilterViewModel;
    }

    public final void setSelectedFilterViewModel(ChecklistFilterItemModel value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (this._selectedFilterViewModel != value) {
            value.setSelected(true);
            this._selectedFilterViewModel.setSelected(false);
            this._selectedFilterViewModel = value;
            if (this.eventBus != null) {
                getEventBus().post(new ChecklistFilterChangedEvent(value.getFilterType()));
            }
        }
    }

    public final void setSelectedFilter(ChecklistFilterType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        setSelectedFilterViewModel(getChecklistFilterItemViewModel(type));
    }

    private final ChecklistFilterItemModel getChecklistFilterItemViewModel(ChecklistFilterType type) {
        int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            return this.allFilterItem;
        }
        if (i == 2) {
            return this.incompleteFilterItem;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return this.completeFilterItem;
    }
}
