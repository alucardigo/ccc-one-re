package com.cccis.cccone.services.payroll;

import com.cccis.cccone.p002domainobjects.payroll.GetMyPayResponse;
import com.cccis.cccone.p002domainobjects.payroll.GetPaysheetByIdResponse;
import com.cccis.cccone.p002domainobjects.payroll.PayHistoryByROResult;
import com.cccis.cccone.p002domainobjects.payroll.payChange.CreateLaborPayRequest;
import com.cccis.cccone.p002domainobjects.payroll.payChange.CreateOtherPayRequest;
import com.cccis.cccone.p002domainobjects.payroll.payChange.GetLaborPayRequestHistoryResponse;
import com.cccis.cccone.p002domainobjects.payroll.payChange.GetOtherPayRequestHistoryResponse;
import com.cccis.cccone.p002domainobjects.payroll.payChange.PayRequest;
import com.cccis.cccone.p002domainobjects.payroll.timecard.GetTimecardSessionByIdResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ICorePayrollManagementService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0007J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH¦@¢\u0006\u0002\u0010\fJ\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH¦@¢\u0006\u0002\u0010\fJ\u001e\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0013J\u001e\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0016J$\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\nH¦@¢\u0006\u0002\u0010\fJ<\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00182\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u001eJ>\u0010\u001f\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H¦@¢\u0006\u0002\u0010&J.\u0010'\u001a\u00020(2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010)¨\u0006*À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/payroll/ICorePayrollManagementService;", "", "getEmployeePayrollInfo", "Lcom/cccis/cccone/domainobjects/payroll/GetMyPayResponse;", "workerId", "", "userId", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPaysheet", "Lcom/cccis/cccone/domainobjects/payroll/GetPaysheetByIdResponse;", "", "paysheetId", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTimecard", "Lcom/cccis/cccone/domainobjects/payroll/timecard/GetTimecardSessionByIdResponse;", "timecardSessionId", "postLaborPayRequest", "request", "Lcom/cccis/cccone/domainobjects/payroll/payChange/CreateLaborPayRequest;", "(Lcom/cccis/cccone/domainobjects/payroll/payChange/CreateLaborPayRequest;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postOtherPayRequest", "Lcom/cccis/cccone/domainobjects/payroll/payChange/CreateOtherPayRequest;", "(Lcom/cccis/cccone/domainobjects/payroll/payChange/CreateOtherPayRequest;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPayRequests", "", "Lcom/cccis/cccone/domainobjects/payroll/payChange/PayRequest;", "getPaysheetPayHistory", "Lcom/cccis/cccone/domainobjects/payroll/PayHistoryByROResult;", "repairOrderId", "laborAccountId", "(JJIJILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOtherPayRequestHistory", "Lcom/cccis/cccone/domainobjects/payroll/payChange/GetOtherPayRequestHistoryResponse;", "otherPayRequestId", "payRequestType", "", "hasHRPay", "", "(IIJJLjava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLaborPayRequestHistory", "Lcom/cccis/cccone/domainobjects/payroll/payChange/GetLaborPayRequestHistoryResponse;", "(IIJILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ICorePayrollManagementService {
    Object getEmployeePayrollInfo(int i, int i2, Continuation<? super GetMyPayResponse> continuation);

    Object getLaborPayRequestHistory(int i, int i2, long j, int i3, Continuation<? super GetLaborPayRequestHistoryResponse> continuation);

    Object getOtherPayRequestHistory(int i, int i2, long j, long j2, String str, boolean z, Continuation<? super GetOtherPayRequestHistoryResponse> continuation);

    Object getPayRequests(long j, long j2, Continuation<? super List<PayRequest>> continuation);

    Object getPaysheet(long j, long j2, Continuation<? super GetPaysheetByIdResponse> continuation);

    Object getPaysheetPayHistory(long j, long j2, int i, long j3, int i2, Continuation<? super List<PayHistoryByROResult>> continuation);

    Object getTimecard(long j, long j2, Continuation<? super GetTimecardSessionByIdResponse> continuation);

    Object postLaborPayRequest(CreateLaborPayRequest createLaborPayRequest, int i, Continuation<? super Long> continuation);

    Object postOtherPayRequest(CreateOtherPayRequest createOtherPayRequest, int i, Continuation<? super Long> continuation);
}
