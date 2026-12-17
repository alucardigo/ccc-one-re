package com.cccis.cccone.services.payroll;

import com.cccis.framework.core.common.exceptions.CCCException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HRPayrollManagementService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u000f\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016B!\b\u0004\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0001\u000f\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%¨\u0006&"}, d2 = {"Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError;", "Lcom/cccis/framework/core/common/exceptions/CCCException;", "cause", "", "message", "", "<init>", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "EmployeePayrollError", "EmployeeExceptionsError", "ClearComponentURLError", "GetPaystubError", "MissingEmployeeProfileInfoError", "GetPaysheetError", "GetPayHistoryError", "GetTimecardError", "GetPayRequestsError", "CreateLaborPayRequestError", "CreateOtherPayRequestError", "GetOtherPayRequestHistoryError", "GetLaborPayRequestHistoryError", "GetPayStatementsError", "GetContractorPaystubError", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$ClearComponentURLError;", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$CreateLaborPayRequestError;", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$CreateOtherPayRequestError;", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$EmployeeExceptionsError;", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$EmployeePayrollError;", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$GetContractorPaystubError;", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$GetLaborPayRequestHistoryError;", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$GetOtherPayRequestHistoryError;", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$GetPayHistoryError;", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$GetPayRequestsError;", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$GetPayStatementsError;", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$GetPaysheetError;", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$GetPaystubError;", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$GetTimecardError;", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$MissingEmployeeProfileInfoError;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PayrollManagementServiceError extends CCCException {
    public static final int $stable = 8;

    public /* synthetic */ PayrollManagementServiceError(Throwable th, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(th, str);
    }

    private PayrollManagementServiceError(Throwable th, String str) {
        super(str, th);
    }

    public /* synthetic */ PayrollManagementServiceError(Throwable th, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : th, (i & 2) != 0 ? null : str, null);
    }

    /* JADX INFO: compiled from: HRPayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$EmployeePayrollError;", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError;", "cause", "", "message", "", "<init>", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class EmployeePayrollError extends PayrollManagementServiceError {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmployeePayrollError(Throwable cause, String str) {
            super(cause, str, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }

        public /* synthetic */ EmployeePayrollError(Throwable th, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(th, (i & 2) != 0 ? null : str);
        }
    }

    /* JADX INFO: compiled from: HRPayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$EmployeeExceptionsError;", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError;", "cause", "", "message", "", "<init>", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class EmployeeExceptionsError extends PayrollManagementServiceError {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmployeeExceptionsError(Throwable cause, String str) {
            super(cause, str, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }

        public /* synthetic */ EmployeeExceptionsError(Throwable th, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(th, (i & 2) != 0 ? null : str);
        }
    }

    /* JADX INFO: compiled from: HRPayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$ClearComponentURLError;", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError;", "cause", "", "message", "", "<init>", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ClearComponentURLError extends PayrollManagementServiceError {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ClearComponentURLError(Throwable cause, String str) {
            super(cause, str, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }

        public /* synthetic */ ClearComponentURLError(Throwable th, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(th, (i & 2) != 0 ? null : str);
        }
    }

    /* JADX INFO: compiled from: HRPayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$GetPaystubError;", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError;", "cause", "", "message", "", "<init>", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GetPaystubError extends PayrollManagementServiceError {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetPaystubError(Throwable cause, String str) {
            super(cause, str, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }

        public /* synthetic */ GetPaystubError(Throwable th, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(th, (i & 2) != 0 ? null : str);
        }
    }

    /* JADX INFO: compiled from: HRPayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$MissingEmployeeProfileInfoError;", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError;", "cause", "", "message", "", "<init>", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class MissingEmployeeProfileInfoError extends PayrollManagementServiceError {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MissingEmployeeProfileInfoError(Throwable cause, String str) {
            super(cause, str, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }

        public /* synthetic */ MissingEmployeeProfileInfoError(Throwable th, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(th, (i & 2) != 0 ? null : str);
        }
    }

    /* JADX INFO: compiled from: HRPayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$GetPaysheetError;", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError;", "cause", "", "message", "", "<init>", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GetPaysheetError extends PayrollManagementServiceError {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetPaysheetError(Throwable cause, String str) {
            super(cause, str, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }

        public /* synthetic */ GetPaysheetError(Throwable th, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(th, (i & 2) != 0 ? null : str);
        }
    }

    /* JADX INFO: compiled from: HRPayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$GetPayHistoryError;", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError;", "cause", "", "message", "", "<init>", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GetPayHistoryError extends PayrollManagementServiceError {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public GetPayHistoryError() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public GetPayHistoryError(Throwable th, String str) {
            super(th, str, null);
        }

        public /* synthetic */ GetPayHistoryError(Throwable th, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : th, (i & 2) != 0 ? null : str);
        }
    }

    /* JADX INFO: compiled from: HRPayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$GetTimecardError;", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError;", "cause", "", "message", "", "<init>", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GetTimecardError extends PayrollManagementServiceError {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetTimecardError(Throwable cause, String str) {
            super(cause, str, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }

        public /* synthetic */ GetTimecardError(Throwable th, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(th, (i & 2) != 0 ? null : str);
        }
    }

    /* JADX INFO: compiled from: HRPayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$GetPayRequestsError;", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError;", "cause", "", "message", "", "<init>", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GetPayRequestsError extends PayrollManagementServiceError {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetPayRequestsError(Throwable cause, String str) {
            super(cause, str, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }

        public /* synthetic */ GetPayRequestsError(Throwable th, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(th, (i & 2) != 0 ? null : str);
        }
    }

    /* JADX INFO: compiled from: HRPayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$CreateLaborPayRequestError;", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError;", "cause", "", "message", "", "<init>", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CreateLaborPayRequestError extends PayrollManagementServiceError {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CreateLaborPayRequestError(Throwable cause, String str) {
            super(cause, str, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }

        public /* synthetic */ CreateLaborPayRequestError(Throwable th, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(th, (i & 2) != 0 ? null : str);
        }
    }

    /* JADX INFO: compiled from: HRPayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$CreateOtherPayRequestError;", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError;", "cause", "", "message", "", "<init>", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CreateOtherPayRequestError extends PayrollManagementServiceError {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CreateOtherPayRequestError(Throwable cause, String str) {
            super(cause, str, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }

        public /* synthetic */ CreateOtherPayRequestError(Throwable th, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(th, (i & 2) != 0 ? null : str);
        }
    }

    /* JADX INFO: compiled from: HRPayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$GetOtherPayRequestHistoryError;", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError;", "cause", "", "message", "", "<init>", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GetOtherPayRequestHistoryError extends PayrollManagementServiceError {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetOtherPayRequestHistoryError(Throwable cause, String str) {
            super(cause, str, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }

        public /* synthetic */ GetOtherPayRequestHistoryError(Throwable th, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(th, (i & 2) != 0 ? null : str);
        }
    }

    /* JADX INFO: compiled from: HRPayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$GetLaborPayRequestHistoryError;", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError;", "cause", "", "message", "", "<init>", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GetLaborPayRequestHistoryError extends PayrollManagementServiceError {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetLaborPayRequestHistoryError(Throwable cause, String str) {
            super(cause, str, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }

        public /* synthetic */ GetLaborPayRequestHistoryError(Throwable th, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(th, (i & 2) != 0 ? null : str);
        }
    }

    /* JADX INFO: compiled from: HRPayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$GetPayStatementsError;", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError;", "cause", "", "message", "", "<init>", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GetPayStatementsError extends PayrollManagementServiceError {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetPayStatementsError(Throwable cause, String str) {
            super(cause, str, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }

        public /* synthetic */ GetPayStatementsError(Throwable th, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(th, (i & 2) != 0 ? null : str);
        }
    }

    /* JADX INFO: compiled from: HRPayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError$GetContractorPaystubError;", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError;", "cause", "", "message", "", "<init>", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GetContractorPaystubError extends PayrollManagementServiceError {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetContractorPaystubError(Throwable cause, String str) {
            super(cause, str, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }

        public /* synthetic */ GetContractorPaystubError(Throwable th, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(th, (i & 2) != 0 ? null : str);
        }
    }
}
