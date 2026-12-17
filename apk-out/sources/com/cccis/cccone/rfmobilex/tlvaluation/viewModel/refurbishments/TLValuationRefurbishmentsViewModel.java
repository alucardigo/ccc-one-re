package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments;

import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLValuationRefurbishmentCategory;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLValuationRefurbishmentCategoryKt;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLValuationRequestStatus;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbEngineType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbInteriorType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbPaintType;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailModelFactory;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.ITLValuationRequestSectionViewModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.uuid.Uuid;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: TLValuationRefurbishmentsViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0012\u001a\u00020\u0013H\u0094@¢\u0006\u0002\u0010\u0014J\b\u0010\u0015\u001a\u00020\u0010H\u0002J\u0015\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0018J\u0006\u0010\u0019\u001a\u00020\u0013J\u0006\u0010\u001a\u001a\u00020\u0013J\u0015\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001dH\u0000¢\u0006\u0002\b\u001eJ\u000e\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001dJ\u0006\u0010!\u001a\u00020\u0013J\u000e\u0010\"\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001dJ\u0015\u0010#\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u001dH\u0000¢\u0006\u0002\b%J%\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001d0'2\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u001dH\u0000¢\u0006\u0002\b+R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0011¨\u0006,"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentsViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/ITLValuationRequestSectionViewModel;", "initialState", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentsModel;", "parent", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestViewModel;", "<init>", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentsModel;Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestViewModel;)V", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "isCompleted", "", "()Z", "onActivated", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validate", "updateReadOnly", "isReadOnly", "updateReadOnly$tlvaluation", "onDismissed", "onRefurbishmentDetailDismissed", "updateRefurbishment", "value", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentModel;", "updateRefurbishment$tlvaluation", "onRefurbishmentSelected", "item", "onAddRefurbishmentPressed", "addNewRefurbishment", "deleteItem", "refurbishment", "deleteItem$tlvaluation", "replaceItem", "", "id", "", "with", "replaceItem$tlvaluation", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TLValuationRefurbishmentsViewModel extends CCCSharedViewModelBase implements ITLValuationRequestSectionViewModel {
    private final MutableStateFlow<TLValuationRefurbishmentsModel> _model;
    private final StateFlow<TLValuationRefurbishmentsModel> model;
    private final TLValuationRequestViewModel parent;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentsViewModel$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: TLValuationRefurbishmentsViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentsViewModel", f = "TLValuationRefurbishmentsViewModel.kt", i = {}, l = {34}, m = "onActivated", n = {}, nl = {36}, s = {}, v = 2)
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
            return TLValuationRefurbishmentsViewModel.this.onActivated(this);
        }
    }

    public TLValuationRefurbishmentsViewModel(TLValuationRefurbishmentsModel initialState, TLValuationRequestViewModel parent) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.parent = parent;
        MutableStateFlow<TLValuationRefurbishmentsModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow<TLValuationRefurbishmentsModel> getModel() {
        return this.model;
    }

    @Override // com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.ITLValuationRequestSectionViewModel
    public boolean isCompleted() {
        return this.model.getValue().isCompleted();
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
        this._model.setValue(TLValuationRefurbishmentsModel.copy$default(this.model.getValue(), null, null, null, null, validate(), false, false, null, 239, null));
        this.parent.onRefurbishmentsModelChanged$tlvaluation(this.model.getValue());
        return Unit.INSTANCE;
    }

    private final boolean validate() {
        return !this.model.getValue().getRefurbishments().isEmpty();
    }

    public final void updateReadOnly$tlvaluation(boolean isReadOnly) {
        this._model.setValue(this.model.getValue().updateReadOnly$tlvaluation(isReadOnly));
    }

    public final void onDismissed() {
        this._model.setValue(TLValuationRefurbishmentsModel.copy$default(this.model.getValue(), null, null, null, null, validate(), false, false, null, 231, null));
        this.parent.onRefurbishmentsModelChanged$tlvaluation(this.model.getValue());
    }

    public final void onRefurbishmentDetailDismissed() throws Exception {
        this._model.setValue(TLValuationRefurbishmentsModel.copy$default(this.model.getValue(), null, null, null, null, false, false, false, null, 247, null));
    }

    public final void updateRefurbishment$tlvaluation(TLValuationRefurbishmentModel value) throws Exception {
        Intrinsics.checkNotNullParameter(value, "value");
        this._model.setValue(this.model.getValue().updateRefurbishments$tlvaluation(replaceItem$tlvaluation(value.getId(), value), this.model.getValue().getSelectedRefurbishment(), this.model.getValue().isCompleted()));
    }

    public final void onRefurbishmentSelected(TLValuationRefurbishmentModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this._model.setValue(TLValuationRefurbishmentsModel.copy$default(this.model.getValue(), null, null, null, new TLValuationRefurbishmentDetailModelFactory().createInstance(this.model.getValue().getAllRefurbishments(), item, this.parent.getModel().getValue().getClaimInfo(), this.parent.getModel().getValue().getStatus() != TLValuationRequestStatus.NotSubmitted, this.model.getValue().getVehicleTypeCode()), false, false, false, null, 247, null));
    }

    public final void onAddRefurbishmentPressed() {
        this._model.setValue(TLValuationRefurbishmentsModel.copy$default(this.model.getValue(), null, null, null, new TLValuationRefurbishmentDetailModelFactory().createInstance(this.model.getValue().getAllRefurbishments(), new TLValuationRefurbishmentModel(Uuid.INSTANCE.random().toString(), true, null, null, null, null, null, null, null, null, null, null, false, 8188, null), this.parent.getModel().getValue().getClaimInfo(), this.parent.getModel().getValue().getStatus() != TLValuationRequestStatus.NotSubmitted, this.model.getValue().getVehicleTypeCode()), false, false, false, null, 247, null));
    }

    public final void addNewRefurbishment(TLValuationRefurbishmentModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this._model.setValue(this.model.getValue().updateRefurbishments$tlvaluation(replaceItem$tlvaluation(item.getId(), item), null, true));
    }

    public final void deleteItem$tlvaluation(TLValuationRefurbishmentModel refurbishment) throws Exception {
        Intrinsics.checkNotNullParameter(refurbishment, "refurbishment");
        List<TLValuationRefurbishmentModel> listReplaceItem$tlvaluation = replaceItem$tlvaluation(refurbishment.getId(), null);
        List<TLValuationRefurbishmentModel> list = listReplaceItem$tlvaluation;
        boolean z = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((TLValuationRefurbishmentModel) it.next()).isStub()) {
                    z = true;
                    break;
                }
            }
        }
        this._model.setValue(this.model.getValue().updateRefurbishments$tlvaluation(listReplaceItem$tlvaluation, null, z));
    }

    public final List<TLValuationRefurbishmentModel> replaceItem$tlvaluation(String id, TLValuationRefurbishmentModel with) {
        Intrinsics.checkNotNullParameter(id, "id");
        List<TLValuationRefurbishmentModel> mutableList = CollectionsKt.toMutableList((Collection) this.model.getValue().getAllRefurbishments());
        Iterator<TLValuationRefurbishmentModel> it = mutableList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (Intrinsics.areEqual(it.next().getId(), id)) {
                break;
            }
            i++;
        }
        if (i != -1) {
            TLValuationRefurbishmentModel tLValuationRefurbishmentModel = mutableList.get(i);
            if (with != null) {
                mutableList.set(i, tLValuationRefurbishmentModel.merge$tlvaluation(with));
                return mutableList;
            }
            Boolean bool = null;
            TotalLossRefurbEngineType totalLossRefurbEngineType = tLValuationRefurbishmentModel.getCategory() == TLValuationRefurbishmentCategory.RebuiltEngine ? TotalLossRefurbEngineType.FuelNone : null;
            TotalLossRefurbInteriorType totalLossRefurbInteriorType = tLValuationRefurbishmentModel.getCategory() == TLValuationRefurbishmentCategory.ReconditionedInterior ? TotalLossRefurbInteriorType.None : null;
            TotalLossRefurbPaintType totalLossRefurbPaintType = tLValuationRefurbishmentModel.getCategory() == TLValuationRefurbishmentCategory.NewPaint ? TotalLossRefurbPaintType.None : null;
            if (tLValuationRefurbishmentModel.getCategory() != null && TLValuationRefurbishmentCategoryKt.getPurchaseDateRefurbishmentOptions().contains(tLValuationRefurbishmentModel.getCategory())) {
                bool = false;
            }
            mutableList.set(i, new TLValuationRefurbishmentModel(tLValuationRefurbishmentModel.getId(), true, tLValuationRefurbishmentModel.getCategory(), totalLossRefurbEngineType, totalLossRefurbInteriorType, totalLossRefurbPaintType, null, null, bool, null, null, null, true, 3648, null));
        }
        return mutableList;
    }
}
