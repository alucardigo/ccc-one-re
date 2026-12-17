package com.cccis.cccone.views.workFile.areas.tasksTab.detail;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.cccis.cccone.R;
import com.cccis.cccone.app.BaseRFActivity;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.app.ui.dataBinding.TextViewsBindingAdaptersKt;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.p002domainobjects.WorkerHeader;
import com.cccis.cccone.p002domainobjects.WorkerTask;
import com.cccis.cccone.p002domainobjects.WorkerTaskType;
import com.cccis.cccone.services.workfile.ITasksService;
import com.cccis.cccone.services.workfile.ITasksServiceFactory;
import com.cccis.cccone.services.workfile.TasksError;
import com.cccis.cccone.services.workfile.TasksResult;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerAdapter;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerItem;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerListener;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerView;
import com.cccis.framework.core.android.net.DeviceOfflineException;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.objectModel.IDisposable;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.serialization.JsonSerializer;
import com.cccis.framework.ui.widget.bottomSheet.CCCBottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: WorkfileTaskDetailActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000ñ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002*\u0001I\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010K\u001a\u00020LH\u0002J\u0012\u0010M\u001a\u00020L2\b\u0010N\u001a\u0004\u0018\u00010OH\u0014J\u000e\u0010P\u001a\u00020L2\u0006\u0010Q\u001a\u00020RJ\"\u0010S\u001a\u00020L2\u0006\u0010T\u001a\u0002062\b\u0010U\u001a\u0004\u0018\u0001082\u0006\u0010V\u001a\u000204H\u0002J\u0016\u0010W\u001a\u00020L2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020Z0YH\u0002J\u001c\u0010[\u001a\b\u0012\u0004\u0012\u00020\\0Y2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020Z0YH\u0002J0\u0010^\u001a\u00020L2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020`0Y2\b\u0010a\u001a\u0004\u0018\u00010A2\u0006\u0010b\u001a\u0002042\u0006\u0010c\u001a\u00020RH\u0002J$\u0010d\u001a\b\u0012\u0004\u0012\u00020\\0Y2\f\u0010e\u001a\b\u0012\u0004\u0012\u00020`0Y2\u0006\u0010f\u001a\u00020RH\u0002J\u001c\u0010g\u001a\b\u0012\u0004\u0012\u00020\\0Y2\f\u0010e\u001a\b\u0012\u0004\u0012\u00020`0YH\u0002J\b\u0010h\u001a\u00020LH\u0016J\b\u0010i\u001a\u00020LH\u0016J\u0010\u0010j\u001a\u00020L2\u0006\u0010k\u001a\u00020\\H\u0016J\u0010\u0010l\u001a\u00020L2\u0006\u0010m\u001a\u00020ZH\u0016J\u0010\u0010n\u001a\u00020L2\u0006\u0010o\u001a\u00020`H\u0016J\b\u0010p\u001a\u00020LH\u0016J\u0010\u0010q\u001a\u00020L2\u0006\u0010r\u001a\u00020OH\u0014J\u0010\u0010s\u001a\u00020L2\u0006\u0010N\u001a\u00020OH\u0014J\u0012\u0010t\u001a\u0004\u0018\u00010A2\u0006\u0010N\u001a\u00020OH\u0002J\u0012\u0010u\u001a\u0004\u0018\u00010A2\u0006\u0010N\u001a\u00020OH\u0002J\b\u0010v\u001a\u00020LH\u0002J\b\u0010w\u001a\u00020LH\u0002J\u000e\u0010x\u001a\u00020L2\u0006\u0010y\u001a\u00020zJ\u0010\u0010{\u001a\u00020L2\u0006\u0010y\u001a\u00020zH\u0002J\b\u0010|\u001a\u00020LH\u0002J\b\u0010}\u001a\u00020LH\u0002J\u0019\u0010~\u001a\u00020\u007f2\b\u0010\u0080\u0001\u001a\u00030\u0081\u0001H\u0086@¢\u0006\u0003\u0010\u0082\u0001JE\u0010~\u001a\u00020\u007f2\u0007\u0010\u0083\u0001\u001a\u0002082\b\u0010\u0084\u0001\u001a\u00030\u0085\u00012!\u0010\u0086\u0001\u001a\u001c\b\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0089\u00010\u0088\u0001\u0012\u0007\u0012\u0005\u0018\u00010\u008a\u00010\u0087\u0001H\u0082@¢\u0006\u0003\u0010\u008b\u0001J\u0013\u0010\u008c\u0001\u001a\u00020L2\b\u0010\u008d\u0001\u001a\u00030\u008e\u0001H\u0002J\t\u0010\u008f\u0001\u001a\u00020LH\u0014R\u001e\u0010\u0007\u001a\u00020\b8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010!\u001a\u00020\"X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020(X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u000e\u0010-\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000201X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u00107\u001a\u0004\u0018\u000108X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001c\u0010=\u001a\u0004\u0018\u000108X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010:\"\u0004\b?\u0010<R\u001c\u0010@\u001a\u0004\u0018\u00010AX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u000e\u0010F\u001a\u00020GX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010H\u001a\u00020IX\u0082\u0004¢\u0006\u0004\n\u0002\u0010J¨\u0006\u0090\u0001"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/WorkfileTaskDetailActivity;", "Lcom/cccis/cccone/app/BaseRFActivity;", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskDetailActionsListener;", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerListener;", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "()V", "taskServiceFactory", "Lcom/cccis/cccone/services/workfile/ITasksServiceFactory;", "getTaskServiceFactory$androidApp", "()Lcom/cccis/cccone/services/workfile/ITasksServiceFactory;", "setTaskServiceFactory$androidApp", "(Lcom/cccis/cccone/services/workfile/ITasksServiceFactory;)V", "analytics", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "getAnalytics", "()Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "setAnalytics", "(Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", "networkService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "getNetworkService", "()Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "setNetworkService", "(Lcom/cccis/framework/core/android/net/NetworkConnectivityService;)V", "preferences", "Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "getPreferences", "()Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "setPreferences", "(Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;)V", "vmFactory", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskDetailViewModelFactory;", "fragment", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/WorkfileTaskDetailFragment;", "getFragment", "()Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/WorkfileTaskDetailFragment;", "setFragment", "(Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/WorkfileTaskDetailFragment;)V", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/WorkfileTaskDetailViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/WorkfileTaskDetailViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/WorkfileTaskDetailViewModel;)V", "taskDialog", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "assignDialog", "taskDialogList", "Landroidx/recyclerview/widget/RecyclerView;", "assignDialogList", "backPressed", "", "relatedWorkfileId", "", "originText", "", "getOriginText", "()Ljava/lang/String;", "setOriginText", "(Ljava/lang/String;)V", "taskEditLabel", "getTaskEditLabel", "setTaskEditLabel", "originalTask", "Lcom/cccis/cccone/domainobjects/WorkerTask;", "getOriginalTask", "()Lcom/cccis/cccone/domainobjects/WorkerTask;", "setOriginalTask", "(Lcom/cccis/cccone/domainobjects/WorkerTask;)V", "workFileClickHandler", "Landroid/view/View$OnClickListener;", "backPressedCallback", "com/cccis/cccone/views/workFile/areas/tasksTab/detail/WorkfileTaskDetailActivity$backPressedCallback$1", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/WorkfileTaskDetailActivity$backPressedCallback$1;", "proceedWithDefaultBack", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "configToolBarTitle", "titleRes", "", "configToolBarWorkFileNumber", "workFileId", "roJob", "isFromHome", "initTaskBottomSheet", "taskTypes", "", "Lcom/cccis/cccone/domainobjects/WorkerTaskType;", "taskTypeItems", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerItem;", "types", "initAssignBottomSheet", "workerHeaders", "Lcom/cccis/cccone/domainobjects/WorkerHeader;", "task", "isUserTech", "serviceWriterId", "createTechWorkerHeaderItems", "headers", "swID", "createDefaultWorkerHeaderItems", "onTaskTypeClick", "onAssignToClick", "bottomSheetPickerItemSelected", "item", "dismissTaskType", "selectedTaskType", "dismissAssignTo", "selectedWorker", "finishAfterTransition", "onSaveInstanceState", "outState", "onRestoreInstanceState", "restoreNewTaskFromSaveState", "restoreTaskFromSaveState", "modeNewBackPressed", "modeEditBackPressed", "endActivityWithTaskResult", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskDetailResultData;", "updateTaskActivityResult", "showDiscardEditsDialog", "showDiscardOfflineEditsDialog", "saveTask", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskSaveResultOrError;", "params", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskSaveParameters;", "(Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskSaveParameters;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadingMessage", "mode", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskEditMode;", "action", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/cccis/cccone/services/workfile/TasksResult;", "", "(Ljava/lang/String;Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskEditMode;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleTasksError", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "onDestroy", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileTaskDetailActivity extends BaseRFActivity implements TaskDetailActionsListener, BottomSheetPickerListener, CoroutineScope {
    public static final int $stable = 8;

    @Inject
    public IAnalyticsService analytics;
    private BottomSheetDialog assignDialog;
    private RecyclerView assignDialogList;
    private boolean backPressed;
    public WorkfileTaskDetailFragment fragment;

    @Inject
    public NetworkConnectivityService networkService;
    private String originText;
    private WorkerTask originalTask;

    @Inject
    public IRFSharedPreferences preferences;
    private long relatedWorkfileId;
    private BottomSheetDialog taskDialog;
    private RecyclerView taskDialogList;
    private String taskEditLabel;

    @Inject
    public ITasksServiceFactory taskServiceFactory;
    public WorkfileTaskDetailViewModel viewModel;
    private TaskDetailViewModelFactory vmFactory;
    private final View.OnClickListener workFileClickHandler = new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailActivity$$ExternalSyntheticLambda0
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            WorkfileTaskDetailActivity.workFileClickHandler$lambda$0(this.f$0, view);
        }
    };
    private final WorkfileTaskDetailActivity$backPressedCallback$1 backPressedCallback = new WorkfileTaskDetailActivity$backPressedCallback$1(this);

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailActivity$saveTask$2, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileTaskDetailActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailActivity", f = "WorkfileTaskDetailActivity.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {456}, m = "saveTask", n = {"loadingMessage", "mode", "action", "$this$letUsing$iv", "disposable$iv$iv", "loadingVC", "$i$f$letUsing", "$i$f$using", "$i$a$-letUsing-WorkfileTaskDetailActivity$saveTask$3"}, nl = {458}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2"}, v = 2)
    static final class AnonymousClass2 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileTaskDetailActivity.this.saveTask(null, null, null, this);
        }
    }

    public final ITasksServiceFactory getTaskServiceFactory$androidApp() {
        ITasksServiceFactory iTasksServiceFactory = this.taskServiceFactory;
        if (iTasksServiceFactory != null) {
            return iTasksServiceFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("taskServiceFactory");
        return null;
    }

    public final void setTaskServiceFactory$androidApp(ITasksServiceFactory iTasksServiceFactory) {
        Intrinsics.checkNotNullParameter(iTasksServiceFactory, "<set-?>");
        this.taskServiceFactory = iTasksServiceFactory;
    }

    public final IAnalyticsService getAnalytics() {
        IAnalyticsService iAnalyticsService = this.analytics;
        if (iAnalyticsService != null) {
            return iAnalyticsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analytics");
        return null;
    }

    public final void setAnalytics(IAnalyticsService iAnalyticsService) {
        Intrinsics.checkNotNullParameter(iAnalyticsService, "<set-?>");
        this.analytics = iAnalyticsService;
    }

    public final NetworkConnectivityService getNetworkService() {
        NetworkConnectivityService networkConnectivityService = this.networkService;
        if (networkConnectivityService != null) {
            return networkConnectivityService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("networkService");
        return null;
    }

    public final void setNetworkService(NetworkConnectivityService networkConnectivityService) {
        Intrinsics.checkNotNullParameter(networkConnectivityService, "<set-?>");
        this.networkService = networkConnectivityService;
    }

    public final IRFSharedPreferences getPreferences() {
        IRFSharedPreferences iRFSharedPreferences = this.preferences;
        if (iRFSharedPreferences != null) {
            return iRFSharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("preferences");
        return null;
    }

    public final void setPreferences(IRFSharedPreferences iRFSharedPreferences) {
        Intrinsics.checkNotNullParameter(iRFSharedPreferences, "<set-?>");
        this.preferences = iRFSharedPreferences;
    }

    public final WorkfileTaskDetailFragment getFragment() {
        WorkfileTaskDetailFragment workfileTaskDetailFragment = this.fragment;
        if (workfileTaskDetailFragment != null) {
            return workfileTaskDetailFragment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fragment");
        return null;
    }

    public final void setFragment(WorkfileTaskDetailFragment workfileTaskDetailFragment) {
        Intrinsics.checkNotNullParameter(workfileTaskDetailFragment, "<set-?>");
        this.fragment = workfileTaskDetailFragment;
    }

    public final WorkfileTaskDetailViewModel getViewModel() {
        WorkfileTaskDetailViewModel workfileTaskDetailViewModel = this.viewModel;
        if (workfileTaskDetailViewModel != null) {
            return workfileTaskDetailViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(WorkfileTaskDetailViewModel workfileTaskDetailViewModel) {
        Intrinsics.checkNotNullParameter(workfileTaskDetailViewModel, "<set-?>");
        this.viewModel = workfileTaskDetailViewModel;
    }

    public final String getOriginText() {
        return this.originText;
    }

    public final void setOriginText(String str) {
        this.originText = str;
    }

    public final String getTaskEditLabel() {
        return this.taskEditLabel;
    }

    public final void setTaskEditLabel(String str) {
        this.taskEditLabel = str;
    }

    public final WorkerTask getOriginalTask() {
        return this.originalTask;
    }

    public final void setOriginalTask(WorkerTask workerTask) {
        this.originalTask = workerTask;
    }

    static final void workFileClickHandler$lambda$0(WorkfileTaskDetailActivity workfileTaskDetailActivity, View view) {
        if (!workfileTaskDetailActivity.getNetworkService().isDeviceOnline()) {
            workfileTaskDetailActivity.getAppDialog().displayError(new DeviceOfflineException(), "");
        } else {
            workfileTaskDetailActivity.getPreferences().storeWorkfileIdForLaunch(workfileTaskDetailActivity.relatedWorkfileId);
            workfileTaskDetailActivity.backPressedCallback.handleOnBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void proceedWithDefaultBack() {
        this.backPressedCallback.setEnabled(false);
        getOnBackPressedDispatcher().onBackPressed();
        this.backPressedCallback.setEnabled(true);
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getOnBackPressedDispatcher().addCallback(this, this.backPressedCallback);
        setContentView(R.layout.activity_comment_box);
        EdgeToEdgeUtil.configureSystemBarsColor$default(EdgeToEdgeUtil.INSTANCE, this, android.R.color.white, false, 4, null);
        Intent intent = getIntent();
        Intrinsics.checkNotNull(intent);
        WorkerTaskDto workerTaskDto = (WorkerTaskDto) intent.getParcelableExtra(WorkfileTaskDetailActivityKt.TASK_PARAM_KEY);
        TaskDetailViewModelFactory taskDetailViewModelFactory = null;
        WorkerTask domainObject = workerTaskDto != null ? WorkerTaskDtoKt.toDomainObject(workerTaskDto) : null;
        this.originalTask = domainObject != null ? WorkerTask.copy$default(domainObject, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null) : null;
        Parcelable parcelableExtra = intent.getParcelableExtra(WorkfileTaskDetailActivityKt.TASK_EDIT_MODE_KEY);
        if (parcelableExtra != null) {
            TaskEditMode taskEditMode = (TaskEditMode) parcelableExtra;
            boolean booleanExtra = intent.getBooleanExtra(WorkfileTaskDetailActivityKt.TASK_ORIGIN_HOME, false);
            this.relatedWorkfileId = intent.getLongExtra(WorkfileTaskDetailActivityKt.TASK_WORKFILE_ID_KEY, 0L);
            configToolBarWorkFileNumber(this.relatedWorkfileId, intent.getStringExtra(WorkfileTaskDetailActivityKt.TASK_JOB_NUMBER_KEY), booleanExtra);
            this.taskEditLabel = booleanExtra ? "My Tasks" : "Workfile";
            int intExtra = intent.getIntExtra(WorkfileTaskDetailActivityKt.TASK_SELECTED_RF_KEY, 0);
            boolean booleanExtra2 = intent.getBooleanExtra(WorkfileTaskDetailActivityKt.TASK_IS_USER_TECH_KEY, false);
            Integer num = (Integer) intent.getSerializableExtra(WorkfileTaskDetailActivityKt.TASK_SERVICE_WRITER_ID_KEY);
            int iIntValue = num != null ? num.intValue() : 0;
            this.originText = intent.getStringExtra(WorkfileTaskDetailActivityKt.TASK_CREATE_ORIGIN_KEY);
            ITasksService iTasksServiceCreate = getTaskServiceFactory$androidApp().create(this.relatedWorkfileId, intExtra);
            WorkerTask workerTask = domainObject;
            this.vmFactory = new TaskDetailViewModelFactory(iTasksServiceCreate, workerTask, taskEditMode, booleanExtra2, iIntValue);
            WorkfileTaskDetailActivity workfileTaskDetailActivity = this;
            TaskDetailViewModelFactory taskDetailViewModelFactory2 = this.vmFactory;
            if (taskDetailViewModelFactory2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vmFactory");
            } else {
                taskDetailViewModelFactory = taskDetailViewModelFactory2;
            }
            setViewModel((WorkfileTaskDetailViewModel) new ViewModelProvider(workfileTaskDetailActivity, taskDetailViewModelFactory).get(WorkfileTaskDetailViewModel.class));
            initTaskBottomSheet(iTasksServiceCreate.getTaskTypes());
            initAssignBottomSheet(iTasksServiceCreate.getWorkerHeaders(), workerTask, getViewModel().getIsUserTech(), getViewModel().getServiceWriterId());
            if (taskEditMode != TaskEditMode.New) {
                overridePendingTransition(com.cccis.framework.ui.R.anim.slide_in_right, com.cccis.framework.ui.R.anim.hold);
            } else {
                overridePendingTransition(com.cccis.framework.ui.R.anim.slide_in_bottom, com.cccis.framework.ui.R.anim.hold);
            }
            setFragment(WorkfileTaskDetailFragment.INSTANCE.newInstance());
            getSupportFragmentManager().beginTransaction().replace(R.id.container, getFragment()).commitNow();
            inject(getFragment(), getDaggerComponent());
            inject(getViewModel(), getDaggerComponent());
            return;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    public final void configToolBarTitle(int titleRes) {
        Toolbar toolbar = getToolbar();
        if (toolbar == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        ((TextView) toolbar.findViewById(R.id.tb_title)).setText(titleRes);
    }

    private final void configToolBarWorkFileNumber(long workFileId, String roJob, boolean isFromHome) {
        Toolbar toolbar = getToolbar();
        if (toolbar == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        TextView textView = (TextView) toolbar.findViewById(R.id.tb_wf_number);
        if (workFileId == 0) {
            textView.setText(R.string.no_workfile);
            Intrinsics.checkNotNull(textView);
            TextViewsBindingAdaptersKt.setTextColorRes(textView, Integer.valueOf(R.color.grey62));
        } else {
            String str = roJob;
            if (str == null || str.length() == 0) {
                textView.setText(R.string.title_activity_work_file);
                textView.getPaint().setUnderlineText(true);
            } else {
                textView.setText(str);
                textView.getPaint().setUnderlineText(true);
            }
        }
        textView.setVisibility(isFromHome ? 0 : 8);
        textView.setOnClickListener(workFileId == 0 ? null : this.workFileClickHandler);
    }

    private final void initTaskBottomSheet(List<WorkerTaskType> taskTypes) {
        WorkfileTaskDetailActivity workfileTaskDetailActivity = this;
        BottomSheetPickerView bottomSheetPickerViewInitBottomSheetPickerAdapter = new BottomSheetPickerView(workfileTaskDetailActivity, R.string.task_type).initBottomSheetPickerAdapter(new BottomSheetPickerAdapter(taskTypeItems(taskTypes), this, 0, false, 12, null));
        this.taskDialogList = bottomSheetPickerViewInitBottomSheetPickerAdapter.getRecyclerView();
        this.taskDialog = new CCCBottomSheetDialog(workfileTaskDetailActivity, R.style.BottomSheetDialogTheme).initContentView(bottomSheetPickerViewInitBottomSheetPickerAdapter);
    }

    private final List<BottomSheetPickerItem> taskTypeItems(List<WorkerTaskType> types) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : types) {
            WorkerTaskType workerTaskType = (WorkerTaskType) obj;
            if (workerTaskType.isActive() && !workerTaskType.isMilestone()) {
                arrayList.add(obj);
            }
        }
        ArrayList<WorkerTaskType> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (WorkerTaskType workerTaskType2 : arrayList2) {
            Long id = workerTaskType2.getId();
            Intrinsics.checkNotNull(id);
            long jLongValue = id.longValue();
            String name = workerTaskType2.getName();
            Intrinsics.checkNotNull(name);
            arrayList3.add(new BottomSheetPickerItem(jLongValue, name, workerTaskType2));
        }
        return CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailActivity$taskTypeItems$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                String lowerCase = ((BottomSheetPickerItem) t).getDisplay().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String lowerCase2 = ((BottomSheetPickerItem) t2).getDisplay().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return ComparisonsKt.compareValues(lowerCase, lowerCase2);
            }
        });
    }

    private final void initAssignBottomSheet(List<WorkerHeader> workerHeaders, WorkerTask task, boolean isUserTech, int serviceWriterId) {
        List<BottomSheetPickerItem> listCreateDefaultWorkerHeaderItems;
        int i;
        if (isUserTech) {
            listCreateDefaultWorkerHeaderItems = createTechWorkerHeaderItems(workerHeaders, serviceWriterId);
        } else {
            listCreateDefaultWorkerHeaderItems = createDefaultWorkerHeaderItems(workerHeaders);
        }
        List<BottomSheetPickerItem> list = listCreateDefaultWorkerHeaderItems;
        if (task != null) {
            Iterator<BottomSheetPickerItem> it = list.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().getDisplay(), task.getAssignedToWorkerName())) {
                    i = i2;
                } else {
                    i2++;
                }
            }
            i = -1;
        } else {
            i = -1;
        }
        WorkfileTaskDetailActivity workfileTaskDetailActivity = this;
        BottomSheetPickerView bottomSheetPickerViewInitBottomSheetPickerAdapter = new BottomSheetPickerView(workfileTaskDetailActivity, R.string.assigned_to).initBottomSheetPickerAdapter(new BottomSheetPickerAdapter(list, this, i, false, 8, null));
        this.assignDialogList = bottomSheetPickerViewInitBottomSheetPickerAdapter.getRecyclerView();
        this.assignDialog = new CCCBottomSheetDialog(workfileTaskDetailActivity, R.style.BottomSheetDialogTheme).initContentView(bottomSheetPickerViewInitBottomSheetPickerAdapter);
    }

    private final List<BottomSheetPickerItem> createTechWorkerHeaderItems(List<WorkerHeader> headers, int swID) {
        List mutableList = CollectionsKt.toMutableList((Collection) headers);
        Iterator it = mutableList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (((WorkerHeader) it.next()).getWorkerID().intValue() == swID) {
                break;
            }
            i++;
        }
        WorkerHeader workerHeader = i != -1 ? (WorkerHeader) mutableList.remove(i) : null;
        if (mutableList.size() > 1) {
            CollectionsKt.sortWith(mutableList, new Comparator() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailActivity$createTechWorkerHeaderItems$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    String lowerCase = ((WorkerHeader) t).getDisplayName().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String lowerCase2 = ((WorkerHeader) t2).getDisplayName().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    return ComparisonsKt.compareValues(lowerCase, lowerCase2);
                }
            });
        }
        ArrayList arrayList = new ArrayList();
        if (workerHeader != null) {
            arrayList.add(new WorkerHeader(-100, "ASSIGNED ESTIMATOR"));
            arrayList.add(workerHeader);
            arrayList.add(new WorkerHeader(-100, "OTHER EMPLOYEES"));
        }
        arrayList.addAll(mutableList);
        ArrayList<WorkerHeader> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (WorkerHeader workerHeader2 : arrayList2) {
            arrayList3.add(new BottomSheetPickerItem(workerHeader2.getWorkerID().intValue(), workerHeader2.getDisplayName(), workerHeader2));
        }
        return arrayList3;
    }

    private final List<BottomSheetPickerItem> createDefaultWorkerHeaderItems(List<WorkerHeader> headers) {
        List<WorkerHeader> list = headers;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (WorkerHeader workerHeader : list) {
            arrayList.add(new BottomSheetPickerItem(workerHeader.getWorkerID().intValue(), workerHeader.getDisplayName(), workerHeader));
        }
        return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailActivity$createDefaultWorkerHeaderItems$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                String lowerCase = ((BottomSheetPickerItem) t).getDisplay().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String lowerCase2 = ((BottomSheetPickerItem) t2).getDisplay().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return ComparisonsKt.compareValues(lowerCase, lowerCase2);
            }
        });
    }

    @Override // com.cccis.cccone.views.workFile.areas.tasksTab.detail.TaskDetailActionsListener
    public void onTaskTypeClick() {
        RecyclerView recyclerView = this.taskDialogList;
        BottomSheetDialog bottomSheetDialog = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("taskDialogList");
            recyclerView = null;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        BottomSheetPickerAdapter bottomSheetPickerAdapter = adapter instanceof BottomSheetPickerAdapter ? (BottomSheetPickerAdapter) adapter : null;
        if (bottomSheetPickerAdapter != null) {
            int selectedPosition = bottomSheetPickerAdapter.getSelectedPosition();
            RecyclerView recyclerView2 = this.taskDialogList;
            if (selectedPosition <= 0) {
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("taskDialogList");
                    recyclerView2 = null;
                }
                recyclerView2.scrollToPosition(0);
            } else {
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("taskDialogList");
                    recyclerView2 = null;
                }
                recyclerView2.scrollToPosition(selectedPosition);
            }
            BottomSheetDialog bottomSheetDialog2 = this.taskDialog;
            if (bottomSheetDialog2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("taskDialog");
            } else {
                bottomSheetDialog = bottomSheetDialog2;
            }
            bottomSheetDialog.show();
        }
        getFragment().clearTaskTypeError();
    }

    @Override // com.cccis.cccone.views.workFile.areas.tasksTab.detail.TaskDetailActionsListener
    public void onAssignToClick() {
        RecyclerView recyclerView = this.assignDialogList;
        BottomSheetDialog bottomSheetDialog = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("assignDialogList");
            recyclerView = null;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        BottomSheetPickerAdapter bottomSheetPickerAdapter = adapter instanceof BottomSheetPickerAdapter ? (BottomSheetPickerAdapter) adapter : null;
        if (bottomSheetPickerAdapter != null) {
            int selectedPosition = bottomSheetPickerAdapter.getSelectedPosition();
            RecyclerView recyclerView2 = this.assignDialogList;
            if (selectedPosition <= 0) {
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("assignDialogList");
                    recyclerView2 = null;
                }
                recyclerView2.scrollToPosition(0);
            } else {
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("assignDialogList");
                    recyclerView2 = null;
                }
                recyclerView2.scrollToPosition(selectedPosition);
            }
            BottomSheetDialog bottomSheetDialog2 = this.assignDialog;
            if (bottomSheetDialog2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("assignDialog");
            } else {
                bottomSheetDialog = bottomSheetDialog2;
            }
            bottomSheetDialog.show();
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerListener
    public void bottomSheetPickerItemSelected(BottomSheetPickerItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Object item2 = item.getItem();
        if (item2 instanceof WorkerTaskType) {
            dismissTaskType((WorkerTaskType) item.getItem());
        } else if (item2 instanceof WorkerHeader) {
            dismissAssignTo((WorkerHeader) item.getItem());
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.tasksTab.detail.TaskDetailActionsListener
    public void dismissTaskType(WorkerTaskType selectedTaskType) {
        Intrinsics.checkNotNullParameter(selectedTaskType, "selectedTaskType");
        getViewModel().getTaskTypeObservable().setValue(selectedTaskType);
        BottomSheetDialog bottomSheetDialog = this.taskDialog;
        if (bottomSheetDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("taskDialog");
            bottomSheetDialog = null;
        }
        bottomSheetDialog.dismiss();
    }

    @Override // com.cccis.cccone.views.workFile.areas.tasksTab.detail.TaskDetailActionsListener
    public void dismissAssignTo(WorkerHeader selectedWorker) {
        Intrinsics.checkNotNullParameter(selectedWorker, "selectedWorker");
        getViewModel().getAssignedToObservable().setValue(selectedWorker);
        BottomSheetDialog bottomSheetDialog = this.assignDialog;
        if (bottomSheetDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("assignDialog");
            bottomSheetDialog = null;
        }
        bottomSheetDialog.dismiss();
    }

    @Override // android.app.Activity
    public void finishAfterTransition() {
        super.finishAfterTransition();
        if (getViewModel().getTaskEditModeObservable().getValue() != TaskEditMode.New) {
            overridePendingTransition(com.cccis.framework.ui.R.anim.hold, com.cccis.framework.ui.R.anim.slide_out_right);
        } else {
            overridePendingTransition(com.cccis.framework.ui.R.anim.hold, R.anim.slide_out_bottom_500);
        }
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putParcelable(WorkfileTaskDetailActivityKt.TASK_EDIT_MODE_SAVED_STATE_KEY, getViewModel().getTaskEditMode());
        outState.putString(WorkfileTaskDetailActivityKt.TASK_NEW_SAVED_STATE_KEY, new JsonSerializer().serialize(getViewModel().setViewModelFieldsOnTask(new WorkerTask(null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null))));
        WorkerTask savedTask = getViewModel().getSavedTask();
        if (savedTask != null) {
            outState.putString(WorkfileTaskDetailActivityKt.TASK_SAVED_STATE_KEY, new JsonSerializer().serialize(savedTask));
        }
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        TaskEditMode taskEditMode = (TaskEditMode) savedInstanceState.getParcelable(WorkfileTaskDetailActivityKt.TASK_EDIT_MODE_SAVED_STATE_KEY);
        if (taskEditMode != null) {
            getViewModel().restoreTaskEditMode(taskEditMode);
        }
        WorkerTask workerTaskRestoreNewTaskFromSaveState = restoreNewTaskFromSaveState(savedInstanceState);
        if (workerTaskRestoreNewTaskFromSaveState != null) {
            getViewModel().restoreFieldsFromNewTask(workerTaskRestoreNewTaskFromSaveState);
        }
        getViewModel().setSavedTask(restoreTaskFromSaveState(savedInstanceState));
    }

    private final WorkerTask restoreNewTaskFromSaveState(Bundle savedInstanceState) {
        String string = savedInstanceState.getString(WorkfileTaskDetailActivityKt.TASK_NEW_SAVED_STATE_KEY);
        if (string != null) {
            return (WorkerTask) new JsonSerializer().deserialize(string, WorkerTask.class);
        }
        return null;
    }

    private final WorkerTask restoreTaskFromSaveState(Bundle savedInstanceState) {
        String string = savedInstanceState.getString(WorkfileTaskDetailActivityKt.TASK_SAVED_STATE_KEY);
        if (string != null) {
            return (WorkerTask) new JsonSerializer().deserialize(string, WorkerTask.class);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void modeNewBackPressed() {
        if (getViewModel().createNewTaskParameters() != null) {
            if (getNetworkService().isDeviceOnline()) {
                showDiscardEditsDialog();
                return;
            } else {
                showDiscardOfflineEditsDialog();
                return;
            }
        }
        proceedWithDefaultBack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void modeEditBackPressed() {
        WorkerTask workerTask = this.originalTask;
        Intrinsics.checkNotNull(workerTask);
        TaskSaveParameters taskSaveParametersCreateEditTaskParameters = getViewModel().createEditTaskParameters();
        if (taskSaveParametersCreateEditTaskParameters != null && !getNetworkService().isDeviceOnline()) {
            showDiscardOfflineEditsDialog();
            return;
        }
        if (taskSaveParametersCreateEditTaskParameters != null) {
            BuildersKt__Builders_commonKt.launch$default(this, null, null, new C11821(taskSaveParametersCreateEditTaskParameters, workerTask, null), 3, null);
            return;
        }
        WorkerTask savedTask = getViewModel().getSavedTask();
        Intrinsics.checkNotNull(savedTask);
        if (WorkerTaskDtoKt.tasksDiffer(savedTask, workerTask)) {
            updateTaskActivityResult(new TaskDetailResultData(TaskDetailResultType.ChangedTask, WorkerTaskDtoKt.toDto(savedTask)));
        }
        proceedWithDefaultBack();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailActivity$modeEditBackPressed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileTaskDetailActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailActivity$modeEditBackPressed$1", f = "WorkfileTaskDetailActivity.kt", i = {1, 1, 1, 2, 2, 2, 2, 2}, l = {363, 368, 382}, m = "invokeSuspend", n = {"taskSaveResultOrError", "saveResult", "saveError", "taskSaveResultOrError", "saveResult", "saveError", "resultTask", "resultType"}, nl = {364, 369, 383}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 2)
    static final class C11821 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WorkerTask $originalTask;
        final /* synthetic */ TaskSaveParameters $params;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11821(TaskSaveParameters taskSaveParameters, WorkerTask workerTask, Continuation<? super C11821> continuation) {
            super(2, continuation);
            this.$params = taskSaveParameters;
            this.$originalTask = workerTask;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileTaskDetailActivity.this.new C11821(this.$params, this.$originalTask, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11821) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0114, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(300, r9) == r0) goto L36;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                Method dump skipped, instruction units count: 301
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailActivity.C11821.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailActivity$endActivityWithTaskResult$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileTaskDetailActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailActivity$endActivityWithTaskResult$1", f = "WorkfileTaskDetailActivity.kt", i = {}, l = {405}, m = "invokeSuspend", n = {}, nl = {406}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileTaskDetailActivity.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(300L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            WorkfileTaskDetailActivity.this.finishAfterTransition();
            return Unit.INSTANCE;
        }
    }

    public final void endActivityWithTaskResult(TaskDetailResultData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        updateTaskActivityResult(data);
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateTaskActivityResult(TaskDetailResultData data) {
        int i = data.getType() == TaskDetailResultType.NoChange ? 0 : -1;
        Intent intent = new Intent();
        intent.putExtra(WorkfileTaskDetailActivityKt.TASK_RESULT_KEY, data.getTask());
        Unit unit = Unit.INSTANCE;
        setResult(i, intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDiscardEditsDialog() {
        getAppDialog().displayNegativePositivePickerDialog(R.string.discardTaskTitle, (CharSequence) null, R.string.continueEditing, R.string.discardButton, new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailActivity$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WorkfileTaskDetailActivity.showDiscardEditsDialog$lambda$0(this.f$0, dialogInterface, i);
            }
        });
    }

    static final void showDiscardEditsDialog$lambda$0(WorkfileTaskDetailActivity workfileTaskDetailActivity, DialogInterface dialogInterface, int i) {
        if (i != -1) {
            return;
        }
        dialogInterface.dismiss();
        workfileTaskDetailActivity.proceedWithDefaultBack();
    }

    private final void showDiscardOfflineEditsDialog() {
        getAppDialog().displayNegativePositivePickerDialog(R.string.discardOfflineEditsTitle, R.string.discardOfflineEditsMessage, R.string.discardButton, R.string.cancel_all_caps, new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailActivity$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WorkfileTaskDetailActivity.showDiscardOfflineEditsDialog$lambda$0(this.f$0, dialogInterface, i);
            }
        });
    }

    static final void showDiscardOfflineEditsDialog$lambda$0(WorkfileTaskDetailActivity workfileTaskDetailActivity, DialogInterface dialogInterface, int i) {
        if (i != -2) {
            return;
        }
        dialogInterface.dismiss();
        workfileTaskDetailActivity.proceedWithDefaultBack();
    }

    public final Object saveTask(TaskSaveParameters taskSaveParameters, Continuation<? super TaskSaveResultOrError> continuation) {
        return saveTask(taskSaveParameters.getLoadingMessage(), taskSaveParameters.getMode(), taskSaveParameters.getAction(), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x00af A[Catch: all -> 0x00de, Exception -> 0x00e1, TRY_LEAVE, TryCatch #7 {Exception -> 0x00e1, all -> 0x00de, blocks: (B:26:0x00a7, B:28:0x00af, B:31:0x00c7), top: B:62:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00c7 A[Catch: all -> 0x00de, Exception -> 0x00e1, TRY_ENTER, TRY_LEAVE, TryCatch #7 {Exception -> 0x00e1, all -> 0x00de, blocks: (B:26:0x00a7, B:28:0x00af, B:31:0x00c7), top: B:62:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v16, types: [com.cccis.framework.core.android.objectModel.IDisposable] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r14v10, types: [com.cccis.framework.core.android.objectModel.IDisposable] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [com.cccis.framework.core.android.objectModel.IDisposable] */
    /* JADX WARN: Type inference failed for: r14v6, types: [com.cccis.framework.core.android.objectModel.IDisposable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v9 */
    public final Object saveTask(String str, TaskEditMode taskEditMode, Function1<? super Continuation<? super TasksResult>, ? extends Object> function1, Continuation<? super TaskSaveResultOrError> continuation) throws Throwable {
        AnonymousClass2 anonymousClass2;
        LoadingViewController loadingViewControllerCreate;
        LoadingViewController loadingViewController;
        ?? r12;
        Object obj;
        ?? r14;
        TaskSaveResultOrError taskSaveResultOrError;
        TasksResult tasksResult;
        if (continuation instanceof AnonymousClass2) {
            anonymousClass2 = (AnonymousClass2) continuation;
            if ((anonymousClass2.label & Integer.MIN_VALUE) != 0) {
                anonymousClass2.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass2 = new AnonymousClass2(continuation);
            }
        } else {
            anonymousClass2 = new AnonymousClass2(continuation);
        }
        Object obj2 = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj2);
                loadingViewControllerCreate = LoadingViewController.INSTANCE.create(this, str);
                try {
                    LoadingViewController loadingViewController2 = loadingViewControllerCreate;
                    loadingViewController2.show();
                    try {
                        CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                        WorkfileTaskDetailActivity$saveTask$3$apiResult$1 workfileTaskDetailActivity$saveTask$3$apiResult$1 = new WorkfileTaskDetailActivity$saveTask$3$apiResult$1(function1, null);
                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        anonymousClass2.L$1 = taskEditMode;
                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(function1);
                        anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(loadingViewControllerCreate);
                        anonymousClass2.L$4 = loadingViewControllerCreate;
                        anonymousClass2.L$5 = loadingViewController2;
                        anonymousClass2.I$0 = 0;
                        anonymousClass2.I$1 = 0;
                        anonymousClass2.I$2 = 0;
                        anonymousClass2.label = 1;
                        Object objWithContext = BuildersKt.withContext(coroutineDispatcher, workfileTaskDetailActivity$saveTask$3$apiResult$1, anonymousClass2);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj = objWithContext;
                        loadingViewController = loadingViewController2;
                        r14 = loadingViewControllerCreate;
                        tasksResult = (TasksResult) obj;
                        if (tasksResult.getError() != null) {
                            handleTasksError(tasksResult.getError());
                            taskSaveResultOrError = new TaskSaveResultOrError(null, tasksResult.getError(), 1, null);
                            LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
                        } else {
                            WorkerTask result = tasksResult.getResult();
                            Intrinsics.checkNotNull(result);
                            TaskSaveResultOrError taskSaveResultOrError2 = new TaskSaveResultOrError(new TaskSaveResult(taskEditMode, result), null, 2, null);
                            LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
                            taskSaveResultOrError = taskSaveResultOrError2;
                        }
                    } catch (Exception e) {
                        e = e;
                        r12 = loadingViewControllerCreate;
                        loadingViewController = loadingViewController2;
                        handleTasksError(e);
                        TaskSaveResultOrError taskSaveResultOrError3 = new TaskSaveResultOrError(null, e, 1, null);
                        LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
                        r14 = r12;
                        taskSaveResultOrError = taskSaveResultOrError3;
                        r14.dispose();
                        return taskSaveResultOrError;
                    } catch (Throwable th) {
                        th = th;
                        loadingViewController = loadingViewController2;
                        LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    loadingViewControllerCreate.dispose();
                    throw th;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i2 = anonymousClass2.I$2;
                int i3 = anonymousClass2.I$1;
                int i4 = anonymousClass2.I$0;
                loadingViewController = (LoadingViewController) anonymousClass2.L$5;
                r12 = (IDisposable) anonymousClass2.L$4;
                TaskEditMode taskEditMode2 = (TaskEditMode) anonymousClass2.L$1;
                try {
                    try {
                        ResultKt.throwOnFailure(obj2);
                        r14 = r12;
                        taskEditMode = taskEditMode2;
                        obj = obj2;
                        try {
                            tasksResult = (TasksResult) obj;
                            if (tasksResult.getError() != null) {
                                handleTasksError(tasksResult.getError());
                                taskSaveResultOrError = new TaskSaveResultOrError(null, tasksResult.getError(), 1, null);
                                LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
                            } else {
                                WorkerTask result2 = tasksResult.getResult();
                                Intrinsics.checkNotNull(result2);
                                TaskSaveResultOrError taskSaveResultOrError4 = new TaskSaveResultOrError(new TaskSaveResult(taskEditMode, result2), null, 2, null);
                                LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
                                taskSaveResultOrError = taskSaveResultOrError4;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            r12 = r14;
                            handleTasksError(e);
                            TaskSaveResultOrError taskSaveResultOrError5 = new TaskSaveResultOrError(null, e, 1, null);
                            LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
                            r14 = r12;
                            taskSaveResultOrError = taskSaveResultOrError5;
                        } catch (Throwable th3) {
                            th = th3;
                            LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
                            throw th;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        handleTasksError(e);
                        TaskSaveResultOrError taskSaveResultOrError6 = new TaskSaveResultOrError(null, e, 1, null);
                        LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
                        r14 = r12;
                        taskSaveResultOrError = taskSaveResultOrError6;
                        r14.dispose();
                        return taskSaveResultOrError;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
                    throw th;
                }
            }
            r14.dispose();
            return taskSaveResultOrError;
        } catch (Throwable th5) {
            th = th5;
            loadingViewControllerCreate = taskEditMode;
        }
    }

    private final void handleTasksError(Throwable error) {
        if (this.backPressed) {
            this.backPressed = false;
            return;
        }
        if (error instanceof TasksError) {
            TasksError tasksError = (TasksError) error;
            if (tasksError.getThrowable() != null) {
                getAppDialog().displayError(tasksError.getThrowable(), WorkfileTaskDetailViewModelKt.TASK_SAVE_ERROR_MESSAGE);
                return;
            }
        }
        getAppDialog().displayError(error, WorkfileTaskDetailViewModelKt.TASK_SAVE_ERROR_MESSAGE);
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        RecyclerView recyclerView = this.taskDialogList;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("taskDialogList");
            recyclerView = null;
        }
        recyclerView.setAdapter(null);
        RecyclerView recyclerView2 = this.assignDialogList;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("assignDialogList");
            recyclerView2 = null;
        }
        recyclerView2.setAdapter(null);
        super.onDestroy();
    }
}
