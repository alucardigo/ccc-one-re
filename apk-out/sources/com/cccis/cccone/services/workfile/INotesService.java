package com.cccis.cccone.services.workfile;

import com.cccis.cccone.p002domainobjects.Note;
import com.cccis.cccone.p002domainobjects.NoteType;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: NotesService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0003H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/workfile/INotesService;", "", "workfileId", "", "getWorkfileId", "()J", "noteTypes", "", "Lcom/cccis/cccone/domainobjects/NoteType;", "getNoteTypes", "()Ljava/util/List;", "createNoteAsync", "Lcom/cccis/cccone/services/workfile/NotesResult;", "note", "Lcom/cccis/cccone/domainobjects/Note;", "(Lcom/cccis/cccone/domainobjects/Note;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNoteType", "id", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface INotesService {
    Object createNoteAsync(Note note, Continuation<? super NotesResult> continuation);

    NoteType getNoteType(long id);

    List<NoteType> getNoteTypes();

    long getWorkfileId();
}
