package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition;

import androidx.core.app.NotificationCompat;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.SetConditionsRequest;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossIdResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossUserProfile;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationOfficeConfig;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.estimating.EstimatingTotalLossConditionCommentsType;
import com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationOfficeConfigService;
import com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationService;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.ITLValuationRequestSectionViewModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionDetailModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionRating;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionRatingModel;
import com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileViewModel;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: TLValuationConditionCategoryViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u001aJ*\u0010\u001b\u001a\u00020\u00182\u000e\u0010\u001c\u001a\n\u0018\u00010\u001dj\u0004\u0018\u0001`\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0080@¢\u0006\u0004\b!\u0010\"J\b\u0010#\u001a\u00020\u0018H\u0002J\u000e\u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020&J\u0006\u0010'\u001a\u00020\u0018J\u000e\u0010(\u001a\u00020\u0018H\u0094@¢\u0006\u0002\u0010)J\u0006\u0010*\u001a\u00020\u0018J\u0006\u0010+\u001a\u00020\u0018J\u0010\u0010,\u001a\u00020\u0018H\u0080@¢\u0006\u0004\b-\u0010)J\b\u0010.\u001a\u00020\u0012H\u0002J\u0015\u0010/\u001a\u00020\u00182\u0006\u00100\u001a\u00020&H\u0000¢\u0006\u0002\b1J\u000e\u00102\u001a\u00020\u0018H\u0086@¢\u0006\u0002\u0010)R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00128@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0013¨\u00063"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/TLValuationConditionCategoryViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/ITLValuationRequestSectionViewModel;", "initialState", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/TLValuationConditionCategoryModel;", "parent", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestViewModel;", "<init>", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/TLValuationConditionCategoryModel;Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestViewModel;)V", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "_lastSavedModel", "lastSavedModel", "isCompleted", "", "()Z", "isDirty", "isConditionConfigurationLoaded", "isConditionConfigurationLoaded$tlvaluation", "updateReadOnly", "", "isReadOnly", "updateReadOnly$tlvaluation", "rebuildModel", "valuationOffice", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossIdResponse;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationOfficeProfile;", "zipWhereGaraged", "", "rebuildModel$tlvaluation", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossIdResponse;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetConditions", "onVehicleConditionCategoryTapped", "item", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionDetailModel;", "onVehicleConditionDetailDismissed", "onActivated", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onResetAndDismiss", "onDismissed", "loadConditionConfiguration", "loadConditionConfiguration$tlvaluation", "validate", "onVehicleConditionDetailUpdated", "detailModel", "onVehicleConditionDetailUpdated$tlvaluation", "saveConditions", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TLValuationConditionCategoryViewModel extends CCCSharedViewModelBase implements ITLValuationRequestSectionViewModel {
    private final MutableStateFlow<TLValuationConditionCategoryModel> _lastSavedModel;
    private final MutableStateFlow<TLValuationConditionCategoryModel> _model;
    private final StateFlow<TLValuationConditionCategoryModel> lastSavedModel;
    private final StateFlow<TLValuationConditionCategoryModel> model;
    private final TLValuationRequestViewModel parent;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.TLValuationConditionCategoryViewModel$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: TLValuationConditionCategoryViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.TLValuationConditionCategoryViewModel", f = "TLValuationConditionCategoryViewModel.kt", i = {}, l = {112}, m = "onActivated", n = {}, nl = {115}, s = {}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TLValuationConditionCategoryViewModel.this.onActivated(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.TLValuationConditionCategoryViewModel$saveConditions$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TLValuationConditionCategoryViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.TLValuationConditionCategoryViewModel", f = "TLValuationConditionCategoryViewModel.kt", i = {0, 0, 0}, l = {235}, m = "saveConditions", n = {"ecaList", "request", NotificationCompat.CATEGORY_SERVICE}, nl = {237}, s = {"L$0", "L$1", "L$2"}, v = 2)
    static final class C09481 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C09481(Continuation<? super C09481> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TLValuationConditionCategoryViewModel.this.saveConditions(this);
        }
    }

    public TLValuationConditionCategoryViewModel(TLValuationConditionCategoryModel initialState, TLValuationRequestViewModel parent) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.parent = parent;
        MutableStateFlow<TLValuationConditionCategoryModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<TLValuationConditionCategoryModel> MutableStateFlow2 = StateFlowKt.MutableStateFlow(initialState);
        this._lastSavedModel = MutableStateFlow2;
        this.lastSavedModel = FlowKt.asStateFlow(MutableStateFlow2);
    }

    public final StateFlow<TLValuationConditionCategoryModel> getModel() {
        return this.model;
    }

    @Override // com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.ITLValuationRequestSectionViewModel
    public boolean isCompleted() {
        return this.model.getValue().isCompleted();
    }

    public final boolean isDirty() {
        return !Intrinsics.areEqual(JsonKt.Json$default(null, new Function1<JsonBuilder, Unit>() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.TLValuationConditionCategoryViewModel$special$$inlined$toJson$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JsonBuilder jsonBuilder) {
                invoke2(jsonBuilder);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(JsonBuilder Json) {
                Intrinsics.checkNotNullParameter(Json, "$this$Json");
                Json.setIgnoreUnknownKeys(true);
            }
        }, 1, null).encodeToString(TLValuationConditionCategoryModel.INSTANCE.serializer(), this.lastSavedModel.getValue()), JsonKt.Json$default(null, new Function1<JsonBuilder, Unit>() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.TLValuationConditionCategoryViewModel$special$$inlined$toJson$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JsonBuilder jsonBuilder) {
                invoke2(jsonBuilder);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(JsonBuilder Json) {
                Intrinsics.checkNotNullParameter(Json, "$this$Json");
                Json.setIgnoreUnknownKeys(true);
            }
        }, 1, null).encodeToString(TLValuationConditionCategoryModel.INSTANCE.serializer(), this.model.getValue()));
    }

    public final boolean isConditionConfigurationLoaded$tlvaluation() {
        Scope rootScope;
        TLValuationConditionCategoryViewModel tLValuationConditionCategoryViewModel = this;
        if (tLValuationConditionCategoryViewModel instanceof KoinScopeComponent) {
            rootScope = ((KoinScopeComponent) tLValuationConditionCategoryViewModel).getScope();
        } else {
            rootScope = tLValuationConditionCategoryViewModel.getKoin().getScopeRegistry().getRootScope();
        }
        ValuationOfficeConfig currentConfig = ((ITLValuationOfficeConfigService) rootScope.get(Reflection.getOrCreateKotlinClass(ITLValuationOfficeConfigService.class), null, null)).getCurrentConfig();
        return (currentConfig != null ? currentConfig.getConditionSettings() : null) != null;
    }

    public final void updateReadOnly$tlvaluation(boolean isReadOnly) {
        this._model.setValue(this.model.getValue().updateReadOnly$tlvaluation(isReadOnly));
    }

    /* JADX WARN: Code duplicated, block: B:39:0x012c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0149  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x012c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x0149, please report this as an issue */
    public final Object rebuildModel$tlvaluation(TotalLossIdResponse totalLossIdResponse, String str, Continuation<? super Unit> continuation) throws Exception {
        TLValuationConditionCategoryViewModel$rebuildModel$1 tLValuationConditionCategoryViewModel$rebuildModel$1;
        Scope rootScope;
        TotalLossIdResponse totalLossIdResponse2;
        SharedWorkfileViewModel sharedWorkfileViewModel;
        Scope rootScope2;
        Scope rootScope3;
        MutableStateFlow mutableStateFlow;
        TotalLossIdResponse totalLossIdResponse3;
        String str2;
        if (continuation instanceof TLValuationConditionCategoryViewModel$rebuildModel$1) {
            tLValuationConditionCategoryViewModel$rebuildModel$1 = (TLValuationConditionCategoryViewModel$rebuildModel$1) continuation;
            if ((tLValuationConditionCategoryViewModel$rebuildModel$1.label & Integer.MIN_VALUE) != 0) {
                tLValuationConditionCategoryViewModel$rebuildModel$1.label -= Integer.MIN_VALUE;
            } else {
                tLValuationConditionCategoryViewModel$rebuildModel$1 = new TLValuationConditionCategoryViewModel$rebuildModel$1(this, continuation);
            }
        } else {
            tLValuationConditionCategoryViewModel$rebuildModel$1 = new TLValuationConditionCategoryViewModel$rebuildModel$1(this, continuation);
        }
        TLValuationConditionCategoryViewModel$rebuildModel$1 tLValuationConditionCategoryViewModel$rebuildModel$2 = tLValuationConditionCategoryViewModel$rebuildModel$1;
        Object objCreateInstance = tLValuationConditionCategoryViewModel$rebuildModel$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = tLValuationConditionCategoryViewModel$rebuildModel$2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objCreateInstance);
            TLValuationConditionCategoryViewModel tLValuationConditionCategoryViewModel = this;
            if (tLValuationConditionCategoryViewModel instanceof KoinScopeComponent) {
                rootScope = ((KoinScopeComponent) tLValuationConditionCategoryViewModel).getScope();
            } else {
                rootScope = tLValuationConditionCategoryViewModel.getKoin().getScopeRegistry().getRootScope();
            }
            SharedWorkfileViewModel sharedWorkfileViewModel2 = (SharedWorkfileViewModel) rootScope.get(Reflection.getOrCreateKotlinClass(SharedWorkfileViewModel.class), null, null);
            resetConditions();
            tLValuationConditionCategoryViewModel$rebuildModel$2.L$0 = totalLossIdResponse;
            tLValuationConditionCategoryViewModel$rebuildModel$2.L$1 = str;
            tLValuationConditionCategoryViewModel$rebuildModel$2.L$2 = sharedWorkfileViewModel2;
            tLValuationConditionCategoryViewModel$rebuildModel$2.label = 1;
            if (saveConditions(tLValuationConditionCategoryViewModel$rebuildModel$2) != coroutine_suspended) {
                totalLossIdResponse2 = totalLossIdResponse;
                sharedWorkfileViewModel = sharedWorkfileViewModel2;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            sharedWorkfileViewModel = (SharedWorkfileViewModel) tLValuationConditionCategoryViewModel$rebuildModel$2.L$2;
            str = (String) tLValuationConditionCategoryViewModel$rebuildModel$2.L$1;
            TotalLossIdResponse totalLossIdResponse4 = (TotalLossIdResponse) tLValuationConditionCategoryViewModel$rebuildModel$2.L$0;
            ResultKt.throwOnFailure(objCreateInstance);
            totalLossIdResponse2 = totalLossIdResponse4;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableStateFlow = (MutableStateFlow) tLValuationConditionCategoryViewModel$rebuildModel$2.L$3;
            str2 = (String) tLValuationConditionCategoryViewModel$rebuildModel$2.L$1;
            totalLossIdResponse3 = (TotalLossIdResponse) tLValuationConditionCategoryViewModel$rebuildModel$2.L$0;
            ResultKt.throwOnFailure(objCreateInstance);
        }
        mutableStateFlow.setValue(objCreateInstance);
        validate();
        this.parent.onVehicleConditionModelChanged$tlvaluation(this.model.getValue());
        if (totalLossIdResponse3 != null) {
            ITracer.traceDebug$default(TracerKt.getTracerX(), "Valuation Conditions model has been recreated for Valuation Office: " + totalLossIdResponse3.getTotalLossId(), null, 2, null);
        }
        if (str2 != null) {
            ITracer.traceDebug$default(TracerKt.getTracerX(), "Valuation Conditions model has been recreated for Zip: " + str2, null, 2, null);
        }
        return Unit.INSTANCE;
        String str3 = str;
        MutableStateFlow<TLValuationConditionCategoryModel> mutableStateFlow2 = this._model;
        TLValuationConditionCategoryViewModel tLValuationConditionCategoryViewModel2 = this;
        boolean z = tLValuationConditionCategoryViewModel2 instanceof KoinScopeComponent;
        if (z) {
            rootScope2 = ((KoinScopeComponent) tLValuationConditionCategoryViewModel2).getScope();
        } else {
            rootScope2 = tLValuationConditionCategoryViewModel2.getKoin().getScopeRegistry().getRootScope();
        }
        ITLValuationService iTLValuationService = (ITLValuationService) rootScope2.get(Reflection.getOrCreateKotlinClass(ITLValuationService.class), null, null);
        if (z) {
            rootScope3 = ((KoinScopeComponent) tLValuationConditionCategoryViewModel2).getScope();
        } else {
            rootScope3 = tLValuationConditionCategoryViewModel2.getKoin().getScopeRegistry().getRootScope();
        }
        TLValuationConditionCategoryModelFactory tLValuationConditionCategoryModelFactory = new TLValuationConditionCategoryModelFactory(iTLValuationService, (ITLValuationOfficeConfigService) rootScope3.get(Reflection.getOrCreateKotlinClass(ITLValuationOfficeConfigService.class), null, null), sharedWorkfileViewModel.getModel().getValue());
        boolean zIsReadOnly = this.model.getValue().isReadOnly();
        tLValuationConditionCategoryViewModel$rebuildModel$2.L$0 = totalLossIdResponse2;
        tLValuationConditionCategoryViewModel$rebuildModel$2.L$1 = str3;
        tLValuationConditionCategoryViewModel$rebuildModel$2.L$2 = SpillingKt.nullOutSpilledVariable(sharedWorkfileViewModel);
        tLValuationConditionCategoryViewModel$rebuildModel$2.L$3 = mutableStateFlow2;
        tLValuationConditionCategoryViewModel$rebuildModel$2.label = 2;
        objCreateInstance = tLValuationConditionCategoryModelFactory.createInstance(totalLossIdResponse2, str3, false, zIsReadOnly, tLValuationConditionCategoryViewModel$rebuildModel$2);
        if (objCreateInstance != coroutine_suspended) {
            mutableStateFlow = mutableStateFlow2;
            totalLossIdResponse3 = totalLossIdResponse2;
            str2 = str3;
            mutableStateFlow.setValue(objCreateInstance);
            validate();
            this.parent.onVehicleConditionModelChanged$tlvaluation(this.model.getValue());
            if (totalLossIdResponse3 != null) {
                ITracer.traceDebug$default(TracerKt.getTracerX(), "Valuation Conditions model has been recreated for Valuation Office: " + totalLossIdResponse3.getTotalLossId(), null, 2, null);
            }
            if (str2 != null) {
                ITracer.traceDebug$default(TracerKt.getTracerX(), "Valuation Conditions model has been recreated for Zip: " + str2, null, 2, null);
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    private final void resetConditions() {
        ITracer.traceDebug$default(TracerKt.getTracerX(), "Resetting all Valuation Conditions and Ratings...", null, 2, null);
        List<VehicleConditionDetailModel> categories = this.model.getValue().getCategories();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(categories, 10));
        for (VehicleConditionDetailModel vehicleConditionDetailModel : categories) {
            arrayList.add(VehicleConditionDetailModel.copy$default(vehicleConditionDetailModel, null, null, null, null, FormFieldProperty.copy$default(vehicleConditionDetailModel.getNotes(), null, null, null, null, null, false, null, null, null, false, false, false, false, null, null, false, null, 131067, null), null, false, false, null, null, false, false, 1775, null));
        }
        this._model.setValue(TLValuationConditionCategoryModel.copy$default(this.model.getValue(), null, null, null, arrayList, null, false, false, 119, null));
    }

    public final void onVehicleConditionCategoryTapped(VehicleConditionDetailModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this._model.setValue(TLValuationConditionCategoryModel.copy$default(this.model.getValue(), null, null, null, null, item, false, false, 111, null));
    }

    public final void onVehicleConditionDetailDismissed() {
        this._model.setValue(TLValuationConditionCategoryModel.copy$default(this.model.getValue(), null, null, null, null, null, false, false, 111, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase
    protected Object onActivated(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            anonymousClass1.label = 1;
            if (super.onActivated(anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        validate();
        this._lastSavedModel.setValue(this.model.getValue());
        this.parent.onVehicleConditionModelChanged$tlvaluation(this.model.getValue());
        return Unit.INSTANCE;
    }

    public final void onResetAndDismiss() {
        this._model.setValue(this.lastSavedModel.getValue());
        this.parent.onVehicleConditionModelChanged$tlvaluation(this.model.getValue());
    }

    public final void onDismissed() {
        this._model.setValue(TLValuationConditionCategoryModel.copy$default(this.model.getValue(), null, null, null, null, null, validate(), false, 95, null));
        this.parent.onVehicleConditionModelChanged$tlvaluation(this.model.getValue());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object loadConditionConfiguration$tlvaluation(Continuation<? super Unit> continuation) throws Exception {
        TLValuationConditionCategoryViewModel$loadConditionConfiguration$1 tLValuationConditionCategoryViewModel$loadConditionConfiguration$1;
        Scope rootScope;
        Scope rootScope2;
        Scope rootScope3;
        Scope rootScope4;
        ValuationOfficeConfig valuationOfficeConfig;
        if (continuation instanceof TLValuationConditionCategoryViewModel$loadConditionConfiguration$1) {
            tLValuationConditionCategoryViewModel$loadConditionConfiguration$1 = (TLValuationConditionCategoryViewModel$loadConditionConfiguration$1) continuation;
            if ((tLValuationConditionCategoryViewModel$loadConditionConfiguration$1.label & Integer.MIN_VALUE) != 0) {
                tLValuationConditionCategoryViewModel$loadConditionConfiguration$1.label -= Integer.MIN_VALUE;
            } else {
                tLValuationConditionCategoryViewModel$loadConditionConfiguration$1 = new TLValuationConditionCategoryViewModel$loadConditionConfiguration$1(this, continuation);
            }
        } else {
            tLValuationConditionCategoryViewModel$loadConditionConfiguration$1 = new TLValuationConditionCategoryViewModel$loadConditionConfiguration$1(this, continuation);
        }
        TLValuationConditionCategoryViewModel$loadConditionConfiguration$1 tLValuationConditionCategoryViewModel$loadConditionConfiguration$2 = tLValuationConditionCategoryViewModel$loadConditionConfiguration$1;
        Object vehicleConditionCategories$tlvaluation$default = tLValuationConditionCategoryViewModel$loadConditionConfiguration$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = tLValuationConditionCategoryViewModel$loadConditionConfiguration$2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(vehicleConditionCategories$tlvaluation$default);
            TLValuationConditionCategoryViewModel tLValuationConditionCategoryViewModel = this;
            boolean z = tLValuationConditionCategoryViewModel instanceof KoinScopeComponent;
            if (z) {
                rootScope = ((KoinScopeComponent) tLValuationConditionCategoryViewModel).getScope();
            } else {
                rootScope = tLValuationConditionCategoryViewModel.getKoin().getScopeRegistry().getRootScope();
            }
            ITLValuationOfficeConfigService iTLValuationOfficeConfigService = (ITLValuationOfficeConfigService) rootScope.get(Reflection.getOrCreateKotlinClass(ITLValuationOfficeConfigService.class), null, null);
            ValuationOfficeConfig currentConfig = iTLValuationOfficeConfigService.getCurrentConfig();
            if (currentConfig == null) {
                throw new CCCException("Current Valuation Office config is missing", null, 2, null);
            }
            if (currentConfig.getConditionSettings() == null) {
                ITracer.traceDebug$default(TracerKt.getTracerX(), "Getting Vehicle Condition Settings...", null, 2, null);
                if (z) {
                    rootScope2 = ((KoinScopeComponent) tLValuationConditionCategoryViewModel).getScope();
                } else {
                    rootScope2 = tLValuationConditionCategoryViewModel.getKoin().getScopeRegistry().getRootScope();
                }
                SharedWorkfileViewModel sharedWorkfileViewModel = (SharedWorkfileViewModel) rootScope2.get(Reflection.getOrCreateKotlinClass(SharedWorkfileViewModel.class), null, null);
                if (z) {
                    rootScope3 = ((KoinScopeComponent) tLValuationConditionCategoryViewModel).getScope();
                } else {
                    rootScope3 = tLValuationConditionCategoryViewModel.getKoin().getScopeRegistry().getRootScope();
                }
                ITLValuationService iTLValuationService = (ITLValuationService) rootScope3.get(Reflection.getOrCreateKotlinClass(ITLValuationService.class), null, null);
                if (z) {
                    rootScope4 = ((KoinScopeComponent) tLValuationConditionCategoryViewModel).getScope();
                } else {
                    rootScope4 = tLValuationConditionCategoryViewModel.getKoin().getScopeRegistry().getRootScope();
                }
                TLValuationConditionCategoryModelFactory tLValuationConditionCategoryModelFactory = new TLValuationConditionCategoryModelFactory(iTLValuationService, (ITLValuationOfficeConfigService) rootScope4.get(Reflection.getOrCreateKotlinClass(ITLValuationOfficeConfigService.class), null, null), sharedWorkfileViewModel.getModel().getValue());
                boolean zIsReadOnly = this.model.getValue().isReadOnly();
                tLValuationConditionCategoryViewModel$loadConditionConfiguration$2.L$0 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService);
                tLValuationConditionCategoryViewModel$loadConditionConfiguration$2.L$1 = currentConfig;
                tLValuationConditionCategoryViewModel$loadConditionConfiguration$2.L$2 = SpillingKt.nullOutSpilledVariable(sharedWorkfileViewModel);
                tLValuationConditionCategoryViewModel$loadConditionConfiguration$2.L$3 = SpillingKt.nullOutSpilledVariable(tLValuationConditionCategoryModelFactory);
                tLValuationConditionCategoryViewModel$loadConditionConfiguration$2.label = 1;
                vehicleConditionCategories$tlvaluation$default = TLValuationConditionCategoryModelFactory.getVehicleConditionCategories$tlvaluation$default(tLValuationConditionCategoryModelFactory, currentConfig, false, zIsReadOnly, tLValuationConditionCategoryViewModel$loadConditionConfiguration$2, 2, null);
                if (vehicleConditionCategories$tlvaluation$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                valuationOfficeConfig = currentConfig;
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        valuationOfficeConfig = (ValuationOfficeConfig) tLValuationConditionCategoryViewModel$loadConditionConfiguration$2.L$1;
        ResultKt.throwOnFailure(vehicleConditionCategories$tlvaluation$default);
        this._model.setValue(TLValuationConditionCategoryModel.copy$default(this.model.getValue(), null, null, null, (List) vehicleConditionCategories$tlvaluation$default, null, false, false, 119, null));
        ITracer.traceDebug$default(TracerKt.getTracerX(), "Successfully retrieved Vehicle Condition Settings for valuation office Id: " + valuationOfficeConfig.getTlUserProfile().getUserId(), null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00df  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e1  */
    private final boolean validate() {
        Scope rootScope;
        boolean z;
        String value;
        TotalLossUserProfile tlUserProfile;
        TLValuationConditionCategoryViewModel tLValuationConditionCategoryViewModel = this;
        EstimatingTotalLossConditionCommentsType conditionComments = null;
        if (tLValuationConditionCategoryViewModel instanceof KoinScopeComponent) {
            rootScope = ((KoinScopeComponent) tLValuationConditionCategoryViewModel).getScope();
        } else {
            rootScope = tLValuationConditionCategoryViewModel.getKoin().getScopeRegistry().getRootScope();
        }
        ValuationOfficeConfig currentConfig = ((ITLValuationOfficeConfigService) rootScope.get(Reflection.getOrCreateKotlinClass(ITLValuationOfficeConfigService.class), null, null)).getCurrentConfig();
        if (currentConfig != null && (tlUserProfile = currentConfig.getTlUserProfile()) != null) {
            conditionComments = tlUserProfile.getConditionComments();
        }
        List<VehicleConditionDetailModel> categories = this.model.getValue().getCategories();
        ArrayList arrayList = new ArrayList();
        for (Object obj : categories) {
            if (!Intrinsics.areEqual(((VehicleConditionDetailModel) obj).getConditionCode(), TLValuationConditionCategoryModelFactoryKt.overallECATypeCode)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            z = false;
        } else {
            ArrayList arrayList3 = arrayList2;
            if ((arrayList3 instanceof Collection) && arrayList3.isEmpty()) {
                if (this.model.getValue().getValuationUserId() != null) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                Iterator it = arrayList3.iterator();
                while (true) {
                    if (it.hasNext()) {
                        VehicleConditionDetailModel vehicleConditionDetailModel = (VehicleConditionDetailModel) it.next();
                        if (vehicleConditionDetailModel.getRating() != null) {
                            if (conditionComments == EstimatingTotalLossConditionCommentsType.MANDATORY || ((conditionComments == EstimatingTotalLossConditionCommentsType.COMMENT1 && vehicleConditionDetailModel.getRating() != VehicleConditionRating.Rating2) || (conditionComments == EstimatingTotalLossConditionCommentsType.COMMENT2 && vehicleConditionDetailModel.getRating() != VehicleConditionRating.Rating1))) {
                                String value2 = vehicleConditionDetailModel.getNotes().getValue();
                                if (value2 == null || value2.length() == 0) {
                                }
                            }
                        }
                    } else if (this.model.getValue().getValuationUserId() != null) {
                        z = true;
                    }
                    z = false;
                }
            }
        }
        List<VehicleConditionDetailModel> categories2 = this.model.getValue().getCategories();
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(categories2, 10));
        for (VehicleConditionDetailModel vehicleConditionDetailModel2 : categories2) {
            arrayList4.add(VehicleConditionDetailModel.copy$default(vehicleConditionDetailModel2, null, null, null, null, null, null, false, false, null, null, false, vehicleConditionDetailModel2.getNotes().isRequired() && ((value = vehicleConditionDetailModel2.getNotes().getValue()) == null || value.length() == 0) && vehicleConditionDetailModel2.getRating() != null, 2047, null));
        }
        this._model.setValue(TLValuationConditionCategoryModel.copy$default(this.model.getValue(), null, null, null, arrayList4, null, z, false, 87, null));
        return z;
    }

    public final void onVehicleConditionDetailUpdated$tlvaluation(VehicleConditionDetailModel detailModel) {
        Intrinsics.checkNotNullParameter(detailModel, "detailModel");
        boolean zAreEqual = Intrinsics.areEqual(detailModel.getConditionCode(), TLValuationConditionCategoryModelFactoryKt.overallECATypeCode);
        List<VehicleConditionDetailModel> categories = this.model.getValue().getCategories();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(categories, 10));
        for (VehicleConditionDetailModel vehicleConditionDetailModelCopy$default : categories) {
            if ((zAreEqual && vehicleConditionDetailModelCopy$default.getRating() == null) || Intrinsics.areEqual(vehicleConditionDetailModelCopy$default.getName(), detailModel.getName())) {
                VehicleConditionRating rating = detailModel.getRating();
                List<VehicleConditionRatingModel> ratings = vehicleConditionDetailModelCopy$default.getRatings();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(ratings, 10));
                for (VehicleConditionRatingModel vehicleConditionRatingModel : ratings) {
                    arrayList2.add(VehicleConditionRatingModel.copy$default(vehicleConditionRatingModel, null, null, detailModel.getRating() == vehicleConditionRatingModel.getRating(), false, null, 27, null));
                }
                vehicleConditionDetailModelCopy$default = VehicleConditionDetailModel.copy$default(vehicleConditionDetailModelCopy$default, null, null, null, null, zAreEqual ? vehicleConditionDetailModelCopy$default.getNotes() : detailModel.getNotes(), null, false, false, rating, arrayList2, false, zAreEqual ? vehicleConditionDetailModelCopy$default.getDisplayWarningIndicator() : detailModel.getDisplayWarningIndicator(), 1263, null);
            }
            arrayList.add(vehicleConditionDetailModelCopy$default);
        }
        this._model.setValue(TLValuationConditionCategoryModel.copy$default(this.model.getValue(), null, null, null, arrayList, null, false, false, 119, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object saveConditions(Continuation<? super Unit> continuation) throws Exception {
        C09481 c09481;
        Scope rootScope;
        if (continuation instanceof C09481) {
            c09481 = (C09481) continuation;
            if ((c09481.label & Integer.MIN_VALUE) != 0) {
                c09481.label -= Integer.MIN_VALUE;
            } else {
                c09481 = new C09481(continuation);
            }
        } else {
            c09481 = new C09481(continuation);
        }
        Object obj = c09481.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09481.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!isDirty()) {
                return Unit.INSTANCE;
            }
            List<VehicleConditionDetailModel> categories = this.model.getValue().getCategories();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(categories, 10));
            Iterator<T> it = categories.iterator();
            while (it.hasNext()) {
                arrayList.add(TLValuationConditionCategoryViewModelKt.toECA((VehicleConditionDetailModel) it.next()));
            }
            ArrayList arrayList2 = arrayList;
            SetConditionsRequest setConditionsRequest = new SetConditionsRequest(0, "MC", "DEFAULT", arrayList2);
            TLValuationConditionCategoryViewModel tLValuationConditionCategoryViewModel = this;
            if (tLValuationConditionCategoryViewModel instanceof KoinScopeComponent) {
                rootScope = ((KoinScopeComponent) tLValuationConditionCategoryViewModel).getScope();
            } else {
                rootScope = tLValuationConditionCategoryViewModel.getKoin().getScopeRegistry().getRootScope();
            }
            ITLValuationService iTLValuationService = (ITLValuationService) rootScope.get(Reflection.getOrCreateKotlinClass(ITLValuationService.class), null, null);
            c09481.L$0 = SpillingKt.nullOutSpilledVariable(arrayList2);
            c09481.L$1 = SpillingKt.nullOutSpilledVariable(setConditionsRequest);
            c09481.L$2 = SpillingKt.nullOutSpilledVariable(iTLValuationService);
            c09481.label = 1;
            if (iTLValuationService.setConditions(setConditionsRequest, c09481) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this._lastSavedModel.setValue(this.model.getValue());
        return Unit.INSTANCE;
    }
}
