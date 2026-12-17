package com.cccis.cccone.services.payroll;

import com.cccis.framework.core.common.serialization.JsonSerializer;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: HRPayrollErrorFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\u0007\u001a\u0004\u0018\u00010\b2\n\u0010\t\u001a\u00060\nj\u0002`\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/services/payroll/HRPayrollErrorFactory;", "", "repairerId", "", "employeeId", "<init>", "(II)V", "createInstance", "Lcom/cccis/cccone/services/payroll/PayrollManagementServiceError;", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Ljava/lang/Exception;", "Lkotlin/Exception;", "errorBody", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HRPayrollErrorFactory {
    public static final int $stable = 0;
    private final int employeeId;
    private final int repairerId;

    public HRPayrollErrorFactory(int i, int i2) {
        this.repairerId = i;
        this.employeeId = i2;
    }

    public static /* synthetic */ PayrollManagementServiceError createInstance$default(HRPayrollErrorFactory hRPayrollErrorFactory, Exception exc, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return hRPayrollErrorFactory.createInstance(exc, str);
    }

    public final PayrollManagementServiceError createInstance(Exception error, String errorBody) {
        String detail;
        Intrinsics.checkNotNullParameter(error, "error");
        HRPayrollErrorResponse hRPayrollErrorResponse = (HRPayrollErrorResponse) (errorBody != null ? new JsonSerializer().deserialize(errorBody, HRPayrollErrorResponse.class) : null);
        if (hRPayrollErrorResponse != null && (detail = hRPayrollErrorResponse.getDetail()) != null) {
            if (StringsKt.contains$default((CharSequence) detail, (CharSequence) ("Employee " + this.employeeId + " does not exist in Repairer " + this.repairerId), false, 2, (Object) null)) {
                return new PayrollManagementServiceError.MissingEmployeeProfileInfoError(error, "There was a problem accessing your information. Please verify your address and personal information in My Account settings.");
            }
        }
        return null;
    }
}
