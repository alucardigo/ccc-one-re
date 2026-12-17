package com.cccis.cccone.services.workfile;

import com.cccis.cccone.p002domainobjects.WorkerTask;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

/* JADX INFO: compiled from: TasksRestApi.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\tJ2\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u000b2\b\b\u0001\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\f\u001a\u00020\bH§@¢\u0006\u0002\u0010\rJ(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\bH§@¢\u0006\u0002\u0010\u000fJ\u001a\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00110\u0003H§@¢\u0006\u0002\u0010\u0012J\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\f\u001a\u00020\bH§@¢\u0006\u0002\u0010\u0014¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/workfile/TasksRestApi;", "", "createTaskAsync", "Lcom/cccis/framework/core/common/objectmodel/ApiResult;", "Lcom/cccis/cccone/domainobjects/WorkerTask;", "request", "Lcom/cccis/cccone/services/workfile/CreateTaskRequest;", "workfileId", "", "(Lcom/cccis/cccone/services/workfile/CreateTaskRequest;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTaskAsync", "Lcom/cccis/cccone/services/workfile/UpdateTaskRequest;", "taskId", "(Lcom/cccis/cccone/services/workfile/UpdateTaskRequest;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTaskWithoutWorkFileAsync", "(Lcom/cccis/cccone/services/workfile/UpdateTaskRequest;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOpenTasksAsync", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTaskAsync", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TasksRestApi {
    @POST("api/rfmobile/workfiles/{workfileId}/tasks")
    Object createTaskAsync(@Body CreateTaskRequest createTaskRequest, @Path("workfileId") long j, Continuation<? super ApiResult<WorkerTask>> continuation);

    @GET("api/rfmobile/tasks")
    Object getOpenTasksAsync(Continuation<? super ApiResult<List<WorkerTask>>> continuation);

    @GET("api/rfmobile/tasks/{taskId}")
    Object getTaskAsync(@Path("taskId") long j, Continuation<? super ApiResult<WorkerTask>> continuation);

    @PUT("api/rfmobile/workfiles/{workfileId}/tasks/{taskId}")
    Object updateTaskAsync(@Body UpdateTaskRequest updateTaskRequest, @Path("workfileId") long j, @Path("taskId") long j2, Continuation<? super ApiResult<WorkerTask>> continuation);

    @PUT("api/rfmobile/tasks/{taskId}")
    Object updateTaskWithoutWorkFileAsync(@Body UpdateTaskRequest updateTaskRequest, @Path("taskId") long j, Continuation<? super ApiResult<WorkerTask>> continuation);
}
