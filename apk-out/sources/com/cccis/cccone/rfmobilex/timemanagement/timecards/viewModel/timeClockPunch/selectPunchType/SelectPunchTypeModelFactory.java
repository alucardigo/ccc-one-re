package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.EligibleTeam;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchCategoryType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchVoidReasonType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.RepairEligibilityResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardPunchCategory;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.PunchProcessType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.TimeClockPunch;
import com.cccis.cccone.xrfmobile.common.SharedAppViewModel;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import com.cccis.cccone.xrfmobile.services.util.Exception_TypesKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.datetime.LocalDateTime;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: SelectPunchTypeModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J@\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00162\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0016H\u0086@¢\u0006\u0002\u0010\u0019R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeModelFactory;", "Lorg/koin/core/component/KoinComponent;", "<init>", "()V", "timeCardService", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/ITimeCardService;", "getTimeCardService", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/ITimeCardService;", "timeCardService$delegate", "Lkotlin/Lazy;", "sharedAppViewModel", "Lcom/cccis/cccone/xrfmobile/common/SharedAppViewModel;", "getSharedAppViewModel", "()Lcom/cccis/cccone/xrfmobile/common/SharedAppViewModel;", "sharedAppViewModel$delegate", "buildPunchTypeModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeModel;", "punchProcessType", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/PunchProcessType;", "timecardId", "", "lastPunchRepairOrderIds", "", "breakPunchItems", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/PunchProcessType;Ljava/lang/Long;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SelectPunchTypeModelFactory implements KoinComponent {

    /* JADX INFO: renamed from: timeCardService$delegate, reason: from kotlin metadata */
    private final Lazy timeCardService = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeModelFactory$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SelectPunchTypeModelFactory.timeCardService_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: renamed from: sharedAppViewModel$delegate, reason: from kotlin metadata */
    private final Lazy sharedAppViewModel = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeModelFactory$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SelectPunchTypeModelFactory.sharedAppViewModel_delegate$lambda$0(this.f$0);
        }
    });

    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ITimeCardService getTimeCardService() {
        return (ITimeCardService) this.timeCardService.getValue();
    }

    static final ITimeCardService timeCardService_delegate$lambda$0(SelectPunchTypeModelFactory selectPunchTypeModelFactory) {
        Scope rootScope;
        SelectPunchTypeModelFactory selectPunchTypeModelFactory2 = selectPunchTypeModelFactory;
        if (selectPunchTypeModelFactory2 instanceof KoinScopeComponent) {
            rootScope = ((KoinScopeComponent) selectPunchTypeModelFactory2).getScope();
        } else {
            rootScope = selectPunchTypeModelFactory2.getKoin().getScopeRegistry().getRootScope();
        }
        return (ITimeCardService) rootScope.get(Reflection.getOrCreateKotlinClass(ITimeCardService.class), null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedAppViewModel getSharedAppViewModel() {
        return (SharedAppViewModel) this.sharedAppViewModel.getValue();
    }

    static final SharedAppViewModel sharedAppViewModel_delegate$lambda$0(SelectPunchTypeModelFactory selectPunchTypeModelFactory) {
        Scope rootScope;
        SelectPunchTypeModelFactory selectPunchTypeModelFactory2 = selectPunchTypeModelFactory;
        if (selectPunchTypeModelFactory2 instanceof KoinScopeComponent) {
            rootScope = ((KoinScopeComponent) selectPunchTypeModelFactory2).getScope();
        } else {
            rootScope = selectPunchTypeModelFactory2.getKoin().getScopeRegistry().getRootScope();
        }
        return (SharedAppViewModel) rootScope.get(Reflection.getOrCreateKotlinClass(SharedAppViewModel.class), null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object buildPunchTypeModel$default(SelectPunchTypeModelFactory selectPunchTypeModelFactory, PunchProcessType punchProcessType, Long l, List list, List list2, Continuation continuation, int i, Object obj) throws Exception {
        if ((i & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        List list3 = list;
        if ((i & 8) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        return selectPunchTypeModelFactory.buildPunchTypeModel(punchProcessType, l, list3, list2, continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeModelFactory$buildPunchTypeModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: SelectPunchTypeModelFactory.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeModel;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeModelFactory$buildPunchTypeModel$2", f = "SelectPunchTypeModelFactory.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {44, 65}, m = "invokeSuspend", n = {"repairFacilityId", "userId", "workerId", "isBreak", "workCategoryItems", "breakCategoryItems", "repairFacilityId", "userId", "workerId", "isBreak"}, nl = {51, 72}, s = {"I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "I$0", "I$1", "I$2", "I$3"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SelectPunchTypeModel>, Object> {
        final /* synthetic */ List<PunchTypeItem> $breakPunchItems;
        final /* synthetic */ List<Long> $lastPunchRepairOrderIds;
        final /* synthetic */ PunchProcessType $punchProcessType;
        final /* synthetic */ Long $timecardId;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(PunchProcessType punchProcessType, Long l, List<PunchTypeItem> list, List<Long> list2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$punchProcessType = punchProcessType;
            this.$timecardId = l;
            this.$breakPunchItems = list;
            this.$lastPunchRepairOrderIds = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SelectPunchTypeModelFactory.this.new AnonymousClass2(this.$punchProcessType, this.$timecardId, this.$breakPunchItems, this.$lastPunchRepairOrderIds, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SelectPunchTypeModel> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x02cc  */
        /* JADX WARN: Code duplicated, block: B:118:0x016c A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:47:0x011c A[Catch: Exception -> 0x0297, CancellationException -> 0x0340, TRY_ENTER, TryCatch #0 {CancellationException -> 0x0340, blocks: (B:7:0x0026, B:54:0x015d, B:58:0x016c, B:60:0x0172, B:64:0x01ae, B:66:0x01ba, B:73:0x01fb, B:75:0x0252, B:77:0x025b, B:79:0x0261, B:84:0x026f, B:86:0x0278, B:81:0x0267, B:14:0x0042, B:31:0x00bb, B:32:0x00ce, B:34:0x00d4, B:35:0x00ee, B:47:0x011c, B:50:0x012e, B:48:0x0125, B:25:0x0084, B:27:0x00af, B:43:0x010c), top: B:107:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:48:0x0125 A[Catch: Exception -> 0x0297, CancellationException -> 0x0340, TryCatch #0 {CancellationException -> 0x0340, blocks: (B:7:0x0026, B:54:0x015d, B:58:0x016c, B:60:0x0172, B:64:0x01ae, B:66:0x01ba, B:73:0x01fb, B:75:0x0252, B:77:0x025b, B:79:0x0261, B:84:0x026f, B:86:0x0278, B:81:0x0267, B:14:0x0042, B:31:0x00bb, B:32:0x00ce, B:34:0x00d4, B:35:0x00ee, B:47:0x011c, B:50:0x012e, B:48:0x0125, B:25:0x0084, B:27:0x00af, B:43:0x010c), top: B:107:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:50:0x012e A[Catch: Exception -> 0x0297, CancellationException -> 0x0340, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0340, blocks: (B:7:0x0026, B:54:0x015d, B:58:0x016c, B:60:0x0172, B:64:0x01ae, B:66:0x01ba, B:73:0x01fb, B:75:0x0252, B:77:0x025b, B:79:0x0261, B:84:0x026f, B:86:0x0278, B:81:0x0267, B:14:0x0042, B:31:0x00bb, B:32:0x00ce, B:34:0x00d4, B:35:0x00ee, B:47:0x011c, B:50:0x012e, B:48:0x0125, B:25:0x0084, B:27:0x00af, B:43:0x010c), top: B:107:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:53:0x0159  */
        /* JADX WARN: Code duplicated, block: B:56:0x0166  */
        /* JADX WARN: Code duplicated, block: B:60:0x0172 A[Catch: Exception -> 0x01a6, CancellationException -> 0x0340, TryCatch #0 {CancellationException -> 0x0340, blocks: (B:7:0x0026, B:54:0x015d, B:58:0x016c, B:60:0x0172, B:64:0x01ae, B:66:0x01ba, B:73:0x01fb, B:75:0x0252, B:77:0x025b, B:79:0x0261, B:84:0x026f, B:86:0x0278, B:81:0x0267, B:14:0x0042, B:31:0x00bb, B:32:0x00ce, B:34:0x00d4, B:35:0x00ee, B:47:0x011c, B:50:0x012e, B:48:0x0125, B:25:0x0084, B:27:0x00af, B:43:0x010c), top: B:107:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:64:0x01ae A[Catch: Exception -> 0x01a6, CancellationException -> 0x0340, TryCatch #0 {CancellationException -> 0x0340, blocks: (B:7:0x0026, B:54:0x015d, B:58:0x016c, B:60:0x0172, B:64:0x01ae, B:66:0x01ba, B:73:0x01fb, B:75:0x0252, B:77:0x025b, B:79:0x0261, B:84:0x026f, B:86:0x0278, B:81:0x0267, B:14:0x0042, B:31:0x00bb, B:32:0x00ce, B:34:0x00d4, B:35:0x00ee, B:47:0x011c, B:50:0x012e, B:48:0x0125, B:25:0x0084, B:27:0x00af, B:43:0x010c), top: B:107:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:68:0x01ef  */
        /* JADX WARN: Code duplicated, block: B:69:0x01f2  */
        /* JADX WARN: Code duplicated, block: B:71:0x01f6  */
        /* JADX WARN: Code duplicated, block: B:72:0x01f9  */
        /* JADX WARN: Code duplicated, block: B:75:0x0252 A[Catch: Exception -> 0x01a6, CancellationException -> 0x0340, TryCatch #0 {CancellationException -> 0x0340, blocks: (B:7:0x0026, B:54:0x015d, B:58:0x016c, B:60:0x0172, B:64:0x01ae, B:66:0x01ba, B:73:0x01fb, B:75:0x0252, B:77:0x025b, B:79:0x0261, B:84:0x026f, B:86:0x0278, B:81:0x0267, B:14:0x0042, B:31:0x00bb, B:32:0x00ce, B:34:0x00d4, B:35:0x00ee, B:47:0x011c, B:50:0x012e, B:48:0x0125, B:25:0x0084, B:27:0x00af, B:43:0x010c), top: B:107:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:76:0x0259  */
        /* JADX WARN: Code duplicated, block: B:79:0x0261 A[Catch: Exception -> 0x01a6, CancellationException -> 0x0340, TryCatch #0 {CancellationException -> 0x0340, blocks: (B:7:0x0026, B:54:0x015d, B:58:0x016c, B:60:0x0172, B:64:0x01ae, B:66:0x01ba, B:73:0x01fb, B:75:0x0252, B:77:0x025b, B:79:0x0261, B:84:0x026f, B:86:0x0278, B:81:0x0267, B:14:0x0042, B:31:0x00bb, B:32:0x00ce, B:34:0x00d4, B:35:0x00ee, B:47:0x011c, B:50:0x012e, B:48:0x0125, B:25:0x0084, B:27:0x00af, B:43:0x010c), top: B:107:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:81:0x0267 A[Catch: Exception -> 0x01a6, CancellationException -> 0x0340, TryCatch #0 {CancellationException -> 0x0340, blocks: (B:7:0x0026, B:54:0x015d, B:58:0x016c, B:60:0x0172, B:64:0x01ae, B:66:0x01ba, B:73:0x01fb, B:75:0x0252, B:77:0x025b, B:79:0x0261, B:84:0x026f, B:86:0x0278, B:81:0x0267, B:14:0x0042, B:31:0x00bb, B:32:0x00ce, B:34:0x00d4, B:35:0x00ee, B:47:0x011c, B:50:0x012e, B:48:0x0125, B:25:0x0084, B:27:0x00af, B:43:0x010c), top: B:107:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:84:0x026f A[Catch: Exception -> 0x01a6, CancellationException -> 0x0340, TryCatch #0 {CancellationException -> 0x0340, blocks: (B:7:0x0026, B:54:0x015d, B:58:0x016c, B:60:0x0172, B:64:0x01ae, B:66:0x01ba, B:73:0x01fb, B:75:0x0252, B:77:0x025b, B:79:0x0261, B:84:0x026f, B:86:0x0278, B:81:0x0267, B:14:0x0042, B:31:0x00bb, B:32:0x00ce, B:34:0x00d4, B:35:0x00ee, B:47:0x011c, B:50:0x012e, B:48:0x0125, B:25:0x0084, B:27:0x00af, B:43:0x010c), top: B:107:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:85:0x0276  */
        /* JADX WARN: Code duplicated, block: B:94:0x02ab  */
        /* JADX WARN: Code duplicated, block: B:96:0x02c2  */
        /* JADX WARN: Code duplicated, block: B:97:0x02c5  */
        /* JADX WARN: Code duplicated, block: B:99:0x02c9  */
        /* JADX WARN: Instruction removed from duplicated block: B:94:0x02ab, please report this as an issue */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws CCCException {
            int i;
            int i2;
            int i3;
            Object punchCategories;
            int i4;
            int i5;
            List arrayList;
            int i6;
            int i7;
            int i8;
            int i9;
            ArrayList arrayList2;
            int i10;
            RepairEligibilityResponse repairEligibilityResponse;
            List list;
            Object roAndTeamsEligibility;
            List list2;
            List list3;
            int i11;
            String str;
            String str2;
            String str3;
            String str4;
            boolean zIsAbleToDoMultipleRepairOrders;
            List<EligibleTeam> listEmptyList;
            boolean zIsRepairOrderEligible;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i12 = this.label;
            try {
                try {
                    try {
                        if (i12 == 0) {
                            ResultKt.throwOnFailure(obj);
                            Integer selectedRepairFacilityId = SelectPunchTypeModelFactory.this.getSharedAppViewModel().getSelectedRepairFacilityId();
                            if (selectedRepairFacilityId != null) {
                                int iIntValue = selectedRepairFacilityId.intValue();
                                int userId = (int) SelectPunchTypeModelFactory.this.getSharedAppViewModel().getUserId();
                                int workerID = SelectPunchTypeModelFactory.this.getSharedAppViewModel().getWorkerID();
                                int i13 = this.$punchProcessType == PunchProcessType.Break ? 1 : 0;
                                try {
                                    if (i13 == 0) {
                                        try {
                                            TimeClockPunch.Companion companion = TimeClockPunch.INSTANCE;
                                            PunchCategoryType punchCategoryType = PunchCategoryType.WorkTime;
                                            ITimeCardService timeCardService = SelectPunchTypeModelFactory.this.getTimeCardService();
                                            Integer numBoxInt = Boxing.boxInt(iIntValue);
                                            Long l = this.$timecardId;
                                            AnonymousClass2 anonymousClass2 = this;
                                            this.I$0 = iIntValue;
                                            this.I$1 = userId;
                                            this.I$2 = workerID;
                                            this.I$3 = i13;
                                            this.label = 1;
                                            int i14 = i13;
                                            i3 = workerID;
                                            punchCategories = companion.getPunchCategories(punchCategoryType, timeCardService, numBoxInt, userId, i3, l, anonymousClass2);
                                            if (punchCategories != coroutine_suspended) {
                                                i4 = iIntValue;
                                                i2 = i14;
                                                i5 = userId;
                                            }
                                        } catch (Exception e) {
                                            e = e;
                                            i3 = workerID;
                                            int i15 = i13;
                                            i = iIntValue;
                                            i2 = i15;
                                            i8 = i3;
                                            if (!Exception_TypesKt.isInvalidSessionError(e)) {
                                                TracerKt.getTracerX().traceError("Error occurred while building punch type model for worker " + i8, e);
                                            }
                                            if (i2 != 0) {
                                                str = "Break Type";
                                            } else {
                                                str = "Punch Type";
                                            }
                                            if (i2 != 0) {
                                                str2 = "START BREAK";
                                            } else {
                                                str2 = "START CLOCK-IN";
                                            }
                                            return new SelectPunchTypeModel(this.$timecardId, this.$punchProcessType, str, str2, CollectionsKt.emptyList(), new DropDownFieldProperty("punchTypeNote", (String) null, (PickerItem) null, "Add Note", CollectionsKt.emptyList(), false, false, false, false, false, (FormFieldValidationError) null, 2018, (DefaultConstructorMarker) null), i, null, new FormFieldProperty("notes", (String) null, (Object) null, (String) null, (String) null, false, (Integer) null, (Object) null, (Object) null, false, false, false, true, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 126974, (DefaultConstructorMarker) null), false, false, CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, this.$lastPunchRepairOrderIds, e, 1152, null);
                                        }
                                    } else {
                                        i3 = workerID;
                                        int i16 = i13;
                                        arrayList = new ArrayList();
                                        i6 = userId;
                                        i7 = iIntValue;
                                        i2 = i16;
                                        i9 = i3;
                                        if (i2 != 0) {
                                            arrayList2 = CollectionsKt.toMutableList((Collection) this.$breakPunchItems);
                                        } else {
                                            arrayList2 = new ArrayList();
                                        }
                                        if (i2 == 0) {
                                            this.L$0 = arrayList;
                                            this.L$1 = arrayList2;
                                            this.I$0 = i7;
                                            this.I$1 = i6;
                                            this.I$2 = i9;
                                            this.I$3 = i2;
                                            this.label = 2;
                                            list = arrayList2;
                                            roAndTeamsEligibility = TimeClockPunch.INSTANCE.getRoAndTeamsEligibility(SelectPunchTypeModelFactory.this.getTimeCardService(), Boxing.boxInt(i7), i6, i9, this);
                                            if (roAndTeamsEligibility != coroutine_suspended) {
                                                list2 = list;
                                                list3 = arrayList;
                                                i11 = i7;
                                                i8 = i9;
                                                i9 = i8;
                                                i10 = i11;
                                                repairEligibilityResponse = (RepairEligibilityResponse) roAndTeamsEligibility;
                                                arrayList = list3;
                                                arrayList2 = list2;
                                            }
                                        } else {
                                            i10 = i7;
                                            repairEligibilityResponse = null;
                                        }
                                        if (repairEligibilityResponse != null) {
                                            if (repairEligibilityResponse.isRepairOrderEligible()) {
                                                arrayList.add(new PunchTypeItem((String) null, (Long) null, (Long) null, "Repair Orders", PunchType.Repair, (Long) null, (Long) null, (List) null, (EligibleTeam) null, false, false, false, false, (PunchVoidReasonType) null, (List) null, (String) null, (String) null, PreDefinedPunchType.RepairOrders, 131047, (DefaultConstructorMarker) null));
                                            }
                                        }
                                        if (repairEligibilityResponse != null) {
                                            arrayList.add(new PunchTypeItem((String) null, (Long) null, (Long) null, "Teams", PunchType.Repair, (Long) null, (Long) null, (List) null, (EligibleTeam) null, false, false, false, false, (PunchVoidReasonType) null, (List) null, (String) null, (String) null, PreDefinedPunchType.Teams, 131047, (DefaultConstructorMarker) null));
                                        }
                                        if (i2 != 0) {
                                            str3 = "Break Type";
                                        } else {
                                            str3 = "Punch Type";
                                        }
                                        if (i2 != 0) {
                                            str4 = "START BREAK";
                                        } else {
                                            str4 = "START CLOCK-IN";
                                        }
                                        List listPlus = CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList2);
                                        DropDownFieldProperty dropDownFieldProperty = new DropDownFieldProperty("punchTypeNote", (String) null, (PickerItem) null, "Add Note", CollectionsKt.emptyList(), false, false, false, false, false, (FormFieldValidationError) null, 2018, (DefaultConstructorMarker) null);
                                        FormFieldProperty formFieldProperty = new FormFieldProperty("notes", (String) null, (Object) null, (String) null, (String) null, false, (Integer) null, (Object) null, (Object) null, false, false, false, true, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 126974, (DefaultConstructorMarker) null);
                                        if (repairEligibilityResponse != null) {
                                            zIsAbleToDoMultipleRepairOrders = repairEligibilityResponse.isAbleToDoMultipleRepairOrders();
                                        } else {
                                            zIsAbleToDoMultipleRepairOrders = false;
                                        }
                                        List listEmptyList2 = CollectionsKt.emptyList();
                                        if (repairEligibilityResponse != null) {
                                            listEmptyList = CollectionsKt.emptyList();
                                        } else {
                                            listEmptyList = CollectionsKt.emptyList();
                                        }
                                        List<EligibleTeam> list4 = listEmptyList;
                                        if (repairEligibilityResponse != null) {
                                            zIsRepairOrderEligible = repairEligibilityResponse.isRepairOrderEligible();
                                        } else {
                                            zIsRepairOrderEligible = false;
                                        }
                                        return new SelectPunchTypeModel(this.$timecardId, this.$punchProcessType, str3, str4, listPlus, dropDownFieldProperty, i10, null, formFieldProperty, false, zIsAbleToDoMultipleRepairOrders, listEmptyList2, list4, zIsRepairOrderEligible, this.$lastPunchRepairOrderIds, null, 32896, null);
                                    }
                                    return coroutine_suspended;
                                } catch (Exception e2) {
                                    e = e2;
                                }
                            } else {
                                throw new CCCException("Selected Repair Facility ID is null for worker " + SelectPunchTypeModelFactory.this.getSharedAppViewModel().getWorkerID(), null);
                            }
                        } else {
                            if (i12 != 1) {
                                if (i12 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                i2 = this.I$3;
                                i8 = this.I$2;
                                i11 = this.I$0;
                                list2 = (List) this.L$1;
                                list3 = (List) this.L$0;
                                try {
                                    ResultKt.throwOnFailure(obj);
                                    roAndTeamsEligibility = obj;
                                    i9 = i8;
                                    i10 = i11;
                                    repairEligibilityResponse = (RepairEligibilityResponse) roAndTeamsEligibility;
                                    arrayList = list3;
                                    arrayList2 = list2;
                                    if (repairEligibilityResponse != null) {
                                        try {
                                            if (repairEligibilityResponse.isRepairOrderEligible()) {
                                                arrayList.add(new PunchTypeItem((String) null, (Long) null, (Long) null, "Repair Orders", PunchType.Repair, (Long) null, (Long) null, (List) null, (EligibleTeam) null, false, false, false, false, (PunchVoidReasonType) null, (List) null, (String) null, (String) null, PreDefinedPunchType.RepairOrders, 131047, (DefaultConstructorMarker) null));
                                            }
                                        } catch (Exception e3) {
                                            e = e3;
                                            i8 = i9;
                                            i = i10;
                                            if (!Exception_TypesKt.isInvalidSessionError(e)) {
                                                TracerKt.getTracerX().traceError("Error occurred while building punch type model for worker " + i8, e);
                                            }
                                            if (i2 != 0) {
                                                str = "Break Type";
                                            } else {
                                                str = "Punch Type";
                                            }
                                            if (i2 != 0) {
                                                str2 = "START BREAK";
                                            } else {
                                                str2 = "START CLOCK-IN";
                                            }
                                            return new SelectPunchTypeModel(this.$timecardId, this.$punchProcessType, str, str2, CollectionsKt.emptyList(), new DropDownFieldProperty("punchTypeNote", (String) null, (PickerItem) null, "Add Note", CollectionsKt.emptyList(), false, false, false, false, false, (FormFieldValidationError) null, 2018, (DefaultConstructorMarker) null), i, null, new FormFieldProperty("notes", (String) null, (Object) null, (String) null, (String) null, false, (Integer) null, (Object) null, (Object) null, false, false, false, true, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 126974, (DefaultConstructorMarker) null), false, false, CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, this.$lastPunchRepairOrderIds, e, 1152, null);
                                        }
                                    }
                                    if (repairEligibilityResponse != null && repairEligibilityResponse.getTeams().size() > 0) {
                                        arrayList.add(new PunchTypeItem((String) null, (Long) null, (Long) null, "Teams", PunchType.Repair, (Long) null, (Long) null, (List) null, (EligibleTeam) null, false, false, false, false, (PunchVoidReasonType) null, (List) null, (String) null, (String) null, PreDefinedPunchType.Teams, 131047, (DefaultConstructorMarker) null));
                                    }
                                    if (i2 != 0) {
                                        str3 = "Break Type";
                                    } else {
                                        str3 = "Punch Type";
                                    }
                                    if (i2 != 0) {
                                        str4 = "START BREAK";
                                    } else {
                                        str4 = "START CLOCK-IN";
                                    }
                                    List listPlus2 = CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList2);
                                    DropDownFieldProperty dropDownFieldProperty2 = new DropDownFieldProperty("punchTypeNote", (String) null, (PickerItem) null, "Add Note", CollectionsKt.emptyList(), false, false, false, false, false, (FormFieldValidationError) null, 2018, (DefaultConstructorMarker) null);
                                    FormFieldProperty formFieldProperty2 = new FormFieldProperty("notes", (String) null, (Object) null, (String) null, (String) null, false, (Integer) null, (Object) null, (Object) null, false, false, false, true, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 126974, (DefaultConstructorMarker) null);
                                    if (repairEligibilityResponse != null) {
                                        zIsAbleToDoMultipleRepairOrders = repairEligibilityResponse.isAbleToDoMultipleRepairOrders();
                                    } else {
                                        zIsAbleToDoMultipleRepairOrders = false;
                                    }
                                    List listEmptyList3 = CollectionsKt.emptyList();
                                    if (repairEligibilityResponse != null || (listEmptyList = repairEligibilityResponse.getTeams()) == null) {
                                        listEmptyList = CollectionsKt.emptyList();
                                    }
                                    List<EligibleTeam> list5 = listEmptyList;
                                    if (repairEligibilityResponse != null) {
                                        zIsRepairOrderEligible = repairEligibilityResponse.isRepairOrderEligible();
                                    } else {
                                        zIsRepairOrderEligible = false;
                                    }
                                    return new SelectPunchTypeModel(this.$timecardId, this.$punchProcessType, str3, str4, listPlus2, dropDownFieldProperty2, i10, null, formFieldProperty2, false, zIsAbleToDoMultipleRepairOrders, listEmptyList3, list5, zIsRepairOrderEligible, this.$lastPunchRepairOrderIds, null, 32896, null);
                                } catch (Exception e4) {
                                    e = e4;
                                    i = i11;
                                    if (!Exception_TypesKt.isInvalidSessionError(e)) {
                                        TracerKt.getTracerX().traceError("Error occurred while building punch type model for worker " + i8, e);
                                    }
                                    if (i2 != 0) {
                                        str = "Break Type";
                                    } else {
                                        str = "Punch Type";
                                    }
                                    if (i2 != 0) {
                                        str2 = "START BREAK";
                                    } else {
                                        str2 = "START CLOCK-IN";
                                    }
                                    return new SelectPunchTypeModel(this.$timecardId, this.$punchProcessType, str, str2, CollectionsKt.emptyList(), new DropDownFieldProperty("punchTypeNote", (String) null, (PickerItem) null, "Add Note", CollectionsKt.emptyList(), false, false, false, false, false, (FormFieldValidationError) null, 2018, (DefaultConstructorMarker) null), i, null, new FormFieldProperty("notes", (String) null, (Object) null, (String) null, (String) null, false, (Integer) null, (Object) null, (Object) null, false, false, false, true, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 126974, (DefaultConstructorMarker) null), false, false, CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, this.$lastPunchRepairOrderIds, e, 1152, null);
                                }
                            }
                            i2 = this.I$3;
                            int i17 = this.I$2;
                            i5 = this.I$1;
                            i4 = this.I$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                punchCategories = obj;
                                i3 = i17;
                            } catch (Exception e5) {
                                e = e5;
                                i8 = i17;
                                i = i4;
                                if (!Exception_TypesKt.isInvalidSessionError(e)) {
                                    TracerKt.getTracerX().traceError("Error occurred while building punch type model for worker " + i8, e);
                                }
                                if (i2 != 0) {
                                    str = "Break Type";
                                } else {
                                    str = "Punch Type";
                                }
                                if (i2 != 0) {
                                    str2 = "START BREAK";
                                } else {
                                    str2 = "START CLOCK-IN";
                                }
                                return new SelectPunchTypeModel(this.$timecardId, this.$punchProcessType, str, str2, CollectionsKt.emptyList(), new DropDownFieldProperty("punchTypeNote", (String) null, (PickerItem) null, "Add Note", CollectionsKt.emptyList(), false, false, false, false, false, (FormFieldValidationError) null, 2018, (DefaultConstructorMarker) null), i, null, new FormFieldProperty("notes", (String) null, (Object) null, (String) null, (String) null, false, (Integer) null, (Object) null, (Object) null, false, false, false, true, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 126974, (DefaultConstructorMarker) null), false, false, CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, this.$lastPunchRepairOrderIds, e, 1152, null);
                            }
                        }
                        if (i2 != 0) {
                            arrayList2 = CollectionsKt.toMutableList((Collection) this.$breakPunchItems);
                        } else {
                            arrayList2 = new ArrayList();
                        }
                        if (i2 == 0) {
                            this.L$0 = arrayList;
                            this.L$1 = arrayList2;
                            this.I$0 = i7;
                            this.I$1 = i6;
                            this.I$2 = i9;
                            this.I$3 = i2;
                            this.label = 2;
                            list = arrayList2;
                            roAndTeamsEligibility = TimeClockPunch.INSTANCE.getRoAndTeamsEligibility(SelectPunchTypeModelFactory.this.getTimeCardService(), Boxing.boxInt(i7), i6, i9, this);
                            if (roAndTeamsEligibility != coroutine_suspended) {
                                list2 = list;
                                list3 = arrayList;
                                i11 = i7;
                                i8 = i9;
                                i9 = i8;
                                i10 = i11;
                                repairEligibilityResponse = (RepairEligibilityResponse) roAndTeamsEligibility;
                                arrayList = list3;
                                arrayList2 = list2;
                            }
                            return coroutine_suspended;
                        }
                        i10 = i7;
                        repairEligibilityResponse = null;
                        if (repairEligibilityResponse != null) {
                            if (repairEligibilityResponse.isRepairOrderEligible()) {
                                arrayList.add(new PunchTypeItem((String) null, (Long) null, (Long) null, "Repair Orders", PunchType.Repair, (Long) null, (Long) null, (List) null, (EligibleTeam) null, false, false, false, false, (PunchVoidReasonType) null, (List) null, (String) null, (String) null, PreDefinedPunchType.RepairOrders, 131047, (DefaultConstructorMarker) null));
                            }
                        }
                        if (repairEligibilityResponse != null) {
                            arrayList.add(new PunchTypeItem((String) null, (Long) null, (Long) null, "Teams", PunchType.Repair, (Long) null, (Long) null, (List) null, (EligibleTeam) null, false, false, false, false, (PunchVoidReasonType) null, (List) null, (String) null, (String) null, PreDefinedPunchType.Teams, 131047, (DefaultConstructorMarker) null));
                        }
                        if (i2 != 0) {
                            str3 = "Break Type";
                        } else {
                            str3 = "Punch Type";
                        }
                        if (i2 != 0) {
                            str4 = "START BREAK";
                        } else {
                            str4 = "START CLOCK-IN";
                        }
                        List listPlus3 = CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList2);
                        DropDownFieldProperty dropDownFieldProperty3 = new DropDownFieldProperty("punchTypeNote", (String) null, (PickerItem) null, "Add Note", CollectionsKt.emptyList(), false, false, false, false, false, (FormFieldValidationError) null, 2018, (DefaultConstructorMarker) null);
                        FormFieldProperty formFieldProperty3 = new FormFieldProperty("notes", (String) null, (Object) null, (String) null, (String) null, false, (Integer) null, (Object) null, (Object) null, false, false, false, true, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 126974, (DefaultConstructorMarker) null);
                        if (repairEligibilityResponse != null) {
                            zIsAbleToDoMultipleRepairOrders = repairEligibilityResponse.isAbleToDoMultipleRepairOrders();
                        } else {
                            zIsAbleToDoMultipleRepairOrders = false;
                        }
                        List listEmptyList4 = CollectionsKt.emptyList();
                        if (repairEligibilityResponse != null) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        List<EligibleTeam> list6 = listEmptyList;
                        if (repairEligibilityResponse != null) {
                            zIsRepairOrderEligible = repairEligibilityResponse.isRepairOrderEligible();
                        } else {
                            zIsRepairOrderEligible = false;
                        }
                        return new SelectPunchTypeModel(this.$timecardId, this.$punchProcessType, str3, str4, listPlus3, dropDownFieldProperty3, i10, null, formFieldProperty3, false, zIsAbleToDoMultipleRepairOrders, listEmptyList4, list6, zIsRepairOrderEligible, this.$lastPunchRepairOrderIds, null, 32896, null);
                    } catch (Exception e6) {
                        e = e6;
                        i = i7;
                        i8 = i9;
                        if (!Exception_TypesKt.isInvalidSessionError(e)) {
                            TracerKt.getTracerX().traceError("Error occurred while building punch type model for worker " + i8, e);
                        }
                        if (i2 != 0) {
                            str = "Break Type";
                        } else {
                            str = "Punch Type";
                        }
                        if (i2 != 0) {
                            str2 = "START BREAK";
                        } else {
                            str2 = "START CLOCK-IN";
                        }
                        return new SelectPunchTypeModel(this.$timecardId, this.$punchProcessType, str, str2, CollectionsKt.emptyList(), new DropDownFieldProperty("punchTypeNote", (String) null, (PickerItem) null, "Add Note", CollectionsKt.emptyList(), false, false, false, false, false, (FormFieldValidationError) null, 2018, (DefaultConstructorMarker) null), i, null, new FormFieldProperty("notes", (String) null, (Object) null, (String) null, (String) null, false, (Integer) null, (Object) null, (Object) null, false, false, false, true, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 126974, (DefaultConstructorMarker) null), false, false, CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, this.$lastPunchRepairOrderIds, e, 1152, null);
                    }
                    Iterable iterable = (Iterable) punchCategories;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(PunchTypeItem.Companion.fromTimecardPunchCategory$default(PunchTypeItem.INSTANCE, (TimecardPunchCategory) it.next(), PunchType.Work, 0L, 4, null));
                    }
                    arrayList = CollectionsKt.toMutableList((Collection) arrayList3);
                    i7 = i4;
                    i6 = i5;
                    i9 = i3;
                } catch (Exception e7) {
                    e = e7;
                    i = i4;
                    i8 = i3;
                    if (!Exception_TypesKt.isInvalidSessionError(e)) {
                        TracerKt.getTracerX().traceError("Error occurred while building punch type model for worker " + i8, e);
                    }
                    if (i2 != 0) {
                        str = "Break Type";
                    } else {
                        str = "Punch Type";
                    }
                    if (i2 != 0) {
                        str2 = "START BREAK";
                    } else {
                        str2 = "START CLOCK-IN";
                    }
                    return new SelectPunchTypeModel(this.$timecardId, this.$punchProcessType, str, str2, CollectionsKt.emptyList(), new DropDownFieldProperty("punchTypeNote", (String) null, (PickerItem) null, "Add Note", CollectionsKt.emptyList(), false, false, false, false, false, (FormFieldValidationError) null, 2018, (DefaultConstructorMarker) null), i, null, new FormFieldProperty("notes", (String) null, (Object) null, (String) null, (String) null, false, (Integer) null, (Object) null, (Object) null, false, false, false, true, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 126974, (DefaultConstructorMarker) null), false, false, CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, this.$lastPunchRepairOrderIds, e, 1152, null);
                }
            } catch (CancellationException e8) {
                throw e8;
            }
        }
    }

    public final Object buildPunchTypeModel(PunchProcessType punchProcessType, Long l, List<Long> list, List<PunchTypeItem> list2, Continuation<? super SelectPunchTypeModel> continuation) throws Exception {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(punchProcessType, l, list2, list, null), continuation);
    }
}
