package com.cccis.cccone.views.diagnostic.history.report;

import androidx.savedstate.SavedStateRegistryOwner;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanModule;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanReport;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ModulesFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsModulesViewModelFactory;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.diagnostic.history.report.ModulesFragment$vmFactory$2$1", f = "ModulesFragment.kt", i = {}, l = {25}, m = "invokeSuspend", n = {}, nl = {25}, s = {}, v = 2)
final class ModulesFragment$vmFactory$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DiagnosticsModulesViewModelFactory>, Object> {
    int label;
    final /* synthetic */ ModulesFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ModulesFragment$vmFactory$2$1(ModulesFragment modulesFragment, Continuation<? super ModulesFragment$vmFactory$2$1> continuation) {
        super(2, continuation);
        this.this$0 = modulesFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ModulesFragment$vmFactory$2$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DiagnosticsModulesViewModelFactory> continuation) {
        return ((ModulesFragment$vmFactory$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<DiagnosticsScanModule> listEmptyList;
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
                listEmptyList = CollectionsKt.emptyList();
            }
            Object context = this.this$0.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.savedstate.SavedStateRegistryOwner");
            return new DiagnosticsModulesViewModelFactory(listEmptyList, (SavedStateRegistryOwner) context);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        DiagnosticsScanReport diagnosticsScanReport = (DiagnosticsScanReport) obj;
        if (diagnosticsScanReport == null || (listEmptyList = diagnosticsScanReport.getModules()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        Object context2 = this.this$0.getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.savedstate.SavedStateRegistryOwner");
        return new DiagnosticsModulesViewModelFactory(listEmptyList, (SavedStateRegistryOwner) context2);
    }
}
