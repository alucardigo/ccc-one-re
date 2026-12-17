package com.cccis.cccone.views.workFile.areas.workOrders;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.airbnb.epoxy.EpoxyController;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.cccis.cccone.R;
import com.cccis.cccone.WorkfileWorkordersFooterBindingModel_;
import com.cccis.cccone.WorkfileWorkordersHeaderBindingModel_;
import com.cccis.cccone.WorkfileWorkordersLineItemBindingModel_;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.constants.ScreenNames;
import com.cccis.cccone.databinding.WorkfileTabWorkOrdersBinding;
import com.cccis.cccone.services.workfile.WorkOrdersError;
import com.cccis.cccone.services.workfile.WorkOrdersErrorType;
import com.cccis.cccone.services.workfile.WorkfileError;
import com.cccis.cccone.services.workfile.WorkfileErrorKt;
import com.cccis.cccone.views.workFile.IWorkfileAreaViewController;
import com.cccis.cccone.views.workFile.WorkfileTabItemIdentifier;
import com.cccis.cccone.views.workFile.WorkfileViewController;
import com.cccis.cccone.views.workFile.areas.common.tab.WorkfileTabViewController;
import com.cccis.cccone.views.workFile.areas.workOrders.details.WorkOrderDetailsActivityKt;
import com.cccis.cccone.views.workFile.areas.workOrders.details.WorkOrderDetailsFinalItemDto;
import com.cccis.framework.core.android.objectModel.IDisposable;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.extensions.View_UtilKt;
import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import com.cccis.framework.ui.ViewExtensions;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.List;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: WorkOrdersViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010'\u001a\u00020(H\u0014J\b\u0010)\u001a\u00020(H\u0014J\b\u0010*\u001a\u00020(H\u0002J\u000e\u0010+\u001a\u00020(H\u0082@¢\u0006\u0002\u0010,J\u0014\u0010-\u001a\u00020(2\n\u0010.\u001a\u00060/j\u0002`0H\u0002J \u00101\u001a\u00020(2\n\u0010.\u001a\u00060/j\u0002`02\n\b\u0002\u00102\u001a\u0004\u0018\u000103H\u0002J\u0010\u00104\u001a\u00020(2\u0006\u00105\u001a\u00020\u0018H\u0002JA\u00106\u001a\u00020(2\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010>2\b\u0010@\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0002\u0010AJ\u0014\u0010B\u001a\u00020(2\n\u0010.\u001a\u00060/j\u0002`0H\u0002JO\u0010C\u001a\u00020(2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020F0E2\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010G\u001a\u00020<2\u0006\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010>2\b\u0010@\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0002\u0010HJ\b\u0010I\u001a\u00020(H\u0014R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020$X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006J"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/workOrders/WorkOrdersViewController;", "Lcom/cccis/cccone/views/workFile/areas/common/tab/WorkfileTabViewController;", "Lcom/cccis/cccone/views/workFile/IWorkfileAreaViewController;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/cccis/cccone/views/workFile/areas/workOrders/IWorkOrdersCommandHandler;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;)V", "binding", "Lcom/cccis/cccone/databinding/WorkfileTabWorkOrdersBinding;", "emptyWorkOrdersView", "Landroid/widget/LinearLayout;", "recyclerView", "Lcom/airbnb/epoxy/EpoxyRecyclerView;", "workOrdersErrorText", "Landroid/widget/TextView;", "job", "Lkotlinx/coroutines/CompletableJob;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/workOrders/IWorkOrdersViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/workFile/areas/workOrders/IWorkOrdersViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/workFile/areas/workOrders/IWorkOrdersViewModel;)V", "analytics", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "getAnalytics", "()Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "setAnalytics", "(Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", "tabId", "Lcom/cccis/cccone/views/workFile/WorkfileTabItemIdentifier;", "getTabId", "()Lcom/cccis/cccone/views/workFile/WorkfileTabItemIdentifier;", "run", "", "onActivated", "launchWorkOrdersRequest", "loadWorkOrders", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateErrorMessage", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Ljava/lang/Exception;", "Lkotlin/Exception;", "onWorkOrdersLoadError", "onUserReauthenticated", "Lcom/cccis/framework/core/common/objectmodel/Action;", "renderCards", "vm", "loadWorkOrderDetails", "laborAssignmentId", "", "workerName", "", "shouldShowAssignedHours", "", "workerType", "", "teamType", "payType", "(JLjava/lang/String;ZILjava/lang/Integer;Ljava/lang/Integer;)V", "onWorkOrderDetailsLoadError", "onWorkOrderDetailsLoadSuccess", FirebaseAnalytics.Param.ITEMS, "", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsFinalItemDto;", "showLaborAsUnits", "(Ljava/util/List;Ljava/lang/String;ZZILjava/lang/Integer;Ljava/lang/Integer;)V", "onDispose", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkOrdersViewController extends WorkfileTabViewController implements IWorkfileAreaViewController, CoroutineScope, IWorkOrdersCommandHandler {
    public static final int $stable = 8;

    @Inject
    public IAnalyticsService analytics;
    private final WorkfileTabWorkOrdersBinding binding;
    private final CoroutineContext coroutineContext;
    private final LinearLayout emptyWorkOrdersView;
    private final CompletableJob job;
    private final EpoxyRecyclerView recyclerView;
    private final WorkfileTabItemIdentifier tabId;

    @Inject
    public IWorkOrdersViewModel viewModel;
    private final TextView workOrdersErrorText;

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewController$loadWorkOrders$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkOrdersViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewController", f = "WorkOrdersViewController.kt", i = {0, 0, 0, 0, 0, 0}, l = {79}, m = "loadWorkOrders", n = {"$this$letUsing$iv", "disposable$iv$iv", "loadingVC", "$i$f$letUsing", "$i$f$using", "$i$a$-letUsing-WorkOrdersViewController$loadWorkOrders$2"}, nl = {81}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "I$2"}, v = 2)
    static final class C11921 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C11921(Continuation<? super C11921> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkOrdersViewController.this.loadWorkOrders(this);
        }
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
    }

    public static final /* synthetic */ void access$onWorkOrderDetailsLoadError(WorkOrdersViewController workOrdersViewController, Exception exc) {
        workOrdersViewController.onWorkOrderDetailsLoadError(exc);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOrdersViewController(BaseActivity activity) {
        super(activity, R.layout.workfile_tab_work_orders, (INavigationController) null, (WorkfileViewController) null, 12, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(activity, "activity");
        ViewExtensions viewExtensions = ViewExtensions.INSTANCE;
        View view = this.view;
        Intrinsics.checkNotNullExpressionValue(view, "view");
        WorkfileTabWorkOrdersBinding workfileTabWorkOrdersBindingBind = WorkfileTabWorkOrdersBinding.bind(viewExtensions.firstChild(view));
        Intrinsics.checkNotNullExpressionValue(workfileTabWorkOrdersBindingBind, "bind(...)");
        this.binding = workfileTabWorkOrdersBindingBind;
        LinearLayout emptyWorkOrdersView = workfileTabWorkOrdersBindingBind.emptyWorkOrdersView;
        Intrinsics.checkNotNullExpressionValue(emptyWorkOrdersView, "emptyWorkOrdersView");
        this.emptyWorkOrdersView = emptyWorkOrdersView;
        EpoxyRecyclerView recyclerView = workfileTabWorkOrdersBindingBind.recyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        this.recyclerView = recyclerView;
        TextView workOrdersErrorText = workfileTabWorkOrdersBindingBind.workOrdersErrorText;
        Intrinsics.checkNotNullExpressionValue(workOrdersErrorText, "workOrdersErrorText");
        this.workOrdersErrorText = workOrdersErrorText;
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.job = completableJobJob$default;
        this.coroutineContext = completableJobJob$default.plus(Dispatchers.getMain());
        this.tabId = WorkfileTabItemIdentifier.WorkOrders;
        this.title = getTabId().title();
        setScreenName(ScreenNames.SCREEN_NAME_WORKFILE_WORK_ORDERS);
        setIconResourceId(Integer.valueOf(R.drawable.vehicle_tab_icon));
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.tab.WorkfileTabViewController, kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    public final IWorkOrdersViewModel getViewModel() {
        IWorkOrdersViewModel iWorkOrdersViewModel = this.viewModel;
        if (iWorkOrdersViewModel != null) {
            return iWorkOrdersViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(IWorkOrdersViewModel iWorkOrdersViewModel) {
        Intrinsics.checkNotNullParameter(iWorkOrdersViewModel, "<set-?>");
        this.viewModel = iWorkOrdersViewModel;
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

    @Override // com.cccis.cccone.views.workFile.IWorkfileAreaViewController
    public WorkfileTabItemIdentifier getTabId() {
        return this.tabId;
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.tab.WorkfileTabViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        if (getViewModel().getWorkOrdersLoadRequestCompleted().get()) {
            return;
        }
        launchWorkOrdersRequest();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewController$launchWorkOrdersRequest$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkOrdersViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewController$launchWorkOrdersRequest$1", f = "WorkOrdersViewController.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkOrdersViewController.this.new AnonymousClass1(continuation);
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
                if (WorkOrdersViewController.this.loadWorkOrders(this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void launchWorkOrdersRequest() {
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain(), null, new AnonymousClass1(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x009b A[Catch: all -> 0x003f, Exception -> 0x0042, TryCatch #3 {Exception -> 0x0042, blocks: (B:12:0x003b, B:26:0x0090, B:28:0x009b, B:30:0x00a9, B:31:0x00af), top: B:49:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a9 A[Catch: all -> 0x003f, Exception -> 0x0042, TryCatch #3 {Exception -> 0x0042, blocks: (B:12:0x003b, B:26:0x0090, B:28:0x009b, B:30:0x00a9, B:31:0x00af), top: B:49:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00af A[Catch: all -> 0x003f, Exception -> 0x0042, TRY_LEAVE, TryCatch #3 {Exception -> 0x0042, blocks: (B:12:0x003b, B:26:0x0090, B:28:0x009b, B:30:0x00a9, B:31:0x00af), top: B:49:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.cccis.framework.core.android.objectModel.IDisposable, int] */
    public final Object loadWorkOrders(Continuation<? super Unit> continuation) {
        C11921 c11921;
        LoadingViewController loadingViewControllerCreate;
        LoadingViewController loadingViewController;
        Exception e;
        WorkOrdersError workOrdersError;
        if (continuation instanceof C11921) {
            c11921 = (C11921) continuation;
            if ((c11921.label & Integer.MIN_VALUE) != 0) {
                c11921.label -= Integer.MIN_VALUE;
            } else {
                c11921 = new C11921(continuation);
            }
        } else {
            c11921 = new C11921(continuation);
        }
        Object obj = c11921.result;
        LoadingViewController coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r2 = c11921.label;
        try {
            try {
                if (r2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    LoadingViewController.Companion companion = LoadingViewController.INSTANCE;
                    Activity activity = this.activity;
                    Intrinsics.checkNotNullExpressionValue(activity, "activity");
                    loadingViewControllerCreate = companion.create(activity, WorkOrdersViewControllerKt.WORK_ORDERS_LOADING_MESSAGE);
                    LoadingViewController loadingViewController2 = loadingViewControllerCreate;
                    loadingViewController2.show();
                    try {
                        CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                        WorkOrdersViewController$loadWorkOrders$2$workOrdersError$1 workOrdersViewController$loadWorkOrders$2$workOrdersError$1 = new WorkOrdersViewController$loadWorkOrders$2$workOrdersError$1(this, null);
                        c11921.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewControllerCreate);
                        c11921.L$1 = loadingViewControllerCreate;
                        c11921.L$2 = loadingViewController2;
                        c11921.I$0 = 0;
                        c11921.I$1 = 0;
                        c11921.I$2 = 0;
                        c11921.label = 1;
                        Object objWithContext = BuildersKt.withContext(coroutineDispatcher, workOrdersViewController$loadWorkOrders$2$workOrdersError$1, c11921);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        loadingViewController = loadingViewController2;
                        obj = objWithContext;
                        workOrdersError = (WorkOrdersError) obj;
                        renderCards(getViewModel());
                        if (workOrdersError != null) {
                            updateErrorMessage(workOrdersError);
                            if (workOrdersError.getType() == WorkOrdersErrorType.NoWorkOrders) {
                                updateErrorMessage(workOrdersError);
                            } else {
                                onWorkOrdersLoadError$default(this, workOrdersError, null, 2, null);
                            }
                        }
                    } catch (Exception e2) {
                        loadingViewController = loadingViewController2;
                        e = e2;
                        renderCards(getViewModel());
                        onWorkOrdersLoadError(e, new Action() { // from class: com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewController$$ExternalSyntheticLambda0
                            @Override // com.cccis.framework.core.common.objectmodel.Action
                            public final void invoke() {
                                this.f$0.launchWorkOrdersRequest();
                            }
                        });
                    } catch (Throwable th) {
                        th = th;
                        coroutine_suspended = loadingViewController2;
                        LoadingViewController.hide$default(coroutine_suspended, false, null, 3, null);
                        throw th;
                    }
                } else {
                    if (r2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i = c11921.I$2;
                    int i2 = c11921.I$1;
                    int i3 = c11921.I$0;
                    loadingViewController = (LoadingViewController) c11921.L$2;
                    loadingViewControllerCreate = (IDisposable) c11921.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                        workOrdersError = (WorkOrdersError) obj;
                        renderCards(getViewModel());
                        if (workOrdersError != null) {
                            updateErrorMessage(workOrdersError);
                            if (workOrdersError.getType() == WorkOrdersErrorType.NoWorkOrders) {
                                updateErrorMessage(workOrdersError);
                            } else {
                                onWorkOrdersLoadError$default(this, workOrdersError, null, 2, null);
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                        renderCards(getViewModel());
                        onWorkOrdersLoadError(e, new Action() { // from class: com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewController$$ExternalSyntheticLambda0
                            @Override // com.cccis.framework.core.common.objectmodel.Action
                            public final void invoke() {
                                this.f$0.launchWorkOrdersRequest();
                            }
                        });
                    }
                }
                LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
                Unit unit = Unit.INSTANCE;
                loadingViewControllerCreate.dispose();
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                r2.dispose();
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private final void updateErrorMessage(Exception error) {
        this.workOrdersErrorText.setText(ExceptionUtilExtensions.INSTANCE.isNetworkError(error) ? WorkfileErrorKt.NoInternetErrorMessage : getViewModel().getEmptyWorkOrdersErrorText());
    }

    static /* synthetic */ void onWorkOrdersLoadError$default(WorkOrdersViewController workOrdersViewController, Exception exc, Action action, int i, Object obj) {
        if ((i & 2) != 0) {
            action = null;
        }
        workOrdersViewController.onWorkOrdersLoadError(exc, action);
    }

    private final void onWorkOrdersLoadError(final Exception error, final Action onUserReauthenticated) {
        updateErrorMessage(error);
        this.appDialog.displayError(error, WorkOrdersViewControllerKt.WORK_ORDERS_ERROR_MESSAGE, null, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewController$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                WorkOrdersViewController.onWorkOrdersLoadError$lambda$0(error, onUserReauthenticated, dialogInterface);
            }
        });
    }

    static final void onWorkOrdersLoadError$lambda$0(Exception exc, Action action, DialogInterface dialogInterface) {
        if (!ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(exc) || action == null) {
            return;
        }
        action.invoke();
    }

    private final void renderCards(final IWorkOrdersViewModel vm) {
        if (!vm.getWorkOrders().isEmpty()) {
            this.recyclerView.withModels(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewController$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WorkOrdersViewController.renderCards$lambda$0(vm, this, (EpoxyController) obj);
                }
            });
            View_UtilKt.hide(this.emptyWorkOrdersView);
            View_UtilKt.show(this.recyclerView);
        } else {
            View_UtilKt.show(this.emptyWorkOrdersView);
            View_UtilKt.hide(this.recyclerView);
        }
    }

    static final Unit renderCards$lambda$0(IWorkOrdersViewModel iWorkOrdersViewModel, WorkOrdersViewController workOrdersViewController, EpoxyController withModels) {
        Intrinsics.checkNotNullParameter(withModels, "$this$withModels");
        EpoxyController epoxyController = withModels;
        WorkfileWorkordersHeaderBindingModel_ workfileWorkordersHeaderBindingModel_ = new WorkfileWorkordersHeaderBindingModel_();
        workfileWorkordersHeaderBindingModel_.mo10571id((CharSequence) "WorkOrders-Header");
        epoxyController.add(workfileWorkordersHeaderBindingModel_);
        int i = 0;
        for (Object obj : iWorkOrdersViewModel.getWorkOrders()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            WorkfileWorkordersLineItemBindingModel_ workfileWorkordersLineItemBindingModel_ = new WorkfileWorkordersLineItemBindingModel_();
            WorkfileWorkordersLineItemBindingModel_ workfileWorkordersLineItemBindingModel_2 = workfileWorkordersLineItemBindingModel_;
            workfileWorkordersLineItemBindingModel_2.mo10579id((CharSequence) ("WorkOrders-LineItem-" + i));
            workfileWorkordersLineItemBindingModel_2.viewModel((WorkOrderViewModel) obj);
            workfileWorkordersLineItemBindingModel_2.commandHandler((IWorkOrdersCommandHandler) workOrdersViewController);
            epoxyController.add(workfileWorkordersLineItemBindingModel_);
            i = i2;
        }
        WorkfileWorkordersFooterBindingModel_ workfileWorkordersFooterBindingModel_ = new WorkfileWorkordersFooterBindingModel_();
        workfileWorkordersFooterBindingModel_.mo10563id((CharSequence) "WorkOrders-Footer");
        epoxyController.add(workfileWorkordersFooterBindingModel_);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewController$loadWorkOrderDetails$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkOrdersViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewController$loadWorkOrderDetails$1", f = "WorkOrdersViewController.kt", i = {0, 0, 0, 0, 0, 0}, l = {156}, m = "invokeSuspend", n = {"$this$letUsing$iv", "disposable$iv$iv", "loadingVC", "$i$f$letUsing", "$i$f$using", "$i$a$-letUsing-WorkOrdersViewController$loadWorkOrderDetails$1$1"}, nl = {160}, s = {"L$0", "L$5", "L$6", "I$1", "I$2", "I$3"}, v = 2)
    static final class C11911 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $laborAssignmentId;
        final /* synthetic */ Integer $payType;
        final /* synthetic */ boolean $shouldShowAssignedHours;
        final /* synthetic */ Integer $teamType;
        final /* synthetic */ String $workerName;
        final /* synthetic */ int $workerType;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11911(long j, String str, boolean z, int i, Integer num, Integer num2, Continuation<? super C11911> continuation) {
            super(2, continuation);
            this.$laborAssignmentId = j;
            this.$workerName = str;
            this.$shouldShowAssignedHours = z;
            this.$workerType = i;
            this.$teamType = num;
            this.$payType = num2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkOrdersViewController.this.new C11911(this.$laborAssignmentId, this.$workerName, this.$shouldShowAssignedHours, this.$workerType, this.$teamType, this.$payType, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11911) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Throwable th;
            LoadingViewController loadingViewControllerCreate;
            final WorkOrdersViewController workOrdersViewController;
            boolean z;
            LoadingViewController loadingViewController;
            final Exception exc;
            final int i;
            final WorkOrdersViewController workOrdersViewController2;
            final Integer num;
            IDisposable iDisposable;
            final String str;
            final Integer num2;
            LoadingViewController loadingViewController2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    LoadingViewController.Companion companion = LoadingViewController.INSTANCE;
                    Activity activity = WorkOrdersViewController.this.activity;
                    Intrinsics.checkNotNullExpressionValue(activity, "access$getActivity$p$s156292919(...)");
                    loadingViewControllerCreate = companion.create(activity, WorkOrdersViewControllerKt.WORK_ORDER_DETAILS_LOADING_MESSAGE);
                    workOrdersViewController = WorkOrdersViewController.this;
                    long j = this.$laborAssignmentId;
                    String str2 = this.$workerName;
                    z = this.$shouldShowAssignedHours;
                    int i3 = this.$workerType;
                    Integer num3 = this.$teamType;
                    Integer num4 = this.$payType;
                    loadingViewController = loadingViewControllerCreate;
                    loadingViewController.show();
                    try {
                        CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                        WorkOrdersViewController$loadWorkOrderDetails$1$1$parcelDataOrError$1 workOrdersViewController$loadWorkOrderDetails$1$1$parcelDataOrError$1 = new WorkOrdersViewController$loadWorkOrderDetails$1$1$parcelDataOrError$1(workOrdersViewController, j, null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewControllerCreate);
                        this.L$1 = workOrdersViewController;
                        this.L$2 = str2;
                        this.L$3 = num3;
                        this.L$4 = num4;
                        this.L$5 = loadingViewControllerCreate;
                        this.L$6 = loadingViewController;
                        this.Z$0 = z;
                        this.I$0 = i3;
                        this.I$1 = 0;
                        this.I$2 = 0;
                        this.I$3 = 0;
                        this.label = 1;
                        Object objWithContext = BuildersKt.withContext(coroutineDispatcher, workOrdersViewController$loadWorkOrderDetails$1$1$parcelDataOrError$1, this);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i = i3;
                        workOrdersViewController2 = workOrdersViewController;
                        num = num4;
                        obj = objWithContext;
                        iDisposable = loadingViewControllerCreate;
                        str = str2;
                        num2 = num3;
                    } catch (Exception e) {
                        exc = e;
                        loadingViewController2 = loadingViewController;
                        loadingViewController2.hide(new Action() { // from class: com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewController$loadWorkOrderDetails$1$$ExternalSyntheticLambda1
                            @Override // com.cccis.framework.core.common.objectmodel.Action
                            public final void invoke() {
                                WorkOrdersViewController.access$onWorkOrderDetailsLoadError(workOrdersViewController, exc);
                            }
                        });
                        Unit unit = Unit.INSTANCE;
                        loadingViewControllerCreate.dispose();
                        return Unit.INSTANCE;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i4 = this.I$0;
                    z = this.Z$0;
                    loadingViewController2 = (LoadingViewController) this.L$6;
                    loadingViewControllerCreate = (IDisposable) this.L$5;
                    Integer num5 = (Integer) this.L$4;
                    Integer num6 = (Integer) this.L$3;
                    String str3 = (String) this.L$2;
                    workOrdersViewController = (WorkOrdersViewController) this.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                        loadingViewController = loadingViewController2;
                        iDisposable = loadingViewControllerCreate;
                        str = str3;
                        workOrdersViewController2 = workOrdersViewController;
                        num = num5;
                        num2 = num6;
                        i = i4;
                    } catch (Exception e2) {
                        exc = e2;
                        loadingViewController2.hide(new Action() { // from class: com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewController$loadWorkOrderDetails$1$$ExternalSyntheticLambda1
                            @Override // com.cccis.framework.core.common.objectmodel.Action
                            public final void invoke() {
                                WorkOrdersViewController.access$onWorkOrderDetailsLoadError(workOrdersViewController, exc);
                            }
                        });
                    }
                }
                final boolean z2 = z;
                try {
                    final ParcelDataOrError parcelDataOrError = (ParcelDataOrError) obj;
                    loadingViewController.hide(new Action() { // from class: com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewController$loadWorkOrderDetails$1$$ExternalSyntheticLambda0
                        @Override // com.cccis.framework.core.common.objectmodel.Action
                        public final void invoke() {
                            WorkOrdersViewController.C11911.invokeSuspend$lambda$0$0(parcelDataOrError, workOrdersViewController2, str, z2, i, num2, num);
                        }
                    });
                    loadingViewControllerCreate = iDisposable;
                } catch (Exception e3) {
                    loadingViewControllerCreate = iDisposable;
                    exc = e3;
                    workOrdersViewController = workOrdersViewController2;
                    loadingViewController2 = loadingViewController;
                    loadingViewController2.hide(new Action() { // from class: com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewController$loadWorkOrderDetails$1$$ExternalSyntheticLambda1
                        @Override // com.cccis.framework.core.common.objectmodel.Action
                        public final void invoke() {
                            WorkOrdersViewController.access$onWorkOrderDetailsLoadError(workOrdersViewController, exc);
                        }
                    });
                } catch (Throwable th2) {
                    loadingViewControllerCreate = iDisposable;
                    th = th2;
                    loadingViewControllerCreate.dispose();
                    throw th;
                }
                Unit unit2 = Unit.INSTANCE;
                loadingViewControllerCreate.dispose();
                return Unit.INSTANCE;
            } catch (Throwable th3) {
                th = th3;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0$0(ParcelDataOrError parcelDataOrError, WorkOrdersViewController workOrdersViewController, String str, boolean z, int i, Integer num, Integer num2) {
            if (parcelDataOrError.getResult() != null) {
                workOrdersViewController.onWorkOrderDetailsLoadSuccess(parcelDataOrError.getResult(), str, z, workOrdersViewController.getViewModel().getViewLaborAsUnits(), i, num, num2);
                return;
            }
            WorkfileError error = parcelDataOrError.getError();
            Intrinsics.checkNotNull(error);
            workOrdersViewController.onWorkOrderDetailsLoadError(error);
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.workOrders.IWorkOrdersCommandHandler
    public void loadWorkOrderDetails(long laborAssignmentId, String workerName, boolean shouldShowAssignedHours, int workerType, Integer teamType, Integer payType) {
        Intrinsics.checkNotNullParameter(workerName, "workerName");
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain(), null, new C11911(laborAssignmentId, workerName, shouldShowAssignedHours, workerType, teamType, payType, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onWorkOrderDetailsLoadError(Exception error) {
        this.appDialog.displayError(error, WorkOrdersViewControllerKt.WORK_ORDER_DETAILS_ERROR_MESSAGE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onWorkOrderDetailsLoadSuccess(List<WorkOrderDetailsFinalItemDto> items, String workerName, boolean shouldShowAssignedHours, boolean showLaborAsUnits, int workerType, Integer teamType, Integer payType) {
        Context activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        Intrinsics.checkNotNull(items, "null cannot be cast to non-null type java.util.ArrayList<com.cccis.cccone.views.workFile.areas.workOrders.details.WorkOrderDetailsFinalItemDto>");
        WorkOrderDetailsActivityKt.startWorkOrderDetailsActivity(activity, (ArrayList) items, workerName, shouldShowAssignedHours, showLaborAsUnits, workerType, teamType, payType);
        getAnalytics().mo11315track(new WorkOrderViewed(getViewModel().getUserType()));
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        this.recyclerView.setAdapter(null);
        super.onDispose();
    }
}
