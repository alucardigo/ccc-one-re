package com.cccis.cccone.views.workFile.areas.tasksTab;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.EpoxyController;
import com.airbnb.epoxy.EpoxyItemSpacingDecorator;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.cccis.cccone.HeaderPlaceholderBindingModel_;
import com.cccis.cccone.R;
import com.cccis.cccone.WorkfileCardTaskBindingModel_;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.databinding.WorkfileTabTasksBinding;
import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.cccone.p002domainobjects.TechUserPermissionCode;
import com.cccis.cccone.p002domainobjects.WorkerTask;
import com.cccis.cccone.services.workfile.ITasksService;
import com.cccis.cccone.services.workfile.TasksError;
import com.cccis.cccone.views.workFile.WorkfileTabItemIdentifier;
import com.cccis.cccone.views.workFile.WorkfileViewController;
import com.cccis.cccone.views.workFile.areas.checklistTab.filter.ChecklistFilterAppliedEvent;
import com.cccis.cccone.views.workFile.areas.checklistTab.filter.ChecklistFilterChangedEvent;
import com.cccis.cccone.views.workFile.areas.checklistTab.filter.ChecklistFilterItemModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.filter.ChecklistFilterType;
import com.cccis.cccone.views.workFile.areas.common.tab.WorkfileTabViewController;
import com.cccis.cccone.views.workFile.areas.tasksTab.detail.TaskButtonSelected;
import com.cccis.cccone.views.workFile.areas.tasksTab.detail.TaskCompletedFromTile;
import com.cccis.cccone.views.workFile.areas.tasksTab.detail.TaskEditMode;
import com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkerTaskDto;
import com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkerTaskDtoKt;
import com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailActivityKt;
import com.cccis.cccone.views.workFile.areas.tasksTab.viewModels.TaskOrError;
import com.cccis.cccone.views.workFile.areas.tasksTab.viewModels.TaskViewModel;
import com.cccis.cccone.views.workFile.areas.tasksTab.viewModels.WorkfileTasksTabViewModel;
import com.cccis.cccone.views.workFile.events.NewTaskCreated;
import com.cccis.cccone.views.workFile.events.NewTaskSaved;
import com.cccis.cccone.views.workFile.events.TaskChange;
import com.cccis.cccone.views.workFile.events.TaskChangeSaved;
import com.cccis.framework.core.android.objectModel.IDisposable;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.android.tools.ViewUtil;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.core.common.objectmodel.Action1;
import com.cccis.framework.ui.ViewExtensions;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.cccis.framework.ui.android.Overlay;
import com.google.android.material.tabs.TabLayout;
import com.google.firebase.messaging.Constants;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: WorkfileTasksTabViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010;\u001a\u00020<H\u0014J\b\u0010C\u001a\u00020DH\u0014J\u0016\u0010E\u001a\u00020D2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020H0GH\u0002J\u0016\u0010I\u001a\u00020D2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020H0GH\u0002J\u0010\u0010K\u001a\u00020D2\u0006\u0010L\u001a\u00020MH\u0007J\u0010\u0010N\u001a\u00020D2\u0006\u0010O\u001a\u00020PH\u0002J\u0010\u0010Q\u001a\u00020D2\u0006\u0010R\u001a\u00020HH\u0016J\u0012\u0010S\u001a\u0004\u0018\u00010T2\u0006\u0010U\u001a\u00020VH\u0002J\u0010\u0010W\u001a\u00020D2\u0006\u0010R\u001a\u00020HH\u0016J\"\u0010X\u001a\u00020D2\u0006\u0010Y\u001a\u00020>2\u0006\u0010Z\u001a\u00020>2\b\u0010[\u001a\u0004\u0018\u00010\\H\u0016J\f\u0010]\u001a\u00020^*\u00020\\H\u0002J\u0010\u0010_\u001a\u00020D2\u0006\u0010`\u001a\u00020^H\u0002J\u0010\u0010a\u001a\u00020D2\u0006\u0010L\u001a\u00020bH\u0007J\b\u0010c\u001a\u00020DH\u0002J\u0010\u0010d\u001a\u00020D2\u0006\u0010N\u001a\u00020^H\u0002J\u0010\u0010e\u001a\u00020D2\u0006\u0010L\u001a\u00020fH\u0007J\b\u0010g\u001a\u00020DH\u0014J\u0010\u0010h\u001a\u00020D2\u0006\u0010i\u001a\u00020jH\u0016J\b\u0010k\u001a\u00020DH\u0002J\u0012\u0010l\u001a\u00020D2\b\u0010m\u001a\u0004\u0018\u00010jH\u0016J\u0012\u0010n\u001a\u00020D2\b\u0010o\u001a\u0004\u0018\u00010jH\u0002J\u0012\u0010p\u001a\u00020D2\b\u0010o\u001a\u0004\u0018\u00010jH\u0002J\u0006\u0010q\u001a\u00020DJ\b\u0010v\u001a\u00020DH\u0002J\b\u0010w\u001a\u00020DH\u0002J\b\u0010|\u001a\u00020DH\u0002J\u0010\u0010}\u001a\u00020D2\u0006\u0010~\u001a\u00020\u007fH\u0016J\u0011\u0010\u0080\u0001\u001a\u00020D2\u0006\u0010~\u001a\u00020\u007fH\u0016J\u0011\u0010\u0081\u0001\u001a\u00020D2\u0006\u0010~\u001a\u00020\u007fH\u0016J\u0011\u0010\u0082\u0001\u001a\u00020y2\u0006\u0010~\u001a\u00020\u007fH\u0002J\u0013\u0010\u0083\u0001\u001a\u00020>2\b\u0010\u0084\u0001\u001a\u00030\u0085\u0001H\u0002J\u0012\u0010\u0086\u0001\u001a\u00020D2\u0007\u0010L\u001a\u00030\u0087\u0001H\u0007J\u0013\u0010\u0088\u0001\u001a\u00020D2\b\u0010\u0089\u0001\u001a\u00030\u0085\u0001H\u0002R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010#\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001e\u0010)\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020:X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010=\u001a\u00020>8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u000e\u0010r\u001a\u00020sX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020sX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010u\u001a\u00020sX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010x\u001a\b\u0012\u0004\u0012\u00020y0G8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bz\u0010{¨\u0006\u008a\u0001"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tasksTab/WorkfileTasksTabViewController;", "Lcom/cccis/cccone/views/workFile/areas/common/tab/WorkfileTabViewController;", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/TaskActionsDelegate;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/viewModels/WorkfileTasksTabViewModel;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/cccone/views/workFile/areas/tasksTab/viewModels/WorkfileTasksTabViewModel;)V", "getViewModel", "()Lcom/cccis/cccone/views/workFile/areas/tasksTab/viewModels/WorkfileTasksTabViewModel;", "binding", "Lcom/cccis/cccone/databinding/WorkfileTabTasksBinding;", "tabId", "Lcom/cccis/cccone/views/workFile/WorkfileTabItemIdentifier;", "getTabId", "()Lcom/cccis/cccone/views/workFile/WorkfileTabItemIdentifier;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "analytics", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "getAnalytics", "()Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "setAnalytics", "(Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", "resolver", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "getResolver", "()Lcom/cccis/framework/core/android/tools/ResourceResolver;", "setResolver", "(Lcom/cccis/framework/core/android/tools/ResourceResolver;)V", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "setAppViewModel", "(Lcom/cccis/cccone/app/AppViewModel;)V", "tasksService", "Lcom/cccis/cccone/services/workfile/ITasksService;", "getTasksService", "()Lcom/cccis/cccone/services/workfile/ITasksService;", "setTasksService", "(Lcom/cccis/cccone/services/workfile/ITasksService;)V", "recyclerView", "Lcom/airbnb/epoxy/EpoxyRecyclerView;", "fabContainer", "Landroid/widget/RelativeLayout;", "emptyTasksView", "Landroid/widget/LinearLayout;", "tasksTabRoot", "Landroidx/constraintlayout/widget/ConstraintLayout;", "emptyTasksText", "Landroid/widget/TextView;", "taskFiltersTabLayout", "Lcom/google/android/material/tabs/TabLayout;", "onPreExecute", "", "itemSpacing", "", "getItemSpacing", "()I", "setItemSpacing", "(I)V", "run", "", "renderTasks", "tasksList", "", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/viewModels/TaskViewModel;", "renderCards", "tasks", "onSelectedFilterChanged", "event", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/filter/ChecklistFilterChangedEvent;", "newTask", "v", "Landroid/view/View;", "completeTask", "task", "onCompleteTaskError", "Lcom/cccis/framework/ui/android/Overlay;", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "editTask", "onActivityResult", "requestCode", "resultCode", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "taskResult", "Lcom/cccis/cccone/domainobjects/WorkerTask;", "handleUpdatedTask", "editedTask", "onTaskChangeSaved", "Lcom/cccis/cccone/views/workFile/events/TaskChangeSaved;", "refreshTasksList", "handleNewTask", "onNewTaskSaved", "Lcom/cccis/cccone/views/workFile/events/NewTaskSaved;", "onDispose", "onSaveInstanceState", "outBundle", "Landroid/os/Bundle;", "scrollToTop", "onRestoreInstanceState", "savedInstanceState", "scrollToPreviousPosition", "bundle", "restoreFilter", "disableAllViews", "allItemsEmptyText", "", "incompleteItemsEmptyText", "completeItemsEmptyText", "updateVisibilityState", "configureEmptyItemsView", "filterTypes", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/filter/ChecklistFilterItemModel;", "getFilterTypes", "()Ljava/util/List;", "configureFilters", "onTabReselected", "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "onTabUnselected", "onTabSelected", "selectedTabModel", "selectedModelPosition", "type", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/filter/ChecklistFilterType;", "onChecklistFilterApplied", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/filter/ChecklistFilterAppliedEvent;", "resetFilter", "filterType", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileTasksTabViewController extends WorkfileTabViewController implements TaskActionsDelegate, CoroutineScope, TabLayout.OnTabSelectedListener {
    public static final int $stable = 8;
    private String allItemsEmptyText;

    @Inject
    public IAnalyticsService analytics;

    @Inject
    public AppViewModel appViewModel;
    private final WorkfileTabTasksBinding binding;
    private String completeItemsEmptyText;
    private final CoroutineContext coroutineContext;
    private final TextView emptyTasksText;
    private final LinearLayout emptyTasksView;
    private final RelativeLayout fabContainer;
    private String incompleteItemsEmptyText;
    private int itemSpacing;
    private final EpoxyRecyclerView recyclerView;

    @Inject
    public ResourceResolver resolver;
    private final WorkfileTabItemIdentifier tabId;
    private final TabLayout taskFiltersTabLayout;

    @Inject
    public ITasksService tasksService;
    private final ConstraintLayout tasksTabRoot;
    private final WorkfileTasksTabViewModel viewModel;

    /* JADX INFO: compiled from: WorkfileTasksTabViewController.kt */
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
                iArr[ChecklistFilterType.Complete.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChecklistFilterType.Incomplete.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public void onTabReselected(TabLayout.Tab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public void onTabUnselected(TabLayout.Tab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
    }

    public final WorkfileTasksTabViewModel getViewModel() {
        return this.viewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfileTasksTabViewController(BaseActivity activity, WorkfileTasksTabViewModel viewModel) {
        super(activity, R.layout.workfile_tab_tasks, (INavigationController) null, (WorkfileViewController) null, 12, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
        ViewExtensions viewExtensions = ViewExtensions.INSTANCE;
        View view = this.view;
        Intrinsics.checkNotNullExpressionValue(view, "view");
        WorkfileTabTasksBinding workfileTabTasksBindingBind = WorkfileTabTasksBinding.bind(viewExtensions.firstChild(view));
        Intrinsics.checkNotNullExpressionValue(workfileTabTasksBindingBind, "bind(...)");
        this.binding = workfileTabTasksBindingBind;
        this.tabId = WorkfileTabItemIdentifier.Tasks;
        this.coroutineContext = JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
        this.title = getTabId().title();
        EpoxyRecyclerView recyclerView = workfileTabTasksBindingBind.recyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        this.recyclerView = recyclerView;
        RelativeLayout fabContainer = workfileTabTasksBindingBind.fabContainer;
        Intrinsics.checkNotNullExpressionValue(fabContainer, "fabContainer");
        this.fabContainer = fabContainer;
        LinearLayout emptyTasksView = workfileTabTasksBindingBind.emptyTasksView;
        Intrinsics.checkNotNullExpressionValue(emptyTasksView, "emptyTasksView");
        this.emptyTasksView = emptyTasksView;
        ConstraintLayout tasksTabRoot = workfileTabTasksBindingBind.tasksTabRoot;
        Intrinsics.checkNotNullExpressionValue(tasksTabRoot, "tasksTabRoot");
        this.tasksTabRoot = tasksTabRoot;
        TextView emptyTasksText = workfileTabTasksBindingBind.emptyTasksText;
        Intrinsics.checkNotNullExpressionValue(emptyTasksText, "emptyTasksText");
        this.emptyTasksText = emptyTasksText;
        TabLayout taskFiltersTabLayout = workfileTabTasksBindingBind.taskFiltersTabLayout;
        Intrinsics.checkNotNullExpressionValue(taskFiltersTabLayout, "taskFiltersTabLayout");
        this.taskFiltersTabLayout = taskFiltersTabLayout;
        this.allItemsEmptyText = "";
        this.incompleteItemsEmptyText = "";
        this.completeItemsEmptyText = "";
    }

    @Override // com.cccis.cccone.views.workFile.IWorkfileAreaViewController
    public WorkfileTabItemIdentifier getTabId() {
        return this.tabId;
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.tab.WorkfileTabViewController, kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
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

    public final ResourceResolver getResolver() {
        ResourceResolver resourceResolver = this.resolver;
        if (resourceResolver != null) {
            return resourceResolver;
        }
        Intrinsics.throwUninitializedPropertyAccessException("resolver");
        return null;
    }

    public final void setResolver(ResourceResolver resourceResolver) {
        Intrinsics.checkNotNullParameter(resourceResolver, "<set-?>");
        this.resolver = resourceResolver;
    }

    public final AppViewModel getAppViewModel() {
        AppViewModel appViewModel = this.appViewModel;
        if (appViewModel != null) {
            return appViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appViewModel");
        return null;
    }

    public final void setAppViewModel(AppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(appViewModel, "<set-?>");
        this.appViewModel = appViewModel;
    }

    public final ITasksService getTasksService() {
        ITasksService iTasksService = this.tasksService;
        if (iTasksService != null) {
            return iTasksService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tasksService");
        return null;
    }

    public final void setTasksService(ITasksService iTasksService) {
        Intrinsics.checkNotNullParameter(iTasksService, "<set-?>");
        this.tasksService = iTasksService;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected boolean onPreExecute() {
        super.onPreExecute();
        this.allItemsEmptyText = getResolver().getString(R.string.tasksAllNoItems);
        this.incompleteItemsEmptyText = getResolver().getString(R.string.tasksIncompleteNoItems);
        this.completeItemsEmptyText = getResolver().getString(R.string.tasksCompleteNoItems);
        inject(this.viewModel.getFilterViewModel(), getDaggerComponent());
        this.itemSpacing = getResolver().getDimensionPixelSize(R.dimen.card_view_list_item_spacing);
        return true;
    }

    public final int getItemSpacing() {
        return this.itemSpacing;
    }

    public final void setItemSpacing(int i) {
        this.itemSpacing = i;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        configureFilters();
        resetFilter(ChecklistFilterType.Incomplete);
        this.recyclerView.addItemDecoration(new EpoxyItemSpacingDecorator(this.itemSpacing));
        this.viewModel.getVisibleTasks().observe((LifecycleOwner) this.activity, new WorkfileTasksTabViewControllerKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.WorkfileTasksTabViewController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileTasksTabViewController.run$lambda$0(this.f$0, (List) obj);
            }
        }));
        this.recyclerView.setItemAnimator(null);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.activity));
        this.fabContainer.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.WorkfileTasksTabViewController$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.newTask(view);
            }
        });
        this.fabContainer.setVisibility((!getAppViewModel().isUserTechnician() || getAppViewModel().getUser().hasPermission(TechUserPermissionCode.CreateTasks.getValue())) ? 0 : 8);
    }

    static final Unit run$lambda$0(WorkfileTasksTabViewController workfileTasksTabViewController, List list) {
        if (list != null) {
            Tracer.traceDebug("Tasks updated: %s tasks", String.valueOf(list.size()));
            workfileTasksTabViewController.updateVisibilityState();
            workfileTasksTabViewController.renderTasks(list);
        }
        return Unit.INSTANCE;
    }

    private final void renderTasks(List<TaskViewModel> tasksList) {
        if (!tasksList.isEmpty()) {
            renderCards(tasksList);
            if (this.recyclerView.getVisibility() != 0) {
                this.recyclerView.setVisibility(0);
            }
            this.emptyTasksView.setVisibility(8);
            return;
        }
        if (this.emptyTasksView.getVisibility() != 0) {
            this.emptyTasksView.setVisibility(0);
        }
        this.recyclerView.setVisibility(8);
    }

    private final void renderCards(final List<TaskViewModel> tasks) {
        this.recyclerView.withModels(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.WorkfileTasksTabViewController$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileTasksTabViewController.renderCards$lambda$0(tasks, this, (EpoxyController) obj);
            }
        });
    }

    static final Unit renderCards$lambda$0(List list, WorkfileTasksTabViewController workfileTasksTabViewController, EpoxyController withModels) {
        Intrinsics.checkNotNullParameter(withModels, "$this$withModels");
        EpoxyController epoxyController = withModels;
        HeaderPlaceholderBindingModel_ headerPlaceholderBindingModel_ = new HeaderPlaceholderBindingModel_();
        headerPlaceholderBindingModel_.mo10323id((CharSequence) "epoxyHeaderPlaceholder");
        epoxyController.add(headerPlaceholderBindingModel_);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TaskViewModel taskViewModel = (TaskViewModel) it.next();
            WorkfileCardTaskBindingModel_ workfileCardTaskBindingModel_ = new WorkfileCardTaskBindingModel_();
            WorkfileCardTaskBindingModel_ workfileCardTaskBindingModel_2 = workfileCardTaskBindingModel_;
            workfileCardTaskBindingModel_2.mo10481id(taskViewModel.getTaskId());
            workfileCardTaskBindingModel_2.task(taskViewModel);
            workfileCardTaskBindingModel_2.delegate((TaskActionsDelegate) workfileTasksTabViewController);
            epoxyController.add(workfileCardTaskBindingModel_);
        }
        return Unit.INSTANCE;
    }

    @Subscribe
    public final void onSelectedFilterChanged(ChecklistFilterChangedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.viewModel.applyFilter(event.getFilterType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void newTask(View v) {
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        long workfileId = this.viewModel.getWorkfileId();
        RepairFacility selectedRepairFacility = getAppViewModel().getSelectedRepairFacility();
        Intrinsics.checkNotNull(selectedRepairFacility);
        WorkfileTaskDetailActivityKt.startNewTaskActivity(activity, workfileId, selectedRepairFacility.id, "Tasks Tab", getAppViewModel().isUserTechnician(), this.viewModel.getViewModel().getWorkfile().serviceWriterWorkerID);
        this.analyticsService.mo11315track(TaskButtonSelected.INSTANCE);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.tasksTab.WorkfileTasksTabViewController$completeTask$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileTasksTabViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.tasksTab.WorkfileTasksTabViewController$completeTask$1", f = "WorkfileTasksTabViewController.kt", i = {0, 0, 0, 0, 0, 0}, l = {170}, m = "invokeSuspend", n = {"$this$letUsing$iv", "disposable$iv$iv", "loadingVC", "$i$f$letUsing", "$i$f$using", "$i$a$-letUsing-WorkfileTasksTabViewController$completeTask$1$1"}, nl = {Token.TEMPLATE_LITERAL_SUBST}, s = {"L$0", "L$2", "L$3", "I$0", "I$1", "I$2"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TaskViewModel $task;
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(TaskViewModel taskViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$task = taskViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileTasksTabViewController.this.new AnonymousClass1(this.$task, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [com.cccis.framework.core.android.objectModel.IDisposable] */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v8, types: [com.cccis.framework.core.android.objectModel.IDisposable] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IDisposable iDisposableCreate;
            final WorkfileTasksTabViewController workfileTasksTabViewController;
            LoadingViewController loadingViewController;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r1 = this.label;
            try {
                if (r1 == 0) {
                    ResultKt.throwOnFailure(obj);
                    LoadingViewController.Companion companion = LoadingViewController.INSTANCE;
                    Activity activity = WorkfileTasksTabViewController.this.activity;
                    Intrinsics.checkNotNullExpressionValue(activity, "access$getActivity$p$s44609973(...)");
                    iDisposableCreate = companion.create(activity, "Completing Task");
                    WorkfileTasksTabViewController workfileTasksTabViewController2 = WorkfileTasksTabViewController.this;
                    TaskViewModel taskViewModel = this.$task;
                    LoadingViewController loadingViewController2 = (LoadingViewController) iDisposableCreate;
                    loadingViewController2.show();
                    try {
                        WorkfileTasksTabViewModel viewModel = workfileTasksTabViewController2.getViewModel();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(iDisposableCreate);
                        this.L$1 = workfileTasksTabViewController2;
                        this.L$2 = iDisposableCreate;
                        this.L$3 = loadingViewController2;
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.I$2 = 0;
                        this.label = 1;
                        Object objCompleteTask = viewModel.completeTask(taskViewModel, this);
                        if (objCompleteTask == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        workfileTasksTabViewController = workfileTasksTabViewController2;
                        loadingViewController = loadingViewController2;
                        obj = objCompleteTask;
                        iDisposableCreate = iDisposableCreate;
                    } catch (Exception e) {
                        e = e;
                        workfileTasksTabViewController = workfileTasksTabViewController2;
                        loadingViewController = loadingViewController2;
                        loadingViewController.hide(new Action() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.WorkfileTasksTabViewController$completeTask$1$$ExternalSyntheticLambda1
                            @Override // com.cccis.framework.core.common.objectmodel.Action
                            public final void invoke() {
                                WorkfileTasksTabViewController.AnonymousClass1.invokeSuspend$lambda$0$1(workfileTasksTabViewController, e);
                            }
                        });
                        r1 = iDisposableCreate;
                    }
                } else {
                    if (r1 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    loadingViewController = (LoadingViewController) this.L$3;
                    iDisposableCreate = (IDisposable) this.L$2;
                    workfileTasksTabViewController = (WorkfileTasksTabViewController) this.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                        iDisposableCreate = iDisposableCreate;
                    } catch (Exception e2) {
                        e = e2;
                        loadingViewController.hide(new Action() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.WorkfileTasksTabViewController$completeTask$1$$ExternalSyntheticLambda1
                            @Override // com.cccis.framework.core.common.objectmodel.Action
                            public final void invoke() {
                                WorkfileTasksTabViewController.AnonymousClass1.invokeSuspend$lambda$0$1(workfileTasksTabViewController, e);
                            }
                        });
                        r1 = iDisposableCreate;
                    }
                }
                TaskOrError taskOrError = (TaskOrError) obj;
                final WorkerTask result = taskOrError.getResult();
                final TasksError error = taskOrError.getError();
                loadingViewController.hide(new Action() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.WorkfileTasksTabViewController$completeTask$1$$ExternalSyntheticLambda0
                    @Override // com.cccis.framework.core.common.objectmodel.Action
                    public final void invoke() {
                        WorkfileTasksTabViewController.AnonymousClass1.invokeSuspend$lambda$0$0(error, workfileTasksTabViewController, result);
                    }
                });
                r1 = iDisposableCreate;
                Unit unit = Unit.INSTANCE;
                r1.dispose();
                return Unit.INSTANCE;
            } catch (Throwable th) {
                r1.dispose();
                throw th;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0$0(TasksError tasksError, WorkfileTasksTabViewController workfileTasksTabViewController, WorkerTask workerTask) {
            if (tasksError != null) {
                workfileTasksTabViewController.onCompleteTaskError(tasksError);
                return;
            }
            Bus bus = workfileTasksTabViewController.eventBus;
            Intrinsics.checkNotNull(workerTask);
            bus.post(new TaskChange(workerTask));
            workfileTasksTabViewController.getAnalytics().mo11315track(TaskCompletedFromTile.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0$1(WorkfileTasksTabViewController workfileTasksTabViewController, Exception exc) {
            workfileTasksTabViewController.onCompleteTaskError(exc);
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.tasksTab.TaskActionsDelegate
    public void completeTask(TaskViewModel task) {
        Intrinsics.checkNotNullParameter(task, "task");
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain(), null, new AnonymousClass1(task, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Overlay onCompleteTaskError(Throwable error) {
        if (error instanceof TasksError) {
            TasksError tasksError = (TasksError) error;
            if (tasksError.getThrowable() != null) {
                return this.appDialog.displayError(tasksError.getThrowable(), WorkfileTasksTabViewControllerKt.TASK_COMPLETE_ERROR_MESSAGE);
            }
        }
        return this.appDialog.displayError(error, WorkfileTasksTabViewControllerKt.TASK_COMPLETE_ERROR_MESSAGE);
    }

    @Override // com.cccis.cccone.views.workFile.areas.tasksTab.TaskActionsDelegate
    public void editTask(TaskViewModel task) {
        Intrinsics.checkNotNullParameter(task, "task");
        TaskEditMode taskEditModeFindTaskEditMode = TaskEditMode.INSTANCE.findTaskEditMode(getTasksService(), task.getTask());
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        WorkerTask task2 = task.getTask();
        Long lValueOf = Long.valueOf(this.viewModel.getWorkfileId());
        RepairFacility selectedRepairFacility = getAppViewModel().getSelectedRepairFacility();
        Intrinsics.checkNotNull(selectedRepairFacility);
        WorkfileTaskDetailActivityKt.startEditTaskActivity(activity, task2, taskEditModeFindTaskEditMode, lValueOf, selectedRepairFacility.id, getAppViewModel().isUserTechnician(), this.viewModel.getViewModel().getWorkfile().serviceWriterWorkerID, (192 & 64) != 0 ? null : null, (192 & 128) != 0 ? false : false);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        switch (requestCode) {
            case WorkfileTaskDetailActivityKt.REQUEST_NEW_TASK /* 53482 */:
                if (resultCode == -1 && data != null) {
                    handleNewTask(taskResult(data));
                    break;
                }
                break;
            case WorkfileTaskDetailActivityKt.REQUEST_EDIT_TASK /* 53483 */:
                if (resultCode == -1 && data != null) {
                    handleUpdatedTask(taskResult(data));
                    break;
                }
                break;
            default:
                super.onActivityResult(requestCode, resultCode, data);
                break;
        }
    }

    private final WorkerTask taskResult(Intent intent) {
        Parcelable parcelableExtra = intent.getParcelableExtra(WorkfileTaskDetailActivityKt.TASK_RESULT_KEY);
        Intrinsics.checkNotNull(parcelableExtra);
        return WorkerTaskDtoKt.toDomainObject((WorkerTaskDto) parcelableExtra);
    }

    private final void handleUpdatedTask(WorkerTask editedTask) {
        this.eventBus.post(new TaskChange(editedTask));
    }

    @Subscribe
    public final void onTaskChangeSaved(TaskChangeSaved event) {
        Intrinsics.checkNotNullParameter(event, "event");
        refreshTasksList();
    }

    private final void refreshTasksList() {
        this.viewModel.refreshTasksList();
        scrollToTop();
    }

    private final void handleNewTask(WorkerTask newTask) {
        this.eventBus.post(new NewTaskCreated(newTask));
    }

    @Subscribe
    public final void onNewTaskSaved(NewTaskSaved event) {
        Intrinsics.checkNotNullParameter(event, "event");
        refreshTasksList();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        this.viewModel.getVisibleTasks().removeObservers((LifecycleOwner) this.activity);
        this.fabContainer.setOnClickListener(null);
        this.recyclerView.setAdapter(null);
        super.onDispose();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onSaveInstanceState(Bundle outBundle) {
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        super.onSaveInstanceState(outBundle);
        outBundle.putParcelable(WorkfileTasksTabViewControllerKt.TASK_FILTER_KEY, this.viewModel.getCurrentFilter());
        RecyclerView.LayoutManager layoutManager = this.recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        outBundle.putInt(WorkfileTasksTabViewControllerKt.TASK_ITEM_POSITION, ((LinearLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition());
    }

    private final void scrollToTop() {
        this.recyclerView.scrollToPosition(0);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        restoreFilter(savedInstanceState);
        scrollToPreviousPosition(savedInstanceState);
    }

    private final void scrollToPreviousPosition(Bundle bundle) {
        this.recyclerView.scrollToPosition(bundle != null ? bundle.getInt(WorkfileTasksTabViewControllerKt.TASK_ITEM_POSITION, 0) : 0);
    }

    private final void restoreFilter(Bundle bundle) {
        ChecklistFilterType checklistFilterType = bundle != null ? (ChecklistFilterType) bundle.getParcelable(WorkfileTasksTabViewControllerKt.TASK_FILTER_KEY) : null;
        if (checklistFilterType == null || checklistFilterType == this.viewModel.getCurrentFilter()) {
            return;
        }
        resetFilter(checklistFilterType);
    }

    public final void disableAllViews() {
        this.tasksTabRoot.setClickable(false);
        this.tasksTabRoot.setEnabled(false);
        ViewUtil.forEachSubView(this.tasksTabRoot, new Action1() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.WorkfileTasksTabViewController$$ExternalSyntheticLambda3
            @Override // com.cccis.framework.core.common.objectmodel.Action1
            public final void invoke(Object obj) {
                WorkfileTasksTabViewController.disableAllViews$lambda$0((View) obj);
            }
        });
    }

    static final void disableAllViews$lambda$0(View view) {
        view.setClickable(false);
        view.setFocusable(false);
    }

    private final void updateVisibilityState() {
        List<TaskViewModel> value = this.viewModel.getVisibleTasks().getValue();
        if (value != null && value.isEmpty()) {
            this.recyclerView.setVisibility(4);
            this.emptyTasksView.setVisibility(0);
            configureEmptyItemsView();
        } else {
            this.emptyTasksView.setVisibility(4);
            this.recyclerView.setVisibility(0);
        }
    }

    private final void configureEmptyItemsView() {
        String str;
        TextView textView = this.emptyTasksText;
        int i = WhenMappings.$EnumSwitchMapping$0[this.viewModel.getCurrentFilter().ordinal()];
        if (i == 1) {
            str = this.allItemsEmptyText;
        } else if (i == 2) {
            str = this.completeItemsEmptyText;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            str = this.incompleteItemsEmptyText;
        }
        textView.setText(str);
    }

    private final List<ChecklistFilterItemModel> getFilterTypes() {
        return this.viewModel.getFilterViewModel().getItems();
    }

    private final void configureFilters() {
        this.taskFiltersTabLayout.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) this);
        for (ChecklistFilterItemModel checklistFilterItemModel : getFilterTypes()) {
            TabLayout tabLayout = this.taskFiltersTabLayout;
            tabLayout.addTab(tabLayout.newTab().setText(checklistFilterItemModel.getTitle()));
        }
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public void onTabSelected(TabLayout.Tab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        this.viewModel.applyFilter(selectedTabModel(tab).getFilterType());
    }

    private final ChecklistFilterItemModel selectedTabModel(TabLayout.Tab tab) {
        return getFilterTypes().get(tab.getPosition());
    }

    private final int selectedModelPosition(ChecklistFilterType type) {
        int i = 0;
        for (Object obj : getFilterTypes()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (type == ((ChecklistFilterItemModel) obj).getFilterType()) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    @Subscribe
    public final void onChecklistFilterApplied(ChecklistFilterAppliedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        updateVisibilityState();
    }

    private final void resetFilter(ChecklistFilterType filterType) {
        TabLayout.Tab tabAt;
        this.viewModel.applyFilter(filterType);
        int iSelectedModelPosition = selectedModelPosition(filterType);
        if (iSelectedModelPosition == -1 || (tabAt = this.taskFiltersTabLayout.getTabAt(iSelectedModelPosition)) == null) {
            return;
        }
        tabAt.select();
    }
}
