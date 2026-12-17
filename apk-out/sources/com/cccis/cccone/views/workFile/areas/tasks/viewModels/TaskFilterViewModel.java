package com.cccis.cccone.views.workFile.areas.tasks.viewModels;

import com.cccis.cccone.views.workFile.areas.checklistTab.filter.ChecklistFilterItemModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.filter.ChecklistFilterModel;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: TaskFilterViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tasks/viewModels/TaskFilterViewModel;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/filter/ChecklistFilterModel;", "<init>", "()V", FirebaseAnalytics.Param.ITEMS, "", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/filter/ChecklistFilterItemModel;", "getItems", "()Ljava/util/List;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TaskFilterViewModel extends ChecklistFilterModel {
    public static final int $stable = 8;
    private final List<ChecklistFilterItemModel> items = CollectionsKt.listOf((Object[]) new ChecklistFilterItemModel[]{getAllFilterItem(), getIncompleteFilterItem(), getCompleteFilterItem()});

    @Inject
    public TaskFilterViewModel() {
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.filter.ChecklistFilterModel
    public List<ChecklistFilterItemModel> getItems() {
        return this.items;
    }
}
