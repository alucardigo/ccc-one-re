package com.cccis.cccone.services.workfile;

import com.cccis.cccone.app.async.ResultXor;
import com.cccis.cccone.p002domainobjects.Note;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotesService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/services/workfile/NotesResult;", "Lcom/cccis/cccone/app/async/ResultXor;", "Lcom/cccis/cccone/domainobjects/Note;", "result", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Lcom/cccis/cccone/services/workfile/NotesError;", "<init>", "(Lcom/cccis/cccone/domainobjects/Note;Lcom/cccis/cccone/services/workfile/NotesError;)V", "getResult", "()Lcom/cccis/cccone/domainobjects/Note;", "getError", "()Lcom/cccis/cccone/services/workfile/NotesError;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NotesResult extends ResultXor<Note> {
    public static final int $stable = 8;
    private final NotesError error;
    private final Note result;

    /* JADX WARN: Multi-variable type inference failed */
    public NotesResult() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ NotesResult copy$default(NotesResult notesResult, Note note, NotesError notesError, int i, Object obj) {
        if ((i & 1) != 0) {
            note = notesResult.result;
        }
        if ((i & 2) != 0) {
            notesError = notesResult.error;
        }
        return notesResult.copy(note, notesError);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Note getResult() {
        return this.result;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final NotesError getError() {
        return this.error;
    }

    public final NotesResult copy(Note result, NotesError error) {
        return new NotesResult(result, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotesResult)) {
            return false;
        }
        NotesResult notesResult = (NotesResult) other;
        return Intrinsics.areEqual(this.result, notesResult.result) && Intrinsics.areEqual(this.error, notesResult.error);
    }

    public int hashCode() {
        Note note = this.result;
        int iHashCode = (note == null ? 0 : note.hashCode()) * 31;
        NotesError notesError = this.error;
        return iHashCode + (notesError != null ? notesError.hashCode() : 0);
    }

    public String toString() {
        return "NotesResult(result=" + this.result + ", error=" + this.error + ")";
    }

    public /* synthetic */ NotesResult(Note note, NotesError notesError, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : note, (i & 2) != 0 ? null : notesError);
    }

    @Override // com.cccis.cccone.app.async.ResultXor, com.cccis.cccone.app.async.IResult
    public Note getResult() {
        return this.result;
    }

    @Override // com.cccis.cccone.app.async.ResultXor, com.cccis.cccone.app.async.IResult
    public NotesError getError() {
        return this.error;
    }

    public NotesResult(Note note, NotesError notesError) {
        super(note, notesError);
        this.result = note;
        this.error = notesError;
    }
}
