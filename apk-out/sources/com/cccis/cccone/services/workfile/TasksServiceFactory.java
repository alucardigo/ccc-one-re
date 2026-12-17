package com.cccis.cccone.services.workfile;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TasksService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/services/workfile/TasksServiceFactory;", "Lcom/cccis/cccone/services/workfile/ITasksServiceFactory;", "tasksRestApi", "Lcom/cccis/cccone/services/workfile/TasksRestApi;", "referenceDataService", "Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "<init>", "(Lcom/cccis/cccone/services/workfile/TasksRestApi;Lcom/cccis/cccone/services/referenceData/ReferenceDataService;Lcom/cccis/cccone/app/AppViewModel;)V", "create", "Lcom/cccis/cccone/services/workfile/ITasksService;", "workfileId", "", "selectedRepairFacility", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TasksServiceFactory implements ITasksServiceFactory {
    public static final int $stable = 8;
    private final AppViewModel appViewModel;
    private final ReferenceDataService referenceDataService;
    private final TasksRestApi tasksRestApi;

    @Inject
    public TasksServiceFactory(TasksRestApi tasksRestApi, ReferenceDataService referenceDataService, AppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(tasksRestApi, "tasksRestApi");
        Intrinsics.checkNotNullParameter(referenceDataService, "referenceDataService");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        this.tasksRestApi = tasksRestApi;
        this.referenceDataService = referenceDataService;
        this.appViewModel = appViewModel;
    }

    @Override // com.cccis.cccone.services.workfile.ITasksServiceFactory
    public ITasksService create(long workfileId, int selectedRepairFacility) {
        return new TasksService(workfileId, this.tasksRestApi, this.referenceDataService, selectedRepairFacility, this.appViewModel);
    }

    @Override // com.cccis.cccone.services.workfile.ITasksServiceFactory
    public ITasksService create(int selectedRepairFacility) {
        return new TasksService(0L, this.tasksRestApi, this.referenceDataService, selectedRepairFacility, this.appViewModel);
    }
}
