package com.cccis.cccone.services.payroll;

import com.cccis.cccone.p002domainobjects.payroll.EmployeeOnboardStatus;
import com.cccis.cccone.p002domainobjects.payroll.HREmployeePayrollResponse;
import com.cccis.cccone.p002domainobjects.payroll.PayStatementsResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IHRPayrollManagementService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0007J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u000bJ\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0007J\u001e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0007J\u001e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0007J\u001e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0007J\u001e\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0007J(\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0016J\u001e\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0007J \u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\rH¦@¢\u0006\u0002\u0010\u001bJ(\u0010\u001c\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u001f¨\u0006 À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/payroll/IHRPayrollManagementService;", "", "getEmployeePayrollInfo", "Lcom/cccis/cccone/domainobjects/payroll/HREmployeePayrollResponse;", "employeeId", "", "repairerId", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEmployeeExceptions", "", "Lcom/cccis/cccone/domainobjects/payroll/EmployeeOnboardStatus;", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPayHistoryURL", "", "workerId", "getTaxDocumentsURL", "getSsnURL", "getTaxWithholdingsURL", "getPayPreferencesURL", "getPaystub", "", "payPeriodId", "(IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getContractorSetupURL", "getPayStatements", "Lcom/cccis/cccone/domainobjects/payroll/PayStatementsResponse;", "currentPageKey", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getContractorPaystub", "contractorPaymentId", "payStatus", "(ILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IHRPayrollManagementService {
    Object getContractorPaystub(int i, String str, String str2, Continuation<? super byte[]> continuation);

    Object getContractorSetupURL(int i, int i2, Continuation<? super String> continuation);

    Object getEmployeeExceptions(int i, Continuation<? super List<EmployeeOnboardStatus>> continuation);

    Object getEmployeePayrollInfo(int i, int i2, Continuation<? super HREmployeePayrollResponse> continuation);

    Object getPayHistoryURL(int i, int i2, Continuation<? super String> continuation);

    Object getPayPreferencesURL(int i, int i2, Continuation<? super String> continuation);

    Object getPayStatements(int i, String str, Continuation<? super PayStatementsResponse> continuation);

    Object getPaystub(int i, int i2, int i3, Continuation<? super byte[]> continuation);

    Object getSsnURL(int i, int i2, Continuation<? super String> continuation);

    Object getTaxDocumentsURL(int i, int i2, Continuation<? super String> continuation);

    Object getTaxWithholdingsURL(int i, int i2, Continuation<? super String> continuation);
}
