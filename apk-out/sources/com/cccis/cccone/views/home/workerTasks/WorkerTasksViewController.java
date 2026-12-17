package com.cccis.cccone.views.home.workerTasks;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.cccis.cccone.R;
import com.cccis.cccone.app.extensions.CoroutineScope_ReauthKt;
import com.cccis.cccone.app.net.CCCHttpException;
import com.cccis.cccone.app.net.CCCHttpExceptionKt;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.databinding.WorkerTaskTileViewBinding;
import com.cccis.cccone.events.HideWorkfileSearchEvent;
import com.cccis.cccone.events.LocationChangedCompleted;
import com.cccis.cccone.p002domainobjects.WorkerTask;
import com.cccis.cccone.p002domainobjects.WorkfileSearchResult;
import com.cccis.cccone.services.notification.IBackgroundPushNotificationService;
import com.cccis.cccone.services.notification.Notification;
import com.cccis.cccone.services.notification.TaskNotification;
import com.cccis.cccone.views.home.appointments.AppointmentsViewControllerKt;
import com.cccis.cccone.views.home.home_main.common.ExpandableCardArrowView;
import com.cccis.cccone.views.home.workerTasks.item.IWorkerTaskItemViewModel;
import com.cccis.cccone.views.home.workerTasks.item.NoWorkerTaskItemViewModel;
import com.cccis.cccone.views.home.workerTasks.item.WorkerTaskItemViewModel;
import com.cccis.cccone.views.home.workfileSearch.domainObjects.OpenWorkfileSource;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchItemViewModel;
import com.cccis.cccone.views.main.MainActivity;
import com.cccis.cccone.views.workFile.areas.tasksTab.detail.TaskEditMode;
import com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailActivityKt;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.ui.AdjustableListView;
import com.cccis.framework.ui.ViewExtensions;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.cccis.framework.ui.android.ListDataSource;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: WorkerTasksViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u0006B'\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\u0010\n\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010,\u001a\u00020-H\u0014J\u0010\u0010.\u001a\u00020+2\u0006\u0010/\u001a\u000200H\u0007J\u0010\u00101\u001a\u00020+2\u0006\u0010/\u001a\u000202H\u0007J\u0016\u00103\u001a\u00020-2\f\u00104\u001a\b\u0012\u0004\u0012\u00020605H\u0002J\b\u00107\u001a\u00020-H\u0014J\u0010\u00108\u001a\u00020-2\u0006\u0010\u0007\u001a\u000209H\u0016J\u0010\u0010:\u001a\u00020-2\u0006\u0010\u0007\u001a\u000209H\u0016J\b\u0010;\u001a\u00020+H\u0002J\u0016\u0010?\u001a\u00020-2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020605H\u0002J\b\u0010A\u001a\u00020-H\u0016J0\u0010B\u001a\u00020-2\f\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010C2\b\u0010D\u001a\u0004\u0018\u00010\u00032\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020HH\u0016J\u0010\u0010I\u001a\u00020-2\u0006\u0010J\u001a\u00020KH\u0002J\u0010\u0010L\u001a\u00020-2\u0006\u0010M\u001a\u00020HH\u0002J\b\u0010N\u001a\u00020-H\u0002J\b\u0010O\u001a\u00020-H\u0014J\u0010\u0010P\u001a\u00020-2\u0006\u0010\u0007\u001a\u000209H\u0016J\u0012\u0010R\u001a\u00020-2\b\u0010S\u001a\u0004\u0018\u00010TH\u0016J\u0010\u0010U\u001a\u00020-2\u0006\u0010V\u001a\u00020TH\u0016J\b\u0010W\u001a\u00020-H\u0002J\b\u0010X\u001a\u00020-H\u0002J\u001a\u0010Y\u001a\u00020-2\u0006\u0010Z\u001a\u00020H2\b\b\u0002\u0010[\u001a\u00020=H\u0002R\u0016\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001a\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010 \u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020=X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020=X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020=X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\\"}, d2 = {"Lcom/cccis/cccone/views/home/workerTasks/WorkerTasksViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Landroid/view/View;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/cccis/cccone/views/home/home_main/common/ExpandableCardArrowView$Delegate;", "Landroid/widget/AdapterView$OnItemClickListener;", "activity", "navigationController", "Lcom/cccis/framework/ui/android/INavigationController;", "parent", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;)V", "binding", "Lcom/cccis/cccone/databinding/WorkerTaskTileViewBinding;", "kotlin.jvm.PlatformType", "seeMoreView", "Lcom/cccis/cccone/views/home/home_main/common/ExpandableCardArrowView;", "listView", "Lcom/cccis/framework/ui/AdjustableListView;", "workerTasksVM", "Lcom/cccis/cccone/views/home/workerTasks/WorkerTasksViewModel;", "getWorkerTasksVM", "()Lcom/cccis/cccone/views/home/workerTasks/WorkerTasksViewModel;", "setWorkerTasksVM", "(Lcom/cccis/cccone/views/home/workerTasks/WorkerTasksViewModel;)V", "preferences", "Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "getPreferences", "()Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "setPreferences", "(Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;)V", "pushNotificationService", "Lcom/cccis/cccone/services/notification/IBackgroundPushNotificationService;", "getPushNotificationService", "()Lcom/cccis/cccone/services/notification/IBackgroundPushNotificationService;", "setPushNotificationService", "(Lcom/cccis/cccone/services/notification/IBackgroundPushNotificationService;)V", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "notificationSub", "Lkotlinx/coroutines/Job;", "run", "", "onLocationChangedCompleted", "event", "Lcom/cccis/cccone/events/LocationChangedCompleted;", "onHideWorkFileSearchEvent", "Lcom/cccis/cccone/events/HideWorkfileSearchEvent;", "refreshUI", "tasks", "", "Lcom/cccis/cccone/views/home/workerTasks/item/IWorkerTaskItemViewModel;", "onActivated", "onActivityPaused", "Landroid/app/Activity;", "onActivityResumed", "loadWorkerTasks", "isSeeMoreExpandable", "", "isSeeMoreExpanded", "configureSeeMoreView", FirebaseAnalytics.Param.ITEMS, "onExpandClicked", "onItemClick", "Landroid/widget/AdapterView;", Promotion.ACTION_VIEW, "position", "", "id", "", "onWorkerTaskItemSelected", "vm", "Lcom/cccis/cccone/views/home/workerTasks/item/WorkerTaskItemViewModel;", "launchWorkfileFromTask", "idForLaunch", "onWorkfileLaunchedFromWorkerTask", "onDispose", "onActivityDestroyed", "restoreExpanded", "onRestoreInstanceState", "savedInstanceState", "Landroid/os/Bundle;", "onSaveInstanceState", "outBundle", "registerPushNotificationListener", "unregisterPushNotificationListener", "onTaskNotificationReceived", "taskId", "shouldRetry", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkerTasksViewController extends ActivityViewController<BaseActivity, View> implements CoroutineScope, ExpandableCardArrowView.Delegate, AdapterView.OnItemClickListener {
    public static final int $stable = 8;
    private final WorkerTaskTileViewBinding binding;
    private boolean isSeeMoreExpandable;
    private boolean isSeeMoreExpanded;
    private final AdjustableListView listView;
    private Job notificationSub;

    @Inject
    public IRFSharedPreferences preferences;

    @Inject
    public IBackgroundPushNotificationService pushNotificationService;
    private boolean restoreExpanded;
    private final ExpandableCardArrowView seeMoreView;

    @Inject
    public WorkerTasksViewModel workerTasksVM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkerTasksViewController(BaseActivity activity, INavigationController navigationController, ActivityViewController<?, ?> parent) {
        super(activity, R.layout.worker_task_tile_view, navigationController, parent);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(navigationController, "navigationController");
        Intrinsics.checkNotNullParameter(parent, "parent");
        ViewExtensions viewExtensions = ViewExtensions.INSTANCE;
        View view = this.view;
        Intrinsics.checkNotNullExpressionValue(view, "view");
        WorkerTaskTileViewBinding workerTaskTileViewBindingBind = WorkerTaskTileViewBinding.bind(viewExtensions.firstChild(view));
        this.binding = workerTaskTileViewBindingBind;
        ExpandableCardArrowView seeMoreView = workerTaskTileViewBindingBind.seeMoreView;
        Intrinsics.checkNotNullExpressionValue(seeMoreView, "seeMoreView");
        this.seeMoreView = seeMoreView;
        AdjustableListView listView = workerTaskTileViewBindingBind.listView;
        Intrinsics.checkNotNullExpressionValue(listView, "listView");
        this.listView = listView;
    }

    public final WorkerTasksViewModel getWorkerTasksVM() {
        WorkerTasksViewModel workerTasksViewModel = this.workerTasksVM;
        if (workerTasksViewModel != null) {
            return workerTasksViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workerTasksVM");
        return null;
    }

    public final void setWorkerTasksVM(WorkerTasksViewModel workerTasksViewModel) {
        Intrinsics.checkNotNullParameter(workerTasksViewModel, "<set-?>");
        this.workerTasksVM = workerTasksViewModel;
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

    public final IBackgroundPushNotificationService getPushNotificationService() {
        IBackgroundPushNotificationService iBackgroundPushNotificationService = this.pushNotificationService;
        if (iBackgroundPushNotificationService != null) {
            return iBackgroundPushNotificationService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pushNotificationService");
        return null;
    }

    public final void setPushNotificationService(IBackgroundPushNotificationService iBackgroundPushNotificationService) {
        Intrinsics.checkNotNullParameter(iBackgroundPushNotificationService, "<set-?>");
        this.pushNotificationService = iBackgroundPushNotificationService;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        this.seeMoreView.setDelegate(this);
        if (this.listView.getAdapter() == null) {
            refreshUI(CollectionsKt.listOf(new NoWorkerTaskItemViewModel(null, null, 3, null)));
        }
        LiveData<List<IWorkerTaskItemViewModel>> workerTasks = getWorkerTasksVM().getWorkerTasks();
        TActivity tactivity = this.activity;
        Intrinsics.checkNotNull(tactivity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        workerTasks.observe((LifecycleOwner) tactivity, new WorkerTasksViewControllerKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.home.workerTasks.WorkerTasksViewController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkerTasksViewController.run$lambda$0(this.f$0, (List) obj);
            }
        }));
    }

    static final Unit run$lambda$0(WorkerTasksViewController workerTasksViewController, List list) {
        Intrinsics.checkNotNull(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            workerTasksViewController.inject((IWorkerTaskItemViewModel) it.next(), workerTasksViewController.getDaggerComponent());
        }
        workerTasksViewController.refreshUI(list);
        return Unit.INSTANCE;
    }

    @Subscribe
    public final Job onLocationChangedCompleted(LocationChangedCompleted event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return loadWorkerTasks();
    }

    @Subscribe
    public final Job onHideWorkFileSearchEvent(HideWorkfileSearchEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return loadWorkerTasks();
    }

    private final void refreshUI(List<? extends IWorkerTaskItemViewModel> tasks) {
        AdjustableListView adjustableListView = this.listView;
        Context context = this.view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        adjustableListView.setAdapter((ListAdapter) new WorkerTaskListAdapter(context, tasks));
        configureSeeMoreView(tasks);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        this.listView.setOnItemClickListener(this);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onActivityPaused(activity);
        if (activity instanceof MainActivity) {
            unregisterPushNotificationListener();
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof MainActivity) {
            registerPushNotificationListener();
            long workfileIdForLaunch = getPreferences().getWorkfileIdForLaunch();
            if (workfileIdForLaunch != 0) {
                BuildersKt__Builders_commonKt.launch$default(this, null, null, new C10811(workfileIdForLaunch, null), 3, null);
            } else {
                loadWorkerTasks();
            }
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.workerTasks.WorkerTasksViewController$onActivityResumed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkerTasksViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.workerTasks.WorkerTasksViewController$onActivityResumed$1", f = "WorkerTasksViewController.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, nl = {127}, s = {}, v = 2)
    static final class C10811 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $idForLaunch;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10811(long j, Continuation<? super C10811> continuation) {
            super(2, continuation);
            this.$idForLaunch = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkerTasksViewController.this.new C10811(this.$idForLaunch, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10811) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(350L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            WorkerTasksViewController.this.launchWorkfileFromTask(this.$idForLaunch);
            WorkerTasksViewController.this.getPreferences().clearWorkfileIdForLaunch();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.workerTasks.WorkerTasksViewController$loadWorkerTasks$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkerTasksViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.workerTasks.WorkerTasksViewController$loadWorkerTasks$1", f = "WorkerTasksViewController.kt", i = {}, l = {139}, m = "invokeSuspend", n = {}, nl = {140}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkerTasksViewController.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v9 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    Object objLoadWorkerTasks = WorkerTasksViewController.this.getWorkerTasksVM().loadWorkerTasks(this);
                    this = objLoadWorkerTasks;
                    if (objLoadWorkerTasks == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this = this;
                }
            } catch (Exception e) {
                WorkerTasksViewController.this.appDialog.displayError(e, "Failed to get my tasks");
            }
            return Unit.INSTANCE;
        }
    }

    private final Job loadWorkerTasks() {
        return BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(null), 3, null);
    }

    private final void configureSeeMoreView(List<? extends IWorkerTaskItemViewModel> items) {
        ListAdapter adapter = this.listView.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.cccis.framework.ui.android.ListDataSource<com.cccis.cccone.views.home.workerTasks.item.IWorkerTaskItemViewModel>");
        Object syncRoot = ((ListDataSource) adapter).getSyncRoot();
        Intrinsics.checkNotNullExpressionValue(syncRoot, "getSyncRoot(...)");
        synchronized (syncRoot) {
            if (items.size() <= 3) {
                this.isSeeMoreExpandable = false;
                this.seeMoreView.configureInvisible();
                ((ListDataSource) adapter).updateItems(items);
            } else if (this.restoreExpanded) {
                this.restoreExpanded = false;
                this.isSeeMoreExpandable = true;
                this.isSeeMoreExpanded = true;
                this.seeMoreView.configureVisible();
                this.seeMoreView.expand();
                if (items.size() >= 6) {
                    ((ListDataSource) adapter).updateItems(items.subList(0, 6));
                } else {
                    ((ListDataSource) adapter).updateItems(items);
                }
            } else if (this.isSeeMoreExpanded) {
                this.isSeeMoreExpandable = true;
                this.seeMoreView.configureVisible();
                this.seeMoreView.expand();
                if (items.size() >= 6) {
                    ((ListDataSource) adapter).updateItems(items.subList(0, 6));
                } else {
                    ((ListDataSource) adapter).updateItems(items);
                }
            } else {
                this.isSeeMoreExpandable = true;
                this.seeMoreView.configureVisible();
                ((ListDataSource) adapter).updateItems(items.subList(0, 3));
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.views.home.home_main.common.ExpandableCardArrowView.Delegate
    public void onExpandClicked() {
        ListAdapter adapter = this.listView.getAdapter();
        List<IWorkerTaskItemViewModel> value = getWorkerTasksVM().getWorkerTasks().getValue();
        Intrinsics.checkNotNull(value);
        List<IWorkerTaskItemViewModel> list = value;
        if (this.isSeeMoreExpandable) {
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.cccis.framework.ui.android.ListDataSource<com.cccis.cccone.views.home.workerTasks.item.IWorkerTaskItemViewModel>");
            Object syncRoot = ((ListDataSource) adapter).getSyncRoot();
            Intrinsics.checkNotNullExpressionValue(syncRoot, "getSyncRoot(...)");
            synchronized (syncRoot) {
                if (this.isSeeMoreExpanded) {
                    ((ListDataSource) adapter).updateItems(list.subList(0, 3));
                    this.seeMoreView.collapse();
                } else {
                    if (list.size() >= 6) {
                        ((ListDataSource) adapter).updateItems(list.subList(0, 6));
                    } else {
                        ((ListDataSource) adapter).updateItems(list);
                    }
                    this.seeMoreView.expand();
                }
                Unit unit = Unit.INSTANCE;
            }
            this.isSeeMoreExpanded = !this.isSeeMoreExpanded;
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        Object item = this.listView.getAdapter().getItem(position);
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.cccis.cccone.views.home.workerTasks.item.IWorkerTaskItemViewModel");
        IWorkerTaskItemViewModel iWorkerTaskItemViewModel = (IWorkerTaskItemViewModel) item;
        if (iWorkerTaskItemViewModel instanceof WorkerTaskItemViewModel) {
            onWorkerTaskItemSelected((WorkerTaskItemViewModel) iWorkerTaskItemViewModel);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onWorkerTaskItemSelected(WorkerTaskItemViewModel vm) {
        WorkfileSearchResult workfileSearchResult;
        TaskEditMode taskEditModeFindTaskEditMode = TaskEditMode.INSTANCE.findTaskEditMode(getWorkerTasksVM().getITaskService(), vm.getTask());
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        WorkerTask task = vm.getTask();
        Integer serviceWriterWorkerID = null;
        Long repairOrderID = vm.getSearchResultItem() != null ? vm.getTask().getRepairOrderID() : null;
        int repairFacilityId = getWorkerTasksVM().getRepairFacilityId();
        boolean zIsUserTechnician = getWorkerTasksVM().isUserTechnician();
        WorkFileSearchItemViewModel searchResultItem = vm.getSearchResultItem();
        if (searchResultItem != null && (workfileSearchResult = searchResultItem.searchResult) != null) {
            serviceWriterWorkerID = workfileSearchResult.getServiceWriterWorkerID();
        }
        WorkfileTaskDetailActivityKt.startEditTaskActivity(activity, task, taskEditModeFindTaskEditMode, repairOrderID, repairFacilityId, zIsUserTechnician, serviceWriterWorkerID, vm.getRoJobNumber(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void launchWorkfileFromTask(long idForLaunch) {
        WorkFileSearchItemViewModel workFileSearchResultItem = getWorkerTasksVM().getWorkFileSearchResultItem(idForLaunch);
        if (workFileSearchResultItem != null) {
            AppointmentsViewControllerKt.launchWorkfile(this, workFileSearchResultItem, new WorkerTasksViewController$launchWorkfileFromTask$1$1(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onWorkfileLaunchedFromWorkerTask() {
        this.analyticsService.mo11317trackEvent("Workfile", EventNames.EVENT_NAME_WORKFILE_LAUNCHED, OpenWorkfileSource.MyTasks.toString());
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        getWorkerTasksVM().getWorkerTasks().removeObservers((LifecycleOwner) this.activity);
        getWorkerTasksVM().dispose();
        super.onDispose();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof MainActivity) {
            JobKt__JobKt.cancel$default(getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onRestoreInstanceState(Bundle savedInstanceState) throws Exception {
        super.onRestoreInstanceState(savedInstanceState);
        this.restoreExpanded = savedInstanceState != null ? savedInstanceState.getBoolean("worker_task_expand_key") : false;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onSaveInstanceState(Bundle outBundle) {
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        super.onSaveInstanceState(outBundle);
        outBundle.putBoolean("worker_task_expand_key", this.isSeeMoreExpanded);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.workerTasks.WorkerTasksViewController$registerPushNotificationListener$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkerTasksViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.workerTasks.WorkerTasksViewController$registerPushNotificationListener$1", f = "WorkerTasksViewController.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, nl = {281}, s = {}, v = 2)
    static final class C10831 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C10831(Continuation<? super C10831> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkerTasksViewController.this.new C10831(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10831) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final Flow<Notification> notifications = WorkerTasksViewController.this.getPushNotificationService().getNotifications();
                final Flow<Notification> flow = new Flow<Notification>() { // from class: com.cccis.cccone.views.home.workerTasks.WorkerTasksViewController$registerPushNotificationListener$1$invokeSuspend$$inlined$filter$1
                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector<? super Notification> flowCollector, Continuation continuation) {
                        Object objCollect = notifications.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.cccis.cccone.views.home.workerTasks.WorkerTasksViewController$registerPushNotificationListener$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ FlowCollector $this_unsafeFlow;

                        /* JADX INFO: renamed from: com.cccis.cccone.views.home.workerTasks.WorkerTasksViewController$registerPushNotificationListener$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                        @DebugMetadata(c = "com.cccis.cccone.views.home.workerTasks.WorkerTasksViewController$registerPushNotificationListener$1$invokeSuspend$$inlined$filter$1$2", f = "WorkerTasksViewController.kt", i = {0, 0, 0, 0, 0}, l = {217}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {219}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            int I$0;
                            Object L$0;
                            Object L$1;
                            Object L$2;
                            Object L$3;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector) {
                            this.$this_unsafeFlow = flowCollector;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.label -= Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                            Object obj2 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = anonymousClass1.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.$this_unsafeFlow;
                                Notification notification = (Notification) obj;
                                if ((notification instanceof TaskNotification) && !((TaskNotification) notification).getIsHandled()) {
                                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                    anonymousClass1.I$0 = 0;
                                    anonymousClass1.label = 1;
                                    if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                int i2 = anonymousClass1.I$0;
                                Object obj3 = anonymousClass1.L$2;
                                Object obj4 = anonymousClass1.L$0;
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                    }
                };
                Flow<TaskNotification> flow2 = new Flow<TaskNotification>() { // from class: com.cccis.cccone.views.home.workerTasks.WorkerTasksViewController$registerPushNotificationListener$1$invokeSuspend$$inlined$map$1
                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector<? super TaskNotification> flowCollector, Continuation continuation) {
                        Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.cccis.cccone.views.home.workerTasks.WorkerTasksViewController$registerPushNotificationListener$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ FlowCollector $this_unsafeFlow;

                        /* JADX INFO: renamed from: com.cccis.cccone.views.home.workerTasks.WorkerTasksViewController$registerPushNotificationListener$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                        @DebugMetadata(c = "com.cccis.cccone.views.home.workerTasks.WorkerTasksViewController$registerPushNotificationListener$1$invokeSuspend$$inlined$map$1$2", f = "WorkerTasksViewController.kt", i = {0, 0, 0, 0, 0}, l = {217}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {47}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            int I$0;
                            Object L$0;
                            Object L$1;
                            Object L$2;
                            Object L$3;
                            Object L$4;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector) {
                            this.$this_unsafeFlow = flowCollector;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.label -= Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                            Object obj2 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = anonymousClass1.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.$this_unsafeFlow;
                                Notification notification = (Notification) obj;
                                Intrinsics.checkNotNull(notification, "null cannot be cast to non-null type com.cccis.cccone.services.notification.TaskNotification");
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                if (flowCollector.emit((TaskNotification) notification, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                int i2 = anonymousClass1.I$0;
                                Object obj3 = anonymousClass1.L$2;
                                Object obj4 = anonymousClass1.L$0;
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                    }
                };
                final WorkerTasksViewController workerTasksViewController = WorkerTasksViewController.this;
                this.label = 1;
                if (flow2.collect(new FlowCollector() { // from class: com.cccis.cccone.views.home.workerTasks.WorkerTasksViewController.registerPushNotificationListener.1.3
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((TaskNotification) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(TaskNotification taskNotification, Continuation<? super Unit> continuation) {
                        taskNotification.setHandled(true);
                        Tracer.traceDebug("New Task Notification received: TaskId = " + taskNotification.getTaskId(), new Object[0]);
                        WorkerTasksViewController.onTaskNotificationReceived$default(workerTasksViewController, taskNotification.getTaskId(), false, 2, null);
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    private final void registerPushNotificationListener() {
        this.notificationSub = BuildersKt__Builders_commonKt.launch$default(this, null, null, new C10831(null), 3, null);
    }

    private final void unregisterPushNotificationListener() {
        Job job = this.notificationSub;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.workerTasks.WorkerTasksViewController$onTaskNotificationReceived$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkerTasksViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.workerTasks.WorkerTasksViewController$onTaskNotificationReceived$1", f = "WorkerTasksViewController.kt", i = {}, l = {291}, m = "invokeSuspend", n = {}, nl = {292}, s = {}, v = 2)
    static final class C10821 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $taskId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10821(long j, Continuation<? super C10821> continuation) {
            super(2, continuation);
            this.$taskId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkerTasksViewController.this.new C10821(this.$taskId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10821) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = WorkerTasksViewController.this.getWorkerTasksVM().getTaskByIdAsync(this.$taskId, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                WorkerTaskItemViewModel workerTaskItemViewModel = (WorkerTaskItemViewModel) obj;
                WorkerTasksViewController.this.onWorkerTaskItemSelected(workerTaskItemViewModel);
                if (workerTaskItemViewModel.getTask().getRepairOrderID() != null && workerTaskItemViewModel.getSearchResultItem() == null) {
                    Tracer.traceError(new CCCBusinessLogicException("Task workfile unavailable", null, 0, 6, null), "No workfile found for the task which has an associated repairOrderId", new Object[0]);
                }
                return Unit.INSTANCE;
            } catch (Exception e) {
                CCCHttpException innerCCCHttpException = CCCHttpExceptionKt.getInnerCCCHttpException(e);
                if (innerCCCHttpException == null || innerCCCHttpException.getHttpStatusCode() != 404) {
                    WorkerTasksViewController.this.appDialog.displayError(new CCCException("An error occurred while retrieving task " + this.$taskId + " from a notification event.", e), "Failed to get task from notification");
                    throw e;
                }
                WorkerTasksViewController.this.appDialog.displayError(new CCCBusinessLogicException("Task could not be retrieved by taskId: " + this.$taskId + " from a notification event.  Most likely user doesn't have access to the repair facility for which the task is associated with.", e, 0, 4, null), "The task was not found in any of the repair facilities", "Unable to open task");
                throw e;
            }
        }
    }

    static /* synthetic */ void onTaskNotificationReceived$default(WorkerTasksViewController workerTasksViewController, long j, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        workerTasksViewController.onTaskNotificationReceived(j, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onTaskNotificationReceived(long taskId, boolean shouldRetry) {
        CoroutineScope uiThreadScope = CoroutineApplicationScope.INSTANCE.getUiThreadScope();
        Bus eventBus = this.eventBus;
        Intrinsics.checkNotNullExpressionValue(eventBus, "eventBus");
        CoroutineScope_ReauthKt.launchWithRetryOnReauth(uiThreadScope, eventBus, new C10821(taskId, null), new AnonymousClass2(shouldRetry, this, taskId, null));
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.workerTasks.WorkerTasksViewController$onTaskNotificationReceived$2, reason: invalid class name */
    /* JADX INFO: compiled from: WorkerTasksViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.workerTasks.WorkerTasksViewController$onTaskNotificationReceived$2", f = "WorkerTasksViewController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $shouldRetry;
        final /* synthetic */ long $taskId;
        int label;
        final /* synthetic */ WorkerTasksViewController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(boolean z, WorkerTasksViewController workerTasksViewController, long j, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$shouldRetry = z;
            this.this$0 = workerTasksViewController;
            this.$taskId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$shouldRetry, this.this$0, this.$taskId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$shouldRetry) {
                this.this$0.onTaskNotificationReceived(this.$taskId, false);
            }
            return Unit.INSTANCE;
        }
    }
}
