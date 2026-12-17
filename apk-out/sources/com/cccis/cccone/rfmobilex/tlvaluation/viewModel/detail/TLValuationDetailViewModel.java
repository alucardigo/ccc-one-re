package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.ViewModelKt;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.rfmobilex.tlvaluation.analytics.TLValuationAnalyticsEvent;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLValuationRequestStatus;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossCalculationTaxType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossIdResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationOfficeConfig;
import com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationOfficeConfigService;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.ITLValuationRequestSectionViewModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.TLValuationConditionCategoryViewModel;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.core.exceptions.ValidationException;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.IFormFieldValidatable;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.NumericFormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.NumericFormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.ToggleSwitchFormFieldPropertyViewModel;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;

/* JADX INFO: compiled from: TLValuationDetailViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010>\u001a\u00020?H\u0094@¢\u0006\u0002\u0010@J\u0015\u0010A\u001a\u00020?2\u0006\u0010B\u001a\u000208H\u0000¢\u0006\u0002\bCJ\u0006\u0010D\u001a\u00020?J\u000e\u0010E\u001a\u00020?H\u0086@¢\u0006\u0002\u0010@J\u001c\u0010F\u001a\u0002082\f\u0010G\u001a\b\u0012\u0004\u0012\u00020?0HH\u0086@¢\u0006\u0002\u0010IJ\b\u0010J\u001a\u000208H\u0002JD\u0010K\u001a\u00020?2\u0012\u0010L\u001a\u000e\u0012\b\u0012\u00060\u001dj\u0002`\u001e\u0018\u00010M2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020?0H2\u001a\u0010O\u001a\u0016\u0012\f\u0012\n\u0018\u00010Qj\u0004\u0018\u0001`R\u0012\u0004\u0012\u00020?0PJ\u0010\u0010S\u001a\u00020?2\u0006\u0010T\u001a\u00020UH\u0002J\u0016\u0010V\u001a\u00020?2\u000e\u0010L\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010MJ\u001d\u0010W\u001a\u00020?2\b\u0010L\u001a\u0004\u0018\u00010*2\u0006\u0010X\u001a\u00020\n¢\u0006\u0002\u0010YJ\u0010\u0010Z\u001a\u00020?2\b\u0010L\u001a\u0004\u0018\u00010\nJ\u000e\u0010[\u001a\u00020?2\u0006\u0010L\u001a\u000208J\u000e\u0010\\\u001a\u00020?2\u0006\u0010L\u001a\u000208J\u000e\u0010]\u001a\u00020?2\u0006\u0010L\u001a\u000208J\u0010\u0010^\u001a\u00020?2\b\u0010L\u001a\u0004\u0018\u00010\nJ\u0010\u0010_\u001a\u00020?2\b\u0010L\u001a\u0004\u0018\u00010\nJ\u0006\u0010`\u001a\u00020?R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\nX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u001b\u001a\f\u0012\b\u0012\u00060\u001dj\u0002`\u001e0\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0\"¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u001c¢\u0006\b\n\u0000\u001a\u0004\b'\u0010 R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010-\u001a\u00020.¢\u0006\b\n\u0000\u001a\u0004\b-\u0010/R\u0011\u00100\u001a\u00020.¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0011\u00101\u001a\u00020.¢\u0006\b\n\u0000\u001a\u0004\b2\u0010/R\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020\n0\"¢\u0006\b\n\u0000\u001a\u0004\b4\u0010$R\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020\n0\"¢\u0006\b\n\u0000\u001a\u0004\b6\u0010$R\u0014\u00107\u001a\u0002088VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u00109R\u0011\u0010:\u001a\u0002088F¢\u0006\u0006\u001a\u0004\b:\u00109R\u0014\u0010;\u001a\b\u0012\u0004\u0012\u00020=0<X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006a"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/detail/TLValuationDetailViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/ITLValuationRequestSectionViewModel;", "initialState", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/detail/TLValuationDetailModel;", "parent", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestViewModel;", "<init>", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/detail/TLValuationDetailModel;Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestViewModel;)V", "unableToSaveErrorTitle", "", "getUnableToSaveErrorTitle", "()Ljava/lang/String;", "valuationOfficeConfigService", "Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationOfficeConfigService;", "getValuationOfficeConfigService", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationOfficeConfigService;", "valuationOfficeConfigService$delegate", "Lkotlin/Lazy;", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "_lastSavedModel", "lastSavedModel", "valuationUserId", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFormFieldPropertyViewModel;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossIdResponse;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationOfficeProfile;", "getValuationUserId", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFormFieldPropertyViewModel;", "zipWhereGaraged", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;", "getZipWhereGaraged", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;", "taxType", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossCalculationTaxType;", "getTaxType", "taxRate", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/NumericFormFieldPropertyViewModel;", "", "getTaxRate", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/NumericFormFieldPropertyViewModel;", "isLeasedVehicle", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/ToggleSwitchFormFieldPropertyViewModel;", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/ToggleSwitchFormFieldPropertyViewModel;", "isThirdParty", "sendDeductibleAsAdjustment", "getSendDeductibleAsAdjustment", "valuationRequestNotes", "getValuationRequestNotes", "specialInstructionsToCCC", "getSpecialInstructionsToCCC", "isCompleted", "", "()Z", "isDirty", "fields", "", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/IFormFieldValidatable;", "onActivated", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateReadOnly", "isReadOnly", "updateReadOnly$tlvaluation", "onResetAndDismiss", "onDismissed", EventNames.EVENT_NAME_SAVE_MY_ACCOUNT, "onSaving", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validate", "onValuationUserIdChanged", "value", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;", "onLoadingData", "onLoadingDataComplete", "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "resetTaxFields", "config", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationOfficeConfig;", "onTaxTypeChanged", "onTaxRateChanged", "text", "(Ljava/lang/Double;Ljava/lang/String;)V", "onZipWhereGaragedChanged", "onIsLeasedVehicleChanged", "onIsThirdPartyChanged", "onSendDeductibleAsAdjustmentChanged", "onValuationRequestNotesChanged", "onSpecialInstructionsToCCCChanged", "onEmptyIdMenuPrompted", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TLValuationDetailViewModel extends CCCSharedViewModelBase implements ITLValuationRequestSectionViewModel {
    private final MutableStateFlow<TLValuationDetailModel> _lastSavedModel;
    private final MutableStateFlow<TLValuationDetailModel> _model;
    private final List<IFormFieldValidatable> fields;
    private final ToggleSwitchFormFieldPropertyViewModel isLeasedVehicle;
    private final ToggleSwitchFormFieldPropertyViewModel isThirdParty;
    private final StateFlow<TLValuationDetailModel> lastSavedModel;
    private final StateFlow<TLValuationDetailModel> model;
    private final TLValuationRequestViewModel parent;
    private final ToggleSwitchFormFieldPropertyViewModel sendDeductibleAsAdjustment;
    private final FormFieldPropertyViewModel<String> specialInstructionsToCCC;
    private final NumericFormFieldPropertyViewModel<Double> taxRate;
    private final DropDownFormFieldPropertyViewModel<TotalLossCalculationTaxType> taxType;
    private final String unableToSaveErrorTitle;

    /* JADX INFO: renamed from: valuationOfficeConfigService$delegate, reason: from kotlin metadata */
    private final Lazy valuationOfficeConfigService;
    private final FormFieldPropertyViewModel<String> valuationRequestNotes;
    private final DropDownFormFieldPropertyViewModel<TotalLossIdResponse> valuationUserId;
    private final FormFieldPropertyViewModel<String> zipWhereGaraged;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailViewModel$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: TLValuationDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailViewModel", f = "TLValuationDetailViewModel.kt", i = {}, l = {85, 92}, m = "onActivated", n = {}, nl = {88, 93}, s = {}, v = 2)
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
            return TLValuationDetailViewModel.this.onActivated(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailViewModel$onDismissed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TLValuationDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailViewModel", f = "TLValuationDetailViewModel.kt", i = {0, 0, 0, 0, 0}, l = {138}, m = "onDismissed", n = {"valuationOffice", "zipWhereGaraged", "isValid", "valuationOfficeChanged", "zipWhereGaragedChanged"}, nl = {139}, s = {"L$0", "L$1", "Z$0", "I$0", "I$1"}, v = 2)
    static final class C09401 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C09401(Continuation<? super C09401> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TLValuationDetailViewModel.this.onDismissed(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailViewModel$save$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TLValuationDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailViewModel", f = "TLValuationDetailViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {155, 179, 184}, m = EventNames.EVENT_NAME_SAVE_MY_ACCOUNT, n = {"onSaving", "requiredFieldError", "isValid", "onSaving", "config", "vehicleValuationRequest", "request", "isValid", "onSaving", "config", "vehicleValuationRequest", "request", NotificationCompat.CATEGORY_SERVICE, "isValid"}, nl = {160, 183, 186}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0"}, v = 2)
    static final class C09411 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C09411(Continuation<? super C09411> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TLValuationDetailViewModel.this.save(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TLValuationDetailViewModel(TLValuationDetailModel initialState, TLValuationRequestViewModel parent) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.parent = parent;
        this.unableToSaveErrorTitle = "Unable to Save";
        final TLValuationDetailViewModel tLValuationDetailViewModel = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.valuationOfficeConfigService = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<ITLValuationOfficeConfigService>() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailViewModel$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationOfficeConfigService, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ITLValuationOfficeConfigService invoke() {
                Scope rootScope;
                KoinComponent koinComponent = tLValuationDetailViewModel;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = objArr;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(ITLValuationOfficeConfigService.class), qualifier2, function0);
            }
        });
        MutableStateFlow<TLValuationDetailModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        StateFlow<TLValuationDetailModel> stateFlowAsStateFlow = FlowKt.asStateFlow(MutableStateFlow);
        this.model = stateFlowAsStateFlow;
        MutableStateFlow<TLValuationDetailModel> MutableStateFlow2 = StateFlowKt.MutableStateFlow(initialState);
        this._lastSavedModel = MutableStateFlow2;
        this.lastSavedModel = FlowKt.asStateFlow(MutableStateFlow2);
        int i = 2;
        DropDownFormFieldPropertyViewModel<TotalLossIdResponse> dropDownFormFieldPropertyViewModel = new DropDownFormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getValuationUserId(), 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        this.valuationUserId = dropDownFormFieldPropertyViewModel;
        FormFieldPropertyViewModel<String> formFieldPropertyViewModel = new FormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getZipWhereGaraged(), 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        this.zipWhereGaraged = formFieldPropertyViewModel;
        DropDownFormFieldPropertyViewModel<TotalLossCalculationTaxType> dropDownFormFieldPropertyViewModel2 = new DropDownFormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getTaxType(), 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        this.taxType = dropDownFormFieldPropertyViewModel2;
        NumericFormFieldPropertyViewModel<Double> numericFormFieldPropertyViewModel = new NumericFormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getTaxRate(), 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        this.taxRate = numericFormFieldPropertyViewModel;
        this.isLeasedVehicle = new ToggleSwitchFormFieldPropertyViewModel(stateFlowAsStateFlow.getValue().isLeasedVehicle());
        this.isThirdParty = new ToggleSwitchFormFieldPropertyViewModel(stateFlowAsStateFlow.getValue().isThirdParty());
        this.sendDeductibleAsAdjustment = new ToggleSwitchFormFieldPropertyViewModel(stateFlowAsStateFlow.getValue().getSendDeductibleAsAdjustment());
        this.valuationRequestNotes = new FormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getValuationRequestNotes(), 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        this.specialInstructionsToCCC = new FormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getSpecialInstructionsToCCC(), 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        this.fields = CollectionsKt.listOf((Object[]) new IFormFieldValidatable[]{dropDownFormFieldPropertyViewModel, formFieldPropertyViewModel, dropDownFormFieldPropertyViewModel2, numericFormFieldPropertyViewModel});
    }

    public final String getUnableToSaveErrorTitle() {
        return this.unableToSaveErrorTitle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ITLValuationOfficeConfigService getValuationOfficeConfigService() {
        return (ITLValuationOfficeConfigService) this.valuationOfficeConfigService.getValue();
    }

    public final StateFlow<TLValuationDetailModel> getModel() {
        return this.model;
    }

    public final DropDownFormFieldPropertyViewModel<TotalLossIdResponse> getValuationUserId() {
        return this.valuationUserId;
    }

    public final FormFieldPropertyViewModel<String> getZipWhereGaraged() {
        return this.zipWhereGaraged;
    }

    public final DropDownFormFieldPropertyViewModel<TotalLossCalculationTaxType> getTaxType() {
        return this.taxType;
    }

    public final NumericFormFieldPropertyViewModel<Double> getTaxRate() {
        return this.taxRate;
    }

    /* JADX INFO: renamed from: isLeasedVehicle, reason: from getter */
    public final ToggleSwitchFormFieldPropertyViewModel getIsLeasedVehicle() {
        return this.isLeasedVehicle;
    }

    /* JADX INFO: renamed from: isThirdParty, reason: from getter */
    public final ToggleSwitchFormFieldPropertyViewModel getIsThirdParty() {
        return this.isThirdParty;
    }

    public final ToggleSwitchFormFieldPropertyViewModel getSendDeductibleAsAdjustment() {
        return this.sendDeductibleAsAdjustment;
    }

    public final FormFieldPropertyViewModel<String> getValuationRequestNotes() {
        return this.valuationRequestNotes;
    }

    public final FormFieldPropertyViewModel<String> getSpecialInstructionsToCCC() {
        return this.specialInstructionsToCCC;
    }

    @Override // com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.ITLValuationRequestSectionViewModel
    public boolean isCompleted() {
        return this.model.getValue().isCompleted();
    }

    public final boolean isDirty() {
        return !Intrinsics.areEqual(JsonKt.Json$default(null, new Function1<JsonBuilder, Unit>() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailViewModel$special$$inlined$toJson$1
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
        }, 1, null).encodeToString(TLValuationDetailModel.INSTANCE.serializer(), this.lastSavedModel.getValue()), JsonKt.Json$default(null, new Function1<JsonBuilder, Unit>() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailViewModel$special$$inlined$toJson$2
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
        }, 1, null).encodeToString(TLValuationDetailModel.INSTANCE.serializer(), this.model.getValue()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ac, code lost:
    
        if (save(r1, r2) == r3) goto L25;
     */
    @Override // com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected java.lang.Object onActivated(kotlin.coroutines.Continuation<? super kotlin.Unit> r26) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    static final Unit onActivated$lambda$0() {
        ITracer.traceDebug$default(TracerKt.getTracerX(), "Saving default valuation data upon activation as required fields are met.", null, 2, null);
        return Unit.INSTANCE;
    }

    public final void updateReadOnly$tlvaluation(boolean isReadOnly) {
        this._model.setValue(this.model.getValue().updateReadOnly$tlvaluation(isReadOnly));
    }

    public final void onResetAndDismiss() {
        this._model.setValue(this.lastSavedModel.getValue());
        this.valuationUserId.reset();
        this.zipWhereGaraged.reset();
        this.taxType.reset();
        this.taxRate.reset();
        this.isLeasedVehicle.reset();
        this.isThirdParty.reset();
        this.sendDeductibleAsAdjustment.reset();
        this.valuationRequestNotes.reset();
        this.specialInstructionsToCCC.reset();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object onDismissed(Continuation<? super Unit> continuation) throws Exception {
        C09401 c09401;
        if (continuation instanceof C09401) {
            c09401 = (C09401) continuation;
            if ((c09401.label & Integer.MIN_VALUE) != 0) {
                c09401.label -= Integer.MIN_VALUE;
            } else {
                c09401 = new C09401(continuation);
            }
        } else {
            c09401 = new C09401(continuation);
        }
        Object obj = c09401.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09401.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                boolean zValidate = validate();
                this._model.setValue(TLValuationDetailModel.copy$default(this.model.getValue(), null, null, null, null, null, null, null, null, null, null, zValidate, false, false, null, null, 31743, null));
                this.parent.onValuationDetailsModelChanged$tlvaluation(this.model.getValue());
                PickerItem<TotalLossIdResponse> selectedItem = this.model.getValue().getValuationUserId().getSelectedItem();
                TotalLossIdResponse value = selectedItem != null ? selectedItem.getValue() : null;
                String value2 = this.model.getValue().getZipWhereGaraged().getValue();
                int i2 = (value == null || Intrinsics.areEqual(value.getTotalLossId(), this.parent.getVehicleConditionViewModel().getModel().getValue().getValuationUserId())) ? 0 : 1;
                boolean zAreEqual = Intrinsics.areEqual(value2, this.parent.getVehicleConditionViewModel().getModel().getValue().getZipWhereGaraged());
                int i3 = !zAreEqual ? 1 : 0;
                if ((i2 != 0 || !zAreEqual) && this.parent.getModel().getValue().getStatus() == TLValuationRequestStatus.NotSubmitted) {
                    TLValuationConditionCategoryViewModel vehicleConditionViewModel = this.parent.getVehicleConditionViewModel();
                    c09401.L$0 = SpillingKt.nullOutSpilledVariable(value);
                    c09401.L$1 = SpillingKt.nullOutSpilledVariable(value2);
                    c09401.Z$0 = zValidate;
                    c09401.I$0 = i2;
                    c09401.I$1 = i3;
                    c09401.label = 1;
                    if (vehicleConditionViewModel.rebuildModel$tlvaluation(value, value2, c09401) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = c09401.I$1;
            int i5 = c09401.I$0;
            boolean z = c09401.Z$0;
            ResultKt.throwOnFailure(obj);
        } catch (Exception e) {
            TracerKt.getTracerX().traceError("Failed to rebuild vehicle conditions", e);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:66:0x021d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0224  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00af, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r1, r5, r2) == r3) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0262, code lost:
    
        if (r1.setValuationData(r6, r2) == r3) goto L70;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object save(kotlin.jvm.functions.Function0<kotlin.Unit> r44, kotlin.coroutines.Continuation<? super java.lang.Boolean> r45) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 629
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailViewModel.save(kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailViewModel$save$2, reason: invalid class name */
    /* JADX INFO: compiled from: TLValuationDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailViewModel$save$2", f = "TLValuationDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<?>, Object> {
        final /* synthetic */ String $requiredFieldError;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$requiredFieldError = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$requiredFieldError, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<?> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws ValidationException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new ValidationException(this.$requiredFieldError, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailViewModel$save$3, reason: invalid class name */
    /* JADX INFO: compiled from: TLValuationDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailViewModel$save$3", f = "TLValuationDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $onSaving;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(Function0<Unit> function0, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$onSaving = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$onSaving, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$onSaving.invoke();
            return Unit.INSTANCE;
        }
    }

    private final boolean validate() {
        List<IFormFieldValidatable> list = this.fields;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!IFormFieldValidatable.validate$default((IFormFieldValidatable) it.next(), false, 1, null)) {
                return false;
            }
        }
        return true;
    }

    public final void onValuationUserIdChanged(PickerItem<TotalLossIdResponse> value, Function0<Unit> onLoadingData, Function1<? super Exception, Unit> onLoadingDataComplete) {
        String ecaRatingType;
        String ecaCategoryType;
        Intrinsics.checkNotNullParameter(onLoadingData, "onLoadingData");
        Intrinsics.checkNotNullParameter(onLoadingDataComplete, "onLoadingDataComplete");
        TotalLossIdResponse value2 = value != null ? value.getValue() : null;
        PickerItem<TotalLossIdResponse> selectedItem = this.valuationUserId.getModel().getValue().getSelectedItem();
        TotalLossIdResponse value3 = selectedItem != null ? selectedItem.getValue() : null;
        if (value2 != null && ((ecaRatingType = value2.getEcaRatingType()) == null || ecaRatingType.length() == 0 || (ecaCategoryType = value2.getEcaCategoryType()) == null || ecaCategoryType.length() == 0)) {
            onLoadingDataComplete.invoke(new InvalidValuationScopIdException("Unable to use valuation name/user id", JsonKt.Json$default(null, new Function1<JsonBuilder, Unit>() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailViewModel$onValuationUserIdChanged$$inlined$toJson$1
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
            }, 1, null).encodeToString(TotalLossIdResponse.INSTANCE.serializer(), value2)));
            return;
        }
        if (Intrinsics.areEqual(value3 != null ? value3.getTotalLossId() : null, value2 != null ? value2.getTotalLossId() : null)) {
            return;
        }
        this.valuationUserId.onValueChanged(value);
        this._model.setValue(TLValuationDetailModel.copy$default(this.model.getValue(), null, null, null, null, null, null, null, null, null, this.valuationUserId.getModel().getValue(), false, false, false, null, null, 32255, null));
        ITracer.traceDebug$default(TracerKt.getTracerX(), "Valuation Office has changed to: " + (value != null ? value.getDisplay() : null), null, 2, null);
        if (value2 != null) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new TLValuationDetailViewModel$onValuationUserIdChanged$1$1(onLoadingData, this, value2, onLoadingDataComplete, value3, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetTaxFields(ValuationOfficeConfig config) {
        DropDownFieldProperty<TotalLossCalculationTaxType> dropDownFieldPropertyConfigureTaxType = TLValuationDetailModelFactory.INSTANCE.configureTaxType(config.getTlUserProfile().getCalculationTaxType(), this.model.getValue().getTaxType().isReadOnly());
        this.taxType.onEnabledChanged(dropDownFieldPropertyConfigureTaxType.isEnabled());
        this.taxType.onVisibilityChanged(dropDownFieldPropertyConfigureTaxType.isVisible());
        this.taxType.onReadOnlyChanged(dropDownFieldPropertyConfigureTaxType.isReadOnly());
        onTaxTypeChanged(dropDownFieldPropertyConfigureTaxType.getSelectedItem());
        TLValuationDetailModelFactory.Companion companion = TLValuationDetailModelFactory.INSTANCE;
        TotalLossCalculationTaxType calculationTaxType = config.getTlUserProfile().getCalculationTaxType();
        PickerItem<TotalLossCalculationTaxType> selectedItem = dropDownFieldPropertyConfigureTaxType.getSelectedItem();
        NumericFormFieldProperty<Double> numericFormFieldPropertyConfigureTaxRate = companion.configureTaxRate(calculationTaxType, selectedItem != null ? selectedItem.getValue() : null, (Double) this.model.getValue().getTaxRate().getValue(), this.model.getValue().getTaxRate().isReadOnly());
        this.taxRate.onEnabledChanged(numericFormFieldPropertyConfigureTaxRate.isEnabled());
        this.taxRate.onVisibilityChanged(numericFormFieldPropertyConfigureTaxRate.isVisible());
        this.taxRate.onReadOnlyChanged(numericFormFieldPropertyConfigureTaxRate.isReadOnly());
        this._model.setValue(TLValuationDetailModel.copy$default(this.model.getValue(), null, null, dropDownFieldPropertyConfigureTaxType, numericFormFieldPropertyConfigureTaxRate, null, null, null, null, null, null, false, false, false, null, null, 32755, null));
    }

    public final void onTaxTypeChanged(PickerItem<TotalLossCalculationTaxType> value) {
        TotalLossCalculationTaxType value2 = value != null ? value.getValue() : null;
        PickerItem<TotalLossCalculationTaxType> selectedItem = this.taxType.getModel().getValue().getSelectedItem();
        if (value2 != (selectedItem != null ? selectedItem.getValue() : null)) {
            this.taxType.onValueChanged(value);
            this._model.setValue(TLValuationDetailModel.copy$default(this.model.getValue(), null, null, this.taxType.getModel().getValue(), null, null, null, null, null, null, null, false, false, false, null, null, 32763, null));
            ValuationOfficeConfig currentConfig = getValuationOfficeConfigService().getCurrentConfig();
            if (currentConfig != null) {
                TLValuationDetailModelFactory.Companion companion = TLValuationDetailModelFactory.INSTANCE;
                TotalLossCalculationTaxType calculationTaxType = currentConfig.getTlUserProfile().getCalculationTaxType();
                PickerItem<TotalLossCalculationTaxType> selectedItem2 = this.taxType.getModel().getValue().getSelectedItem();
                NumericFormFieldProperty<Double> numericFormFieldPropertyConfigureTaxRate = companion.configureTaxRate(calculationTaxType, selectedItem2 != null ? selectedItem2.getValue() : null, (Double) this.model.getValue().getTaxRate().getValue(), this.model.getValue().getTaxRate().isReadOnly());
                this.taxRate.onEnabledChanged(numericFormFieldPropertyConfigureTaxRate.isEnabled());
                this.taxRate.onVisibilityChanged(numericFormFieldPropertyConfigureTaxRate.isVisible());
                this.taxRate.onReadOnlyChanged(numericFormFieldPropertyConfigureTaxRate.isReadOnly());
                this._model.setValue(TLValuationDetailModel.copy$default(this.model.getValue(), null, null, null, numericFormFieldPropertyConfigureTaxRate, null, null, null, null, null, null, false, false, false, null, null, 32759, null));
                onTaxRateChanged((Double) numericFormFieldPropertyConfigureTaxRate.getValue(), numericFormFieldPropertyConfigureTaxRate.getDisplay());
            }
        }
    }

    public final void onTaxRateChanged(Double value, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (Intrinsics.areEqual((Double) ((NumericFormFieldProperty) this.taxRate.getModel().getValue()).getValue(), value) && Intrinsics.areEqual(((NumericFormFieldProperty) this.taxRate.getModel().getValue()).getDisplay(), text)) {
            return;
        }
        this.taxRate.onValueChanged(value, text);
        this._model.setValue(TLValuationDetailModel.copy$default(this.model.getValue(), null, null, null, (NumericFormFieldProperty) this.taxRate.getModel().getValue(), null, null, null, null, null, null, false, false, false, null, null, 32759, null));
    }

    public final void onZipWhereGaragedChanged(String value) {
        this.zipWhereGaraged.onValueChanged(value != null ? StringsKt.replace$default(value, "-", "", false, 4, (Object) null) : null, value == null ? "" : value);
        this._model.setValue(TLValuationDetailModel.copy$default(this.model.getValue(), null, this.zipWhereGaraged.getModel().getValue(), null, null, null, null, null, null, null, null, false, false, false, null, null, 32765, null));
    }

    public final void onIsLeasedVehicleChanged(boolean value) {
        this.isLeasedVehicle.onValueChanged(value);
        this._model.setValue(TLValuationDetailModel.copy$default(this.model.getValue(), null, null, null, null, this.isLeasedVehicle.getModel().getValue(), null, null, null, null, null, false, false, false, null, null, 32751, null));
    }

    public final void onIsThirdPartyChanged(boolean value) {
        this.isThirdParty.onValueChanged(value);
        this._model.setValue(TLValuationDetailModel.copy$default(this.model.getValue(), null, null, null, null, null, this.isThirdParty.getModel().getValue(), null, null, null, null, false, false, false, null, null, 32735, null));
    }

    public final void onSendDeductibleAsAdjustmentChanged(boolean value) {
        this.sendDeductibleAsAdjustment.onValueChanged(value);
        this._model.setValue(TLValuationDetailModel.copy$default(this.model.getValue(), null, null, null, null, null, null, this.sendDeductibleAsAdjustment.getModel().getValue(), null, null, null, false, false, false, null, null, 32703, null));
    }

    public final void onValuationRequestNotesChanged(String value) {
        this.valuationRequestNotes.onValueChanged(value, value == null ? "" : value);
        this._model.setValue(TLValuationDetailModel.copy$default(this.model.getValue(), null, null, null, null, null, null, null, this.valuationRequestNotes.getModel().getValue(), null, null, false, false, false, null, null, 32639, null));
    }

    public final void onSpecialInstructionsToCCCChanged(String value) {
        this.specialInstructionsToCCC.onValueChanged(value, value == null ? "" : value);
        String str = value;
        this._model.setValue(TLValuationDetailModel.copy$default(this.model.getValue(), null, null, null, null, null, null, null, null, this.specialInstructionsToCCC.getModel().getValue(), null, false, !(str == null || str.length() == 0), false, null, null, 30463, null));
    }

    public final void onEmptyIdMenuPrompted() {
        getAnalyticsService().trackEvent("Workfile", TLValuationAnalyticsEvent.NO_DETAIL_IDS.getAction());
    }
}
