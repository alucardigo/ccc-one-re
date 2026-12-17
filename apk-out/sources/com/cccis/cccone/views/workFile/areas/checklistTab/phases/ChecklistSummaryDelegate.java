package com.cccis.cccone.views.workFile.areas.checklistTab.phases;

import com.cccis.cccone.p002domainobjects.WorkerTask;
import com.cccis.cccone.views.workFile.WorkfileMenuViewController;
import com.cccis.cccone.views.workFile.areas.checklistTab.ChecklistMenuItemFactory;
import kotlin.Metadata;

/* JADX INFO: compiled from: ChecklistSummaryViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/phases/ChecklistSummaryDelegate;", "", "editTask", "", "task", "Lcom/cccis/cccone/domainobjects/WorkerTask;", "menuController", "Lcom/cccis/cccone/views/workFile/WorkfileMenuViewController;", "getMenuController", "()Lcom/cccis/cccone/views/workFile/WorkfileMenuViewController;", "menuItemsFactory", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/ChecklistMenuItemFactory;", "getMenuItemsFactory", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/ChecklistMenuItemFactory;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ChecklistSummaryDelegate {
    void editTask(WorkerTask task);

    WorkfileMenuViewController getMenuController();

    ChecklistMenuItemFactory getMenuItemsFactory();
}
