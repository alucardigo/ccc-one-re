package com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels;

import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkfileSearchResult;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchItemViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.services.WorkfileSearchServiceWrapperKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: PayChangeMissingFormFieldROVM.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u0004\u0018\u00010\u0004J\b\u0010\n\u001a\u00020\u000bH\u0016J\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeMissingFormFieldROVM;", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestFieldVM;", "formFieldVM", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;", "Lcom/cccis/cccone/xrfmobile/common/repairOrder/RepairOrderDetails;", "<init>", "(Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;)V", "getFormFieldVM", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;", "getRoDetails", "clearField", "", "bindViewModelFlows", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getSearchedRO", "vm", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchItemViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PayChangeMissingFormFieldROVM extends PayChangeRequestFieldVM {
    public static final int $stable = 8;
    private final FormFieldPropertyViewModel<com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails> formFieldVM;

    public final FormFieldPropertyViewModel<com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails> getFormFieldVM() {
        return this.formFieldVM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayChangeMissingFormFieldROVM(FormFieldPropertyViewModel<com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails> formFieldVM) {
        super(PayChangeRequestFieldType.MISSING_RO, true, false, false, false, null, 32, null);
        Intrinsics.checkNotNullParameter(formFieldVM, "formFieldVM");
        this.formFieldVM = formFieldVM;
    }

    public final com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails getRoDetails() {
        return this.formFieldVM.getModel().getValue().getValue();
    }

    @Override // com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestFieldVM
    public void clearField() {
        this.formFieldVM.onValueChanged(null, "");
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeMissingFormFieldROVM$bindViewModelFlows$1, reason: invalid class name */
    /* JADX INFO: compiled from: PayChangeMissingFormFieldROVM.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeMissingFormFieldROVM$bindViewModelFlows$1", f = "PayChangeMissingFormFieldROVM.kt", i = {0, 0, 0}, l = {52}, m = "invokeSuspend", n = {"$this$collectLatest$iv", "action$iv", "$i$f$collectLatest"}, nl = {53}, s = {"L$0", "L$1", "I$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        Object L$1;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PayChangeMissingFormFieldROVM.this.new AnonymousClass1(continuation);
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
                StateFlow<Boolean> stateFlowIsReadOnlyFlow = PayChangeMissingFormFieldROVM.this.isReadOnlyFlow();
                C01201 c01201 = new C01201(PayChangeMissingFormFieldROVM.this, null);
                Intrinsics.checkNotNull(stateFlowIsReadOnlyFlow, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.FlowKt__CollectKt.collectLatest>");
                this.L$0 = SpillingKt.nullOutSpilledVariable(stateFlowIsReadOnlyFlow);
                this.L$1 = SpillingKt.nullOutSpilledVariable(c01201);
                this.I$0 = 0;
                this.label = 1;
                if (FlowKt.collectLatest((Flow) stateFlowIsReadOnlyFlow, (Function2) c01201, (Continuation<? super Unit>) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new IllegalStateException("SharedFlow never completes, this call should never return.");
        }

        /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeMissingFormFieldROVM$bindViewModelFlows$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PayChangeMissingFormFieldROVM.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "internalVal", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeMissingFormFieldROVM$bindViewModelFlows$1$1", f = "PayChangeMissingFormFieldROVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class C01201 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
            /* synthetic */ boolean Z$0;
            int label;
            final /* synthetic */ PayChangeMissingFormFieldROVM this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01201(PayChangeMissingFormFieldROVM payChangeMissingFormFieldROVM, Continuation<? super C01201> continuation) {
                super(2, continuation);
                this.this$0 = payChangeMissingFormFieldROVM;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01201 c01201 = new C01201(this.this$0, continuation);
                c01201.Z$0 = ((Boolean) obj).booleanValue();
                return c01201;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
                return ((C01201) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z = this.Z$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.getFormFieldVM().onReadOnlyChanged(z);
                return Unit.INSTANCE;
            }
        }
    }

    public final void bindViewModelFlows(CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass1(null), 3, null);
    }

    public final void getSearchedRO(WorkFileSearchItemViewModel vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        WorkfileSearchResult searchResult = vm.searchResult;
        Intrinsics.checkNotNullExpressionValue(searchResult, "searchResult");
        FormFieldPropertyViewModel<com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails> formFieldPropertyViewModel = this.formFieldVM;
        long id = searchResult.getId();
        String repairOrderNumber = searchResult.getRepairOrderNumber();
        Intrinsics.checkNotNull(repairOrderNumber);
        String primaryPhotoGuid = searchResult.getPrimaryPhotoGuid();
        Vehicle vehicleInfo = searchResult.getVehicleInfo();
        com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle sharedVehicle = vehicleInfo != null ? WorkfileSearchServiceWrapperKt.toSharedVehicle(vehicleInfo) : null;
        Vehicle vehicleInfo2 = searchResult.getVehicleInfo();
        formFieldPropertyViewModel.onValueChanged(new com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails(id, repairOrderNumber, primaryPhotoGuid, sharedVehicle, vehicleInfo2 != null ? vehicleInfo2.vin : null), searchResult.getRepairOrderNumberText());
    }
}
