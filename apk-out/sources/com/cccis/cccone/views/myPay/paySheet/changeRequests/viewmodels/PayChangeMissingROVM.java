package com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels;

import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchItemViewModel;
import com.google.firebase.perf.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: PayChangeMissingROVM.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u000e\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001dR\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R(\u0010\u0014\u001a\u0004\u0018\u00010\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeMissingROVM;", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestFieldVM;", "type", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestFieldType;", Constants.ENABLE_DISABLE, "", "isReadOnly", "isFocused", "isRequired", "initialRoDetails", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/RepairOrderDetails;", "<init>", "(Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestFieldType;ZZZZLcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/RepairOrderDetails;)V", "_roDetailsFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "roDetailsFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getRoDetailsFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "newValue", "roDetails", "getRoDetails", "()Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/RepairOrderDetails;", "setRoDetails", "(Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/RepairOrderDetails;)V", "clearField", "", "getSearchedRO", "vm", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchItemViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PayChangeMissingROVM extends PayChangeRequestFieldVM {
    public static final int $stable = 8;
    private final MutableStateFlow<RepairOrderDetails> _roDetailsFlow;
    private RepairOrderDetails roDetails;
    private final StateFlow<RepairOrderDetails> roDetailsFlow;

    public PayChangeMissingROVM() {
        this(null, false, false, false, false, null, 63, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayChangeMissingROVM(PayChangeRequestFieldType type, boolean z, boolean z2, boolean z3, boolean z4, RepairOrderDetails repairOrderDetails) {
        super(type, z, z2, z3, z4, null, 32, null);
        Intrinsics.checkNotNullParameter(type, "type");
        MutableStateFlow<RepairOrderDetails> MutableStateFlow = StateFlowKt.MutableStateFlow(repairOrderDetails);
        this._roDetailsFlow = MutableStateFlow;
        this.roDetailsFlow = FlowKt.asStateFlow(MutableStateFlow);
        this.roDetails = repairOrderDetails;
        if (repairOrderDetails != null) {
            String roNumber = repairOrderDetails.getRoNumber();
            setText(roNumber == null ? "" : roNumber);
        }
    }

    public /* synthetic */ PayChangeMissingROVM(PayChangeRequestFieldType payChangeRequestFieldType, boolean z, boolean z2, boolean z3, boolean z4, RepairOrderDetails repairOrderDetails, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? PayChangeRequestFieldType.MISSING_RO : payChangeRequestFieldType, (i & 2) != 0 ? true : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3, (i & 16) != 0 ? false : z4, (i & 32) != 0 ? null : repairOrderDetails);
    }

    public final StateFlow<RepairOrderDetails> getRoDetailsFlow() {
        return this.roDetailsFlow;
    }

    public final RepairOrderDetails getRoDetails() {
        return this.roDetails;
    }

    public final void setRoDetails(RepairOrderDetails repairOrderDetails) {
        String roNumber;
        this.roDetails = repairOrderDetails;
        if (repairOrderDetails == null || (roNumber = repairOrderDetails.getRoNumber()) == null) {
            roNumber = "";
        }
        setText(roNumber);
        this._roDetailsFlow.setValue(repairOrderDetails);
    }

    @Override // com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestFieldVM
    public void clearField() {
        setRoDetails(null);
    }

    public final void getSearchedRO(WorkFileSearchItemViewModel vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        setRoDetails(new RepairOrderDetails(vm.searchResult.getRepairOrderNumber(), vm.searchResult.getId(), vm.vehicleDetails));
    }
}
