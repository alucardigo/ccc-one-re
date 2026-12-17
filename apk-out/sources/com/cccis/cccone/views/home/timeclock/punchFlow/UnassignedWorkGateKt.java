package com.cccis.cccone.views.home.timeclock.punchFlow;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.RepairEligibilityResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.AssignedToMeFilterModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.RepairOrderFilterModel;
import com.cccis.cccone.xrfmobile.common.SharedAppViewModel;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.Koin;

/* JADX INFO: compiled from: UnassignedWorkGate.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0000\u001a\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0000\u001a\u001a\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0000\u001a\u001e\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0080@¢\u0006\u0002\u0010\u0011\u001a\u0016\u0010\f\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H\u0080@¢\u0006\u0002\u0010\u0014\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"UNASSIGNED_WORK_RESTRICTED_MESSAGE", "", "unassignedWorkAccessFrom", "Lcom/cccis/cccone/views/home/timeclock/punchFlow/UnassignedWorkAccess;", "eligibility", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/RepairEligibilityResponse;", "shouldForceAssignedToMeFilter", "", "access", "activeFilter", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/RepairOrderFilterModel;", "shouldBlockClearingAssignedToMe", "loadUnassignedWorkAccess", "timeCardService", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/ITimeCardService;", "sharedAppViewModel", "Lcom/cccis/cccone/xrfmobile/common/SharedAppViewModel;", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/ITimeCardService;Lcom/cccis/cccone/xrfmobile/common/SharedAppViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "koin", "Lorg/koin/core/Koin;", "(Lorg/koin/core/Koin;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class UnassignedWorkGateKt {
    public static final String UNASSIGNED_WORK_RESTRICTED_MESSAGE = "You can only clock into repair orders assigned to you.";

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.timeclock.punchFlow.UnassignedWorkGateKt$loadUnassignedWorkAccess$1, reason: invalid class name */
    /* JADX INFO: compiled from: UnassignedWorkGate.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.punchFlow.UnassignedWorkGateKt", f = "UnassignedWorkGate.kt", i = {0, 0, 0}, l = {56}, m = "loadUnassignedWorkAccess", n = {"timeCardService", "sharedAppViewModel", "repairFacilityId"}, nl = {61}, s = {"L$0", "L$1", "I$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UnassignedWorkGateKt.loadUnassignedWorkAccess(null, null, this);
        }
    }

    public static final UnassignedWorkAccess unassignedWorkAccessFrom(RepairEligibilityResponse repairEligibilityResponse) {
        if (repairEligibilityResponse == null) {
            return UnassignedWorkAccess.Allowed;
        }
        return repairEligibilityResponse.isAbleToDoUnassignedWork() ? UnassignedWorkAccess.Allowed : UnassignedWorkAccess.Restricted;
    }

    public static final boolean shouldForceAssignedToMeFilter(UnassignedWorkAccess access, RepairOrderFilterModel repairOrderFilterModel) {
        Intrinsics.checkNotNullParameter(access, "access");
        return access == UnassignedWorkAccess.Restricted && repairOrderFilterModel == null;
    }

    public static final boolean shouldBlockClearingAssignedToMe(UnassignedWorkAccess access, RepairOrderFilterModel repairOrderFilterModel) {
        Intrinsics.checkNotNullParameter(access, "access");
        return access == UnassignedWorkAccess.Restricted && (repairOrderFilterModel instanceof AssignedToMeFilterModel);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object loadUnassignedWorkAccess(ITimeCardService iTimeCardService, SharedAppViewModel sharedAppViewModel, Continuation<? super UnassignedWorkAccess> continuation) {
        AnonymousClass1 anonymousClass1;
        RepairEligibilityResponse repairEligibilityResponse;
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
        Object repairEligibility = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(repairEligibility);
                Integer selectedRepairFacilityId = sharedAppViewModel.getSelectedRepairFacilityId();
                if (selectedRepairFacilityId == null) {
                    return UnassignedWorkAccess.Allowed;
                }
                int iIntValue = selectedRepairFacilityId.intValue();
                int userId = (int) sharedAppViewModel.getUserId();
                int workerID = sharedAppViewModel.getWorkerID();
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(iTimeCardService);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel);
                anonymousClass1.I$0 = iIntValue;
                anonymousClass1.label = 1;
                repairEligibility = iTimeCardService.getRepairEligibility(userId, workerID, iIntValue, anonymousClass1);
                if (repairEligibility == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i2 = anonymousClass1.I$0;
                ResultKt.throwOnFailure(repairEligibility);
            }
            repairEligibilityResponse = (RepairEligibilityResponse) repairEligibility;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            TracerKt.getTracerX().traceWarning("Unable to load unassigned-work eligibility, leaving the gate open: " + e2.getMessage());
            repairEligibilityResponse = null;
        }
        UnassignedWorkAccess unassignedWorkAccessUnassignedWorkAccessFrom = unassignedWorkAccessFrom(repairEligibilityResponse);
        ITracer.traceDebug$default(TracerKt.getTracerX(), "UnassignedWorkGate: access=" + unassignedWorkAccessUnassignedWorkAccessFrom + ", isAbleToDoUnassignedWork=" + (repairEligibilityResponse != null ? Boxing.boxBoolean(repairEligibilityResponse.isAbleToDoUnassignedWork()) : null) + ", isRepairOrderEligible=" + (repairEligibilityResponse != null ? Boxing.boxBoolean(repairEligibilityResponse.isRepairOrderEligible()) : null) + ", eligibilityLoaded=" + (repairEligibilityResponse != null), null, 2, null);
        return unassignedWorkAccessUnassignedWorkAccessFrom;
    }

    public static final Object loadUnassignedWorkAccess(Koin koin, Continuation<? super UnassignedWorkAccess> continuation) {
        ITimeCardService iTimeCardService = (ITimeCardService) koin.getScopeRegistry().getRootScope().getOrNull(Reflection.getOrCreateKotlinClass(ITimeCardService.class), null, null);
        SharedAppViewModel sharedAppViewModel = (SharedAppViewModel) koin.getScopeRegistry().getRootScope().getOrNull(Reflection.getOrCreateKotlinClass(SharedAppViewModel.class), null, null);
        if (iTimeCardService == null || sharedAppViewModel == null) {
            TracerKt.getTracerX().traceWarning("Unassigned-work eligibility not resolvable (ITimeCardService=" + (iTimeCardService != null) + ", SharedAppViewModel=" + (sharedAppViewModel != null) + "); leaving the gate open");
            return UnassignedWorkAccess.Allowed;
        }
        return loadUnassignedWorkAccess(iTimeCardService, sharedAppViewModel, continuation);
    }
}
