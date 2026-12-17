package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail;

import androidx.core.app.NotificationCompat;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.SetRefurbsRequest;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLValuationRefurbishmentCategory;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLValuationRefurbishmentCategoryKt;
import com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationService;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentsModelKt;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentsViewModel;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.core.currency.CurrencyFormatter;
import com.cccis.cccone.xrfmobile.core.date.LocalDateTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.exceptions.ValidationException;
import com.cccis.cccone.xrfmobile.core.number.DecimalFormatter;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.IFormFieldValidatable;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.RequiredFieldValidationError;
import com.google.firebase.analytics.FirebaseAnalytics;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.ShortCompanionObject;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.datetime.LocalDateTime;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: TLValuationRefurbishmentDetailViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\n\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u00105\u001a\u000206H\u0094@¢\u0006\u0002\u00107J\u0006\u00108\u001a\u000206J\u0006\u00109\u001a\u000206J\u0016\u0010:\u001a\u0002062\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010<J\u0016\u0010=\u001a\u0002062\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010<J\u0015\u0010>\u001a\u0002062\b\u0010;\u001a\u0004\u0018\u00010)¢\u0006\u0002\u0010?J\u0015\u0010@\u001a\u0002062\b\u0010;\u001a\u0004\u0018\u00010\u001d¢\u0006\u0002\u0010AJ\u0015\u0010B\u001a\u0002062\b\u0010;\u001a\u0004\u0018\u00010\u001d¢\u0006\u0002\u0010AJ\u0010\u0010C\u001a\u0002062\b\u0010;\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010D\u001a\u0002062\b\u0010;\u001a\u0004\u0018\u00010!J\u000e\u0010E\u001a\u000206H\u0086@¢\u0006\u0002\u00107J\u001c\u0010F\u001a\u0002062\f\u0010G\u001a\b\u0012\u0004\u0012\u0002060HH\u0086@¢\u0006\u0002\u0010IJ#\u0010J\u001a\u0004\u0018\u00010\u000f2\b\u0010K\u001a\u0004\u0018\u00010\u00192\b\u0010+\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0002\u0010LJ#\u0010M\u001a\u0004\u0018\u00010\u000f2\b\u0010K\u001a\u0004\u0018\u00010\u00192\b\u0010(\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0002\u0010NJ\u0018\u0010O\u001a\u0002062\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010<H\u0002J\b\u0010P\u001a\u000203H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 ¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0 ¢\u0006\b\n\u0000\u001a\u0004\b%\u0010#R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001d0 ¢\u0006\b\n\u0000\u001a\u0004\b'\u0010#R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020)0 ¢\u0006\b\n\u0000\u001a\u0004\b*\u0010#R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001d0 ¢\u0006\b\n\u0000\u001a\u0004\b,\u0010#R\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020100X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u00102\u001a\u0002038F¢\u0006\u0006\u001a\u0004\b2\u00104¨\u0006Q"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/detail/TLValuationRefurbishmentDetailViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "initialState", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/detail/TLValuationRefurbishmentDetailModel;", "parent", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentsViewModel;", NotificationCompat.CATEGORY_SERVICE, "Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationService;", "<init>", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/detail/TLValuationRefurbishmentDetailModel;Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentsViewModel;Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationService;)V", "navTitle", "", "getNavTitle", "()Ljava/lang/String;", "instantValuationWarning", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldValidationError;", "restoredVehicleWarning", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "refurbishmentCategory", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFormFieldPropertyViewModel;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLValuationRefurbishmentCategory;", "getRefurbishmentCategory", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFormFieldPropertyViewModel;", "refurbishmentType", "", "getRefurbishmentType", "refurbishmentDate", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;", "Lkotlinx/datetime/LocalDateTime;", "getRefurbishmentDate", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;", "refurbishmentDescription", "getRefurbishmentDescription", "mileage", "getMileage", "numberOfTires", "", "getNumberOfTires", FirebaseAnalytics.Param.PRICE, "getPrice", "_lastSavedModel", "lastSavedModel", "fields", "", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/IFormFieldValidatable;", "isDirty", "", "()Z", "onActivated", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onResetAndDismiss", "onDismissed", "onRefurbishmentCategoryChanged", "newValue", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;", "onRefurbishmentTypeChanged", "onNumberOfTiresChanged", "(Ljava/lang/Short;)V", "onPriceChanged", "(Ljava/lang/Integer;)V", "onMileageChanged", "onDescriptionChanged", "onDateChanged", "onDeletePressed", "onSavePressed", "onSaving", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validatePriceField", "value", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLValuationRefurbishmentCategory;Ljava/lang/Integer;)Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldValidationError;", "validateTiresField", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLValuationRefurbishmentCategory;Ljava/lang/Short;)Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldValidationError;", "updateFieldsVisibility", "validate", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TLValuationRefurbishmentDetailViewModel extends CCCSharedViewModelBase {
    private final MutableStateFlow<TLValuationRefurbishmentDetailModel> _lastSavedModel;
    private final MutableStateFlow<TLValuationRefurbishmentDetailModel> _model;
    private final List<IFormFieldValidatable> fields;
    private final FormFieldValidationError instantValuationWarning;
    private final StateFlow<TLValuationRefurbishmentDetailModel> lastSavedModel;
    private final FormFieldPropertyViewModel<Integer> mileage;
    private final StateFlow<TLValuationRefurbishmentDetailModel> model;
    private final String navTitle;
    private final FormFieldPropertyViewModel<Short> numberOfTires;
    private final TLValuationRefurbishmentsViewModel parent;
    private final FormFieldPropertyViewModel<Integer> price;
    private final DropDownFormFieldPropertyViewModel<TLValuationRefurbishmentCategory> refurbishmentCategory;
    private final FormFieldPropertyViewModel<LocalDateTime> refurbishmentDate;
    private final FormFieldPropertyViewModel<String> refurbishmentDescription;
    private final DropDownFormFieldPropertyViewModel<Integer> refurbishmentType;
    private final FormFieldValidationError restoredVehicleWarning;
    private final ITLValuationService service;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailViewModel$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: TLValuationRefurbishmentDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailViewModel", f = "TLValuationRefurbishmentDetailViewModel.kt", i = {}, l = {99}, m = "onActivated", n = {}, nl = {101}, s = {}, v = 2)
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
            return TLValuationRefurbishmentDetailViewModel.this.onActivated(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailViewModel$onDeletePressed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TLValuationRefurbishmentDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailViewModel", f = "TLValuationRefurbishmentDetailViewModel.kt", i = {0, 0, 0}, l = {236}, m = "onDeletePressed", n = {"refurbModel", "refurbs", "request"}, nl = {238}, s = {"L$0", "L$1", "L$2"}, v = 2)
    static final class C09421 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C09421(Continuation<? super C09421> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TLValuationRefurbishmentDetailViewModel.this.onDeletePressed(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailViewModel$onSavePressed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TLValuationRefurbishmentDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailViewModel", f = "TLValuationRefurbishmentDetailViewModel.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2}, l = {254, 266, 270}, m = "onSavePressed", n = {"onSaving", "visibleFields", "requiredFieldError", "isValid", "onSaving", "visibleFields", "requiredFieldError", "refurbModel", "refurbs", "request", "isValid", "onSaving", "visibleFields", "requiredFieldError", "refurbModel", "refurbs", "request", "isValid"}, nl = {259, 270, 272}, s = {"L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0"}, v = 2)
    static final class C09431 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C09431(Continuation<? super C09431> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TLValuationRefurbishmentDetailViewModel.this.onSavePressed(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TLValuationRefurbishmentDetailViewModel(TLValuationRefurbishmentDetailModel initialState, TLValuationRefurbishmentsViewModel parent, ITLValuationService service) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(service, "service");
        this.parent = parent;
        this.service = service;
        this.navTitle = initialState.isNew() ? "Add Refurbishment" : "Edit Refurbishment";
        this.instantValuationWarning = new FormFieldValidationError("This item will prevent an instant valuation.");
        this.restoredVehicleWarning = new FormFieldValidationError("Restored vehicle price must be greater than the sum of all other refurbishments combined.");
        MutableStateFlow<TLValuationRefurbishmentDetailModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        StateFlow<TLValuationRefurbishmentDetailModel> stateFlowAsStateFlow = FlowKt.asStateFlow(MutableStateFlow);
        this.model = stateFlowAsStateFlow;
        DropDownFormFieldPropertyViewModel<TLValuationRefurbishmentCategory> dropDownFormFieldPropertyViewModel = new DropDownFormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getRefurbishmentCategory(), new Function1() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TLValuationRefurbishmentDetailViewModel.refurbishmentCategory$lambda$0(this.f$0, (TLValuationRefurbishmentCategory) obj);
            }
        });
        this.refurbishmentCategory = dropDownFormFieldPropertyViewModel;
        int i = 2;
        DropDownFormFieldPropertyViewModel<Integer> dropDownFormFieldPropertyViewModel2 = new DropDownFormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getRefurbishmentType(), null, i, 0 == true ? 1 : 0);
        this.refurbishmentType = dropDownFormFieldPropertyViewModel2;
        FormFieldPropertyViewModel<LocalDateTime> formFieldPropertyViewModel = new FormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getRefurbishmentDate(), new Function1() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TLValuationRefurbishmentDetailViewModel.refurbishmentDate$lambda$0(this.f$0, (LocalDateTime) obj);
            }
        });
        this.refurbishmentDate = formFieldPropertyViewModel;
        FormFieldPropertyViewModel<String> formFieldPropertyViewModel2 = new FormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getRefurbishmentDescription(), 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        this.refurbishmentDescription = formFieldPropertyViewModel2;
        FormFieldPropertyViewModel<Integer> formFieldPropertyViewModel3 = new FormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getMileage(), 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        this.mileage = formFieldPropertyViewModel3;
        FormFieldPropertyViewModel<Short> formFieldPropertyViewModel4 = new FormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getNumberOfTires(), new Function1() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TLValuationRefurbishmentDetailViewModel.numberOfTires$lambda$0(this.f$0, (Short) obj);
            }
        });
        this.numberOfTires = formFieldPropertyViewModel4;
        FormFieldPropertyViewModel<Integer> formFieldPropertyViewModel5 = new FormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getPrice(), new Function1() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TLValuationRefurbishmentDetailViewModel.price$lambda$0(this.f$0, (Integer) obj);
            }
        });
        this.price = formFieldPropertyViewModel5;
        MutableStateFlow<TLValuationRefurbishmentDetailModel> MutableStateFlow2 = StateFlowKt.MutableStateFlow(initialState);
        this._lastSavedModel = MutableStateFlow2;
        this.lastSavedModel = FlowKt.asStateFlow(MutableStateFlow2);
        this.fields = CollectionsKt.listOf((Object[]) new IFormFieldValidatable[]{dropDownFormFieldPropertyViewModel, formFieldPropertyViewModel5, dropDownFormFieldPropertyViewModel2, formFieldPropertyViewModel3, formFieldPropertyViewModel4, formFieldPropertyViewModel, formFieldPropertyViewModel2});
    }

    public final String getNavTitle() {
        return this.navTitle;
    }

    public final StateFlow<TLValuationRefurbishmentDetailModel> getModel() {
        return this.model;
    }

    public final DropDownFormFieldPropertyViewModel<TLValuationRefurbishmentCategory> getRefurbishmentCategory() {
        return this.refurbishmentCategory;
    }

    static final FormFieldValidationError refurbishmentCategory$lambda$0(TLValuationRefurbishmentDetailViewModel tLValuationRefurbishmentDetailViewModel, TLValuationRefurbishmentCategory tLValuationRefurbishmentCategory) {
        IFormFieldValidatable.validate$default(tLValuationRefurbishmentDetailViewModel.price, false, 1, null);
        return null;
    }

    public final DropDownFormFieldPropertyViewModel<Integer> getRefurbishmentType() {
        return this.refurbishmentType;
    }

    public final FormFieldPropertyViewModel<LocalDateTime> getRefurbishmentDate() {
        return this.refurbishmentDate;
    }

    static final FormFieldValidationError refurbishmentDate$lambda$0(TLValuationRefurbishmentDetailViewModel tLValuationRefurbishmentDetailViewModel, LocalDateTime localDateTime) {
        LocalDateTime lossDateTime = tLValuationRefurbishmentDetailViewModel.model.getValue().getClaimInfo().getLossDateTime();
        if (localDateTime == null || lossDateTime == null || localDateTime.compareTo(lossDateTime) <= 0) {
            return null;
        }
        LocalDateTime lossDateTime2 = tLValuationRefurbishmentDetailViewModel.model.getValue().getClaimInfo().getLossDateTime();
        Intrinsics.checkNotNull(lossDateTime2);
        return new RequiredFieldValidationError("Date must be on or before " + LocalDateTime_ExtKt.toStandardDateString$default(lossDateTime2, false, 1, null), null, 2, null);
    }

    public final FormFieldPropertyViewModel<String> getRefurbishmentDescription() {
        return this.refurbishmentDescription;
    }

    public final FormFieldPropertyViewModel<Integer> getMileage() {
        return this.mileage;
    }

    public final FormFieldPropertyViewModel<Short> getNumberOfTires() {
        return this.numberOfTires;
    }

    static final FormFieldValidationError numberOfTires$lambda$0(TLValuationRefurbishmentDetailViewModel tLValuationRefurbishmentDetailViewModel, Short sh) {
        PickerItem<TLValuationRefurbishmentCategory> selectedItem = tLValuationRefurbishmentDetailViewModel.model.getValue().getRefurbishmentCategory().getSelectedItem();
        return tLValuationRefurbishmentDetailViewModel.validateTiresField(selectedItem != null ? selectedItem.getValue() : null, sh);
    }

    public final FormFieldPropertyViewModel<Integer> getPrice() {
        return this.price;
    }

    static final FormFieldValidationError price$lambda$0(TLValuationRefurbishmentDetailViewModel tLValuationRefurbishmentDetailViewModel, Integer num) {
        PickerItem<TLValuationRefurbishmentCategory> selectedItem = tLValuationRefurbishmentDetailViewModel.model.getValue().getRefurbishmentCategory().getSelectedItem();
        return tLValuationRefurbishmentDetailViewModel.validatePriceField(selectedItem != null ? selectedItem.getValue() : null, num);
    }

    public final boolean isDirty() {
        return !Intrinsics.areEqual(JsonKt.Json$default(null, new Function1<JsonBuilder, Unit>() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailViewModel$special$$inlined$toJson$1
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
        }, 1, null).encodeToString(TLValuationRefurbishmentModel.INSTANCE.serializer(), TLValuationRefurbishmentDetailModelKt.toRefurbishmentModel(this.lastSavedModel.getValue())), JsonKt.Json$default(null, new Function1<JsonBuilder, Unit>() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailViewModel$special$$inlined$toJson$2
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
        }, 1, null).encodeToString(TLValuationRefurbishmentModel.INSTANCE.serializer(), TLValuationRefurbishmentDetailModelKt.toRefurbishmentModel(this.model.getValue())));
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
        this._lastSavedModel.setValue(this.model.getValue());
        updateFieldsVisibility(this.refurbishmentCategory.getModel().getValue().getSelectedItem());
        return Unit.INSTANCE;
    }

    public final void onResetAndDismiss() {
        this._model.setValue(this.lastSavedModel.getValue());
        this.refurbishmentCategory.reset();
        this.refurbishmentType.reset();
        this.refurbishmentDate.reset();
        this.refurbishmentDescription.reset();
        this.mileage.reset();
        this.numberOfTires.reset();
        this.price.reset();
    }

    public final void onDismissed() throws Exception {
        if (!this.model.getValue().isNew()) {
            this.parent.updateRefurbishment$tlvaluation(TLValuationRefurbishmentDetailModelKt.toRefurbishmentModel(this.model.getValue()));
        }
        this.parent.onRefurbishmentDetailDismissed();
    }

    public final void onRefurbishmentCategoryChanged(PickerItem<TLValuationRefurbishmentCategory> newValue) {
        String refurbishmentId;
        TLValuationRefurbishmentCategory value;
        this.refurbishmentCategory.onValueChanged(newValue);
        this.refurbishmentType.updateItems(TLValuationRefurbishmentDetailModelFactory.INSTANCE.getRefurbishmentTypes$tlvaluation(newValue != null ? newValue.getValue() : null, null));
        updateFieldsVisibility(newValue);
        boolean zContains = CollectionsKt.contains(CollectionsKt.plus((Collection) TLValuationRefurbishmentCategoryKt.getFactoryRefurbishmentOptions(), (Iterable) CollectionsKt.listOf(TLValuationRefurbishmentCategory.RestoredVehicle)), newValue != null ? newValue.getValue() : null);
        boolean z = (newValue != null ? newValue.getValue() : null) == TLValuationRefurbishmentCategory.RestoredVehicle;
        if (newValue == null || (value = newValue.getValue()) == null || (refurbishmentId = value.getRawValue()) == null) {
            refurbishmentId = this.model.getValue().getRefurbishmentId();
        }
        this._model.setValue(TLValuationRefurbishmentDetailModel.copy$default(this.model.getValue(), refurbishmentId, false, false, null, null, null, this.refurbishmentType.getModel().getValue(), null, null, null, null, zContains ? this.instantValuationWarning : null, z ? this.restoredVehicleWarning : null, 1982, null));
    }

    public final void onRefurbishmentTypeChanged(PickerItem<Integer> newValue) {
        this.refurbishmentType.onValueChanged(newValue);
        this._model.setValue(TLValuationRefurbishmentDetailModel.copy$default(this.model.getValue(), null, false, false, null, null, null, this.refurbishmentType.getModel().getValue(), null, null, null, null, null, null, 8127, null));
    }

    public final void onNumberOfTiresChanged(Short newValue) {
        Short maxValue = this.model.getValue().getNumberOfTires().getMaxValue();
        short sShortValue = maxValue != null ? maxValue.shortValue() : ShortCompanionObject.MAX_VALUE;
        short sShortValue2 = newValue != null ? newValue.shortValue() : (short) 0;
        Short value = sShortValue2 > sShortValue ? this.numberOfTires.getModel().getValue().getValue() : Short.valueOf(sShortValue2);
        this.numberOfTires.onValueChanged(value, String.valueOf(value));
        MutableStateFlow<TLValuationRefurbishmentDetailModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(TLValuationRefurbishmentDetailModel.copy$default(mutableStateFlow.getValue(), null, false, false, null, null, null, null, null, this.numberOfTires.getModel().getValue(), null, null, null, null, 7935, null));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0050  */
    public final void onPriceChanged(Integer newValue) {
        String str;
        if (newValue != null && this.price.getModel().getValue().getValue() != null) {
            int iIntValue = newValue.intValue();
            Integer maxValue = this.price.getModel().getValue().getMaxValue();
            Intrinsics.checkNotNull(maxValue);
            if (iIntValue > maxValue.intValue()) {
                return;
            }
        }
        if (newValue != null) {
            str = new DecimalFormatter().format(newValue.intValue(), 0, 0, true);
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        this.price.onValueChanged(newValue, str);
        this._model.setValue(TLValuationRefurbishmentDetailModel.copy$default(this.model.getValue(), null, false, false, null, null, this.price.getModel().getValue(), null, null, null, null, null, null, null, 8159, null));
    }

    public final void onMileageChanged(Integer newValue) {
        Integer maxValue = this.model.getValue().getMileage().getMaxValue();
        int iIntValue = maxValue != null ? maxValue.intValue() : Integer.MAX_VALUE;
        int iIntValue2 = newValue != null ? newValue.intValue() : 0;
        Integer value = iIntValue2 > iIntValue ? this.mileage.getModel().getValue().getValue() : Integer.valueOf(iIntValue2);
        this.mileage.onValueChanged(value, String.valueOf(value));
        MutableStateFlow<TLValuationRefurbishmentDetailModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(TLValuationRefurbishmentDetailModel.copy$default(mutableStateFlow.getValue(), null, false, false, null, null, null, null, this.mileage.getModel().getValue(), null, null, null, null, null, 8063, null));
    }

    public final void onDescriptionChanged(String newValue) {
        this.refurbishmentDescription.onValueChanged(newValue, newValue == null ? "" : newValue);
        MutableStateFlow<TLValuationRefurbishmentDetailModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(TLValuationRefurbishmentDetailModel.copy$default(mutableStateFlow.getValue(), null, false, false, null, null, null, null, null, null, null, this.refurbishmentDescription.getModel().getValue(), null, null, 7167, null));
    }

    public final void onDateChanged(LocalDateTime newValue) {
        String standardDateString$default;
        FormFieldPropertyViewModel<LocalDateTime> formFieldPropertyViewModel = this.refurbishmentDate;
        if (newValue == null || (standardDateString$default = LocalDateTime_ExtKt.toStandardDateString$default(newValue, false, 1, null)) == null) {
            standardDateString$default = "";
        }
        formFieldPropertyViewModel.onValueChanged(newValue, standardDateString$default);
        MutableStateFlow<TLValuationRefurbishmentDetailModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(TLValuationRefurbishmentDetailModel.copy$default(mutableStateFlow.getValue(), null, false, false, null, null, null, null, null, null, this.refurbishmentDate.getModel().getValue(), null, null, null, 7679, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object onDeletePressed(Continuation<? super Unit> continuation) throws Exception {
        C09421 c09421;
        TLValuationRefurbishmentModel tLValuationRefurbishmentModel;
        if (continuation instanceof C09421) {
            c09421 = (C09421) continuation;
            if ((c09421.label & Integer.MIN_VALUE) != 0) {
                c09421.label -= Integer.MIN_VALUE;
            } else {
                c09421 = new C09421(continuation);
            }
        } else {
            c09421 = new C09421(continuation);
        }
        Object obj = c09421.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09421.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TLValuationRefurbishmentModel refurbishmentModel = TLValuationRefurbishmentDetailModelKt.toRefurbishmentModel(this.model.getValue());
            List<TLValuationRefurbishmentModel> listReplaceItem$tlvaluation = this.parent.replaceItem$tlvaluation(refurbishmentModel.getId(), null);
            Boolean boolBoxBoolean = Boxing.boxBoolean(false);
            List<TLValuationRefurbishmentModel> list = listReplaceItem$tlvaluation;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(TLValuationRefurbishmentsModelKt.toRefurb((TLValuationRefurbishmentModel) it.next()));
            }
            SetRefurbsRequest setRefurbsRequest = new SetRefurbsRequest(boolBoxBoolean, arrayList);
            ITLValuationService iTLValuationService = this.service;
            c09421.L$0 = refurbishmentModel;
            c09421.L$1 = SpillingKt.nullOutSpilledVariable(listReplaceItem$tlvaluation);
            c09421.L$2 = SpillingKt.nullOutSpilledVariable(setRefurbsRequest);
            c09421.label = 1;
            if (iTLValuationService.setRefurbishments(setRefurbsRequest, c09421) == coroutine_suspended) {
                return coroutine_suspended;
            }
            tLValuationRefurbishmentModel = refurbishmentModel;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tLValuationRefurbishmentModel = (TLValuationRefurbishmentModel) c09421.L$0;
            ResultKt.throwOnFailure(obj);
        }
        this.parent.deleteItem$tlvaluation(tLValuationRefurbishmentModel);
        this._lastSavedModel.setValue(this.model.getValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x010e, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r13, r3, r0) == r1) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onSavePressed(kotlin.jvm.functions.Function0<kotlin.Unit> r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailViewModel.onSavePressed(kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailViewModel$onSavePressed$2, reason: invalid class name */
    /* JADX INFO: compiled from: TLValuationRefurbishmentDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailViewModel$onSavePressed$2", f = "TLValuationRefurbishmentDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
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

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailViewModel$onSavePressed$3, reason: invalid class name */
    /* JADX INFO: compiled from: TLValuationRefurbishmentDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailViewModel$onSavePressed$3", f = "TLValuationRefurbishmentDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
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

    private final FormFieldValidationError validatePriceField(TLValuationRefurbishmentCategory value, Integer price) {
        boolean z = value == TLValuationRefurbishmentCategory.RestoredVehicle;
        Iterator<T> it = this.parent.getModel().getValue().getRefurbishments().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            Integer price2 = ((TLValuationRefurbishmentModel) it.next()).getPrice();
            iIntValue += price2 != null ? price2.intValue() : 0;
        }
        String str = new CurrencyFormatter().format(iIntValue);
        if (!z || price == null || price.intValue() >= iIntValue) {
            return null;
        }
        return new RequiredFieldValidationError("Price must be greater than " + str, null, 2, null);
    }

    private final FormFieldValidationError validateTiresField(TLValuationRefurbishmentCategory value, Short numberOfTires) {
        if (value == TLValuationRefurbishmentCategory.NewTires && (numberOfTires == null || numberOfTires.shortValue() == 0)) {
            return new RequiredFieldValidationError("Number of tires must be greater than 0", null, 2, null);
        }
        return null;
    }

    private final void updateFieldsVisibility(PickerItem<TLValuationRefurbishmentCategory> newValue) {
        this.price.onVisibilityChanged((newValue != null ? newValue.getValue() : null) != null);
        this.mileage.onVisibilityChanged(CollectionsKt.contains(CollectionsKt.listOf((Object[]) new TLValuationRefurbishmentCategory[]{TLValuationRefurbishmentCategory.RebuiltEngine, TLValuationRefurbishmentCategory.RebuiltTransmission}), newValue != null ? newValue.getValue() : null));
        this.refurbishmentType.onVisibilityChanged(CollectionsKt.contains(CollectionsKt.listOf((Object[]) new TLValuationRefurbishmentCategory[]{TLValuationRefurbishmentCategory.RebuiltEngine, TLValuationRefurbishmentCategory.NewPaint, TLValuationRefurbishmentCategory.ReconditionedInterior}), newValue != null ? newValue.getValue() : null));
        this.refurbishmentDate.onVisibilityChanged(CollectionsKt.contains(CollectionsKt.plus((Collection) TLValuationRefurbishmentCategoryKt.getFactoryRefurbishmentOptions(), (Iterable) CollectionsKt.listOf((Object[]) new TLValuationRefurbishmentCategory[]{TLValuationRefurbishmentCategory.NewPaint, TLValuationRefurbishmentCategory.ReconditionedInterior, TLValuationRefurbishmentCategory.MaintenanceItems, TLValuationRefurbishmentCategory.SpecialWheels, TLValuationRefurbishmentCategory.CamperShell, TLValuationRefurbishmentCategory.CarpetKit, TLValuationRefurbishmentCategory.GrillGuard, TLValuationRefurbishmentCategory.SuspensionLift})), newValue != null ? newValue.getValue() : null));
        this.refurbishmentDescription.onVisibilityChanged(CollectionsKt.contains(TLValuationRefurbishmentCategoryKt.getFactoryRefurbishmentOptions(), newValue != null ? newValue.getValue() : null));
        this.numberOfTires.onVisibilityChanged(CollectionsKt.contains(CollectionsKt.listOf(TLValuationRefurbishmentCategory.NewTires), newValue != null ? newValue.getValue() : null));
        MutableStateFlow<TLValuationRefurbishmentDetailModel> mutableStateFlow = this._model;
        TLValuationRefurbishmentDetailModel value = this.model.getValue();
        FormFieldProperty<Integer> value2 = this.price.getModel().getValue();
        mutableStateFlow.setValue(TLValuationRefurbishmentDetailModel.copy$default(value, null, false, false, null, this.refurbishmentCategory.getModel().getValue(), value2, this.refurbishmentType.getModel().getValue(), this.mileage.getModel().getValue(), this.numberOfTires.getModel().getValue(), this.refurbishmentDate.getModel().getValue(), this.refurbishmentDescription.getModel().getValue(), null, null, 6159, null));
    }

    private final boolean validate() {
        boolean z = true;
        for (IFormFieldValidatable iFormFieldValidatable : this.fields) {
            if (((iFormFieldValidatable instanceof FormFieldPropertyViewModel) && ((FormFieldProperty) ((FormFieldPropertyViewModel) iFormFieldValidatable).getModel().getValue()).isVisible()) || ((iFormFieldValidatable instanceof DropDownFormFieldPropertyViewModel) && ((DropDownFieldProperty) ((DropDownFormFieldPropertyViewModel) iFormFieldValidatable).getModel().getValue()).isVisible())) {
                if (!IFormFieldValidatable.validate$default(iFormFieldValidatable, false, 1, null)) {
                    z = false;
                }
            }
        }
        return z;
    }
}
