package com.cccis.cccone.p002domainobjects.jumpstart;

import kotlin.Metadata;

/* JADX INFO: compiled from: GraphicData.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u001b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014¨\u0006\""}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/GraphicData;", "", "id", "", "artId", "artImageUrl", "groupId", "", "groupOrder", "subGroupId", "subGroupOrder", "groupDescription", "groupDescription1", "groupDescription2", "subGroupDescription", "subGroupDescription1", "subGroupDescription2", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;SSSSLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getArtId", "getArtImageUrl", "getGroupId", "()S", "getGroupOrder", "getSubGroupId", "getSubGroupOrder", "getGroupDescription", "getGroupDescription1", "getGroupDescription2", "getSubGroupDescription", "getSubGroupDescription1", "getSubGroupDescription2", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GraphicData {
    private final String artId;
    private final String artImageUrl;
    private final String groupDescription;
    private final String groupDescription1;
    private final String groupDescription2;
    private final short groupId;
    private final short groupOrder;
    private final String id;
    private final String subGroupDescription;
    private final String subGroupDescription1;
    private final String subGroupDescription2;
    private final short subGroupId;
    private final short subGroupOrder;

    public GraphicData(String str, String str2, String str3, short s, short s2, short s3, short s4, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.id = str;
        this.artId = str2;
        this.artImageUrl = str3;
        this.groupId = s;
        this.groupOrder = s2;
        this.subGroupId = s3;
        this.subGroupOrder = s4;
        this.groupDescription = str4;
        this.groupDescription1 = str5;
        this.groupDescription2 = str6;
        this.subGroupDescription = str7;
        this.subGroupDescription1 = str8;
        this.subGroupDescription2 = str9;
    }

    public final String getId() {
        return this.id;
    }

    public final String getArtId() {
        return this.artId;
    }

    public final String getArtImageUrl() {
        return this.artImageUrl;
    }

    public final short getGroupId() {
        return this.groupId;
    }

    public final short getGroupOrder() {
        return this.groupOrder;
    }

    public final short getSubGroupId() {
        return this.subGroupId;
    }

    public final short getSubGroupOrder() {
        return this.subGroupOrder;
    }

    public final String getGroupDescription() {
        return this.groupDescription;
    }

    public final String getGroupDescription1() {
        return this.groupDescription1;
    }

    public final String getGroupDescription2() {
        return this.groupDescription2;
    }

    public final String getSubGroupDescription() {
        return this.subGroupDescription;
    }

    public final String getSubGroupDescription1() {
        return this.subGroupDescription1;
    }

    public final String getSubGroupDescription2() {
        return this.subGroupDescription2;
    }
}
