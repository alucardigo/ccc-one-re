package com.cccis.cccone.p002domainobjects.worker;

import com.cccis.framework.core.common.exceptions.CCCException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EmergencyContactRelationshipType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toEmergencyContactRelationshipType", "Lcom/cccis/cccone/domainobjects/worker/EmergencyContactRelationshipType;", "", "libCCCDomainObjects"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class EmergencyContactRelationshipTypeKt {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final EmergencyContactRelationshipType toEmergencyContactRelationshipType(String str) throws CCCException {
        Intrinsics.checkNotNullParameter(str, "<this>");
        switch (str.hashCode()) {
            case -1811890507:
                if (str.equals("Spouse")) {
                    return EmergencyContactRelationshipType.Spouse;
                }
                break;
            case -489791764:
                if (str.equals("Relative")) {
                    return EmergencyContactRelationshipType.Relative;
                }
                break;
            case 76517104:
                if (str.equals("Other")) {
                    return EmergencyContactRelationshipType.Other;
                }
                break;
            case 2112550590:
                if (str.equals("Friend")) {
                    return EmergencyContactRelationshipType.Friend;
                }
                break;
        }
        throw new CCCException("Can not find matching EmergencyContactRelationshipType", null, 2, null);
    }
}
