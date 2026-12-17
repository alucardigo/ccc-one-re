package org.hildan.krossbow.utils;

import com.cccis.framework.core.common.system.Guid;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Utils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0000¨\u0006\u0002"}, d2 = {"generateUuid", "", "FrameworkStompClient"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class UtilsKt {
    public static final String generateUuid() {
        String strNewGuid = Guid.newGuid();
        Intrinsics.checkNotNullExpressionValue(strNewGuid, "newGuid(...)");
        return strNewGuid;
    }
}
