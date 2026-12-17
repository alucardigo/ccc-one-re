package com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels;

import com.cccis.cccone.p002domainobjects.payroll.LaborAccount;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerItem;
import com.google.firebase.perf.util.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayChangeRequestLaborTypeViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestLaborTypeViewModel;", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestDropDownFieldVM;", "type", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestFieldType;", Constants.ENABLE_DISABLE, "", "isReadOnly", "isFocused", "isRequired", "laborAccounts", "", "Lcom/cccis/cccone/domainobjects/payroll/LaborAccount;", "existingAccount", "<init>", "(Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestFieldType;ZZZZLjava/util/List;Lcom/cccis/cccone/domainobjects/payroll/LaborAccount;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PayChangeRequestLaborTypeViewModel extends PayChangeRequestDropDownFieldVM {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayChangeRequestLaborTypeViewModel(PayChangeRequestFieldType type, boolean z, boolean z2, boolean z3, boolean z4, List<LaborAccount> laborAccounts, LaborAccount laborAccount) {
        super(type, z, z2, z3, z4, null, null, 96, null);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(laborAccounts, "laborAccounts");
        if (laborAccount != null) {
            setSelectedItem(new BottomSheetPickerItem(laborAccount.getId(), laborAccount.getName(), laborAccount));
        }
        List<LaborAccount> list = laborAccounts;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (LaborAccount laborAccount2 : list) {
            arrayList.add(new BottomSheetPickerItem(laborAccount2.getId(), laborAccount2.getName(), laborAccount2));
        }
        getPickerItems().clear();
        getPickerItems().addAll(arrayList);
    }

    public /* synthetic */ PayChangeRequestLaborTypeViewModel(PayChangeRequestFieldType payChangeRequestFieldType, boolean z, boolean z2, boolean z3, boolean z4, List list, LaborAccount laborAccount, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? PayChangeRequestFieldType.LABOR_TYPE : payChangeRequestFieldType, (i & 2) != 0 ? true : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3, (i & 16) != 0 ? false : z4, list, (i & 64) != 0 ? null : laborAccount);
    }
}
