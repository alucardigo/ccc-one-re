package com.cccis.cccone.views.myPay.util;

import com.cccis.cccone.p002domainobjects.payroll.EmployeeOnboardStatus;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MyPayUtil.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/views/myPay/util/MyPayUtil;", "", "<init>", "()V", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyPayUtil {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MyPayUtil.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/views/myPay/util/MyPayUtil$Companion;", "", "<init>", "()V", "exceptionExists", "", "type", "", "workerId", "", "exceptions", "", "Lcom/cccis/cccone/domainobjects/payroll/EmployeeOnboardStatus;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:15:0x003b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:17:0x003d A[RETURN] */
        public final boolean exceptionExists(String type, int workerId, List<EmployeeOnboardStatus> exceptions) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(exceptions, "exceptions");
            for (Object obj : exceptions) {
                EmployeeOnboardStatus employeeOnboardStatus = (EmployeeOnboardStatus) obj;
                Integer workerId2 = employeeOnboardStatus.getWorkerId();
                if ((workerId2 != null ? workerId2.intValue() : 0) == workerId && Intrinsics.areEqual(employeeOnboardStatus.getExceptionType(), type)) {
                    if (obj != null) {
                        return true;
                    }
                    return false;
                }
            }
            obj = null;
            if (obj != null) {
                return true;
            }
            return false;
        }
    }
}
