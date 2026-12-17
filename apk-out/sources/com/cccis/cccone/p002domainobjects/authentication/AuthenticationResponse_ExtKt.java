package com.cccis.cccone.p002domainobjects.authentication;

import com.cccis.cccone.p002domainobjects.AuthenticationResponse;
import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCException;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthenticationResponse+Ext.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"getDefaultRepairFacility", "Lcom/cccis/cccone/domainobjects/RepairFacility;", "Lcom/cccis/cccone/domainobjects/AuthenticationResponse;", "libCCCDomainObjects"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class AuthenticationResponse_ExtKt {
    public static final RepairFacility getDefaultRepairFacility(AuthenticationResponse authenticationResponse) {
        Object next;
        Intrinsics.checkNotNullParameter(authenticationResponse, "<this>");
        List<RepairFacility> repairFacilities = authenticationResponse.repairFacilities;
        Intrinsics.checkNotNullExpressionValue(repairFacilities, "repairFacilities");
        Iterator<T> it = repairFacilities.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((RepairFacility) next).isDefault);
        RepairFacility repairFacility = (RepairFacility) next;
        if (repairFacility == null || repairFacility.id == 0) {
            Tracer.traceError(new CCCException("Default RepairFacility is null or id is 0: name: " + (repairFacility != null ? repairFacility.name : null), null, 2, null), "Invalid or missing default repair facility", new Object[0]);
        }
        List<RepairFacility> repairFacilities2 = authenticationResponse.repairFacilities;
        Intrinsics.checkNotNullExpressionValue(repairFacilities2, "repairFacilities");
        List listSortedWith = CollectionsKt.sortedWith(repairFacilities2, new Comparator() { // from class: com.cccis.cccone.domainobjects.authentication.AuthenticationResponse_ExtKt$getDefaultRepairFacility$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((RepairFacility) t).id), Integer.valueOf(((RepairFacility) t2).id));
            }
        });
        if (repairFacility != null) {
            return repairFacility;
        }
        Object objFirst = CollectionsKt.first((List<? extends Object>) listSortedWith);
        Intrinsics.checkNotNullExpressionValue(objFirst, "first(...)");
        return (RepairFacility) objFirst;
    }
}
