package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail;

import com.cccis.cccone.domainObjects.rfcloud.claim.Claim;
import com.cccis.cccone.domainObjects.rfcloud.claim.InsuranceCompany;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossIdResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationOfficeConfig;
import com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileViewModel;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: TLValuationDetailViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailViewModel$onValuationUserIdChanged$1$1", f = "TLValuationDetailViewModel.kt", i = {0, 0}, l = {232}, m = "invokeSuspend", n = {"workfileViewModel", "carrierCode"}, nl = {237}, s = {"L$0", "L$1"}, v = 2)
final class TLValuationDetailViewModel$onValuationUserIdChanged$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TotalLossIdResponse $currentValuationOffice;
    final /* synthetic */ Function0<Unit> $onLoadingData;
    final /* synthetic */ Function1<Exception, Unit> $onLoadingDataComplete;
    final /* synthetic */ TotalLossIdResponse $valuationOffice;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TLValuationDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    TLValuationDetailViewModel$onValuationUserIdChanged$1$1(Function0<Unit> function0, TLValuationDetailViewModel tLValuationDetailViewModel, TotalLossIdResponse totalLossIdResponse, Function1<? super Exception, Unit> function1, TotalLossIdResponse totalLossIdResponse2, Continuation<? super TLValuationDetailViewModel$onValuationUserIdChanged$1$1> continuation) {
        super(2, continuation);
        this.$onLoadingData = function0;
        this.this$0 = tLValuationDetailViewModel;
        this.$valuationOffice = totalLossIdResponse;
        this.$onLoadingDataComplete = function1;
        this.$currentValuationOffice = totalLossIdResponse2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TLValuationDetailViewModel$onValuationUserIdChanged$1$1(this.$onLoadingData, this.this$0, this.$valuationOffice, this.$onLoadingDataComplete, this.$currentValuationOffice, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TLValuationDetailViewModel$onValuationUserIdChanged$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Scope rootScope;
        Class<SharedWorkfileViewModel> cls;
        Object objOnCurrentValuationOfficeChanged;
        InsuranceCompany insuranceCompany;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.$onLoadingData.invoke();
                KoinComponent koinComponent = this.this$0;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                    cls = SharedWorkfileViewModel.class;
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                    cls = SharedWorkfileViewModel.class;
                }
                SharedWorkfileViewModel sharedWorkfileViewModel = (SharedWorkfileViewModel) rootScope.get(Reflection.getOrCreateKotlinClass(cls), null, null);
                Claim claimInfo = sharedWorkfileViewModel.getModel().getValue().getClaimInfo();
                String carrierCode = (claimInfo == null || (insuranceCompany = claimInfo.getInsuranceCompany()) == null) ? null : insuranceCompany.getCarrierCode();
                String str = carrierCode;
                if (str == null || str.length() == 0) {
                    throw new CCCException("CarrierCode is required to get Valuation Office profile", null, 2, null);
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(sharedWorkfileViewModel);
                this.L$1 = SpillingKt.nullOutSpilledVariable(carrierCode);
                this.label = 1;
                objOnCurrentValuationOfficeChanged = this.this$0.getValuationOfficeConfigService().onCurrentValuationOfficeChanged(this.$valuationOffice.getTotalLossId(), sharedWorkfileViewModel.getModel().getValue().getWorkfileId(), this);
                if (objOnCurrentValuationOfficeChanged == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objOnCurrentValuationOfficeChanged = obj;
            }
            this.this$0.resetTaxFields((ValuationOfficeConfig) objOnCurrentValuationOfficeChanged);
            this.$onLoadingDataComplete.invoke(null);
        } catch (Exception e) {
            TotalLossIdResponse totalLossIdResponse = this.$currentValuationOffice;
            if (totalLossIdResponse != null) {
                TLValuationDetailViewModel tLValuationDetailViewModel = this.this$0;
                ITracer.traceDebug$default(TracerKt.getTracerX(), "Reverting selected Valuation Office back to : " + totalLossIdResponse.getTotalLossId(), null, 2, null);
                tLValuationDetailViewModel.getValuationUserId().onValueChanged(tLValuationDetailViewModel.getValuationUserId().findPickerItem(totalLossIdResponse));
                tLValuationDetailViewModel._model.setValue(TLValuationDetailModel.copy$default(tLValuationDetailViewModel.getModel().getValue(), null, null, null, null, null, null, null, null, null, tLValuationDetailViewModel.getValuationUserId().getModel().getValue(), false, false, false, null, null, 32255, null));
            }
            this.$onLoadingDataComplete.invoke(e);
            TracerKt.getTracerX().traceError("Failed to change selected valuation office", e);
        }
        return Unit.INSTANCE;
    }
}
