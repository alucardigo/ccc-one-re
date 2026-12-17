package com.cccis.cccone.p002domainobjects.jumpstart;

import kotlin.Metadata;

/* JADX INFO: compiled from: PartSubGroupKey.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\n\n\u0002\b\r\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/PartSubGroupKey;", "", "key", "", "subGroupID", "", "groupID", "subGroupOrder", "groupOrder", "<init>", "(Ljava/lang/String;SSSS)V", "getKey", "()Ljava/lang/String;", "getSubGroupID", "()S", "getGroupID", "getSubGroupOrder", "getGroupOrder", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PartSubGroupKey {
    private final short groupID;
    private final short groupOrder;
    private final String key;
    private final short subGroupID;
    private final short subGroupOrder;

    public PartSubGroupKey(String str, short s, short s2, short s3, short s4) {
        this.key = str;
        this.subGroupID = s;
        this.groupID = s2;
        this.subGroupOrder = s3;
        this.groupOrder = s4;
    }

    public final String getKey() {
        return this.key;
    }

    public final short getSubGroupID() {
        return this.subGroupID;
    }

    public final short getGroupID() {
        return this.groupID;
    }

    public final short getSubGroupOrder() {
        return this.subGroupOrder;
    }

    public final short getGroupOrder() {
        return this.groupOrder;
    }
}
