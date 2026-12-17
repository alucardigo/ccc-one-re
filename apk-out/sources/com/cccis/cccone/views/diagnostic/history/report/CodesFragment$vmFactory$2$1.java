package com.cccis.cccone.views.diagnostic.history.report;

import androidx.savedstate.SavedStateRegistryOwner;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanReport;
import com.cccis.framework.core.android.tools.ResourceResolver;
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

/* JADX INFO: compiled from: CodesFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsCodesViewModelFactory;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.diagnostic.history.report.CodesFragment$vmFactory$2$1", f = "CodesFragment.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, nl = {54}, s = {}, v = 2)
final class CodesFragment$vmFactory$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DiagnosticsCodesViewModelFactory>, Object> {
    int label;
    final /* synthetic */ CodesFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CodesFragment$vmFactory$2$1(CodesFragment codesFragment, Continuation<? super CodesFragment$vmFactory$2$1> continuation) {
        super(2, continuation);
        this.this$0 = codesFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CodesFragment$vmFactory$2$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DiagnosticsCodesViewModelFactory> continuation) {
        return ((CodesFragment$vmFactory$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DiagnosticsScanReport diagnosticsScanReport;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DiagnosticsScanReportListener listener = this.this$0.getListener();
            if (listener != null) {
                this.label = 1;
                obj = listener.getDiagnosticsReport(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                diagnosticsScanReport = null;
            }
            DiagnosticsScanReportListener listener2 = this.this$0.getListener();
            ResourceResolver resourceResolverProvideResourceResolver = listener2 != null ? listener2.provideResourceResolver() : null;
            Object context = this.this$0.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.savedstate.SavedStateRegistryOwner");
            return new DiagnosticsCodesViewModelFactory(diagnosticsScanReport, resourceResolverProvideResourceResolver, (SavedStateRegistryOwner) context);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        diagnosticsScanReport = (DiagnosticsScanReport) obj;
        DiagnosticsScanReportListener listener3 = this.this$0.getListener();
        if (listener3 != null) {
        }
        Object context2 = this.this$0.getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.savedstate.SavedStateRegistryOwner");
        return new DiagnosticsCodesViewModelFactory(diagnosticsScanReport, resourceResolverProvideResourceResolver, (SavedStateRegistryOwner) context2);
    }
}
