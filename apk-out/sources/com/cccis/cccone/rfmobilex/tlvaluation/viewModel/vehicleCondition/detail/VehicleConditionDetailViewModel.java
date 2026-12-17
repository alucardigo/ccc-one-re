package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail;

import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.TLValuationConditionCategoryViewModel;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.IFormFieldValidatable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: VehicleConditionDetailViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0013\u001a\u00020\u0014H\u0094@¢\u0006\u0002\u0010\u0015J\u0006\u0010\u0016\u001a\u00020\u0014J\u0006\u0010\u0017\u001a\u00020\u0014J\u0006\u0010\u0018\u001a\u00020\u0014J\u0010\u0010\u0019\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u0010J\u0016\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u001fH\u0002J\u0016\u0010\"\u001a\u00020#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030%H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006&"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionDetailViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "initialState", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionDetailModel;", "parent", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/TLValuationConditionCategoryViewModel;", "<init>", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionDetailModel;Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/TLValuationConditionCategoryViewModel;)V", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "notes", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;", "", "getNotes", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;", "onActivated", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onDismissed", "onViewNextVehicleConditionCategory", "onViewPreviousVehicleConditionCategory", "onNotesChanged", "value", "onRatingSelected", "item", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRatingModel;", "isSelected", "", "navigateToVehicleCondition", "navigateNext", "getVehicleConditionModelIndex", "", "categories", "", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VehicleConditionDetailViewModel extends CCCSharedViewModelBase {
    private final MutableStateFlow<VehicleConditionDetailModel> _model;
    private final StateFlow<VehicleConditionDetailModel> model;
    private final FormFieldPropertyViewModel<String> notes;
    private final TLValuationConditionCategoryViewModel parent;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionDetailViewModel$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: VehicleConditionDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionDetailViewModel", f = "VehicleConditionDetailViewModel.kt", i = {}, l = {21}, m = "onActivated", n = {}, nl = {24}, s = {}, v = 2)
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
            return VehicleConditionDetailViewModel.this.onActivated(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VehicleConditionDetailViewModel(VehicleConditionDetailModel initialState, TLValuationConditionCategoryViewModel parent) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.parent = parent;
        MutableStateFlow<VehicleConditionDetailModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        StateFlow<VehicleConditionDetailModel> stateFlowAsStateFlow = FlowKt.asStateFlow(MutableStateFlow);
        this.model = stateFlowAsStateFlow;
        this.notes = new FormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getNotes(), null, 2, 0 == true ? 1 : 0);
    }

    public final StateFlow<VehicleConditionDetailModel> getModel() {
        return this.model;
    }

    public final FormFieldPropertyViewModel<String> getNotes() {
        return this.notes;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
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
        IFormFieldValidatable.validate$default(this.notes, false, 1, null);
        int iIndexOf = this.parent.getModel().getValue().getCategories().indexOf(this.model.getValue());
        this._model.setValue(VehicleConditionDetailModel.copy$default(this.model.getValue(), null, null, null, null, this.notes.getModel().getValue(), null, iIndexOf != this.parent.getModel().getValue().getCategories().size() - 1, iIndexOf != 0, null, null, false, false, 3887, null));
        return Unit.INSTANCE;
    }

    public final void onDismissed() {
        this.parent.onVehicleConditionDetailUpdated$tlvaluation(this.model.getValue());
        this.parent.onVehicleConditionDetailDismissed();
    }

    public final void onViewNextVehicleConditionCategory() {
        this.parent.onVehicleConditionDetailUpdated$tlvaluation(this.model.getValue());
        navigateToVehicleCondition(true);
    }

    public final void onViewPreviousVehicleConditionCategory() {
        this.parent.onVehicleConditionDetailUpdated$tlvaluation(this.model.getValue());
        navigateToVehicleCondition(false);
    }

    public final void onNotesChanged(String value) {
        String value2;
        this.notes.onValueChanged(value, value == null ? "" : value);
        this._model.setValue(VehicleConditionDetailModel.copy$default(this.model.getValue(), null, null, null, null, this.notes.getModel().getValue(), null, false, false, null, null, false, (this.model.getValue().getRating() == null || (!this.notes.getModel().getValue().isRequired() || ((value2 = this.notes.getModel().getValue().getValue()) != null && value2.length() != 0))) ? false : true, 2031, null));
    }

    public final void onRatingSelected(VehicleConditionRatingModel item, boolean isSelected) {
        String value;
        Intrinsics.checkNotNullParameter(item, "item");
        VehicleConditionRatingModel vehicleConditionRatingModelCopy$default = VehicleConditionRatingModel.copy$default(item, null, null, isSelected, false, null, 27, null);
        List<VehicleConditionRatingModel> ratings = this.model.getValue().getRatings();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(ratings, 10));
        for (VehicleConditionRatingModel vehicleConditionRatingModel : ratings) {
            VehicleConditionRating rating = vehicleConditionRatingModel.getRating();
            Integer numValueOf = null;
            Integer numValueOf2 = rating != null ? Integer.valueOf(rating.getRawValue().byteValue()) : null;
            VehicleConditionRating rating2 = vehicleConditionRatingModelCopy$default.getRating();
            if (rating2 != null) {
                numValueOf = Integer.valueOf(rating2.getRawValue().byteValue());
            }
            arrayList.add(VehicleConditionRatingModel.copy$default(vehicleConditionRatingModel, null, null, Intrinsics.areEqual(numValueOf2, numValueOf), false, null, 27, null));
        }
        this._model.setValue(VehicleConditionDetailModel.copy$default(this.model.getValue(), null, null, null, null, null, null, false, false, vehicleConditionRatingModelCopy$default.getRating(), arrayList, false, !((this.notes.getModel().getValue().isRequired() && ((value = this.notes.getModel().getValue().getValue()) == null || value.length() == 0)) ? false : true), 1279, null));
    }

    private final void navigateToVehicleCondition(boolean navigateNext) {
        List<VehicleConditionDetailModel> categories = this.parent.getModel().getValue().getCategories();
        int vehicleConditionModelIndex = getVehicleConditionModelIndex(categories);
        ITracer.traceDebug$default(TracerKt.getTracerX(), "New index is " + vehicleConditionModelIndex, null, 2, null);
        int i = navigateNext ? vehicleConditionModelIndex + 1 : vehicleConditionModelIndex - 1;
        if (i < 0 || i >= categories.size()) {
            return;
        }
        this.notes.updateState(this.model.getValue().getNotes());
        this.notes.validate(false);
        this._model.setValue(VehicleConditionDetailModel.copy$default(categories.get(i), null, null, null, null, this.notes.getModel().getValue(), null, i != categories.size() - 1, i != 0, null, null, false, false, 3887, null));
    }

    private final int getVehicleConditionModelIndex(List<VehicleConditionDetailModel> categories) {
        int i = 0;
        for (Object obj : categories) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(((VehicleConditionDetailModel) obj).getName(), this.model.getValue().getName())) {
                return i;
            }
            i = i2;
        }
        return -1;
    }
}
