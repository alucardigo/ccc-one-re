package com.cccis.cccone.p002domainobjects.workfileEvent;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileEvent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b%\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0095\u0001\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010+\u001a\u00020\b2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010-\u001a\u00020.HÖ\u0081\u0004J\n\u0010/\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013¨\u00060"}, d2 = {"Lcom/cccis/cccone/domainobjects/workfileEvent/WorkfileEvent;", "", "name", "", "comments", "createdDateUtc", NotificationCompat.CATEGORY_STATUS, "isVoided", "", "completedBy", "source", "isSystemEvent", "code", "manualTimeUtc", "origin", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getComments", "getCreatedDateUtc", "getStatus", "()Z", "getCompletedBy", "getSource", "getCode", "getManualTimeUtc", "getOrigin", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WorkfileEvent {
    private final String code;
    private final String comments;
    private final String completedBy;
    private final String createdDateUtc;
    private final boolean isSystemEvent;
    private final boolean isVoided;
    private final String manualTimeUtc;
    private final String name;
    private final String origin;
    private final String source;
    private final String status;
    private final String type;

    public static /* synthetic */ WorkfileEvent copy$default(WorkfileEvent workfileEvent, String str, String str2, String str3, String str4, boolean z, String str5, String str6, boolean z2, String str7, String str8, String str9, String str10, int i, Object obj) {
        if ((i & 1) != 0) {
            str = workfileEvent.name;
        }
        if ((i & 2) != 0) {
            str2 = workfileEvent.comments;
        }
        if ((i & 4) != 0) {
            str3 = workfileEvent.createdDateUtc;
        }
        if ((i & 8) != 0) {
            str4 = workfileEvent.status;
        }
        if ((i & 16) != 0) {
            z = workfileEvent.isVoided;
        }
        if ((i & 32) != 0) {
            str5 = workfileEvent.completedBy;
        }
        if ((i & 64) != 0) {
            str6 = workfileEvent.source;
        }
        if ((i & 128) != 0) {
            z2 = workfileEvent.isSystemEvent;
        }
        if ((i & 256) != 0) {
            str7 = workfileEvent.code;
        }
        if ((i & 512) != 0) {
            str8 = workfileEvent.manualTimeUtc;
        }
        if ((i & 1024) != 0) {
            str9 = workfileEvent.origin;
        }
        if ((i & 2048) != 0) {
            str10 = workfileEvent.type;
        }
        String str11 = str9;
        String str12 = str10;
        String str13 = str7;
        String str14 = str8;
        String str15 = str6;
        boolean z3 = z2;
        boolean z4 = z;
        String str16 = str5;
        return workfileEvent.copy(str, str2, str3, str4, z4, str16, str15, z3, str13, str14, str11, str12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getManualTimeUtc() {
        return this.manualTimeUtc;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getOrigin() {
        return this.origin;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getComments() {
        return this.comments;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCreatedDateUtc() {
        return this.createdDateUtc;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsVoided() {
        return this.isVoided;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCompletedBy() {
        return this.completedBy;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsSystemEvent() {
        return this.isSystemEvent;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    public final WorkfileEvent copy(String name, String comments, String createdDateUtc, String status, boolean isVoided, String completedBy, String source, boolean isSystemEvent, String code, String manualTimeUtc, String origin, String type) {
        return new WorkfileEvent(name, comments, createdDateUtc, status, isVoided, completedBy, source, isSystemEvent, code, manualTimeUtc, origin, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkfileEvent)) {
            return false;
        }
        WorkfileEvent workfileEvent = (WorkfileEvent) other;
        return Intrinsics.areEqual(this.name, workfileEvent.name) && Intrinsics.areEqual(this.comments, workfileEvent.comments) && Intrinsics.areEqual(this.createdDateUtc, workfileEvent.createdDateUtc) && Intrinsics.areEqual(this.status, workfileEvent.status) && this.isVoided == workfileEvent.isVoided && Intrinsics.areEqual(this.completedBy, workfileEvent.completedBy) && Intrinsics.areEqual(this.source, workfileEvent.source) && this.isSystemEvent == workfileEvent.isSystemEvent && Intrinsics.areEqual(this.code, workfileEvent.code) && Intrinsics.areEqual(this.manualTimeUtc, workfileEvent.manualTimeUtc) && Intrinsics.areEqual(this.origin, workfileEvent.origin) && Intrinsics.areEqual(this.type, workfileEvent.type);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.comments;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.createdDateUtc;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.status;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.isVoided)) * 31;
        String str5 = this.completedBy;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.source;
        int iHashCode6 = (((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + Boolean.hashCode(this.isSystemEvent)) * 31;
        String str7 = this.code;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.manualTimeUtc;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.origin;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.type;
        return iHashCode9 + (str10 != null ? str10.hashCode() : 0);
    }

    public String toString() {
        return "WorkfileEvent(name=" + this.name + ", comments=" + this.comments + ", createdDateUtc=" + this.createdDateUtc + ", status=" + this.status + ", isVoided=" + this.isVoided + ", completedBy=" + this.completedBy + ", source=" + this.source + ", isSystemEvent=" + this.isSystemEvent + ", code=" + this.code + ", manualTimeUtc=" + this.manualTimeUtc + ", origin=" + this.origin + ", type=" + this.type + ")";
    }

    public WorkfileEvent(String str, String str2, String str3, String str4, boolean z, String str5, String str6, boolean z2, String str7, String str8, String str9, String str10) {
        this.name = str;
        this.comments = str2;
        this.createdDateUtc = str3;
        this.status = str4;
        this.isVoided = z;
        this.completedBy = str5;
        this.source = str6;
        this.isSystemEvent = z2;
        this.code = str7;
        this.manualTimeUtc = str8;
        this.origin = str9;
        this.type = str10;
    }

    public final String getName() {
        return this.name;
    }

    public final String getComments() {
        return this.comments;
    }

    public final String getCreatedDateUtc() {
        return this.createdDateUtc;
    }

    public final String getStatus() {
        return this.status;
    }

    public final boolean isVoided() {
        return this.isVoided;
    }

    public final String getCompletedBy() {
        return this.completedBy;
    }

    public final String getSource() {
        return this.source;
    }

    public final boolean isSystemEvent() {
        return this.isSystemEvent;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getManualTimeUtc() {
        return this.manualTimeUtc;
    }

    public final String getOrigin() {
        return this.origin;
    }

    public final String getType() {
        return this.type;
    }
}
