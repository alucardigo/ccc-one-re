package com.cccis.cccone.services.payroll;

import com.cccis.cccone.p002domainobjects.payroll.EmployeeExceptionResponse;
import com.cccis.cccone.p002domainobjects.payroll.GetClearComponentURLResponse;
import com.cccis.cccone.p002domainobjects.payroll.GetPayStubResponse;
import com.cccis.cccone.p002domainobjects.payroll.HREmployeePayrollResponse;
import com.cccis.cccone.p002domainobjects.payroll.PayStatementsResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: compiled from: HRPayrollManagementAPI.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0007J,\u0010\b\u001a\u00020\t2\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\n\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u000bJ,\u0010\f\u001a\u00020\t2\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\n\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u000bJ,\u0010\r\u001a\u00020\t2\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\n\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u000bJ,\u0010\u000e\u001a\u00020\t2\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\n\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u000bJ,\u0010\u000f\u001a\u00020\t2\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\n\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u000bJ,\u0010\u0010\u001a\u00020\t2\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\n\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u000bJ.\u0010\u0011\u001a\u00020\u00122\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\n\u001a\u00020\u00052\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u0014H§@¢\u0006\u0002\u0010\u0015J6\u0010\u0016\u001a\u00020\u00172\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\n\u001a\u00020\u00052\b\b\u0001\u0010\u0018\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0019J,\u0010\u001a\u001a\u00020\u00172\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\n\u001a\u00020\u00052\b\b\u0001\u0010\u001b\u001a\u00020\u0014H§@¢\u0006\u0002\u0010\u0015J,\u0010\u001c\u001a\u00020\u001d2\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\n\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u000b¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/payroll/HRPayrollManagementAPI;", "", "getEmployeeExceptions", "Lcom/cccis/cccone/domainobjects/payroll/EmployeeExceptionResponse;", "versionNumber", "", "repairerId", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPayHistoryURL", "Lcom/cccis/cccone/domainobjects/payroll/GetClearComponentURLResponse;", "workerId", "(IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTaxDocumentsURL", "getSsnURL", "getTaxWithholdingsURL", "getPayPreferencesURL", "getContractorSetupURL", "getPayStatements", "Lcom/cccis/cccone/domainobjects/payroll/PayStatementsResponse;", "currentPageKey", "", "(IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPaystub", "Lcom/cccis/cccone/domainobjects/payroll/GetPayStubResponse;", "payPeriod", "(IIIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getContractorPaystub", "contractorPaymentId", "getEmployeePayrollInfo", "Lcom/cccis/cccone/domainobjects/payroll/HREmployeePayrollResponse;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface HRPayrollManagementAPI {
    @GET("/api/hrmgmt/v{versionNumber}/contractors/{workerId}/pay-statements/{contractorPaymentId}")
    Object getContractorPaystub(@Path("versionNumber") int i, @Path("workerId") int i2, @Path("contractorPaymentId") String str, Continuation<? super GetPayStubResponse> continuation);

    @POST("/api/hrmgmt/v{versionNumber}/companies/{repairerId}/employee-components/{workerId}/onboard")
    Object getContractorSetupURL(@Path("versionNumber") int i, @Path("repairerId") int i2, @Path("workerId") int i3, Continuation<? super GetClearComponentURLResponse> continuation);

    @GET("/api/hrmgmt/v{versionNumber}/dashboards/{repairerId}/employee-exceptions")
    Object getEmployeeExceptions(@Path("versionNumber") int i, @Path("repairerId") int i2, Continuation<? super EmployeeExceptionResponse> continuation);

    @GET("/api/hrmgmt/v{versionNumber}/companies/{repairerId}/payrolls/{workerId}/my-pay")
    Object getEmployeePayrollInfo(@Path("versionNumber") int i, @Path("repairerId") int i2, @Path("workerId") int i3, Continuation<? super HREmployeePayrollResponse> continuation);

    @POST("/api/hrmgmt/v{versionNumber}/companies/{repairerId}/employee-components/{workerId}/paystubs")
    Object getPayHistoryURL(@Path("versionNumber") int i, @Path("repairerId") int i2, @Path("workerId") int i3, Continuation<? super GetClearComponentURLResponse> continuation);

    @POST("/api/hrmgmt/v{versionNumber}/companies/{repairerId}/employee-components/{workerId}/payment")
    Object getPayPreferencesURL(@Path("versionNumber") int i, @Path("repairerId") int i2, @Path("workerId") int i3, Continuation<? super GetClearComponentURLResponse> continuation);

    @GET("/api/hrmgmt/v{versionNumber}/contractors/{workerId}/pay-statements")
    Object getPayStatements(@Path("versionNumber") int i, @Path("workerId") int i2, @Query("currentPage") String str, Continuation<? super PayStatementsResponse> continuation);

    @GET("/api/hrmgmt/v{versionNumber}/companies/{repairerId}/payrolls/{payPeriod}/employees/{workerId}/paystub")
    Object getPaystub(@Path("versionNumber") int i, @Path("repairerId") int i2, @Path("workerId") int i3, @Path("payPeriod") int i4, Continuation<? super GetPayStubResponse> continuation);

    @POST("/api/hrmgmt/v{versionNumber}/companies/{repairerId}/employee-components/{workerId}/ssn")
    Object getSsnURL(@Path("versionNumber") int i, @Path("repairerId") int i2, @Path("workerId") int i3, Continuation<? super GetClearComponentURLResponse> continuation);

    @POST("/api/hrmgmt/v{versionNumber}/companies/{repairerId}/employee-components/{workerId}/tax-documents")
    Object getTaxDocumentsURL(@Path("versionNumber") int i, @Path("repairerId") int i2, @Path("workerId") int i3, Continuation<? super GetClearComponentURLResponse> continuation);

    @POST("/api/hrmgmt/v{versionNumber}/companies/{repairerId}/employee-components/{workerId}/withholdings")
    Object getTaxWithholdingsURL(@Path("versionNumber") int i, @Path("repairerId") int i2, @Path("workerId") int i3, Continuation<? super GetClearComponentURLResponse> continuation);

    /* JADX INFO: compiled from: HRPayrollManagementAPI.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object getEmployeeExceptions$default(HRPayrollManagementAPI hRPayrollManagementAPI, int i, int i2, Continuation continuation, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEmployeeExceptions");
        }
        if ((i3 & 1) != 0) {
            i = 1;
        }
        return hRPayrollManagementAPI.getEmployeeExceptions(i, i2, continuation);
    }

    static /* synthetic */ Object getPayHistoryURL$default(HRPayrollManagementAPI hRPayrollManagementAPI, int i, int i2, int i3, Continuation continuation, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPayHistoryURL");
        }
        if ((i4 & 1) != 0) {
            i = 1;
        }
        return hRPayrollManagementAPI.getPayHistoryURL(i, i2, i3, continuation);
    }

    static /* synthetic */ Object getTaxDocumentsURL$default(HRPayrollManagementAPI hRPayrollManagementAPI, int i, int i2, int i3, Continuation continuation, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTaxDocumentsURL");
        }
        if ((i4 & 1) != 0) {
            i = 1;
        }
        return hRPayrollManagementAPI.getTaxDocumentsURL(i, i2, i3, continuation);
    }

    static /* synthetic */ Object getSsnURL$default(HRPayrollManagementAPI hRPayrollManagementAPI, int i, int i2, int i3, Continuation continuation, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSsnURL");
        }
        if ((i4 & 1) != 0) {
            i = 1;
        }
        return hRPayrollManagementAPI.getSsnURL(i, i2, i3, continuation);
    }

    static /* synthetic */ Object getTaxWithholdingsURL$default(HRPayrollManagementAPI hRPayrollManagementAPI, int i, int i2, int i3, Continuation continuation, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTaxWithholdingsURL");
        }
        if ((i4 & 1) != 0) {
            i = 1;
        }
        return hRPayrollManagementAPI.getTaxWithholdingsURL(i, i2, i3, continuation);
    }

    static /* synthetic */ Object getPayPreferencesURL$default(HRPayrollManagementAPI hRPayrollManagementAPI, int i, int i2, int i3, Continuation continuation, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPayPreferencesURL");
        }
        if ((i4 & 1) != 0) {
            i = 1;
        }
        return hRPayrollManagementAPI.getPayPreferencesURL(i, i2, i3, continuation);
    }

    static /* synthetic */ Object getContractorSetupURL$default(HRPayrollManagementAPI hRPayrollManagementAPI, int i, int i2, int i3, Continuation continuation, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContractorSetupURL");
        }
        if ((i4 & 1) != 0) {
            i = 1;
        }
        return hRPayrollManagementAPI.getContractorSetupURL(i, i2, i3, continuation);
    }

    static /* synthetic */ Object getPayStatements$default(HRPayrollManagementAPI hRPayrollManagementAPI, int i, int i2, String str, Continuation continuation, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPayStatements");
        }
        if ((i3 & 1) != 0) {
            i = 1;
        }
        return hRPayrollManagementAPI.getPayStatements(i, i2, str, continuation);
    }

    static /* synthetic */ Object getPaystub$default(HRPayrollManagementAPI hRPayrollManagementAPI, int i, int i2, int i3, int i4, Continuation continuation, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPaystub");
        }
        if ((i5 & 1) != 0) {
            i = 1;
        }
        return hRPayrollManagementAPI.getPaystub(i, i2, i3, i4, continuation);
    }

    static /* synthetic */ Object getContractorPaystub$default(HRPayrollManagementAPI hRPayrollManagementAPI, int i, int i2, String str, Continuation continuation, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContractorPaystub");
        }
        if ((i3 & 1) != 0) {
            i = 1;
        }
        return hRPayrollManagementAPI.getContractorPaystub(i, i2, str, continuation);
    }

    static /* synthetic */ Object getEmployeePayrollInfo$default(HRPayrollManagementAPI hRPayrollManagementAPI, int i, int i2, int i3, Continuation continuation, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEmployeePayrollInfo");
        }
        if ((i4 & 1) != 0) {
            i = 1;
        }
        return hRPayrollManagementAPI.getEmployeePayrollInfo(i, i2, i3, continuation);
    }
}
