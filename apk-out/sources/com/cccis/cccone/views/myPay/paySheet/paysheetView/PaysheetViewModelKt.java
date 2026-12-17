package com.cccis.cccone.views.myPay.paySheet.paysheetView;

import com.cccis.cccone.p002domainobjects.payroll.payChange.PayRequest;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaysheetViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0001\u001a\u0010\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0005¨\u0006\u0006"}, d2 = {"toDtoList", "", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PayRequestDto;", "Lcom/cccis/cccone/domainobjects/payroll/payChange/PayRequest;", "toPayRequestList", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetPayRequestsDto;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PaysheetViewModelKt {
    public static final List<PayRequestDto> toDtoList(List<PayRequest> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<PayRequest> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (PayRequest payRequest : list2) {
            arrayList.add(new PayRequestDto(payRequest.getPayRequestId(), payRequest.getPayRequestType(), payRequest.getPayRequestStatus(), payRequest.getRepairOrderId(), payRequest.getLaborAccountId(), payRequest.getRepairOrderNumber(), payRequest.getLaborAccountName()));
        }
        return arrayList;
    }

    public static final List<PayRequest> toPayRequestList(PaysheetPayRequestsDto paysheetPayRequestsDto) {
        Intrinsics.checkNotNullParameter(paysheetPayRequestsDto, "<this>");
        List<PayRequestDto> payRequests = paysheetPayRequestsDto.getPayRequests();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(payRequests, 10));
        for (PayRequestDto payRequestDto : payRequests) {
            arrayList.add(new PayRequest(payRequestDto.getPayRequestId(), payRequestDto.getPayRequestType(), payRequestDto.getPayRequestStatus(), payRequestDto.getRepairOrderId(), payRequestDto.getLaborAccountId(), payRequestDto.getRepairOrderNumber(), payRequestDto.getLaborAccountName()));
        }
        return arrayList;
    }
}
