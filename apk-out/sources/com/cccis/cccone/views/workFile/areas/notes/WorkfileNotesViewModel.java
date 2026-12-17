package com.cccis.cccone.views.workFile.areas.notes;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.cccis.cccone.p002domainobjects.Note;
import com.cccis.cccone.p002domainobjects.ReferenceDataType;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.framework.core.android.tools.ITimeFormatProvider;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileNotesViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J\u0006\u0010 \u001a\u00020\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/notes/WorkfileNotesViewModel;", "", "viewModel", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "referenceDataService", "Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "timeFormatter", "Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;", "<init>", "(Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;Lcom/cccis/cccone/services/referenceData/ReferenceDataService;Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;)V", "getViewModel", "()Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "modelsFactory", "Lcom/cccis/cccone/views/workFile/areas/notes/NoteViewModel$Factory;", "notesLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/cccis/cccone/views/workFile/areas/notes/NoteViewModel;", "notesData", "Landroidx/lifecycle/LiveData;", "getNotesData", "()Landroidx/lifecycle/LiveData;", "numNotes", "", "getNumNotes", "()I", "setNotes", "", "notes", "workfileNotes", "getWorkfileNotes", "()Ljava/util/List;", "refreshNotesList", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileNotesViewModel {
    public static final int $stable = 8;
    private final NoteViewModel.Factory modelsFactory;
    private final LiveData<List<NoteViewModel>> notesData;
    private final MutableLiveData<List<NoteViewModel>> notesLiveData;
    private final WorkfileViewModel viewModel;

    public WorkfileNotesViewModel(WorkfileViewModel viewModel, ReferenceDataService referenceDataService, ITimeFormatProvider timeFormatter) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(referenceDataService, "referenceDataService");
        Intrinsics.checkNotNullParameter(timeFormatter, "timeFormatter");
        this.viewModel = viewModel;
        this.modelsFactory = new NoteViewModel.Factory(referenceDataService.mo10966getItemList(ReferenceDataType.REFERENCE_DATA_TYPE_NOTE_TYPES, false), timeFormatter);
        MutableLiveData<List<NoteViewModel>> mutableLiveData = new MutableLiveData<>();
        this.notesLiveData = mutableLiveData;
        this.notesData = mutableLiveData;
        setNotes(getWorkfileNotes());
    }

    public final WorkfileViewModel getViewModel() {
        return this.viewModel;
    }

    public final LiveData<List<NoteViewModel>> getNotesData() {
        return this.notesData;
    }

    public final int getNumNotes() {
        List<NoteViewModel> value = this.notesData.getValue();
        if (value != null) {
            return value.size();
        }
        return 0;
    }

    private final void setNotes(List<NoteViewModel> notes) {
        this.notesLiveData.postValue(notes);
    }

    private final List<NoteViewModel> getWorkfileNotes() {
        List<Note> notes = this.viewModel.getWorkfile().notes;
        Intrinsics.checkNotNullExpressionValue(notes, "notes");
        List<Note> list = notes;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Note note : list) {
            NoteViewModel.Factory factory = this.modelsFactory;
            Intrinsics.checkNotNull(note);
            arrayList.add(factory.create(note));
        }
        return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.cccis.cccone.views.workFile.areas.notes.WorkfileNotesViewModel$special$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((NoteViewModel) t2).getNoteID()), Long.valueOf(((NoteViewModel) t).getNoteID()));
            }
        });
    }

    public final void refreshNotesList() {
        setNotes(getWorkfileNotes());
    }
}
