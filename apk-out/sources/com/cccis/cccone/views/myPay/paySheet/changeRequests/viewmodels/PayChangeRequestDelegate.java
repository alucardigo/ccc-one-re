package com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels;

import com.cccis.cccone.p002domainobjects.payroll.LaborAccount;
import com.cccis.cccone.p002domainobjects.payroll.payChange.PayRequest;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.flatRate.PaysheetFlatRateRowViewModel;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerItem;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: PayChangeRequestViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0001\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J0\u0010\r\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0001\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016H&¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestDelegate;", "", "onRequestTypeClicked", "", FirebaseAnalytics.Param.ITEMS, "", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerItem;", LinkHeader.Parameters.Title, "", "value", "", "fieldType", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestFieldType;", "onLaborTypeClicked", "getLaborAssignment", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/flatRate/PaysheetFlatRateRowViewModel;", "roId", "", "laborAccount", "Lcom/cccis/cccone/domainobjects/payroll/LaborAccount;", "onNewPayRequestAdded", "newPayRequest", "Lcom/cccis/cccone/domainobjects/payroll/payChange/PayRequest;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PayChangeRequestDelegate {
    PaysheetFlatRateRowViewModel getLaborAssignment(long roId, LaborAccount laborAccount);

    void onLaborTypeClicked(List<BottomSheetPickerItem> items, int title, String value, PayChangeRequestFieldType fieldType);

    void onNewPayRequestAdded(PayRequest newPayRequest);

    void onRequestTypeClicked(List<BottomSheetPickerItem> items, int title, String value, PayChangeRequestFieldType fieldType);
}
