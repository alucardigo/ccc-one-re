package com.cccis.cccone.p002domainobjects;

import androidx.core.app.FrameMetricsAggregator;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoteType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 <2\u00020\u0001:\u0001<Bg\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001bJ\t\u0010/\u001a\u00020\tHÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\t\u00101\u001a\u00020\tHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\tHÆ\u0003Jn\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u00106J\u0014\u00107\u001a\u00020\t2\b\u00108\u001a\u0004\u0018\u000109HÖ\u0083\u0004J\n\u0010:\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010;\u001a\u00020\u0005HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\n\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u001f\"\u0004\b\"\u0010!R\u001a\u0010\u000b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010\u000e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0017\"\u0004\b*\u0010\u0019R\u001a\u0010\u000f\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u001f\"\u0004\b+\u0010!¨\u0006="}, d2 = {"Lcom/cccis/cccone/domainobjects/NoteType;", "Ljava/io/Serializable;", "noteTypeID", "", "name", "", "sequence", "", "isActive", "", "isPublic", "printOnFinalBill", "noteCategoryTypeID", "Lcom/cccis/cccone/domainobjects/NoteCategoryType;", "noteCategoryDescription", "isNoteCategoryBrowseable", "<init>", "(JLjava/lang/String;Ljava/lang/Integer;ZZZLcom/cccis/cccone/domainobjects/NoteCategoryType;Ljava/lang/String;Z)V", "getNoteTypeID", "()J", "setNoteTypeID", "(J)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getSequence", "()Ljava/lang/Integer;", "setSequence", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "()Z", "setActive", "(Z)V", "setPublic", "getPrintOnFinalBill", "setPrintOnFinalBill", "getNoteCategoryTypeID", "()Lcom/cccis/cccone/domainobjects/NoteCategoryType;", "setNoteCategoryTypeID", "(Lcom/cccis/cccone/domainobjects/NoteCategoryType;)V", "getNoteCategoryDescription", "setNoteCategoryDescription", "setNoteCategoryBrowseable", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JLjava/lang/String;Ljava/lang/Integer;ZZZLcom/cccis/cccone/domainobjects/NoteCategoryType;Ljava/lang/String;Z)Lcom/cccis/cccone/domainobjects/NoteType;", "equals", "other", "", "hashCode", "toString", "Companion", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NoteType implements Serializable {
    private static final long serialVersionUID = 2735742;
    private boolean isActive;
    private boolean isNoteCategoryBrowseable;
    private boolean isPublic;
    private String name;
    private String noteCategoryDescription;
    private NoteCategoryType noteCategoryTypeID;
    private long noteTypeID;
    private boolean printOnFinalBill;
    private Integer sequence;

    public NoteType() {
        this(0L, null, null, false, false, false, null, null, false, FrameMetricsAggregator.EVERY_DURATION, null);
    }

    public static /* synthetic */ NoteType copy$default(NoteType noteType, long j, String str, Integer num, boolean z, boolean z2, boolean z3, NoteCategoryType noteCategoryType, String str2, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            j = noteType.noteTypeID;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = noteType.name;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            num = noteType.sequence;
        }
        return noteType.copy(j2, str3, num, (i & 8) != 0 ? noteType.isActive : z, (i & 16) != 0 ? noteType.isPublic : z2, (i & 32) != 0 ? noteType.printOnFinalBill : z3, (i & 64) != 0 ? noteType.noteCategoryTypeID : noteCategoryType, (i & 128) != 0 ? noteType.noteCategoryDescription : str2, (i & 256) != 0 ? noteType.isNoteCategoryBrowseable : z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getNoteTypeID() {
        return this.noteTypeID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getSequence() {
        return this.sequence;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsPublic() {
        return this.isPublic;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getPrintOnFinalBill() {
        return this.printOnFinalBill;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final NoteCategoryType getNoteCategoryTypeID() {
        return this.noteCategoryTypeID;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getNoteCategoryDescription() {
        return this.noteCategoryDescription;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsNoteCategoryBrowseable() {
        return this.isNoteCategoryBrowseable;
    }

    public final NoteType copy(long noteTypeID, String name, Integer sequence, boolean isActive, boolean isPublic, boolean printOnFinalBill, NoteCategoryType noteCategoryTypeID, String noteCategoryDescription, boolean isNoteCategoryBrowseable) {
        Intrinsics.checkNotNullParameter(noteCategoryDescription, "noteCategoryDescription");
        return new NoteType(noteTypeID, name, sequence, isActive, isPublic, printOnFinalBill, noteCategoryTypeID, noteCategoryDescription, isNoteCategoryBrowseable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoteType)) {
            return false;
        }
        NoteType noteType = (NoteType) other;
        return this.noteTypeID == noteType.noteTypeID && Intrinsics.areEqual(this.name, noteType.name) && Intrinsics.areEqual(this.sequence, noteType.sequence) && this.isActive == noteType.isActive && this.isPublic == noteType.isPublic && this.printOnFinalBill == noteType.printOnFinalBill && this.noteCategoryTypeID == noteType.noteCategoryTypeID && Intrinsics.areEqual(this.noteCategoryDescription, noteType.noteCategoryDescription) && this.isNoteCategoryBrowseable == noteType.isNoteCategoryBrowseable;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.noteTypeID) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.sequence;
        int iHashCode3 = (((((((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + Boolean.hashCode(this.isActive)) * 31) + Boolean.hashCode(this.isPublic)) * 31) + Boolean.hashCode(this.printOnFinalBill)) * 31;
        NoteCategoryType noteCategoryType = this.noteCategoryTypeID;
        return ((((iHashCode3 + (noteCategoryType != null ? noteCategoryType.hashCode() : 0)) * 31) + this.noteCategoryDescription.hashCode()) * 31) + Boolean.hashCode(this.isNoteCategoryBrowseable);
    }

    public String toString() {
        return "NoteType(noteTypeID=" + this.noteTypeID + ", name=" + this.name + ", sequence=" + this.sequence + ", isActive=" + this.isActive + ", isPublic=" + this.isPublic + ", printOnFinalBill=" + this.printOnFinalBill + ", noteCategoryTypeID=" + this.noteCategoryTypeID + ", noteCategoryDescription=" + this.noteCategoryDescription + ", isNoteCategoryBrowseable=" + this.isNoteCategoryBrowseable + ")";
    }

    public NoteType(long j, String str, Integer num, boolean z, boolean z2, boolean z3, NoteCategoryType noteCategoryType, String noteCategoryDescription, boolean z4) {
        Intrinsics.checkNotNullParameter(noteCategoryDescription, "noteCategoryDescription");
        this.noteTypeID = j;
        this.name = str;
        this.sequence = num;
        this.isActive = z;
        this.isPublic = z2;
        this.printOnFinalBill = z3;
        this.noteCategoryTypeID = noteCategoryType;
        this.noteCategoryDescription = noteCategoryDescription;
        this.isNoteCategoryBrowseable = z4;
    }

    public final long getNoteTypeID() {
        return this.noteTypeID;
    }

    public final void setNoteTypeID(long j) {
        this.noteTypeID = j;
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final Integer getSequence() {
        return this.sequence;
    }

    public final void setSequence(Integer num) {
        this.sequence = num;
    }

    public final boolean isActive() {
        return this.isActive;
    }

    public final void setActive(boolean z) {
        this.isActive = z;
    }

    public final boolean isPublic() {
        return this.isPublic;
    }

    public final void setPublic(boolean z) {
        this.isPublic = z;
    }

    public final boolean getPrintOnFinalBill() {
        return this.printOnFinalBill;
    }

    public final void setPrintOnFinalBill(boolean z) {
        this.printOnFinalBill = z;
    }

    public final NoteCategoryType getNoteCategoryTypeID() {
        return this.noteCategoryTypeID;
    }

    public final void setNoteCategoryTypeID(NoteCategoryType noteCategoryType) {
        this.noteCategoryTypeID = noteCategoryType;
    }

    public /* synthetic */ NoteType(long j, String str, Integer num, boolean z, boolean z2, boolean z3, NoteCategoryType noteCategoryType, String str2, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : num, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? false : z3, (i & 64) != 0 ? null : noteCategoryType, (i & 128) != 0 ? "" : str2, (i & 256) != 0 ? false : z4);
    }

    public final String getNoteCategoryDescription() {
        return this.noteCategoryDescription;
    }

    public final void setNoteCategoryDescription(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.noteCategoryDescription = str;
    }

    public final boolean isNoteCategoryBrowseable() {
        return this.isNoteCategoryBrowseable;
    }

    public final void setNoteCategoryBrowseable(boolean z) {
        this.isNoteCategoryBrowseable = z;
    }
}
