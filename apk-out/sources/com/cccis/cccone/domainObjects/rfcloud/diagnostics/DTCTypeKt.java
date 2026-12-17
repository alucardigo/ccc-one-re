package com.cccis.cccone.domainObjects.rfcloud.diagnostics;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DTCType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toDTCType", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DTCType;", "", "domainObjects"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DTCTypeKt {
    public static final DTCType toDTCType(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return DTCType.INSTANCE.tryParse(str);
    }
}
