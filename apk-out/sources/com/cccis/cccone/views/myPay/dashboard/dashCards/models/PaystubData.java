package com.cccis.cccone.views.myPay.dashboard.dashCards.models;

import com.cccis.framework.core.common.system.Guid;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaystubAction.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PaystubData;", "", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PaystubData {
    public static final int $stable = 0;
    private final String id;

    /* JADX WARN: Multi-variable type inference failed */
    public PaystubData() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ PaystubData copy$default(PaystubData paystubData, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = paystubData.id;
        }
        return paystubData.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final PaystubData copy(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new PaystubData(id);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PaystubData) && Intrinsics.areEqual(this.id, ((PaystubData) other).id);
    }

    public int hashCode() {
        return this.id.hashCode();
    }

    public String toString() {
        return "PaystubData(id=" + this.id + ")";
    }

    public PaystubData(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PaystubData(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            str = Guid.newGuid();
            Intrinsics.checkNotNullExpressionValue(str, "newGuid(...)");
        }
        this(str);
    }

    public final String getId() {
        return this.id;
    }
}
