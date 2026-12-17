package com.cccis.cccone.views.workFile.areas.vehicleOption;

import android.content.DialogInterface;
import com.cccis.cccone.app.error.Exception_ExtKt;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.services.estimating.EaaSErrorFactoryKt;
import com.cccis.cccone.services.estimating.EaaSSessionOpenConflictError;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.VehicleOptionsData;
import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkfileVehicleOptionViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.vehicleOption.WorkfileVehicleOptionViewController$refresh$1$1", f = "WorkfileVehicleOptionViewController.kt", i = {0, 1, 2}, l = {133, 138, 141}, m = "invokeSuspend", n = {"shouldMoveToInstalledTab", "shouldMoveToInstalledTab", "shouldMoveToInstalledTab"}, nl = {136, 141, 142}, s = {"L$0", "L$0", "L$0"}, v = 2)
final class WorkfileVehicleOptionViewController$refresh$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $shouldRetry;
    final /* synthetic */ LoadingViewController $this_applyUsing;
    Object L$0;
    int label;
    final /* synthetic */ WorkfileVehicleOptionViewController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkfileVehicleOptionViewController$refresh$1$1(WorkfileVehicleOptionViewController workfileVehicleOptionViewController, LoadingViewController loadingViewController, boolean z, Continuation<? super WorkfileVehicleOptionViewController$refresh$1$1> continuation) {
        super(2, continuation);
        this.this$0 = workfileVehicleOptionViewController;
        this.$this_applyUsing = loadingViewController;
        this.$shouldRetry = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkfileVehicleOptionViewController$refresh$1$1(this.this$0, this.$this_applyUsing, this.$shouldRetry, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkfileVehicleOptionViewController$refresh$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ae A[Catch: Exception -> 0x0106, CancellationException -> 0x0144, PHI: r1
  0x00ae: PHI (r1v5 kotlin.jvm.internal.Ref$BooleanRef) = 
  (r1v4 kotlin.jvm.internal.Ref$BooleanRef)
  (r1v4 kotlin.jvm.internal.Ref$BooleanRef)
  (r1v4 kotlin.jvm.internal.Ref$BooleanRef)
  (r1v15 kotlin.jvm.internal.Ref$BooleanRef)
 binds: [B:25:0x006e, B:27:0x0088, B:29:0x00ab, B:13:0x0027] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {CancellationException -> 0x0144, Exception -> 0x0106, blocks: (B:8:0x0016, B:35:0x00c3, B:37:0x00d1, B:39:0x00d5, B:41:0x00db, B:45:0x00e7, B:46:0x0100, B:13:0x0027, B:31:0x00ae, B:16:0x0030, B:24:0x0064, B:26:0x0070, B:28:0x008a, B:19:0x0037, B:21:0x004c), top: B:56:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d1 A[Catch: Exception -> 0x0106, CancellationException -> 0x0144, TryCatch #2 {CancellationException -> 0x0144, Exception -> 0x0106, blocks: (B:8:0x0016, B:35:0x00c3, B:37:0x00d1, B:39:0x00d5, B:41:0x00db, B:45:0x00e7, B:46:0x0100, B:13:0x0027, B:31:0x00ae, B:16:0x0030, B:24:0x0064, B:26:0x0070, B:28:0x008a, B:19:0x0037, B:21:0x004c), top: B:56:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00d5 A[Catch: Exception -> 0x0106, CancellationException -> 0x0144, TryCatch #2 {CancellationException -> 0x0144, Exception -> 0x0106, blocks: (B:8:0x0016, B:35:0x00c3, B:37:0x00d1, B:39:0x00d5, B:41:0x00db, B:45:0x00e7, B:46:0x0100, B:13:0x0027, B:31:0x00ae, B:16:0x0030, B:24:0x0064, B:26:0x0070, B:28:0x008a, B:19:0x0037, B:21:0x004c), top: B:56:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e6  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.BooleanRef booleanRef;
        final Ref.BooleanRef booleanRef2;
        VehicleOptionsData vehicleOptionsData;
        boolean z;
        List<String> installedOptions;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    booleanRef = (Ref.BooleanRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i == 2) {
                        booleanRef = (Ref.BooleanRef) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        this.L$0 = booleanRef;
                        this.label = 3;
                        obj = this.this$0.vehicleOptionViewModel.loadVehicleOptionList(this);
                        if (obj != coroutine_suspended) {
                            booleanRef2 = booleanRef;
                        }
                        return coroutine_suspended;
                    }
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    booleanRef2 = (Ref.BooleanRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                vehicleOptionsData = (VehicleOptionsData) obj;
                if (this.this$0.vehicleOptionViewModel.filterAndSortVehicleOptions(vehicleOptionsData)) {
                    if (booleanRef2.element || (installedOptions = vehicleOptionsData.getInstalledOptions()) == null || !(!installedOptions.isEmpty())) {
                        z = false;
                    } else {
                        z = true;
                    }
                    booleanRef2.element = z;
                    this.this$0.vehicleOptionViewModel.trackEventVehicleOptionLoaded(booleanRef2.element);
                    LoadingViewController loadingViewController = this.$this_applyUsing;
                    final WorkfileVehicleOptionViewController workfileVehicleOptionViewController = this.this$0;
                    loadingViewController.hide(new Action() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.WorkfileVehicleOptionViewController$refresh$1$1$$ExternalSyntheticLambda0
                        @Override // com.cccis.framework.core.common.objectmodel.Action
                        public final void invoke() {
                            WorkfileVehicleOptionViewController$refresh$1$1.invokeSuspend$lambda$0(booleanRef2, workfileVehicleOptionViewController);
                        }
                    });
                }
                this.this$0.didLoadContent = true;
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            booleanRef = new Ref.BooleanRef();
            if (!this.this$0.vehicleOptionViewModel.getEstimatingService().getIsSessionOpen()) {
                this.L$0 = booleanRef;
                this.label = 1;
                if (this.this$0.vehicleOptionViewModel.getEstimatingService().openSession(this) == coroutine_suspended) {
                }
            }
            return coroutine_suspended;
            if (!this.this$0.getBuildSheetUtil().isBuildSheetsEnabled() || !Intrinsics.areEqual(this.this$0.vehicleOptionViewModel.getWfViewModel().getWorkfile().buildSheetApplied, Boxing.boxBoolean(true))) {
                this.L$0 = booleanRef;
                this.label = 3;
                obj = this.this$0.vehicleOptionViewModel.loadVehicleOptionList(this);
                if (obj != coroutine_suspended) {
                    booleanRef2 = booleanRef;
                    vehicleOptionsData = (VehicleOptionsData) obj;
                    if (this.this$0.vehicleOptionViewModel.filterAndSortVehicleOptions(vehicleOptionsData)) {
                        if (booleanRef2.element) {
                            z = false;
                        } else {
                            z = false;
                        }
                        booleanRef2.element = z;
                        this.this$0.vehicleOptionViewModel.trackEventVehicleOptionLoaded(booleanRef2.element);
                        LoadingViewController loadingViewController2 = this.$this_applyUsing;
                        final WorkfileVehicleOptionViewController workfileVehicleOptionViewController2 = this.this$0;
                        loadingViewController2.hide(new Action() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.WorkfileVehicleOptionViewController$refresh$1$1$$ExternalSyntheticLambda0
                            @Override // com.cccis.framework.core.common.objectmodel.Action
                            public final void invoke() {
                                WorkfileVehicleOptionViewController$refresh$1$1.invokeSuspend$lambda$0(booleanRef2, workfileVehicleOptionViewController2);
                            }
                        });
                    }
                    this.this$0.didLoadContent = true;
                    return Unit.INSTANCE;
                }
            } else {
                booleanRef.element = this.this$0.vehicleOptionViewModel.addInstalledTab();
                this.L$0 = booleanRef;
                this.label = 2;
                if (this.this$0.vehicleOptionViewModel.getVerViewModel().getReportAvailability(this) != coroutine_suspended) {
                    this.L$0 = booleanRef;
                    this.label = 3;
                    obj = this.this$0.vehicleOptionViewModel.loadVehicleOptionList(this);
                    if (obj != coroutine_suspended) {
                        booleanRef2 = booleanRef;
                        vehicleOptionsData = (VehicleOptionsData) obj;
                        if (this.this$0.vehicleOptionViewModel.filterAndSortVehicleOptions(vehicleOptionsData)) {
                            if (booleanRef2.element) {
                                z = false;
                            } else {
                                z = false;
                            }
                            booleanRef2.element = z;
                            this.this$0.vehicleOptionViewModel.trackEventVehicleOptionLoaded(booleanRef2.element);
                            LoadingViewController loadingViewController3 = this.$this_applyUsing;
                            final WorkfileVehicleOptionViewController workfileVehicleOptionViewController3 = this.this$0;
                            loadingViewController3.hide(new Action() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.WorkfileVehicleOptionViewController$refresh$1$1$$ExternalSyntheticLambda0
                                @Override // com.cccis.framework.core.common.objectmodel.Action
                                public final void invoke() {
                                    WorkfileVehicleOptionViewController$refresh$1$1.invokeSuspend$lambda$0(booleanRef2, workfileVehicleOptionViewController3);
                                }
                            });
                        }
                        this.this$0.didLoadContent = true;
                        return Unit.INSTANCE;
                    }
                }
            }
            return coroutine_suspended;
        } catch (CancellationException unused) {
            LoadingViewController.hide$default(this.$this_applyUsing, false, null, 3, null);
        } catch (Exception e) {
            this.this$0.vehicleOptionViewModel.trackEventVehicleOptionErrorLoading();
            if (EaaSErrorFactoryKt.isEaaSSessionOpenConflictError(e)) {
                Throwable thFindErrorOfType = Exception_ExtKt.findErrorOfType(e, Reflection.getOrCreateKotlinClass(EaaSSessionOpenConflictError.class));
                Intrinsics.checkNotNull(thFindErrorOfType);
                LoadingViewController loadingViewController4 = this.$this_applyUsing;
                final WorkfileVehicleOptionViewController workfileVehicleOptionViewController4 = this.this$0;
                final EaaSSessionOpenConflictError eaaSSessionOpenConflictError = (EaaSSessionOpenConflictError) thFindErrorOfType;
                loadingViewController4.hide(new Action() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.WorkfileVehicleOptionViewController$refresh$1$1$$ExternalSyntheticLambda1
                    @Override // com.cccis.framework.core.common.objectmodel.Action
                    public final void invoke() {
                        WorkfileVehicleOptionViewController$refresh$1$1.invokeSuspend$lambda$1$0(workfileVehicleOptionViewController4, e, eaaSSessionOpenConflictError);
                    }
                });
            } else {
                LoadingViewController loadingViewController5 = this.$this_applyUsing;
                final WorkfileVehicleOptionViewController workfileVehicleOptionViewController5 = this.this$0;
                final boolean z2 = this.$shouldRetry;
                loadingViewController5.hide(new Action() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.WorkfileVehicleOptionViewController$refresh$1$1$$ExternalSyntheticLambda2
                    @Override // com.cccis.framework.core.common.objectmodel.Action
                    public final void invoke() {
                        WorkfileVehicleOptionViewController workfileVehicleOptionViewController6 = workfileVehicleOptionViewController5;
                        Exception exc = e;
                        workfileVehicleOptionViewController6.appDialog.displayError(exc, "Unable to load vehicle options", null, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.WorkfileVehicleOptionViewController$refresh$1$1$$ExternalSyntheticLambda3
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                WorkfileVehicleOptionViewController$refresh$1$1.invokeSuspend$lambda$2$0(exc, z, workfileVehicleOptionViewController6, dialogInterface);
                            }
                        });
                    }
                });
            }
        }
    }

    static final void invokeSuspend$lambda$0(Ref.BooleanRef booleanRef, WorkfileVehicleOptionViewController workfileVehicleOptionViewController) {
        if (booleanRef.element) {
            workfileVehicleOptionViewController.vehicleOptionViewModel.moveToInstalledTab();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1$0(WorkfileVehicleOptionViewController workfileVehicleOptionViewController, Exception exc, EaaSSessionOpenConflictError eaaSSessionOpenConflictError) {
        workfileVehicleOptionViewController.appDialog.displayError(exc, eaaSSessionOpenConflictError.getConflictMessage(), "Unable to load vehicle options");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$2$0(Exception exc, boolean z, WorkfileVehicleOptionViewController workfileVehicleOptionViewController, DialogInterface dialogInterface) {
        if (ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(exc) && z) {
            workfileVehicleOptionViewController.didLoadContent = false;
            workfileVehicleOptionViewController.refresh(false);
        }
    }
}
