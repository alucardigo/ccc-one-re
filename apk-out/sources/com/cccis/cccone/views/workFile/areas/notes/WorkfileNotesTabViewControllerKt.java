package com.cccis.cccone.views.workFile.areas.notes;

import android.widget.TextView;
import androidx.databinding.BindingAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileNotesTabViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a$\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"bindData", "", "Lcom/cccis/cccone/views/workFile/areas/notes/ExpandableNoteArrowView;", "noteViewModel", "Lcom/cccis/cccone/views/workFile/areas/notes/NoteViewModel;", "noteActionDelegate", "Lcom/cccis/cccone/views/workFile/areas/notes/NoteActionDelegate;", "noteTextView", "Landroid/widget/TextView;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkfileNotesTabViewControllerKt {
    @BindingAdapter({"noteViewModel", "noteActionDelegate", "noteTextView"})
    public static final void bindData(ExpandableNoteArrowView expandableNoteArrowView, NoteViewModel noteViewModel, NoteActionDelegate noteActionDelegate, TextView noteTextView) {
        Intrinsics.checkNotNullParameter(expandableNoteArrowView, "<this>");
        Intrinsics.checkNotNullParameter(noteViewModel, "noteViewModel");
        Intrinsics.checkNotNullParameter(noteActionDelegate, "noteActionDelegate");
        Intrinsics.checkNotNullParameter(noteTextView, "noteTextView");
        expandableNoteArrowView.bindAndConfigure(noteViewModel, noteActionDelegate, noteTextView);
    }
}
