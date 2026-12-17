package com.cccis.cccone.views.workFile.areas.repairPlan;

import java.util.GregorianCalendar;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkFileRepairPlanViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanViewController$onEditRepairPhase$1$1", f = "WorkFileRepairPlanViewController.kt", i = {0}, l = {96}, m = "invokeSuspend", n = {"gregorianCalendar"}, nl = {101}, s = {"L$0"}, v = 2)
final class WorkFileRepairPlanViewController$onEditRepairPhase$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $dayOfMonth;
    final /* synthetic */ int $hour;
    final /* synthetic */ int $minute;
    final /* synthetic */ int $monthOfYear;
    final /* synthetic */ RepairPhaseViewModel $repairPhaseViewModel;
    final /* synthetic */ int $year;
    Object L$0;
    int label;
    final /* synthetic */ WorkFileRepairPlanViewController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkFileRepairPlanViewController$onEditRepairPhase$1$1(int i, int i2, int i3, int i4, int i5, WorkFileRepairPlanViewController workFileRepairPlanViewController, RepairPhaseViewModel repairPhaseViewModel, Continuation<? super WorkFileRepairPlanViewController$onEditRepairPhase$1$1> continuation) {
        super(2, continuation);
        this.$year = i;
        this.$monthOfYear = i2;
        this.$dayOfMonth = i3;
        this.$hour = i4;
        this.$minute = i5;
        this.this$0 = workFileRepairPlanViewController;
        this.$repairPhaseViewModel = repairPhaseViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkFileRepairPlanViewController$onEditRepairPhase$1$1(this.$year, this.$monthOfYear, this.$dayOfMonth, this.$hour, this.$minute, this.this$0, this.$repairPhaseViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkFileRepairPlanViewController$onEditRepairPhase$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            GregorianCalendar gregorianCalendar = new GregorianCalendar(this.$year, this.$monthOfYear, this.$dayOfMonth, this.$hour, this.$minute);
            this.L$0 = SpillingKt.nullOutSpilledVariable(gregorianCalendar);
            this.label = 1;
            if (this.this$0.getViewModel().updateRepairPhaseAsync(this.$repairPhaseViewModel, false, gregorianCalendar.getTime(), this) == coroutine_suspended) {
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
