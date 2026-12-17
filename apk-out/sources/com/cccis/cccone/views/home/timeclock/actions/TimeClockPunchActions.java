package com.cccis.cccone.views.home.timeclock.actions;

import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.ViewModelStore;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.errors.TimeClockError;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.util.PunchValidationErrorModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.util.PunchValidationException;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.PunchProcessType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.punchConfirmation.PunchInConfirmationModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeViewModel;
import com.cccis.cccone.views.home.timeclock.TimeClockLoadingRunnerKt;
import com.cccis.cccone.xrfmobile.core.ui.SharedViewModelStoreOwner;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.google.firebase.messaging.Constants;
import external.sdk.pendo.io.mozilla.javascript.Context;
import external.sdk.pendo.io.mozilla.javascript.Token;
import io.ktor.http.LinkHeader;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import sdk.pendo.io.network.responses.AuthTokenErrorResponse;

/* JADX INFO: compiled from: TimeClockPunchActions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\"\u001a\u00020!2\b\u0010#\u001a\u0004\u0018\u00010\u0016J\u0010\u0010$\u001a\u00020!2\b\u0010#\u001a\u0004\u0018\u00010\u0019J\u0010\u0010%\u001a\u00020!2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0012J\u0006\u0010&\u001a\u00020!J\u0006\u0010'\u001a\u00020!J\u0006\u0010(\u001a\u00020!J\u0006\u0010)\u001a\u00020!J\u0006\u0010*\u001a\u00020!J\u0006\u0010+\u001a\u00020!J\u0006\u0010,\u001a\u00020!J\u0006\u0010-\u001a\u00020!J\u000e\u0010.\u001a\u00020!H\u0082@¢\u0006\u0002\u0010/J\u0016\u00100\u001a\u00020!2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204J3\u00105\u001a\u00020!2\u0006\u00106\u001a\u00020\u000b2\u001c\u00107\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020:09\u0012\u0006\u0012\u0004\u0018\u00010\u000108H\u0002¢\u0006\u0002\u0010;J0\u0010<\u001a\u00020!2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u000b2\u0010\b\u0002\u0010@\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 H\u0082@¢\u0006\u0002\u0010AJZ\u0010B\u001a\u0004\u0018\u0001HC\"\u0004\b\u0000\u0010C2\u0006\u0010D\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u000b2\u0014\b\u0002\u0010E\u001a\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020F082\u001c\u0010G\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002HC09\u0012\u0006\u0012\u0004\u0018\u00010\u000108H\u0086@¢\u0006\u0002\u0010HJ+\u0010I\u001a\u00020!2\u001c\u0010G\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020!09\u0012\u0006\u0012\u0004\u0018\u00010\u000108H\u0002¢\u0006\u0002\u0010JR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0019\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0016\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006K"}, d2 = {"Lcom/cccis/cccone/views/home/timeclock/actions/TimeClockPunchActions;", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardViewModel;", "loadingVC", "Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "defaultLoadingTitle", "", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "<init>", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardViewModel;Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;Lcom/cccis/framework/ui/android/ApplicationDialog;Lkotlinx/coroutines/CoroutineScope;Ljava/lang/String;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", "selectPunchTypeViewModel", "Landroidx/compose/runtime/MutableState;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeViewModel;", "getSelectPunchTypeViewModel", "()Landroidx/compose/runtime/MutableState;", "confirmationModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/punchConfirmation/PunchInConfirmationModel;", "getConfirmationModel", "punchValidationError", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/util/PunchValidationErrorModel;", "getPunchValidationError", "selectPunchTypeOwner", "Lcom/cccis/cccone/xrfmobile/core/ui/SharedViewModelStoreOwner;", "activeAction", "Lkotlinx/coroutines/Job;", "pendingRetry", "Lkotlin/Function0;", "", "setConfirmationModel", "model", "setPunchValidationError", "setSelectPunchTypeViewModel", "dispose", "onClockIn", "onBreak", "onResume", "onSwitchWork", "onClockOut", "onRefresh", "retryLastPunch", "refreshTimeClockDataInternal", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPunchSelected", "item", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "process", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/PunchProcessType;", "runPunchOptions", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, NotificationCompat.CATEGORY_CALL, "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeModel;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "handleError", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "message", "retry", "(Ljava/lang/Throwable;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runActionsWithLoading", "T", LinkHeader.Parameters.Title, "rethrow", "", "block", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchAction", "(Lkotlin/jvm/functions/Function1;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeClockPunchActions {
    public static final int $stable = 8;
    private Job activeAction;
    private final IAnalyticsService analyticsService;
    private final ApplicationDialog appDialog;
    private final MutableState<PunchInConfirmationModel> confirmationModel;
    private final String defaultLoadingTitle;
    private final LoadingViewController loadingVC;
    private Function0<Unit> pendingRetry;
    private final MutableState<PunchValidationErrorModel> punchValidationError;
    private final CoroutineScope scope;
    private SharedViewModelStoreOwner<SelectPunchTypeViewModel> selectPunchTypeOwner;
    private final MutableState<SelectPunchTypeViewModel> selectPunchTypeViewModel;
    private final TimeClockHomeCardViewModel viewModel;

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions$handleError$1, reason: invalid class name */
    /* JADX INFO: compiled from: TimeClockPunchActions.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions", f = "TimeClockPunchActions.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4}, l = {191, 196, ComposerKt.reuseKey, 210, 219}, m = "handleError", n = {Constants.IPC_BUNDLE_KEY_SEND_ERROR, "message", "retry", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "message", "retry", "errorModel", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "message", "retry", "mappedError", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, Constants.IPC_BUNDLE_KEY_SEND_ERROR, "message", "retry", "mappedError", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, Constants.IPC_BUNDLE_KEY_SEND_ERROR, "message", "retry", "mappedError", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE}, nl = {193, 198, 209, 211, 221}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TimeClockPunchActions.this.handleError(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions$refreshTimeClockDataInternal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimeClockPunchActions.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions", f = "TimeClockPunchActions.kt", i = {1, 1, 1}, l = {134, 139}, m = "refreshTimeClockDataInternal", n = {"refreshed", "ex", "$i$a$-let-TimeClockPunchActions$refreshTimeClockDataInternal$2"}, nl = {137, 140}, s = {"L$0", "L$1", "I$0"}, v = 2)
    static final class C10781 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C10781(Continuation<? super C10781> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TimeClockPunchActions.this.refreshTimeClockDataInternal(this);
        }
    }

    static final boolean runActionsWithLoading$lambda$0(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return false;
    }

    public TimeClockPunchActions(TimeClockHomeCardViewModel viewModel, LoadingViewController loadingVC, ApplicationDialog appDialog, CoroutineScope scope, String defaultLoadingTitle, IAnalyticsService iAnalyticsService) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(loadingVC, "loadingVC");
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(defaultLoadingTitle, "defaultLoadingTitle");
        this.viewModel = viewModel;
        this.loadingVC = loadingVC;
        this.appDialog = appDialog;
        this.scope = scope;
        this.defaultLoadingTitle = defaultLoadingTitle;
        this.analyticsService = iAnalyticsService;
        this.selectPunchTypeViewModel = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.confirmationModel = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.punchValidationError = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    public /* synthetic */ TimeClockPunchActions(TimeClockHomeCardViewModel timeClockHomeCardViewModel, LoadingViewController loadingViewController, ApplicationDialog applicationDialog, CoroutineScope coroutineScope, String str, IAnalyticsService iAnalyticsService, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(timeClockHomeCardViewModel, loadingViewController, applicationDialog, coroutineScope, (i & 16) != 0 ? "Loading ..." : str, (i & 32) != 0 ? null : iAnalyticsService);
    }

    public final MutableState<SelectPunchTypeViewModel> getSelectPunchTypeViewModel() {
        return this.selectPunchTypeViewModel;
    }

    public final MutableState<PunchInConfirmationModel> getConfirmationModel() {
        return this.confirmationModel;
    }

    public final MutableState<PunchValidationErrorModel> getPunchValidationError() {
        return this.punchValidationError;
    }

    public final void setConfirmationModel(PunchInConfirmationModel model) {
        this.confirmationModel.setValue(model);
    }

    public final void setPunchValidationError(PunchValidationErrorModel model) {
        if (model == null) {
            this.pendingRetry = null;
        }
        this.punchValidationError.setValue(model);
    }

    public final void setSelectPunchTypeViewModel(SelectPunchTypeViewModel viewModel) {
        ViewModelStore viewModelStore;
        if (this.selectPunchTypeViewModel.getValue() == viewModel) {
            return;
        }
        SharedViewModelStoreOwner<SelectPunchTypeViewModel> sharedViewModelStoreOwner = this.selectPunchTypeOwner;
        if (sharedViewModelStoreOwner != null && (viewModelStore = sharedViewModelStoreOwner.getViewModelStore()) != null) {
            viewModelStore.clear();
        }
        this.selectPunchTypeOwner = viewModel != null ? new SharedViewModelStoreOwner<>(viewModel) : null;
        this.selectPunchTypeViewModel.setValue(viewModel);
    }

    public final void dispose() {
        Job job = this.activeAction;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        setSelectPunchTypeViewModel(null);
        setConfirmationModel(null);
        setPunchValidationError(null);
        this.loadingVC.dispose();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions$onClockIn$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimeClockPunchActions.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeModel;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions$onClockIn$1", f = "TimeClockPunchActions.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C10721 extends SuspendLambda implements Function1<Continuation<? super SelectPunchTypeModel>, Object> {
        int label;

        C10721(Continuation<? super C10721> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return TimeClockPunchActions.this.new C10721(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super SelectPunchTypeModel> continuation) {
            return ((C10721) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            Object objOnStartClockIn = TimeClockPunchActions.this.viewModel.onStartClockIn(this);
            return objOnStartClockIn == coroutine_suspended ? coroutine_suspended : objOnStartClockIn;
        }
    }

    public final void onClockIn() {
        IAnalyticsService iAnalyticsService = this.analyticsService;
        if (iAnalyticsService != null) {
            iAnalyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_HOME, EventNames.EVENT_NAME_TIMECLOCK_CLOCKIN_START, "");
        }
        runPunchOptions("Unable to load punch options.", new C10721(null));
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions$onBreak$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimeClockPunchActions.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeModel;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions$onBreak$1", f = "TimeClockPunchActions.kt", i = {}, l = {98}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C10711 extends SuspendLambda implements Function1<Continuation<? super SelectPunchTypeModel>, Object> {
        int label;

        C10711(Continuation<? super C10711> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return TimeClockPunchActions.this.new C10711(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super SelectPunchTypeModel> continuation) {
            return ((C10711) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            Object objOnStartBreak = TimeClockPunchActions.this.viewModel.onStartBreak(this);
            return objOnStartBreak == coroutine_suspended ? coroutine_suspended : objOnStartBreak;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions$onResume$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimeClockPunchActions.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeModel;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions$onResume$1", f = "TimeClockPunchActions.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C10761 extends SuspendLambda implements Function1<Continuation<? super SelectPunchTypeModel>, Object> {
        int label;

        C10761(Continuation<? super C10761> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return TimeClockPunchActions.this.new C10761(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super SelectPunchTypeModel> continuation) {
            return ((C10761) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            Object objOnResume = TimeClockPunchActions.this.viewModel.onResume(this);
            return objOnResume == coroutine_suspended ? coroutine_suspended : objOnResume;
        }
    }

    public final void onBreak() {
        runPunchOptions("Unable to load punch options.", new C10711(null));
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions$onSwitchWork$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimeClockPunchActions.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeModel;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions$onSwitchWork$1", f = "TimeClockPunchActions.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C10771 extends SuspendLambda implements Function1<Continuation<? super SelectPunchTypeModel>, Object> {
        int label;

        C10771(Continuation<? super C10771> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return TimeClockPunchActions.this.new C10771(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super SelectPunchTypeModel> continuation) {
            return ((C10771) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            Object objOnSwitchWork = TimeClockPunchActions.this.viewModel.onSwitchWork(this);
            return objOnSwitchWork == coroutine_suspended ? coroutine_suspended : objOnSwitchWork;
        }
    }

    public final void onResume() {
        runPunchOptions("Unable to resume work.", new C10761(null));
    }

    public final void onSwitchWork() {
        runPunchOptions("Unable to switch work.", new C10771(null));
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions$onClockOut$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimeClockPunchActions.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions$onClockOut$1", f = "TimeClockPunchActions.kt", i = {1, 3}, l = {106, 107, 116, 113, 116, 116}, m = "invokeSuspend", n = {"coordinates", "ex"}, nl = {107, 115, 118, 115, 118, 119}, s = {"L$0", "L$0"}, v = 2)
    static final class C10731 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C10731(Continuation<? super C10731> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return TimeClockPunchActions.this.new C10731(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C10731) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0088  */
        /* JADX WARN: Code duplicated, block: B:30:0x0094  */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00a6, code lost:
        
            if (r7.this$0.loadingVC.hideAsync(r7) == r0) goto L48;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00e7, code lost:
        
            if (r7.this$0.loadingVC.hideAsync(r7) == r0) goto L48;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 292
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions.C10731.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions$onClockOut$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: TimeClockPunchActions.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        static final /* synthetic */ class C01191 extends FunctionReferenceImpl implements Function0<Unit> {
            C01191(Object obj) {
                super(0, obj, TimeClockPunchActions.class, "onClockOut", "onClockOut()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((TimeClockPunchActions) this.receiver).onClockOut();
            }
        }
    }

    public final void onClockOut() {
        launchAction(new C10731(null));
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions$onRefresh$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimeClockPunchActions.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions$onRefresh$1", f = "TimeClockPunchActions.kt", i = {}, l = {123}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C10751 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        C10751(Continuation<? super C10751> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return TimeClockPunchActions.this.new C10751(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C10751) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (TimeClockPunchActions.this.refreshTimeClockDataInternal(this) == coroutine_suspended) {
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

    public final void onRefresh() {
        launchAction(new C10751(null));
    }

    public final void retryLastPunch() {
        Function0<Unit> function0 = this.pendingRetry;
        if (function0 == null) {
            return;
        }
        this.pendingRetry = null;
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a4, code lost:
    
        if (com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync$default(r1, r2, "Unable to refresh data.", null, r5, 4, null) == r0) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object refreshTimeClockDataInternal(kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions.C10781
            if (r0 == 0) goto L14
            r0 = r12
            com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions$refreshTimeClockDataInternal$1 r0 = (com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions.C10781) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r12 = r0.label
            int r12 = r12 - r2
            r0.label = r12
            goto L19
        L14:
            com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions$refreshTimeClockDataInternal$1 r0 = new com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions$refreshTimeClockDataInternal$1
            r0.<init>(r12)
        L19:
            r5 = r0
            java.lang.Object r12 = r5.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r9 = 0
            r10 = 2
            r2 = 1
            if (r1 == 0) goto L47
            if (r1 == r2) goto L42
            if (r1 != r10) goto L3a
            int r11 = r5.I$0
            java.lang.Object r11 = r5.L$1
            java.lang.Exception r11 = (java.lang.Exception) r11
            java.lang.Object r11 = r5.L$0
            kotlin.Unit r11 = (kotlin.Unit) r11
            kotlin.ResultKt.throwOnFailure(r12)
            goto La7
        L3a:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L42:
            kotlin.ResultKt.throwOnFailure(r12)
            r1 = r11
            goto L66
        L47:
            kotlin.ResultKt.throwOnFailure(r12)
            r12 = r2
            java.lang.String r2 = r11.defaultLoadingTitle
            com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions$refreshTimeClockDataInternal$refreshed$1 r1 = new com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions$refreshTimeClockDataInternal$refreshed$1
            r1.<init>(r11, r9)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r5.label = r12
            java.lang.String r3 = "Unable to refresh data."
            r4 = 0
            r7 = 4
            r8 = 0
            r6 = r5
            r5 = r1
            r1 = r11
            java.lang.Object r12 = runActionsWithLoading$default(r1, r2, r3, r4, r5, r6, r7, r8)
            r5 = r6
            if (r12 != r0) goto L66
            goto La6
        L66:
            kotlin.Unit r12 = (kotlin.Unit) r12
            if (r12 == 0) goto La7
            com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel r11 = r1.viewModel
            com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ITimeClockContentBaseModel r11 = r11.getContentModel()
            boolean r2 = r11 instanceof com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ITimeClockErrorContentModel
            if (r2 == 0) goto L77
            r9 = r11
            com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ITimeClockErrorContentModel r9 = (com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ITimeClockErrorContentModel) r9
        L77:
            if (r9 == 0) goto La7
            java.lang.Exception r11 = r9.getException()
            if (r11 == 0) goto La7
            com.cccis.framework.ui.android.ApplicationDialog r1 = r1.appDialog
            com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory$Companion r2 = com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory.INSTANCE
            r3 = r11
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            java.lang.Throwable r2 = r2.createError(r3)
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
            r5.L$0 = r12
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r5.L$1 = r11
            r11 = 0
            r5.I$0 = r11
            r5.label = r10
            java.lang.String r3 = "Unable to refresh data."
            r4 = 0
            r6 = 4
            r7 = 0
            java.lang.Object r11 = com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync$default(r1, r2, r3, r4, r5, r6, r7)
            if (r11 != r0) goto La7
        La6:
            return r0
        La7:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions.refreshTimeClockDataInternal(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions$onPunchSelected$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimeClockPunchActions.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions$onPunchSelected$1", f = "TimeClockPunchActions.kt", i = {1, 1, 2}, l = {147, Token.WITHEXPR, 170}, m = "invokeSuspend", n = {"ex", "errorModel", "ex"}, nl = {155, Token.COMMENT, Token.TEMPLATE_LITERAL_SUBST}, s = {"L$0", "L$1", "L$0"}, v = 2)
    static final class C10741 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ PunchTypeItem $item;
        final /* synthetic */ PunchProcessType $process;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10741(PunchProcessType punchProcessType, PunchTypeItem punchTypeItem, Continuation<? super C10741> continuation) {
            super(1, continuation);
            this.$process = punchProcessType;
            this.$item = punchTypeItem;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return TimeClockPunchActions.this.new C10741(this.$process, this.$item, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C10741) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x008b, code lost:
        
            if (com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions.handleError$default(r13.this$0, r0, "Unable to clock in at the moment.", null, r13, 4, null) == r1) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00bd, code lost:
        
            if (com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync$default(r2.appDialog, com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory.INSTANCE.createError(r0), "Unable to clock in at the moment.", null, r13, 4, null) == r1) goto L33;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 217
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions.C10741.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        static final boolean invokeSuspend$lambda$0(Throwable th) {
            return (th instanceof PunchValidationException) || (th instanceof TimeClockError);
        }

        static final Unit invokeSuspend$lambda$1(TimeClockPunchActions timeClockPunchActions, PunchTypeItem punchTypeItem, PunchProcessType punchProcessType) {
            timeClockPunchActions.onPunchSelected(punchTypeItem, punchProcessType);
            return Unit.INSTANCE;
        }
    }

    public final void onPunchSelected(PunchTypeItem item, PunchProcessType process) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(process, "process");
        launchAction(new C10741(process, item, null));
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions$runPunchOptions$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimeClockPunchActions.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions$runPunchOptions$1", f = "TimeClockPunchActions.kt", i = {}, l = {177}, m = "invokeSuspend", n = {}, nl = {Context.VERSION_1_8}, s = {}, v = 2)
    static final class C10791 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super SelectPunchTypeModel>, Object> $call;
        final /* synthetic */ String $errorMessage;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C10791(String str, Function1<? super Continuation<? super SelectPunchTypeModel>, ? extends Object> function1, Continuation<? super C10791> continuation) {
            super(1, continuation);
            this.$errorMessage = str;
            this.$call = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return TimeClockPunchActions.this.new C10791(this.$errorMessage, this.$call, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C10791) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TimeClockPunchActions timeClockPunchActions = TimeClockPunchActions.this;
                this.label = 1;
                obj = TimeClockPunchActions.runActionsWithLoading$default(timeClockPunchActions, timeClockPunchActions.defaultLoadingTitle, this.$errorMessage, null, new TimeClockPunchActions$runPunchOptions$1$result$1(this.$call, null), this, 4, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            SelectPunchTypeModel selectPunchTypeModel = (SelectPunchTypeModel) obj;
            if (selectPunchTypeModel != null) {
                TimeClockPunchActions.this.setSelectPunchTypeViewModel(null);
                TimeClockPunchActions.this.setSelectPunchTypeViewModel(new SelectPunchTypeViewModel(selectPunchTypeModel));
            }
            return Unit.INSTANCE;
        }
    }

    private final void runPunchOptions(String errorMessage, Function1<? super Continuation<? super SelectPunchTypeModel>, ? extends Object> call) {
        launchAction(new C10791(errorMessage, call, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:57:0x0196 A[PHI: r3 r4 r5 r6 r8
  0x0196: PHI (r3v15 java.lang.String) = (r3v14 java.lang.String), (r3v22 java.lang.String) binds: [B:55:0x0193, B:18:0x0059] A[DONT_GENERATE, DONT_INLINE]
  0x0196: PHI (r4v6 java.lang.Throwable) = (r4v5 java.lang.Throwable), (r4v10 java.lang.Throwable) binds: [B:55:0x0193, B:18:0x0059] A[DONT_GENERATE, DONT_INLINE]
  0x0196: PHI (r5v13 kotlin.jvm.functions.Function0<kotlin.Unit>) = (r5v12 kotlin.jvm.functions.Function0<kotlin.Unit>), (r5v17 kotlin.jvm.functions.Function0<kotlin.Unit>) binds: [B:55:0x0193, B:18:0x0059] A[DONT_GENERATE, DONT_INLINE]
  0x0196: PHI (r6v9 java.lang.String) = (r6v8 java.lang.String), (r6v15 java.lang.String) binds: [B:55:0x0193, B:18:0x0059] A[DONT_GENERATE, DONT_INLINE]
  0x0196: PHI (r8v10 java.lang.Throwable) = (r8v9 java.lang.Throwable), (r8v17 java.lang.Throwable) binds: [B:55:0x0193, B:18:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x019a  */
    /* JADX WARN: Code duplicated, block: B:61:0x019e  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0119, code lost:
    
        if (com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync$default(r3, r0, r6, null, r7, 4, null) == r2) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01cd, code lost:
    
        if (refreshTimeClockDataInternal(r7) == r2) goto L67;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object handleError(java.lang.Throwable r18, java.lang.String r19, kotlin.jvm.functions.Function0<kotlin.Unit> r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            Method dump skipped, instruction units count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions.handleError(java.lang.Throwable, java.lang.String, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object handleError$default(TimeClockPunchActions timeClockPunchActions, Throwable th, String str, Function0 function0, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = null;
        }
        return timeClockPunchActions.handleError(th, str, function0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object runActionsWithLoading$default(TimeClockPunchActions timeClockPunchActions, String str, String str2, Function1 function1, Function1 function2, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(TimeClockPunchActions.runActionsWithLoading$lambda$0((Throwable) obj2));
                }
            };
        }
        return timeClockPunchActions.runActionsWithLoading(str, str2, function1, function2, continuation);
    }

    public final <T> Object runActionsWithLoading(String str, String str2, Function1<? super Throwable, Boolean> function1, Function1<? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        return TimeClockLoadingRunnerKt.runWithLoading(this.loadingVC, this.appDialog, str, str2, this.defaultLoadingTitle, function1, function2, continuation);
    }

    private final void launchAction(Function1<? super Continuation<? super Unit>, ? extends Object> block) {
        Job job = this.activeAction;
        if (job == null || !job.isActive()) {
            this.activeAction = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C10701(block, this, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions$launchAction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimeClockPunchActions.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions$launchAction$1", f = "TimeClockPunchActions.kt", i = {}, l = {244}, m = "invokeSuspend", n = {}, nl = {246}, s = {}, v = 2)
    static final class C10701 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> $block;
        int label;
        final /* synthetic */ TimeClockPunchActions this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C10701(Function1<? super Continuation<? super Unit>, ? extends Object> function1, TimeClockPunchActions timeClockPunchActions, Continuation<? super C10701> continuation) {
            super(2, continuation);
            this.$block = function1;
            this.this$0 = timeClockPunchActions;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C10701(this.$block, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10701) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, kotlin.Unit] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function1<Continuation<? super Unit>, Object> function1 = this.$block;
                    this.label = 1;
                    if (function1.invoke(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.this$0.activeAction = null;
                this = Unit.INSTANCE;
                return this;
            } catch (Throwable th) {
                this.this$0.activeAction = null;
                throw th;
            }
        }
    }
}
