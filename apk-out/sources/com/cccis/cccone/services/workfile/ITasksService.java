package com.cccis.cccone.services.workfile;

import com.cccis.cccone.p002domainobjects.WorkerHeader;
import com.cccis.cccone.p002domainobjects.WorkerTask;
import com.cccis.cccone.p002domainobjects.WorkerTaskType;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: TasksService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u000e\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH¦@¢\u0006\u0002\u0010\u0010R\u0018\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0015¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/workfile/ITasksService;", "", "createTaskAsync", "Lcom/cccis/cccone/services/workfile/TasksResult;", "task", "Lcom/cccis/cccone/domainobjects/WorkerTask;", "(Lcom/cccis/cccone/domainobjects/WorkerTask;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTaskAsync", "canEditTask", "", "getOpenTasksAsync", "Lcom/cccis/cccone/services/workfile/OpenTasksResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTaskAsync", "taskId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "workerHeaders", "", "Lcom/cccis/cccone/domainobjects/WorkerHeader;", "getWorkerHeaders", "()Ljava/util/List;", "taskTypes", "Lcom/cccis/cccone/domainobjects/WorkerTaskType;", "getTaskTypes", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ITasksService {
    boolean canEditTask(WorkerTask task);

    Object createTaskAsync(WorkerTask workerTask, Continuation<? super TasksResult> continuation);

    Object getOpenTasksAsync(Continuation<? super OpenTasksResult> continuation);

    Object getTaskAsync(long j, Continuation<? super WorkerTask> continuation);

    List<WorkerTaskType> getTaskTypes();

    List<WorkerHeader> getWorkerHeaders();

    Object updateTaskAsync(WorkerTask workerTask, Continuation<? super TasksResult> continuation);
}
