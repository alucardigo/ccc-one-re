package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList;

import com.cccis.cccone.xrfmobile.common.notifications.LocationChangedEvent;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: InvoicesViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel$onActivated$7$1", f = "InvoicesViewModel.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, nl = {104}, s = {}, v = 2)
final class InvoicesViewModel$onActivated$7$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LocationChangedEvent $event;
    int label;
    final /* synthetic */ InvoicesViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InvoicesViewModel$onActivated$7$1(InvoicesViewModel invoicesViewModel, LocationChangedEvent locationChangedEvent, Continuation<? super InvoicesViewModel$onActivated$7$1> continuation) {
        super(2, continuation);
        this.this$0 = invoicesViewModel;
        this.$event = locationChangedEvent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvoicesViewModel$onActivated$7$1(this.this$0, this.$event, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvoicesViewModel$onActivated$7$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!this.this$0.getPermissionsUtil().hasAccessToInvoiceScanning()) {
                    this.this$0.getInvoiceListViewModel().setEmptyInvoicesViewModel(new EmptyInvoicesViewModel("Access Denied", "This location is not enabled for Scan Invoice.  Please contact your administrator."));
                    this.this$0.getInvoiceListViewModel().clear();
                    this.this$0._model.setValue(InvoicesModel.copy$default((InvoicesModel) this.this$0._model.getValue(), null, false, 0, 5, null));
                } else {
                    ITracer.traceDebug$default(TracerKt.getTracerX(), "Location changed to " + this.$event.getRepairFacilityId() + ".  Refreshing invoice list...", null, 2, null);
                    this.this$0._model.setValue(InvoicesModel.copy$default((InvoicesModel) this.this$0._model.getValue(), null, true, 0, 5, null));
                    this.label = 1;
                    if (InvoicesViewModel.loadData$default(this.this$0, false, this, 1, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Unit unit = Unit.INSTANCE;
        } catch (Exception e) {
            Function1<Throwable, Unit> locationChangedErrorHandler = this.this$0.getLocationChangedErrorHandler();
            if (locationChangedErrorHandler != null) {
                locationChangedErrorHandler.invoke(new CCCException("Failed to load invoices after changing location", e));
                Unit unit2 = Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }
}
