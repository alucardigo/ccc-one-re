package com.cccis.cccone.xrfmobile.core.pendo;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IPendoService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003JI\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00062\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/pendo/PendoSessionData;", "", "id", "", "accountId", "visitorData", "", "accountData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "getId", "()Ljava/lang/String;", "getAccountId", "getVisitorData", "()Ljava/util/Map;", "getAccountData", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PendoSessionData {
    private final Map<String, String> accountData;
    private final String accountId;
    private final String id;
    private final Map<String, String> visitorData;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PendoSessionData copy$default(PendoSessionData pendoSessionData, String str, String str2, Map map, Map map2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pendoSessionData.id;
        }
        if ((i & 2) != 0) {
            str2 = pendoSessionData.accountId;
        }
        if ((i & 4) != 0) {
            map = pendoSessionData.visitorData;
        }
        if ((i & 8) != 0) {
            map2 = pendoSessionData.accountData;
        }
        return pendoSessionData.copy(str, str2, map, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccountId() {
        return this.accountId;
    }

    public final Map<String, String> component3() {
        return this.visitorData;
    }

    public final Map<String, String> component4() {
        return this.accountData;
    }

    public final PendoSessionData copy(String id, String accountId, Map<String, String> visitorData, Map<String, String> accountData) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(accountId, "accountId");
        Intrinsics.checkNotNullParameter(visitorData, "visitorData");
        Intrinsics.checkNotNullParameter(accountData, "accountData");
        return new PendoSessionData(id, accountId, visitorData, accountData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendoSessionData)) {
            return false;
        }
        PendoSessionData pendoSessionData = (PendoSessionData) other;
        return Intrinsics.areEqual(this.id, pendoSessionData.id) && Intrinsics.areEqual(this.accountId, pendoSessionData.accountId) && Intrinsics.areEqual(this.visitorData, pendoSessionData.visitorData) && Intrinsics.areEqual(this.accountData, pendoSessionData.accountData);
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.accountId.hashCode()) * 31) + this.visitorData.hashCode()) * 31) + this.accountData.hashCode();
    }

    public String toString() {
        return "PendoSessionData(id=" + this.id + ", accountId=" + this.accountId + ", visitorData=" + this.visitorData + ", accountData=" + this.accountData + ")";
    }

    public PendoSessionData(String id, String accountId, Map<String, String> visitorData, Map<String, String> accountData) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(accountId, "accountId");
        Intrinsics.checkNotNullParameter(visitorData, "visitorData");
        Intrinsics.checkNotNullParameter(accountData, "accountData");
        this.id = id;
        this.accountId = accountId;
        this.visitorData = visitorData;
        this.accountData = accountData;
    }

    public final String getId() {
        return this.id;
    }

    public final String getAccountId() {
        return this.accountId;
    }

    public final Map<String, String> getVisitorData() {
        return this.visitorData;
    }

    public final Map<String, String> getAccountData() {
        return this.accountData;
    }
}
