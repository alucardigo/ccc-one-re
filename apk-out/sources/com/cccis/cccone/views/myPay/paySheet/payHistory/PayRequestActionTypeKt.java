package com.cccis.cccone.views.myPay.paySheet.payHistory;

import com.cccis.cccone.app.p000enum.EnumUnsupportedException;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayRequestActionType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toPayRequestActionType", "Lcom/cccis/cccone/views/myPay/paySheet/payHistory/PayRequestActionType;", "", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PayRequestActionTypeKt {
    public static final PayRequestActionType toPayRequestActionType(String str) throws EnumUnsupportedException {
        PayRequestActionType next;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Iterator<PayRequestActionType> it = PayRequestActionType.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(next.name(), str));
        PayRequestActionType payRequestActionType = next;
        if (payRequestActionType != null) {
            return payRequestActionType;
        }
        throw new EnumUnsupportedException("PayRequestActionType", str);
    }
}
