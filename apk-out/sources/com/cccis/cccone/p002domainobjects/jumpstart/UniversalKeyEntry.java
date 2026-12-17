package com.cccis.cccone.p002domainobjects.jumpstart;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JumpStartBeginResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003JW\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011¨\u0006#"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/UniversalKeyEntry;", "", "groupId", "", "groupOrder", "order", "", "groupName", FirebaseAnalytics.Param.LOCATION, "universalKey", "description", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getGroupId", "()I", "getGroupOrder", "getOrder", "()Ljava/lang/String;", "getGroupName", "getLocation", "getUniversalKey", "getDescription", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UniversalKeyEntry {
    private final String description;
    private final int groupId;
    private final String groupName;
    private final int groupOrder;
    private final String location;
    private final String order;
    private final int universalKey;

    public static /* synthetic */ UniversalKeyEntry copy$default(UniversalKeyEntry universalKeyEntry, int i, int i2, String str, String str2, String str3, int i3, String str4, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = universalKeyEntry.groupId;
        }
        if ((i4 & 2) != 0) {
            i2 = universalKeyEntry.groupOrder;
        }
        if ((i4 & 4) != 0) {
            str = universalKeyEntry.order;
        }
        if ((i4 & 8) != 0) {
            str2 = universalKeyEntry.groupName;
        }
        if ((i4 & 16) != 0) {
            str3 = universalKeyEntry.location;
        }
        if ((i4 & 32) != 0) {
            i3 = universalKeyEntry.universalKey;
        }
        if ((i4 & 64) != 0) {
            str4 = universalKeyEntry.description;
        }
        int i5 = i3;
        String str5 = str4;
        String str6 = str3;
        String str7 = str;
        return universalKeyEntry.copy(i, i2, str7, str2, str6, i5, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getGroupId() {
        return this.groupId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getGroupOrder() {
        return this.groupOrder;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGroupName() {
        return this.groupName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getUniversalKey() {
        return this.universalKey;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final UniversalKeyEntry copy(int groupId, int groupOrder, String order, String groupName, String location, int universalKey, String description) {
        return new UniversalKeyEntry(groupId, groupOrder, order, groupName, location, universalKey, description);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalKeyEntry)) {
            return false;
        }
        UniversalKeyEntry universalKeyEntry = (UniversalKeyEntry) other;
        return this.groupId == universalKeyEntry.groupId && this.groupOrder == universalKeyEntry.groupOrder && Intrinsics.areEqual(this.order, universalKeyEntry.order) && Intrinsics.areEqual(this.groupName, universalKeyEntry.groupName) && Intrinsics.areEqual(this.location, universalKeyEntry.location) && this.universalKey == universalKeyEntry.universalKey && Intrinsics.areEqual(this.description, universalKeyEntry.description);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.groupId) * 31) + Integer.hashCode(this.groupOrder)) * 31;
        String str = this.order;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.groupName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.location;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Integer.hashCode(this.universalKey)) * 31;
        String str4 = this.description;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "UniversalKeyEntry(groupId=" + this.groupId + ", groupOrder=" + this.groupOrder + ", order=" + this.order + ", groupName=" + this.groupName + ", location=" + this.location + ", universalKey=" + this.universalKey + ", description=" + this.description + ")";
    }

    public UniversalKeyEntry(int i, int i2, String str, String str2, String str3, int i3, String str4) {
        this.groupId = i;
        this.groupOrder = i2;
        this.order = str;
        this.groupName = str2;
        this.location = str3;
        this.universalKey = i3;
        this.description = str4;
    }

    public final int getGroupId() {
        return this.groupId;
    }

    public final int getGroupOrder() {
        return this.groupOrder;
    }

    public final String getOrder() {
        return this.order;
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final String getLocation() {
        return this.location;
    }

    public final int getUniversalKey() {
        return this.universalKey;
    }

    public final String getDescription() {
        return this.description;
    }
}
