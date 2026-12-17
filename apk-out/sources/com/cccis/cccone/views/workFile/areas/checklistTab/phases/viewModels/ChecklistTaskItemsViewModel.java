package com.cccis.cccone.views.workFile.areas.checklistTab.phases.viewModels;

import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkerTask;
import com.cccis.cccone.views.workFile.areas.checklistTab.filter.ChecklistFilterAppliedEvent;
import com.cccis.cccone.views.workFile.areas.checklistTab.filter.ChecklistFilterChangedEvent;
import com.cccis.cccone.views.workFile.areas.checklistTab.filter.ChecklistFilterType;
import com.cccis.cccone.views.workFile.areas.tasks.viewModels.WorkfileTaskItemViewModel;
import com.cccis.cccone.views.workFile.areas.tasksTab.viewModels.WorkfileTasksTabViewModel;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.framework.core.android.tools.ITimeFormatProvider;
import com.cccis.framework.core.common.collections.CollectionExtensionsKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChecklistTaskItemsViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00010\u0004B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0007J\u0010\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020$H\u0016J\u001a\u0010%\u001a\u00020\u00122\u000e\u0010&\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001H\u0096\u0082\u0004J\b\u0010'\u001a\u00020\u001fH\u0016J\u0006\u0010*\u001a\u00020\u001fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000eX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u0012X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0016X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0016X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u001e\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u001cj\b\u0012\u0004\u0012\u00020\u0003`\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u0018¨\u0006+"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/phases/viewModels/ChecklistTaskItemsViewModel;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/phases/viewModels/ChecklistItemsViewModelBase;", "Lcom/cccis/cccone/domainobjects/WorkFile;", "Lcom/cccis/cccone/views/workFile/areas/tasks/viewModels/WorkfileTaskItemViewModel;", "", "viewModel", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "eventBus", "Lcom/squareup/otto/Bus;", "timeFormatProvider", "Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;", "<init>", "(Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;Lcom/squareup/otto/Bus;Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;)V", "name", "", "getName", "()Ljava/lang/String;", "sequence", "", "getSequence", "()I", "filteredItems", "", "getFilteredItems", "()Ljava/util/List;", FirebaseAnalytics.Param.ITEMS, "getItems", "taskModelsSorter", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "onSelectedFilterChanged", "", "event", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/filter/ChecklistFilterChangedEvent;", "applyFilter", "filterType", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/filter/ChecklistFilterType;", "compareTo", "other", "onDispose", "workfileTasks", "getWorkfileTasks", "refreshTasksList", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ChecklistTaskItemsViewModel extends ChecklistItemsViewModelBase<WorkFile, WorkfileTaskItemViewModel> implements Comparable<ChecklistItemsViewModelBase<?, ?>> {
    public static final int $stable = 8;
    private final Bus eventBus;
    private final List<WorkfileTaskItemViewModel> filteredItems;
    private final List<WorkfileTaskItemViewModel> items;
    private final String name;
    private final int sequence;
    private final Comparator<WorkfileTaskItemViewModel> taskModelsSorter;
    private final ITimeFormatProvider timeFormatProvider;
    private final WorkfileViewModel viewModel;

    /* JADX INFO: compiled from: ChecklistTaskItemsViewModel.kt */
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
    public ChecklistTaskItemsViewModel(WorkfileViewModel viewModel, Bus eventBus, ITimeFormatProvider timeFormatProvider) {
        super(viewModel.getWorkfile());
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(timeFormatProvider, "timeFormatProvider");
        this.viewModel = viewModel;
        this.eventBus = eventBus;
        this.timeFormatProvider = timeFormatProvider;
        this.name = "Tasks";
        this.sequence = -100;
        this.taskModelsSorter = new Comparator() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.phases.viewModels.ChecklistTaskItemsViewModel$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return WorkfileTasksTabViewModel.INSTANCE.getTasksComparator().compare(((WorkfileTaskItemViewModel) obj).requireWorkerTask(), ((WorkfileTaskItemViewModel) obj2).requireWorkerTask());
            }
        };
        this.items = getWorkfileTasks();
        this.filteredItems = new ArrayList(getItems());
        eventBus.register(this);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.phases.viewModels.ChecklistItemsViewModelBase
    public String getName() {
        return this.name;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.phases.viewModels.ChecklistItemsViewModelBase
    public int getSequence() {
        return this.sequence;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.phases.viewModels.ChecklistItemsViewModelBase
    public List<WorkfileTaskItemViewModel> getFilteredItems() {
        return this.filteredItems;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.phases.viewModels.ChecklistItemsViewModelBase
    public List<WorkfileTaskItemViewModel> getItems() {
        return this.items;
    }

    @Subscribe
    public final void onSelectedFilterChanged(ChecklistFilterChangedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        applyFilter(event.getFilterType());
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.phases.viewModels.ChecklistItemsViewModelBase
    public void applyFilter(ChecklistFilterType filterType) {
        Intrinsics.checkNotNullParameter(filterType, "filterType");
        getFilteredItems().clear();
        int i = WhenMappings.$EnumSwitchMapping$0[filterType.ordinal()];
        if (i == 1) {
            getFilteredItems().addAll(getItems());
        } else if (i == 2) {
            List<WorkfileTaskItemViewModel> filteredItems = getFilteredItems();
            List<WorkfileTaskItemViewModel> items = getItems();
            ArrayList arrayList = new ArrayList();
            for (Object obj : items) {
                if (!((WorkfileTaskItemViewModel) obj).getIsComplete()) {
                    arrayList.add(obj);
                }
            }
            filteredItems.addAll(arrayList);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            List<WorkfileTaskItemViewModel> filteredItems2 = getFilteredItems();
            List<WorkfileTaskItemViewModel> items2 = getItems();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : items2) {
                if (((WorkfileTaskItemViewModel) obj2).getIsComplete()) {
                    arrayList2.add(obj2);
                }
            }
            filteredItems2.addAll(arrayList2);
        }
        if (getFilteredItems().size() == 0) {
            getFilteredItems().add(new EmptyTaskItemViewModel());
        }
        this.eventBus.post(new ChecklistFilterAppliedEvent(filterType));
    }

    @Override // java.lang.Comparable
    public int compareTo(ChecklistItemsViewModelBase<?, ?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return Intrinsics.compare(getSequence(), other.getSequence());
    }

    @Override // com.cccis.framework.core.android.objectModel.BaseModel
    public void onDispose() {
        this.eventBus.unregister(this);
        super.onDispose();
    }

    private final List<WorkfileTaskItemViewModel> getWorkfileTasks() {
        List<WorkerTask> workerTasks = this.viewModel.getWorkfile().workerTasks;
        Intrinsics.checkNotNullExpressionValue(workerTasks, "workerTasks");
        ArrayList arrayList = new ArrayList();
        for (Object obj : workerTasks) {
            if (!((WorkerTask) obj).getType().isMilestone()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(new WorkfileTaskItemViewModel((WorkerTask) it.next(), this.timeFormatProvider));
        }
        return CollectionExtensionsKt.sortedWithMutable(arrayList3, this.taskModelsSorter);
    }

    public final void refreshTasksList() {
        getItems().clear();
        getItems().addAll(getWorkfileTasks());
    }
}
