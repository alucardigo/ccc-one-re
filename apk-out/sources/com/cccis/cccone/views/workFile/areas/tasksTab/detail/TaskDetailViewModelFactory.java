package com.cccis.cccone.views.workFile.areas.tasksTab.detail;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.cccis.cccone.p002domainobjects.WorkerTask;
import com.cccis.cccone.services.workfile.ITasksService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: WorkfileTaskDetailViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000e\u001a\u0002H\u000f\"\b\b\u0000\u0010\u000f*\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u0012H\u0016¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskDetailViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "taskService", "Lcom/cccis/cccone/services/workfile/ITasksService;", "savedTask", "Lcom/cccis/cccone/domainobjects/WorkerTask;", "taskEditMode", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskEditMode;", "isUserTech", "", "serviceWriterId", "", "<init>", "(Lcom/cccis/cccone/services/workfile/ITasksService;Lcom/cccis/cccone/domainobjects/WorkerTask;Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskEditMode;ZI)V", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TaskDetailViewModelFactory implements ViewModelProvider.Factory {
    public static final int $stable = 8;
    private final boolean isUserTech;
    private final WorkerTask savedTask;
    private final int serviceWriterId;
    private final TaskEditMode taskEditMode;
    private final ITasksService taskService;

    public TaskDetailViewModelFactory(ITasksService taskService, WorkerTask workerTask, TaskEditMode taskEditMode, boolean z, int i) {
        Intrinsics.checkNotNullParameter(taskService, "taskService");
        Intrinsics.checkNotNullParameter(taskEditMode, "taskEditMode");
        this.taskService = taskService;
        this.savedTask = workerTask;
        this.taskEditMode = taskEditMode;
        this.isUserTech = z;
        this.serviceWriterId = i;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ <T extends ViewModel> T create(Class<T> cls, CreationExtras creationExtras) {
        return (T) super.create(cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ <T extends ViewModel> T create(KClass<T> kClass, CreationExtras creationExtras) {
        return (T) super.create(kClass, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new WorkfileTaskDetailViewModel(this.taskService, this.savedTask, this.taskEditMode, this.isUserTech, this.serviceWriterId);
    }
}
