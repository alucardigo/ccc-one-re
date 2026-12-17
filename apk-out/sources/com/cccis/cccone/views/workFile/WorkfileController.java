package com.cccis.cccone.views.workFile;

import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import androidx.lifecycle.LifecycleOwner;
import com.cccis.cccone.R;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.businessLogic.WorkfileState;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.LockInformation;
import com.cccis.cccone.p002domainobjects.UserLockInformation;
import com.cccis.cccone.rfmobilex.workfilecommon.events.WorkfileDismissedEvent;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.WorkfileVehicleTabViewModel;
import com.cccis.cccone.views.workFile.common.WorkfileLockPromptProvider;
import com.cccis.cccone.views.workFile.models.WorkFileModel;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.cccone.xrfmobile.core.messaging.EventBus;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.INavigationController;
import com.cccis.framework.ui.android.IViewControllerNavigatationListener;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.squareup.otto.Bus;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: WorkfileController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011Jj\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00172\b\b\u0002\u0010\u001d\u001a\u00020\u00172\b\b\u0002\u0010\u001e\u001a\u00020\u00172\b\b\u0002\u0010\u001f\u001a\u00020\u00172\b\b\u0002\u0010 \u001a\u00020\u00172\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"H\u0086@¢\u0006\u0002\u0010$J>\u0010%\u001a\u00020\u00172\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"H\u0082@¢\u0006\u0002\u0010(J\u0016\u0010)\u001a\u00020#*\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\u001c\u0010*\u001a\u00020#*\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0082@¢\u0006\u0002\u0010+J\b\u0010,\u001a\u00020#H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/cccis/cccone/views/workFile/WorkfileController;", "Lorg/koin/core/component/KoinComponent;", "context", "Landroid/content/Context;", "viewModel", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "eventBus", "Lcom/squareup/otto/Bus;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "workfileLockPromptProvider", "Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;", "<init>", "(Landroid/content/Context;Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;Lcom/squareup/otto/Bus;Lcom/cccis/framework/ui/android/ApplicationDialog;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;)V", "getViewModel", "()Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;)V", "saveWorkfile", "", "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/cccis/framework/ui/android/IViewControllerNavigatationListener;", "saveVehicleOptions", "showSaveDialog", "shouldCloseSession", "isJumpstarting", "shouldDismiss", "onDismissed", "Lkotlin/Function0;", "", "(Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/framework/ui/android/IViewControllerNavigatationListener;ZZZZZLkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showCantSaveDialog", "lockInfo", "Lcom/cccis/cccone/domainobjects/LockInformation;", "(Lcom/cccis/cccone/domainobjects/LockInformation;Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/framework/ui/android/IViewControllerNavigatationListener;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pop", "popAsync", "(Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/framework/ui/android/IViewControllerNavigatationListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "publishWorkfileDismissedEvent", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileController implements KoinComponent {
    public static final int $stable = 8;
    private final IAnalyticsService analyticsService;
    private final ApplicationDialog appDialog;
    private final Context context;
    private final Bus eventBus;
    private WorkfileViewModel viewModel;
    private final IWorkfileBusinessLogic workfileBusinessLogic;
    private final WorkfileLockPromptProvider workfileLockPromptProvider;

    /* JADX WARN: Multi-variable type inference failed */
    public WorkfileController(Context context, WorkfileViewModel viewModel, IWorkfileBusinessLogic workfileBusinessLogic, Bus eventBus, ApplicationDialog appDialog, IAnalyticsService analyticsService, WorkfileLockPromptProvider workfileLockPromptProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(workfileBusinessLogic, "workfileBusinessLogic");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(workfileLockPromptProvider, "workfileLockPromptProvider");
        this.context = context;
        this.viewModel = viewModel;
        this.workfileBusinessLogic = workfileBusinessLogic;
        this.eventBus = eventBus;
        this.appDialog = appDialog;
        this.analyticsService = analyticsService;
        this.workfileLockPromptProvider = workfileLockPromptProvider;
        WorkfileState workfileState = workfileBusinessLogic.getWorkfileState();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        workfileState.observe((LifecycleOwner) context, new WorkfileController$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.WorkfileController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileController._init_$lambda$0(this.f$0, (WorkFileModel) obj);
            }
        }));
    }

    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }

    public final WorkfileViewModel getViewModel() {
        return this.viewModel;
    }

    public final void setViewModel(WorkfileViewModel workfileViewModel) {
        Intrinsics.checkNotNullParameter(workfileViewModel, "<set-?>");
        this.viewModel = workfileViewModel;
    }

    static final Unit _init_$lambda$0(WorkfileController workfileController, WorkFileModel workFileModel) {
        WorkfileVehicleTabViewModel vehicleViewModel = workfileController.viewModel.getVehicleViewModel();
        Intrinsics.checkNotNull(workFileModel);
        vehicleViewModel.refreshState(workFileModel);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object saveWorkfile$default(WorkfileController workfileController, INavigationController iNavigationController, IViewControllerNavigatationListener iViewControllerNavigatationListener, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, Function0 function0, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            iNavigationController = null;
        }
        if ((i & 2) != 0) {
            iViewControllerNavigatationListener = null;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            z2 = true;
        }
        if ((i & 16) != 0) {
            z3 = true;
        }
        if ((i & 32) != 0) {
            z4 = false;
        }
        if ((i & 64) != 0) {
            z5 = true;
        }
        if ((i & 128) != 0) {
            function0 = null;
        }
        return workfileController.saveWorkfile(iNavigationController, iViewControllerNavigatationListener, z, z2, z3, z4, z5, function0, continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.WorkfileController$saveWorkfile$2, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.WorkfileController$saveWorkfile$2", f = "WorkfileController.kt", i = {1, 1, 1, 2, 3, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6}, l = {57, 73, 86, 90, 98, 108, 113}, m = "invokeSuspend", n = {"response", "wf", "$i$a$-let-WorkfileController$saveWorkfile$2$1", "response", "response", "response", "result", "response", "result", "saveWFResponse", "wf", "$i$a$-let-WorkfileController$saveWorkfile$2$2", "$i$a$-let-WorkfileController$saveWorkfile$2$2$1", "response", "result", "saveWFResponse", "$i$a$-let-WorkfileController$saveWorkfile$2$2"}, nl = {62, 74, 87, 92, 104, 109, 115}, s = {"L$0", "L$1", "I$0", "L$0", "L$0", "L$0", "L$1", "L$0", "L$1", "L$6", "L$7", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ boolean $isJumpstarting;
        final /* synthetic */ IViewControllerNavigatationListener $listener;
        final /* synthetic */ INavigationController $navigator;
        final /* synthetic */ Function0<Unit> $onDismissed;
        final /* synthetic */ boolean $saveVehicleOptions;
        final /* synthetic */ boolean $shouldCloseSession;
        final /* synthetic */ boolean $shouldDismiss;
        final /* synthetic */ boolean $showSaveDialog;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, Function0<Unit> function0, INavigationController iNavigationController, IViewControllerNavigatationListener iViewControllerNavigatationListener, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$saveVehicleOptions = z;
            this.$showSaveDialog = z2;
            this.$shouldCloseSession = z3;
            this.$isJumpstarting = z4;
            this.$shouldDismiss = z5;
            this.$onDismissed = function0;
            this.$navigator = iNavigationController;
            this.$listener = iViewControllerNavigatationListener;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileController.this.new AnonymousClass2(this.$saveVehicleOptions, this.$showSaveDialog, this.$shouldCloseSession, this.$isJumpstarting, this.$shouldDismiss, this.$onDismissed, this.$navigator, this.$listener, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x00ac  */
        /* JADX WARN: Code duplicated, block: B:20:0x00b8  */
        /* JADX WARN: Code duplicated, block: B:22:0x00c6  */
        /* JADX WARN: Code duplicated, block: B:24:0x00cb  */
        /* JADX WARN: Code duplicated, block: B:26:0x00d1  */
        /* JADX WARN: Code duplicated, block: B:28:0x00d7  */
        /* JADX WARN: Code duplicated, block: B:33:0x0106  */
        /* JADX WARN: Code duplicated, block: B:35:0x010f  */
        /* JADX WARN: Code duplicated, block: B:38:0x0116  */
        /* JADX WARN: Code duplicated, block: B:41:0x0122  */
        /* JADX WARN: Code duplicated, block: B:43:0x0130  */
        /* JADX WARN: Code duplicated, block: B:48:0x0153  */
        /* JADX WARN: Code duplicated, block: B:51:0x0173 A[PHI: r2 r5
  0x0173: PHI (r2v13 com.cccis.cccone.domainobjects.WorkfileWithLockResponse) = 
  (r2v4 com.cccis.cccone.domainobjects.WorkfileWithLockResponse)
  (r2v15 com.cccis.cccone.domainobjects.WorkfileWithLockResponse)
 binds: [B:49:0x016f, B:9:0x005e] A[DONT_GENERATE, DONT_INLINE]
  0x0173: PHI (r5v9 java.lang.Object) = (r5v7 java.lang.Object), (r5v11 java.lang.Object) binds: [B:49:0x016f, B:9:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:53:0x0179  */
        /* JADX WARN: Code duplicated, block: B:55:0x017e  */
        /* JADX WARN: Code duplicated, block: B:57:0x0182  */
        /* JADX WARN: Code duplicated, block: B:60:0x01af  */
        /* JADX WARN: Code duplicated, block: B:63:0x01b6  */
        /* JADX WARN: Code duplicated, block: B:65:0x01c4  */
        /* JADX WARN: Code duplicated, block: B:70:0x0207  */
        /* JADX WARN: Code duplicated, block: B:72:0x020c  */
        /* JADX WARN: Code duplicated, block: B:77:0x023a  */
        /* JADX WARN: Code duplicated, block: B:79:0x023f  */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x00fe, code lost:
        
            if (com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel_PredictTotalLossKt.attemptPredictTotalLoss(r6, r17) == r1) goto L74;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x014a, code lost:
        
            if (r6.showCantSaveDialog(r2.getLockInformation(), r17.$navigator, r17.$listener, r17.$onDismissed, r17) == r1) goto L74;
         */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x0232, code lost:
        
            if (r8.popAsync(r6, r5, r17) == r1) goto L74;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 602
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.WorkfileController.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final Object saveWorkfile(INavigationController iNavigationController, IViewControllerNavigatationListener iViewControllerNavigatationListener, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, Function0<Unit> function0, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(z, z2, z3, z4, z5, function0, iNavigationController, iViewControllerNavigatationListener, null), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object showCantSaveDialog$default(WorkfileController workfileController, LockInformation lockInformation, INavigationController iNavigationController, IViewControllerNavigatationListener iViewControllerNavigatationListener, Function0 function0, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            function0 = null;
        }
        return workfileController.showCantSaveDialog(lockInformation, iNavigationController, iViewControllerNavigatationListener, function0, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pop(INavigationController iNavigationController, IViewControllerNavigatationListener iViewControllerNavigatationListener) {
        if (iViewControllerNavigatationListener != null) {
            iNavigationController.removeListener(iViewControllerNavigatationListener);
        }
        iNavigationController.popViewController();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object popAsync(INavigationController iNavigationController, IViewControllerNavigatationListener iViewControllerNavigatationListener, Continuation<? super Unit> continuation) {
        if (iViewControllerNavigatationListener != null) {
            iNavigationController.removeListener(iViewControllerNavigatationListener);
        }
        Object objPopViewControllerAsync = iNavigationController.popViewControllerAsync(continuation);
        return objPopViewControllerAsync == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objPopViewControllerAsync : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void publishWorkfileDismissedEvent() {
        Scope rootScope;
        WorkfileController workfileController = this;
        if (workfileController instanceof KoinScopeComponent) {
            rootScope = ((KoinScopeComponent) workfileController).getScope();
        } else {
            rootScope = workfileController.getKoin().getScopeRegistry().getRootScope();
        }
        ((EventBus) rootScope.get(Reflection.getOrCreateKotlinClass(EventBus.class), null, null)).publish(new WorkfileDismissedEvent(this.viewModel.getId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object showCantSaveDialog(LockInformation lockInformation, final INavigationController iNavigationController, final IViewControllerNavigatationListener iViewControllerNavigatationListener, final Function0<Unit> function0, Continuation<? super Boolean> continuation) {
        String displayName;
        UserLockInformation lockedByUser;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        if (lockInformation == null || (lockedByUser = lockInformation.getLockedByUser()) == null || (displayName = lockedByUser.getDisplayName()) == null) {
            displayName = "someone else";
        }
        String str = displayName;
        String string = this.context.getResources().getString(R.string.workfile_is_checked_out_by, str);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str2 = string;
        SpannableString spannableString = new SpannableString(str2);
        spannableString.setSpan(new StyleSpan(1), StringsKt.indexOf$default((CharSequence) str2, str, 0, false, 6, (Object) null), StringsKt.indexOf$default((CharSequence) str2, str, 0, false, 6, (Object) null) + str.length(), 18);
        this.appDialog.displayPositiveDialog(R.string.unable_to_save_changes, spannableString, com.cccis.framework.ui.R.string.ok, new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.workFile.WorkfileController$showCantSaveDialog$2$1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.this$0.publishWorkfileDismissedEvent();
                Function0<Unit> function1 = function0;
                if (function1 != null) {
                    function1.invoke();
                }
                INavigationController iNavigationController2 = iNavigationController;
                if (iNavigationController2 != null) {
                    this.this$0.pop(iNavigationController2, iViewControllerNavigatationListener);
                }
                CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl2;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m12054constructorimpl(true));
            }
        });
        this.analyticsService.mo11317trackEvent("Workfile", EventNames.EVENT_NAME_WORKFILE_LOCKED_DIALOG, "No Permission");
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
