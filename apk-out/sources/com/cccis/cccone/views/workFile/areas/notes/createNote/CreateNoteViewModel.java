package com.cccis.cccone.views.workFile.areas.notes.createNote;

import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.cccis.cccone.p002domainobjects.Note;
import com.cccis.cccone.p002domainobjects.NoteDto;
import com.cccis.cccone.p002domainobjects.NoteType;
import com.cccis.cccone.services.workfile.INotesService;
import com.cccis.framework.ui.android.base.ObservableViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CreateNoteViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0018J\u0006\u0010\u001e\u001a\u00020\u001cJ\b\u0010\u001f\u001a\u0004\u0018\u00010\tJ\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020!J\b\u0010$\u001a\u00020\tH\u0002J\u0006\u0010%\u001a\u00020\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001f\u0010\u000e\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006&"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/notes/createNote/CreateNoteViewModel;", "Lcom/cccis/framework/ui/android/base/ObservableViewModel;", "notesService", "Lcom/cccis/cccone/services/workfile/INotesService;", "<init>", "(Lcom/cccis/cccone/services/workfile/INotesService;)V", "getNotesService", "()Lcom/cccis/cccone/services/workfile/INotesService;", "note", "Lcom/cccis/cccone/domainobjects/Note;", "getNote", "()Lcom/cccis/cccone/domainobjects/Note;", "setNote", "(Lcom/cccis/cccone/domainobjects/Note;)V", "isCriticalObservable", "Landroidx/lifecycle/MutableLiveData;", "", "kotlin.jvm.PlatformType", "()Landroidx/lifecycle/MutableLiveData;", "noteTypeObservable", "Lcom/cccis/cccone/domainobjects/NoteType;", "getNoteTypeObservable", "noteTypeDisplayObservable", "Landroidx/lifecycle/MediatorLiveData;", "", "getNoteTypeDisplayObservable", "()Landroidx/lifecycle/MediatorLiveData;", "onNoteTextChanged", "", "text", "toggleIsCritical", "getNewNote", "stashNote", "Lcom/cccis/cccone/domainobjects/NoteDto;", "resetFromUi", "stashedNote", "setFieldsOnNote", "clear", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CreateNoteViewModel extends ObservableViewModel {
    public static final int $stable = 8;
    private final MutableLiveData<Boolean> isCriticalObservable;
    private Note note;
    private final MediatorLiveData<String> noteTypeDisplayObservable;
    private final MutableLiveData<NoteType> noteTypeObservable;
    private final INotesService notesService;

    public CreateNoteViewModel(INotesService notesService) {
        Intrinsics.checkNotNullParameter(notesService, "notesService");
        this.notesService = notesService;
        this.note = new Note("", 0L, false, notesService.getWorkfileId(), null, null, null, 112, null);
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>(false);
        mutableLiveData.postValue(false);
        this.isCriticalObservable = mutableLiveData;
        MutableLiveData<NoteType> mutableLiveData2 = new MutableLiveData<>();
        this.noteTypeObservable = mutableLiveData2;
        final MediatorLiveData<String> mediatorLiveData = new MediatorLiveData<>();
        mediatorLiveData.addSource(mutableLiveData2, new CreateNoteViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreateNoteViewModel.noteTypeDisplayObservable$lambda$0$0(mediatorLiveData, (NoteType) obj);
            }
        }));
        this.noteTypeDisplayObservable = mediatorLiveData;
    }

    public final INotesService getNotesService() {
        return this.notesService;
    }

    public final Note getNote() {
        return this.note;
    }

    public final void setNote(Note note) {
        Intrinsics.checkNotNullParameter(note, "<set-?>");
        this.note = note;
    }

    public final MutableLiveData<Boolean> isCriticalObservable() {
        return this.isCriticalObservable;
    }

    public final MutableLiveData<NoteType> getNoteTypeObservable() {
        return this.noteTypeObservable;
    }

    public final MediatorLiveData<String> getNoteTypeDisplayObservable() {
        return this.noteTypeDisplayObservable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit noteTypeDisplayObservable$lambda$0$0(MediatorLiveData mediatorLiveData, NoteType noteType) {
        String name;
        if (noteType == null || (name = noteType.getName()) == null) {
            name = "";
        }
        mediatorLiveData.setValue(name);
        return Unit.INSTANCE;
    }

    public final void onNoteTextChanged(String text) {
        Note note = this.note;
        if (text == null) {
            text = "";
        }
        note.setText(text);
    }

    public final void toggleIsCritical() {
        MutableLiveData<Boolean> mutableLiveData = this.isCriticalObservable;
        Boolean value = mutableLiveData.getValue();
        Intrinsics.checkNotNull(value);
        mutableLiveData.setValue(Boolean.valueOf(!value.booleanValue()));
    }

    public final Note getNewNote() {
        Note fieldsOnNote = setFieldsOnNote();
        if (fieldsOnNote.getNoteTypeID() == 0 && StringsKt.isBlank(fieldsOnNote.getText())) {
            return null;
        }
        return fieldsOnNote;
    }

    public final NoteDto stashNote() {
        return new NoteDto(setFieldsOnNote());
    }

    public final void resetFromUi(NoteDto stashedNote) {
        Intrinsics.checkNotNullParameter(stashedNote, "stashedNote");
        long noteTypeID = stashedNote.getNoteTypeID();
        if (noteTypeID != 0) {
            this.noteTypeObservable.postValue(this.notesService.getNoteType(noteTypeID));
        }
        this.isCriticalObservable.postValue(Boolean.valueOf(stashedNote.isCritical()));
        this.note = stashedNote.toDomainObject();
    }

    private final Note setFieldsOnNote() {
        Note note = this.note;
        Boolean value = this.isCriticalObservable.getValue();
        Intrinsics.checkNotNull(value);
        note.setCritical(value.booleanValue());
        NoteType value2 = this.noteTypeObservable.getValue();
        note.setNoteTypeID(value2 != null ? value2.getNoteTypeID() : 0L);
        return note;
    }

    public final void clear() {
        this.noteTypeDisplayObservable.removeSource(this.noteTypeObservable);
    }
}
