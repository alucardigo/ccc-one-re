package com.cccis.cccone.p002domainobjects;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Note.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\r\u0010\u0011J\u0006\u0010*\u001a\u00020\u0010J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0007HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010 J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00101\u001a\u00020\fHÆ\u0003JX\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u00103J\u0006\u00104\u001a\u000205J\u0014\u00106\u001a\u00020\u00072\b\u00107\u001a\u0004\u0018\u000108HÖ\u0083\u0004J\n\u00109\u001a\u000205HÖ\u0081\u0004J\n\u0010:\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u000205R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0017\"\u0004\b\u001e\u0010\u0019R\u001e\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0013\"\u0004\b%\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006@"}, d2 = {"Lcom/cccis/cccone/domainobjects/NoteDto;", "Landroid/os/Parcelable;", "text", "", "noteTypeID", "", "isCritical", "", "repairOrderID", "noteID", "createdByDisplayName", "createDateTime", "Ljava/util/Date;", "<init>", "(Ljava/lang/String;JZJLjava/lang/Long;Ljava/lang/String;Ljava/util/Date;)V", "note", "Lcom/cccis/cccone/domainobjects/Note;", "(Lcom/cccis/cccone/domainobjects/Note;)V", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "getNoteTypeID", "()J", "setNoteTypeID", "(J)V", "()Z", "setCritical", "(Z)V", "getRepairOrderID", "setRepairOrderID", "getNoteID", "()Ljava/lang/Long;", "setNoteID", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getCreatedByDisplayName", "setCreatedByDisplayName", "getCreateDateTime", "()Ljava/util/Date;", "setCreateDateTime", "(Ljava/util/Date;)V", "toDomainObject", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;JZJLjava/lang/Long;Ljava/lang/String;Ljava/util/Date;)Lcom/cccis/cccone/domainobjects/NoteDto;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NoteDto implements Parcelable {
    public static final Parcelable.Creator<NoteDto> CREATOR = new Creator();
    private Date createDateTime;
    private String createdByDisplayName;
    private boolean isCritical;
    private Long noteID;
    private long noteTypeID;
    private long repairOrderID;
    private String text;

    /* JADX INFO: compiled from: Note.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<NoteDto> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NoteDto createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new NoteDto(parcel.readString(), parcel.readLong(), parcel.readInt() != 0, parcel.readLong(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readString(), (Date) parcel.readSerializable());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NoteDto[] newArray(int i) {
            return new NoteDto[i];
        }
    }

    public static /* synthetic */ NoteDto copy$default(NoteDto noteDto, String str, long j, boolean z, long j2, Long l, String str2, Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            str = noteDto.text;
        }
        if ((i & 2) != 0) {
            j = noteDto.noteTypeID;
        }
        if ((i & 4) != 0) {
            z = noteDto.isCritical;
        }
        if ((i & 8) != 0) {
            j2 = noteDto.repairOrderID;
        }
        if ((i & 16) != 0) {
            l = noteDto.noteID;
        }
        if ((i & 32) != 0) {
            str2 = noteDto.createdByDisplayName;
        }
        if ((i & 64) != 0) {
            date = noteDto.createDateTime;
        }
        Date date2 = date;
        Long l2 = l;
        boolean z2 = z;
        return noteDto.copy(str, j, z2, j2, l2, str2, date2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getNoteTypeID() {
        return this.noteTypeID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsCritical() {
        return this.isCritical;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getRepairOrderID() {
        return this.repairOrderID;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getNoteID() {
        return this.noteID;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCreatedByDisplayName() {
        return this.createdByDisplayName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Date getCreateDateTime() {
        return this.createDateTime;
    }

    public final NoteDto copy(String text, long noteTypeID, boolean isCritical, long repairOrderID, Long noteID, String createdByDisplayName, Date createDateTime) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(createDateTime, "createDateTime");
        return new NoteDto(text, noteTypeID, isCritical, repairOrderID, noteID, createdByDisplayName, createDateTime);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoteDto)) {
            return false;
        }
        NoteDto noteDto = (NoteDto) other;
        return Intrinsics.areEqual(this.text, noteDto.text) && this.noteTypeID == noteDto.noteTypeID && this.isCritical == noteDto.isCritical && this.repairOrderID == noteDto.repairOrderID && Intrinsics.areEqual(this.noteID, noteDto.noteID) && Intrinsics.areEqual(this.createdByDisplayName, noteDto.createdByDisplayName) && Intrinsics.areEqual(this.createDateTime, noteDto.createDateTime);
    }

    public int hashCode() {
        int iHashCode = ((((((this.text.hashCode() * 31) + Long.hashCode(this.noteTypeID)) * 31) + Boolean.hashCode(this.isCritical)) * 31) + Long.hashCode(this.repairOrderID)) * 31;
        Long l = this.noteID;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.createdByDisplayName;
        return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.createDateTime.hashCode();
    }

    public String toString() {
        return "NoteDto(text=" + this.text + ", noteTypeID=" + this.noteTypeID + ", isCritical=" + this.isCritical + ", repairOrderID=" + this.repairOrderID + ", noteID=" + this.noteID + ", createdByDisplayName=" + this.createdByDisplayName + ", createDateTime=" + this.createDateTime + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.text);
        dest.writeLong(this.noteTypeID);
        dest.writeInt(this.isCritical ? 1 : 0);
        dest.writeLong(this.repairOrderID);
        Long l = this.noteID;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        dest.writeString(this.createdByDisplayName);
        dest.writeSerializable(this.createDateTime);
    }

    public NoteDto(String text, long j, boolean z, long j2, Long l, String str, Date createDateTime) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(createDateTime, "createDateTime");
        this.text = text;
        this.noteTypeID = j;
        this.isCritical = z;
        this.repairOrderID = j2;
        this.noteID = l;
        this.createdByDisplayName = str;
        this.createDateTime = createDateTime;
    }

    public final String getText() {
        return this.text;
    }

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text = str;
    }

    public final long getNoteTypeID() {
        return this.noteTypeID;
    }

    public final void setNoteTypeID(long j) {
        this.noteTypeID = j;
    }

    public final boolean isCritical() {
        return this.isCritical;
    }

    public final void setCritical(boolean z) {
        this.isCritical = z;
    }

    public final long getRepairOrderID() {
        return this.repairOrderID;
    }

    public final void setRepairOrderID(long j) {
        this.repairOrderID = j;
    }

    public final Long getNoteID() {
        return this.noteID;
    }

    public final void setNoteID(Long l) {
        this.noteID = l;
    }

    public final String getCreatedByDisplayName() {
        return this.createdByDisplayName;
    }

    public final void setCreatedByDisplayName(String str) {
        this.createdByDisplayName = str;
    }

    public /* synthetic */ NoteDto(String str, long j, boolean z, long j2, Long l, String str2, Date date, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, z, j2, (i & 16) != 0 ? null : l, (i & 32) != 0 ? null : str2, (i & 64) != 0 ? new Date() : date);
    }

    public final Date getCreateDateTime() {
        return this.createDateTime;
    }

    public final void setCreateDateTime(Date date) {
        Intrinsics.checkNotNullParameter(date, "<set-?>");
        this.createDateTime = date;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NoteDto(Note note) {
        this(note.getText(), note.getNoteTypeID(), note.isCritical(), note.getRepairOrderID(), note.getNoteID(), note.getCreatedByDisplayName(), note.getCreateDateTime());
        Intrinsics.checkNotNullParameter(note, "note");
    }

    public final Note toDomainObject() {
        return new Note(this.text, this.noteTypeID, this.isCritical, this.repairOrderID, this.noteID, this.createdByDisplayName, this.createDateTime);
    }
}
