package com.cccis.cccone.views.diagnostic.history.report.summary;

import androidx.savedstate.SavedStateRegistryOwner;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanReport;
import com.cccis.cccone.views.diagnostic.history.report.DiagnosticsScanReportListener;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SummaryFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/views/diagnostic/history/report/summary/DiagnosticsScanReportSummaryViewModel$Factory;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.diagnostic.history.report.summary.SummaryFragment$vmFactory$2$1", f = "SummaryFragment.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, nl = {41}, s = {}, v = 2)
final class SummaryFragment$vmFactory$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DiagnosticsScanReportSummaryViewModel.Factory>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ SummaryFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SummaryFragment$vmFactory$2$1(SummaryFragment summaryFragment, Continuation<? super SummaryFragment$vmFactory$2$1> continuation) {
        super(2, continuation);
        this.this$0 = summaryFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SummaryFragment$vmFactory$2$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DiagnosticsScanReportSummaryViewModel.Factory> continuation) {
        return ((SummaryFragment$vmFactory$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SavedStateRegistryOwner savedStateRegistryOwner;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Object context = this.this$0.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.savedstate.SavedStateRegistryOwner");
            SavedStateRegistryOwner savedStateRegistryOwner2 = (SavedStateRegistryOwner) context;
            DiagnosticsScanReportListener listener = this.this$0.getListener();
            Intrinsics.checkNotNull(listener);
            this.L$0 = savedStateRegistryOwner2;
            this.label = 1;
            Object diagnosticsReport = listener.getDiagnosticsReport(this);
            if (diagnosticsReport == coroutine_suspended) {
                return coroutine_suspended;
            }
            savedStateRegistryOwner = savedStateRegistryOwner2;
            obj = diagnosticsReport;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            savedStateRegistryOwner = (SavedStateRegistryOwner) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        DiagnosticsScanReportListener listener2 = this.this$0.getListener();
        Intrinsics.checkNotNull(listener2);
        return new DiagnosticsScanReportSummaryViewModel.Factory(savedStateRegistryOwner, (DiagnosticsScanReport) obj, listener2.provideResourceResolver());
    }
}
