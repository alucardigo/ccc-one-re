package com.cccis.cccone.views.workFile.areas.notes;

import com.cccis.cccone.p002domainobjects.Note;
import com.cccis.cccone.p002domainobjects.NoteType;
import com.cccis.framework.core.android.tools.ITimeFormatProvider;
import com.cccis.framework.core.common.tools.DateTimeUtil;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoteViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001.B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003JI\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010)\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010+\u001a\u00020,HÖ\u0081\u0004J\n\u0010-\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0011\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0019R\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006/"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/notes/NoteViewModel;", "", "text", "", "senderDisplayName", "isCritical", "", "noteType", "Lcom/cccis/cccone/domainobjects/NoteType;", "friendlyCreatedDateTime", "noteID", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLcom/cccis/cccone/domainobjects/NoteType;Ljava/lang/String;J)V", "getText", "()Ljava/lang/String;", "getSenderDisplayName", "()Z", "getNoteType", "()Lcom/cccis/cccone/domainobjects/NoteType;", "getFriendlyCreatedDateTime", "getNoteID", "()J", "isActive", "setActive", "(Z)V", "isExpanded", "setExpanded", "canOverflow", "getCanOverflow", "()Ljava/lang/Boolean;", "setCanOverflow", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "Factory", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NoteViewModel {
    public static final int $stable = 8;
    private Boolean canOverflow;
    private final String friendlyCreatedDateTime;
    private boolean isActive;
    private final boolean isCritical;
    private boolean isExpanded;
    private final long noteID;
    private final NoteType noteType;
    private final String senderDisplayName;
    private final String text;

    public static /* synthetic */ NoteViewModel copy$default(NoteViewModel noteViewModel, String str, String str2, boolean z, NoteType noteType, String str3, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = noteViewModel.text;
        }
        if ((i & 2) != 0) {
            str2 = noteViewModel.senderDisplayName;
        }
        if ((i & 4) != 0) {
            z = noteViewModel.isCritical;
        }
        if ((i & 8) != 0) {
            noteType = noteViewModel.noteType;
        }
        if ((i & 16) != 0) {
            str3 = noteViewModel.friendlyCreatedDateTime;
        }
        if ((i & 32) != 0) {
            j = noteViewModel.noteID;
        }
        long j2 = j;
        String str4 = str3;
        boolean z2 = z;
        return noteViewModel.copy(str, str2, z2, noteType, str4, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSenderDisplayName() {
        return this.senderDisplayName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsCritical() {
        return this.isCritical;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final NoteType getNoteType() {
        return this.noteType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFriendlyCreatedDateTime() {
        return this.friendlyCreatedDateTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getNoteID() {
        return this.noteID;
    }

    public final NoteViewModel copy(String text, String senderDisplayName, boolean isCritical, NoteType noteType, String friendlyCreatedDateTime, long noteID) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(friendlyCreatedDateTime, "friendlyCreatedDateTime");
        return new NoteViewModel(text, senderDisplayName, isCritical, noteType, friendlyCreatedDateTime, noteID);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoteViewModel)) {
            return false;
        }
        NoteViewModel noteViewModel = (NoteViewModel) other;
        return Intrinsics.areEqual(this.text, noteViewModel.text) && Intrinsics.areEqual(this.senderDisplayName, noteViewModel.senderDisplayName) && this.isCritical == noteViewModel.isCritical && Intrinsics.areEqual(this.noteType, noteViewModel.noteType) && Intrinsics.areEqual(this.friendlyCreatedDateTime, noteViewModel.friendlyCreatedDateTime) && this.noteID == noteViewModel.noteID;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.senderDisplayName;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isCritical)) * 31;
        NoteType noteType = this.noteType;
        return ((((iHashCode2 + (noteType != null ? noteType.hashCode() : 0)) * 31) + this.friendlyCreatedDateTime.hashCode()) * 31) + Long.hashCode(this.noteID);
    }

    public String toString() {
        return "NoteViewModel(text=" + this.text + ", senderDisplayName=" + this.senderDisplayName + ", isCritical=" + this.isCritical + ", noteType=" + this.noteType + ", friendlyCreatedDateTime=" + this.friendlyCreatedDateTime + ", noteID=" + this.noteID + ")";
    }

    public NoteViewModel(String text, String str, boolean z, NoteType noteType, String friendlyCreatedDateTime, long j) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(friendlyCreatedDateTime, "friendlyCreatedDateTime");
        this.text = text;
        this.senderDisplayName = str;
        this.isCritical = z;
        this.noteType = noteType;
        this.friendlyCreatedDateTime = friendlyCreatedDateTime;
        this.noteID = j;
    }

    public final String getText() {
        return this.text;
    }

    public final String getSenderDisplayName() {
        return this.senderDisplayName;
    }

    public final boolean isCritical() {
        return this.isCritical;
    }

    public final NoteType getNoteType() {
        return this.noteType;
    }

    public final String getFriendlyCreatedDateTime() {
        return this.friendlyCreatedDateTime;
    }

    public final long getNoteID() {
        return this.noteID;
    }

    /* JADX INFO: renamed from: isActive, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    public final void setActive(boolean z) {
        this.isActive = z;
    }

    /* JADX INFO: renamed from: isExpanded, reason: from getter */
    public final boolean getIsExpanded() {
        return this.isExpanded;
    }

    public final void setExpanded(boolean z) {
        this.isExpanded = z;
    }

    public final Boolean getCanOverflow() {
        return this.canOverflow;
    }

    public final void setCanOverflow(Boolean bool) {
        this.canOverflow = bool;
    }

    /* JADX INFO: compiled from: NoteViewModel.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\rH\u0002J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/notes/NoteViewModel$Factory;", "", "noteTypeList", "", "Lcom/cccis/cccone/domainobjects/NoteType;", "timeFormatter", "Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;", "<init>", "(Ljava/util/List;Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;)V", "timeFormat", "", "getNoteType", "note", "Lcom/cccis/cccone/domainobjects/Note;", "create", "Lcom/cccis/cccone/views/workFile/areas/notes/NoteViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Factory {
        public static final int $stable = 8;
        private final List<NoteType> noteTypeList;
        private final String timeFormat;

        public Factory(List<NoteType> noteTypeList, ITimeFormatProvider timeFormatter) {
            Intrinsics.checkNotNullParameter(noteTypeList, "noteTypeList");
            Intrinsics.checkNotNullParameter(timeFormatter, "timeFormatter");
            this.noteTypeList = noteTypeList;
            this.timeFormat = timeFormatter.getFormatString();
        }

        private final NoteType getNoteType(Note note) {
            Object next;
            Iterator<T> it = this.noteTypeList.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (((NoteType) next).getNoteTypeID() == note.getNoteTypeID()) {
                    return (NoteType) next;
                }
            }
            next = null;
            return (NoteType) next;
        }

        public final NoteViewModel create(Note note) {
            Intrinsics.checkNotNullParameter(note, "note");
            String text = note.getText();
            String createdByDisplayName = note.getCreatedByDisplayName();
            boolean zIsCritical = note.isCritical();
            NoteType noteType = getNoteType(note);
            String strConvertToFriendlyDateTimeString = DateTimeUtil.convertToFriendlyDateTimeString(note.getCreateDateTime(), "MM/dd", this.timeFormat);
            Intrinsics.checkNotNullExpressionValue(strConvertToFriendlyDateTimeString, "convertToFriendlyDateTimeString(...)");
            Long noteID = note.getNoteID();
            Intrinsics.checkNotNull(noteID);
            return new NoteViewModel(text, createdByDisplayName, zIsCritical, noteType, strConvertToFriendlyDateTimeString, noteID.longValue());
        }
    }
}
