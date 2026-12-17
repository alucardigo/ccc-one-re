package com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels;

import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerItem;
import com.google.firebase.perf.util.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: PayChangeRequestDropDownFieldVM.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001BU\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u001d\u001a\u00020\u001eH\u0016R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R(\u0010\u0018\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestDropDownFieldVM;", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestFieldVM;", "type", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestFieldType;", Constants.ENABLE_DISABLE, "", "isReadOnly", "isFocused", "isRequired", "pickerItems", "", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerItem;", "initialSelectedItem", "<init>", "(Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestFieldType;ZZZZLjava/util/List;Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerItem;)V", "getPickerItems", "()Ljava/util/List;", "_selectedItemFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "selectedItemFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getSelectedItemFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "newValue", "selectedItem", "getSelectedItem", "()Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerItem;", "setSelectedItem", "(Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerItem;)V", "clearField", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class PayChangeRequestDropDownFieldVM extends PayChangeRequestFieldVM {
    public static final int $stable = 8;
    private final MutableStateFlow<BottomSheetPickerItem> _selectedItemFlow;
    private final List<BottomSheetPickerItem> pickerItems;
    private BottomSheetPickerItem selectedItem;

    public PayChangeRequestDropDownFieldVM() {
        this(null, false, false, false, false, null, null, 127, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayChangeRequestDropDownFieldVM(PayChangeRequestFieldType type, boolean z, boolean z2, boolean z3, boolean z4, List<BottomSheetPickerItem> pickerItems, BottomSheetPickerItem bottomSheetPickerItem) {
        super(type, z, z2, z3, z4, null, 32, null);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(pickerItems, "pickerItems");
        this.pickerItems = pickerItems;
        this._selectedItemFlow = StateFlowKt.MutableStateFlow(bottomSheetPickerItem);
        this.selectedItem = bottomSheetPickerItem;
        if (bottomSheetPickerItem != null) {
            setText(bottomSheetPickerItem.getDisplay());
        }
    }

    public /* synthetic */ PayChangeRequestDropDownFieldVM(PayChangeRequestFieldType payChangeRequestFieldType, boolean z, boolean z2, boolean z3, boolean z4, ArrayList arrayList, BottomSheetPickerItem bottomSheetPickerItem, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? PayChangeRequestFieldType.REQUEST_TYPE : payChangeRequestFieldType, (i & 2) != 0 ? true : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3, (i & 16) != 0 ? true : z4, (i & 32) != 0 ? new ArrayList() : arrayList, (i & 64) != 0 ? null : bottomSheetPickerItem);
    }

    public final List<BottomSheetPickerItem> getPickerItems() {
        return this.pickerItems;
    }

    public final StateFlow<BottomSheetPickerItem> getSelectedItemFlow() {
        return this._selectedItemFlow;
    }

    public final BottomSheetPickerItem getSelectedItem() {
        return this.selectedItem;
    }

    public final void setSelectedItem(BottomSheetPickerItem bottomSheetPickerItem) {
        this.selectedItem = bottomSheetPickerItem;
        if (bottomSheetPickerItem != null) {
            setText(bottomSheetPickerItem.getDisplay());
        }
        this._selectedItemFlow.setValue(bottomSheetPickerItem);
    }

    @Override // com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestFieldVM
    public void clearField() {
        setSelectedItem(null);
    }
}
