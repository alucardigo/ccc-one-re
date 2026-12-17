package com.cccis.cccone.views.workFile.areas.repairPlan;

import com.cccis.cccone.p002domainobjects.RepairPhase;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.services.workfile.WorkFileRestApi;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.objectModel.BaseModel;
import com.cccis.framework.core.common.collections.CollectionUtil;
import com.cccis.framework.core.common.collections.Predicate;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import com.cccis.framework.core.common.tools.ExceptionUtilKt;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.Overlay;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: WorkFileRepairPlanViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 /2\u00020\u00012\u00020\u0002:\u0002./B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0018\u001a\u00020\u0019H\u0002J\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J*\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010\u0013H\u0086@¢\u0006\u0002\u0010\"J\u0010\u0010#\u001a\u00020\u00192\b\u0010$\u001a\u0004\u0018\u00010\fJ\u0010\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u0000H\u0002J\u001e\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020)2\u0006\u0010\u001b\u001a\u00020\u000fH\u0082@¢\u0006\u0002\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u000f2\u0006\u0010,\u001a\u00020-H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u00060"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/repairPlan/WorkFileRepairPlanViewModel;", "Lcom/cccis/framework/core/android/objectModel/BaseModel;", "Lcom/cccis/cccone/views/workFile/areas/repairPlan/RepairPlanItemListener;", "workFileViewModel", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "workFileRestApi", "Lcom/cccis/cccone/services/workfile/WorkFileRestApi;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "<init>", "(Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;Lcom/cccis/cccone/services/workfile/WorkFileRestApi;Lcom/cccis/framework/ui/android/ApplicationDialog;)V", "_delegate", "Lcom/cccis/cccone/views/workFile/areas/repairPlan/WorkFileRepairPlanViewModel$Delegate;", "phases", "", "Lcom/cccis/cccone/views/workFile/areas/repairPlan/RepairPhaseViewModel;", "getPhases", "()Ljava/util/List;", "vehicleScheduledOutDateTime", "Ljava/util/Date;", "getVehicleScheduledOutDateTime", "()Ljava/util/Date;", "setVehicleScheduledOutDateTime", "(Ljava/util/Date;)V", "setMinimumDatesThreshold", "", "onCompleteRepairPhase", "repairPhaseViewModel", "now", "", "updateRepairPhaseAsync", "", "isComplete", "newDate", "(Lcom/cccis/cccone/views/workFile/areas/repairPlan/RepairPhaseViewModel;ZLjava/util/Date;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setDelegate", "delegate", "updateWith", "repairPlanViewModel", "onRepairPhaseUpdateCompleted", "workFile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "(Lcom/cccis/cccone/domainobjects/WorkFile;Lcom/cccis/cccone/views/workFile/areas/repairPlan/RepairPhaseViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPhaseByName", "name", "", "Delegate", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkFileRepairPlanViewModel extends BaseModel implements RepairPlanItemListener {
    public static final String ACTUAL_TEXT = "Actual";
    public static final String OVERDUE_TEXT = "Overdue";
    public static final String SCHEDULED_TEXT = "Scheduled";
    private Delegate _delegate;
    private final ApplicationDialog appDialog;
    private final List<RepairPhaseViewModel> phases;
    private Date vehicleScheduledOutDateTime;
    private final WorkFileRestApi workFileRestApi;
    private final WorkfileViewModel workFileViewModel;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: WorkFileRepairPlanViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/repairPlan/WorkFileRepairPlanViewModel$Delegate;", "", "onRepairPhaseUpdateCompleted", "", "repairPhaseViewModel", "Lcom/cccis/cccone/views/workFile/areas/repairPlan/RepairPhaseViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Delegate {
        void onRepairPhaseUpdateCompleted(RepairPhaseViewModel repairPhaseViewModel);
    }

    public WorkFileRepairPlanViewModel(WorkfileViewModel workFileViewModel, WorkFileRestApi workFileRestApi, ApplicationDialog appDialog) {
        Intrinsics.checkNotNullParameter(workFileViewModel, "workFileViewModel");
        Intrinsics.checkNotNullParameter(workFileRestApi, "workFileRestApi");
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        this.workFileViewModel = workFileViewModel;
        this.workFileRestApi = workFileRestApi;
        this.appDialog = appDialog;
        this.phases = new ArrayList();
        Iterator<RepairPhase> it = workFileViewModel.getWorkfile().repairPhases.iterator();
        while (it.hasNext()) {
            ((ArrayList) this.phases).add(new RepairPhaseViewModel(it.next()));
        }
        this.vehicleScheduledOutDateTime = this.workFileViewModel.getVehicleScheduledOutDateTime();
        setMinimumDatesThreshold();
    }

    public final List<RepairPhaseViewModel> getPhases() {
        return this.phases;
    }

    public final Date getVehicleScheduledOutDateTime() {
        return this.vehicleScheduledOutDateTime;
    }

    public final void setVehicleScheduledOutDateTime(Date date) {
        this.vehicleScheduledOutDateTime = date;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setMinimumDatesThreshold() {
        String CompletedPhaseName = RepairPhase.CompletedPhaseName;
        Intrinsics.checkNotNullExpressionValue(CompletedPhaseName, "CompletedPhaseName");
        RepairPhaseViewModel phaseByName = getPhaseByName(CompletedPhaseName);
        String DeliveredPhaseName = RepairPhase.DeliveredPhaseName;
        Intrinsics.checkNotNullExpressionValue(DeliveredPhaseName, "DeliveredPhaseName");
        RepairPhaseViewModel phaseByName2 = getPhaseByName(DeliveredPhaseName);
        if (phaseByName == null || phaseByName2 == null) {
            return;
        }
        phaseByName2.minimumScheduledCompleteDateTime = phaseByName.scheduledCompleteDateTime;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanViewModel$onCompleteRepairPhase$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkFileRepairPlanViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanViewModel$onCompleteRepairPhase$1", f = "WorkFileRepairPlanViewModel.kt", i = {}, l = {46}, m = "invokeSuspend", n = {}, nl = {47}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $now;
        final /* synthetic */ RepairPhaseViewModel $repairPhaseViewModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(RepairPhaseViewModel repairPhaseViewModel, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$repairPhaseViewModel = repairPhaseViewModel;
            this.$now = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkFileRepairPlanViewModel.this.new AnonymousClass1(this.$repairPhaseViewModel, this.$now, continuation);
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
                WorkFileRepairPlanViewModel workFileRepairPlanViewModel = WorkFileRepairPlanViewModel.this;
                RepairPhaseViewModel repairPhaseViewModel = this.$repairPhaseViewModel;
                Date date = this.$now ? new Date() : null;
                this.label = 1;
                if (workFileRepairPlanViewModel.updateRepairPhaseAsync(repairPhaseViewModel, true, date, this) == coroutine_suspended) {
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

    @Override // com.cccis.cccone.views.workFile.areas.repairPlan.RepairPlanItemListener
    public void onCompleteRepairPhase(RepairPhaseViewModel repairPhaseViewModel, boolean now) {
        Intrinsics.checkNotNullParameter(repairPhaseViewModel, "repairPhaseViewModel");
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getDefaultThreadScope(), null, null, new AnonymousClass1(repairPhaseViewModel, now, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanViewModel$updateRepairPhaseAsync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkFileRepairPlanViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanViewModel$updateRepairPhaseAsync$2", f = "WorkFileRepairPlanViewModel.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 3, 4, 4, 5, 5, 5, 6, 6, 7, 7, 7, 8, 8, 9, 9}, l = {62, 72, 79, 80, 83, 84, 100, 87, 100, 100}, m = "invokeSuspend", n = {"request", "overlay", "request", "overlay", "request", "overlay", "request", "overlay", "workfile", "request", "overlay", "request", "overlay", "workfile", "request", "overlay", "request", "overlay", "ex", "request", "overlay", "request", "overlay"}, nl = {66, 73, 80, 83, 84, 100, 103, 100, 103, 103}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1"}, v = 2)
    static final class C11812 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
        final /* synthetic */ boolean $isComplete;
        final /* synthetic */ Date $newDate;
        final /* synthetic */ RepairPhaseViewModel $repairPhaseViewModel;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ WorkFileRepairPlanViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11812(RepairPhaseViewModel repairPhaseViewModel, WorkFileRepairPlanViewModel workFileRepairPlanViewModel, boolean z, Date date, Continuation<? super C11812> continuation) {
            super(2, continuation);
            this.$repairPhaseViewModel = repairPhaseViewModel;
            this.this$0 = workFileRepairPlanViewModel;
            this.$isComplete = z;
            this.$newDate = date;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11812(this.$repairPhaseViewModel, this.this$0, this.$isComplete, this.$newDate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
            return invoke2(coroutineScope, (Continuation<Object>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<Object> continuation) {
            return ((C11812) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:48:0x0117 A[Catch: all -> 0x0089, Exception -> 0x008d, TryCatch #7 {Exception -> 0x008d, all -> 0x0089, blocks: (B:27:0x0084, B:46:0x010f, B:48:0x0117, B:49:0x011b, B:50:0x0124), top: B:104:0x0084 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x011b A[Catch: all -> 0x0089, Exception -> 0x008d, TryCatch #7 {Exception -> 0x008d, all -> 0x0089, blocks: (B:27:0x0084, B:46:0x010f, B:48:0x0117, B:49:0x011b, B:50:0x0124), top: B:104:0x0084 }] */
        /* JADX WARN: Code duplicated, block: B:56:0x0150  */
        /* JADX WARN: Code duplicated, block: B:57:0x0152 A[Catch: all -> 0x0076, Exception -> 0x0079, PHI: r1 r2 r11
  0x0152: PHI (r1v24 ??) = (r1v60 ??), (r1v61 ??) binds: [B:55:0x014e, B:20:0x0071] A[DONT_GENERATE, DONT_INLINE]
  0x0152: PHI (r2v18 ??) = (r2v41 ??), (r2v42 ??) binds: [B:55:0x014e, B:20:0x0071] A[DONT_GENERATE, DONT_INLINE]
  0x0152: PHI (r11v28 java.lang.Object) = (r11v57 java.lang.Object), (r11v58 java.lang.Object) binds: [B:55:0x014e, B:20:0x0071] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x0076, blocks: (B:9:0x0035, B:14:0x0053, B:68:0x01a3, B:70:0x01ad, B:73:0x01cb, B:78:0x01f9, B:79:0x0202, B:84:0x020c, B:17:0x0064, B:20:0x0071, B:57:0x0152, B:59:0x015c, B:62:0x017a, B:63:0x0183, B:54:0x0136, B:53:0x0129), top: B:99:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:59:0x015c A[Catch: all -> 0x0076, Exception -> 0x0079, TryCatch #2 {all -> 0x0076, blocks: (B:9:0x0035, B:14:0x0053, B:68:0x01a3, B:70:0x01ad, B:73:0x01cb, B:78:0x01f9, B:79:0x0202, B:84:0x020c, B:17:0x0064, B:20:0x0071, B:57:0x0152, B:59:0x015c, B:62:0x017a, B:63:0x0183, B:54:0x0136, B:53:0x0129), top: B:99:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:61:0x0178  */
        /* JADX WARN: Code duplicated, block: B:62:0x017a A[Catch: all -> 0x0076, Exception -> 0x0079, TryCatch #2 {all -> 0x0076, blocks: (B:9:0x0035, B:14:0x0053, B:68:0x01a3, B:70:0x01ad, B:73:0x01cb, B:78:0x01f9, B:79:0x0202, B:84:0x020c, B:17:0x0064, B:20:0x0071, B:57:0x0152, B:59:0x015c, B:62:0x017a, B:63:0x0183, B:54:0x0136, B:53:0x0129), top: B:99:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:70:0x01ad A[Catch: all -> 0x0076, Exception -> 0x0079, TryCatch #2 {all -> 0x0076, blocks: (B:9:0x0035, B:14:0x0053, B:68:0x01a3, B:70:0x01ad, B:73:0x01cb, B:78:0x01f9, B:79:0x0202, B:84:0x020c, B:17:0x0064, B:20:0x0071, B:57:0x0152, B:59:0x015c, B:62:0x017a, B:63:0x0183, B:54:0x0136, B:53:0x0129), top: B:99:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:72:0x01c9  */
        /* JADX WARN: Code duplicated, block: B:73:0x01cb A[Catch: all -> 0x0076, Exception -> 0x0079, PHI: r1 r2
  0x01cb: PHI (r1v31 ??) = (r1v57 ??), (r1v58 ??), (r1v59 ??) binds: [B:60:0x0176, B:17:0x0064, B:71:0x01c7] A[DONT_GENERATE, DONT_INLINE]
  0x01cb: PHI (r2v23 ??) = (r2v38 ??), (r2v39 ??), (r2v40 ??) binds: [B:60:0x0176, B:17:0x0064, B:71:0x01c7] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {all -> 0x0076, blocks: (B:9:0x0035, B:14:0x0053, B:68:0x01a3, B:70:0x01ad, B:73:0x01cb, B:78:0x01f9, B:79:0x0202, B:84:0x020c, B:17:0x0064, B:20:0x0071, B:57:0x0152, B:59:0x015c, B:62:0x017a, B:63:0x0183, B:54:0x0136, B:53:0x0129), top: B:99:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:78:0x01f9 A[Catch: all -> 0x0076, Exception -> 0x0079, TRY_ENTER, TryCatch #2 {all -> 0x0076, blocks: (B:9:0x0035, B:14:0x0053, B:68:0x01a3, B:70:0x01ad, B:73:0x01cb, B:78:0x01f9, B:79:0x0202, B:84:0x020c, B:17:0x0064, B:20:0x0071, B:57:0x0152, B:59:0x015c, B:62:0x017a, B:63:0x0183, B:54:0x0136, B:53:0x0129), top: B:99:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:94:0x028c  */
        /* JADX WARN: Code restructure failed: missing block: B:105:?, code lost:
        
            return r11;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00e3, code lost:
        
            if (r5 == r0) goto L93;
         */
        /* JADX WARN: Code restructure failed: missing block: B:75:0x01f2, code lost:
        
            if (r10 == r0) goto L96;
         */
        /* JADX WARN: Code restructure failed: missing block: B:88:0x025f, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanViewModel.C11812.AnonymousClass3(r1, r4), (kotlin.coroutines.Continuation) r10) == r0) goto L93;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v0, types: [com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanViewModel$updateRepairPhaseAsync$2] */
        /* JADX WARN: Type inference failed for: r10v1, types: [com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanViewModel$updateRepairPhaseAsync$2] */
        /* JADX WARN: Type inference failed for: r10v15 */
        /* JADX WARN: Type inference failed for: r10v16 */
        /* JADX WARN: Type inference failed for: r10v17 */
        /* JADX WARN: Type inference failed for: r10v18 */
        /* JADX WARN: Type inference failed for: r10v19 */
        /* JADX WARN: Type inference failed for: r10v2, types: [com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanViewModel$updateRepairPhaseAsync$2] */
        /* JADX WARN: Type inference failed for: r10v20 */
        /* JADX WARN: Type inference failed for: r10v21 */
        /* JADX WARN: Type inference failed for: r10v22 */
        /* JADX WARN: Type inference failed for: r10v4, types: [com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanViewModel$updateRepairPhaseAsync$2] */
        /* JADX WARN: Type inference failed for: r10v7 */
        /* JADX WARN: Type inference failed for: r10v8 */
        /* JADX WARN: Type inference failed for: r10v9 */
        /* JADX WARN: Type inference failed for: r11v11, types: [com.cccis.cccone.domainobjects.RepairPhaseUpdateRequest, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r11v15 */
        /* JADX WARN: Type inference failed for: r11v19, types: [com.cccis.cccone.services.workfile.WorkFileRestApi] */
        /* JADX WARN: Type inference failed for: r11v35 */
        /* JADX WARN: Type inference failed for: r11v37 */
        /* JADX WARN: Type inference failed for: r11v39 */
        /* JADX WARN: Type inference failed for: r11v51 */
        /* JADX WARN: Type inference failed for: r11v52 */
        /* JADX WARN: Type inference failed for: r11v53 */
        /* JADX WARN: Type inference failed for: r11v54 */
        /* JADX WARN: Type inference failed for: r11v55 */
        /* JADX WARN: Type inference failed for: r11v56 */
        /* JADX WARN: Type inference failed for: r11v60 */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v16, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v19 */
        /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
        /* JADX WARN: Type inference failed for: r1v20, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v21 */
        /* JADX WARN: Type inference failed for: r1v23, types: [kotlin.jvm.internal.Ref$ObjectRef] */
        /* JADX WARN: Type inference failed for: r1v24, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v31, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
        /* JADX WARN: Type inference failed for: r1v33 */
        /* JADX WARN: Type inference failed for: r1v34 */
        /* JADX WARN: Type inference failed for: r1v35 */
        /* JADX WARN: Type inference failed for: r1v36 */
        /* JADX WARN: Type inference failed for: r1v37, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v48 */
        /* JADX WARN: Type inference failed for: r1v49 */
        /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
        /* JADX WARN: Type inference failed for: r1v50 */
        /* JADX WARN: Type inference failed for: r1v51 */
        /* JADX WARN: Type inference failed for: r1v52 */
        /* JADX WARN: Type inference failed for: r1v53 */
        /* JADX WARN: Type inference failed for: r1v54 */
        /* JADX WARN: Type inference failed for: r1v55 */
        /* JADX WARN: Type inference failed for: r1v56 */
        /* JADX WARN: Type inference failed for: r1v57 */
        /* JADX WARN: Type inference failed for: r1v58 */
        /* JADX WARN: Type inference failed for: r1v59 */
        /* JADX WARN: Type inference failed for: r1v60 */
        /* JADX WARN: Type inference failed for: r1v61 */
        /* JADX WARN: Type inference failed for: r1v62 */
        /* JADX WARN: Type inference failed for: r1v63 */
        /* JADX WARN: Type inference failed for: r1v64 */
        /* JADX WARN: Type inference failed for: r1v65 */
        /* JADX WARN: Type inference failed for: r1v66 */
        /* JADX WARN: Type inference failed for: r1v67 */
        /* JADX WARN: Type inference failed for: r1v68 */
        /* JADX WARN: Type inference failed for: r1v69 */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v11 */
        /* JADX WARN: Type inference failed for: r2v12 */
        /* JADX WARN: Type inference failed for: r2v13, types: [com.cccis.cccone.domainobjects.RepairPhaseUpdateRequest, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v15 */
        /* JADX WARN: Type inference failed for: r2v16 */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v23, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v26 */
        /* JADX WARN: Type inference failed for: r2v28 */
        /* JADX WARN: Type inference failed for: r2v29, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v34 */
        /* JADX WARN: Type inference failed for: r2v35 */
        /* JADX WARN: Type inference failed for: r2v36 */
        /* JADX WARN: Type inference failed for: r2v37 */
        /* JADX WARN: Type inference failed for: r2v38 */
        /* JADX WARN: Type inference failed for: r2v39 */
        /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v40 */
        /* JADX WARN: Type inference failed for: r2v41 */
        /* JADX WARN: Type inference failed for: r2v42 */
        /* JADX WARN: Type inference failed for: r2v43 */
        /* JADX WARN: Type inference failed for: r2v7, types: [com.cccis.cccone.services.workfile.WorkFileRestApi] */
        /* JADX WARN: Type inference failed for: r2v9 */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v6 */
        /* JADX WARN: Type inference failed for: r5v17, types: [com.cccis.cccone.services.workfile.WorkFileRestApi] */
        /* JADX WARN: Type inference failed for: r5v19 */
        /* JADX WARN: Type inference failed for: r5v26, types: [com.cccis.cccone.domainobjects.RepairPhaseUpdateRequest] */
        /* JADX WARN: Type inference failed for: r5v33 */
        /* JADX WARN: Type inference failed for: r6v1 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 680
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanViewModel.C11812.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanViewModel$updateRepairPhaseAsync$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: WorkFileRepairPlanViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanViewModel$updateRepairPhaseAsync$2$1", f = "WorkFileRepairPlanViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.ObjectRef<Overlay> $overlay;
            int label;
            final /* synthetic */ WorkFileRepairPlanViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(Ref.ObjectRef<Overlay> objectRef, WorkFileRepairPlanViewModel workFileRepairPlanViewModel, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$overlay = objectRef;
                this.this$0 = workFileRepairPlanViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$overlay, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Type inference failed for: r1v4, types: [T, com.cccis.framework.ui.android.Overlay] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$overlay.element = this.this$0.appDialog.displayBusyIndicator("updating phase...");
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanViewModel$updateRepairPhaseAsync$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: WorkFileRepairPlanViewModel.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\t\u0018\u00010\u0001¢\u0006\u0002\b\u0002*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/cccis/framework/ui/android/Overlay;", "Lkotlin/jvm/internal/EnhancedNullability;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanViewModel$updateRepairPhaseAsync$2$2", f = "WorkFileRepairPlanViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class C01292 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Overlay>, Object> {
            final /* synthetic */ Exception $ex;
            final /* synthetic */ boolean $isComplete;
            int label;
            final /* synthetic */ WorkFileRepairPlanViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01292(boolean z, Exception exc, WorkFileRepairPlanViewModel workFileRepairPlanViewModel, Continuation<? super C01292> continuation) {
                super(2, continuation);
                this.$isComplete = z;
                this.$ex = exc;
                this.this$0 = workFileRepairPlanViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01292(this.$isComplete, this.$ex, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Overlay> continuation) {
                return ((C01292) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String str = this.$isComplete ? "Unable to Complete Repair Phase" : "Unable to Update Repair Phase";
                if (!ExceptionUtilKt.INSTANCE.unwrappedExceptionIsType(this.$ex, Reflection.getOrCreateKotlinClass(CCCBusinessLogicException.class))) {
                    ApplicationDialog applicationDialog = this.this$0.appDialog;
                    Exception exc = this.$ex;
                    return applicationDialog.displayError(exc, exc.getMessage(), str);
                }
                boolean zIsUnauthorizedError = ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(this.$ex);
                WorkFileRepairPlanViewModel workFileRepairPlanViewModel = this.this$0;
                if (zIsUnauthorizedError) {
                    ApplicationDialog applicationDialog2 = workFileRepairPlanViewModel.appDialog;
                    Exception exc2 = this.$ex;
                    return applicationDialog2.displayError(exc2, exc2.getMessage(), str);
                }
                return workFileRepairPlanViewModel.appDialog.displayAlertBar(this.$ex.getMessage(), str);
            }
        }

        /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanViewModel$updateRepairPhaseAsync$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: WorkFileRepairPlanViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanViewModel$updateRepairPhaseAsync$2$3", f = "WorkFileRepairPlanViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.ObjectRef<Overlay> $overlay;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(Ref.ObjectRef<Overlay> objectRef, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$overlay = objectRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.$overlay, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Overlay overlay = this.$overlay.element;
                if (overlay == null) {
                    return null;
                }
                overlay.hide();
                return Unit.INSTANCE;
            }
        }
    }

    public final Object updateRepairPhaseAsync(RepairPhaseViewModel repairPhaseViewModel, boolean z, Date date, Continuation<Object> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new C11812(repairPhaseViewModel, this, z, date, null), continuation);
    }

    public final void setDelegate(Delegate delegate) {
        this._delegate = delegate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateWith(WorkFileRepairPlanViewModel repairPlanViewModel) {
        this.vehicleScheduledOutDateTime = repairPlanViewModel.vehicleScheduledOutDateTime;
        this.phases.clear();
        this.phases.addAll(repairPlanViewModel.phases);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanViewModel$onRepairPhaseUpdateCompleted$2, reason: invalid class name */
    /* JADX INFO: compiled from: WorkFileRepairPlanViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanViewModel$onRepairPhaseUpdateCompleted$2", f = "WorkFileRepairPlanViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ RepairPhaseViewModel $repairPhaseViewModel;
        final /* synthetic */ WorkFile $workFile;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(RepairPhaseViewModel repairPhaseViewModel, WorkFile workFile, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$repairPhaseViewModel = repairPhaseViewModel;
            this.$workFile = workFile;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkFileRepairPlanViewModel.this.new AnonymousClass2(this.$repairPhaseViewModel, this.$workFile, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (WorkFileRepairPlanViewModel.this._delegate != null) {
                    Delegate delegate = WorkFileRepairPlanViewModel.this._delegate;
                    Intrinsics.checkNotNull(delegate);
                    delegate.onRepairPhaseUpdateCompleted(this.$repairPhaseViewModel);
                }
                WorkFile workfile = WorkFileRepairPlanViewModel.this.workFileViewModel.getWorkfile();
                workfile.repairPhases.clear();
                List<RepairPhase> list = workfile.repairPhases;
                List<RepairPhase> repairPhases = this.$workFile.repairPhases;
                Intrinsics.checkNotNullExpressionValue(repairPhases, "repairPhases");
                list.addAll(repairPhases);
                WorkFileRepairPlanViewModel workFileRepairPlanViewModel = new WorkFileRepairPlanViewModel(WorkFileRepairPlanViewModel.this.workFileViewModel, WorkFileRepairPlanViewModel.this.workFileRestApi, WorkFileRepairPlanViewModel.this.appDialog);
                WorkFileRepairPlanViewModel.this.workFileViewModel.getRepairPlanViewModel().updateWith(workFileRepairPlanViewModel);
                WorkFileRepairPlanViewModel.this.workFileViewModel.setVehicleScheduledOutDateTime(workFileRepairPlanViewModel.getVehicleScheduledOutDateTime());
                workFileRepairPlanViewModel.setMinimumDatesThreshold();
                WorkFileRepairPlanViewModel.this.fireOnModelUpdated("phases");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object onRepairPhaseUpdateCompleted(WorkFile workFile, RepairPhaseViewModel repairPhaseViewModel, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(repairPhaseViewModel, workFile, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    private final RepairPhaseViewModel getPhaseByName(final String name) {
        return (RepairPhaseViewModel) CollectionUtil.single(this.phases, new Predicate() { // from class: com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanViewModel$$ExternalSyntheticLambda0
            @Override // com.cccis.framework.core.common.collections.Predicate
            public final boolean filter(Object obj) {
                return WorkFileRepairPlanViewModel.getPhaseByName$lambda$0(name, (RepairPhaseViewModel) obj);
            }
        });
    }

    static final boolean getPhaseByName$lambda$0(String str, RepairPhaseViewModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return StringsKt.equals(item.name, str, true);
    }
}
