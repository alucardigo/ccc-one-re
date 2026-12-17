package com.cccis.cccone;

import com.airbnb.epoxy.DataBindingEpoxyModel;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.cccis.cccone.views.workFile.areas.notes.NoteActionDelegate;
import com.cccis.cccone.views.workFile.areas.notes.NoteViewModel;

/* JADX INFO: loaded from: classes5.dex */
@EpoxyBuildScope
public interface WorkfileCardNoteBindingModelBuilder {
    WorkfileCardNoteBindingModelBuilder delegate(NoteActionDelegate noteActionDelegate);

    /* JADX INFO: renamed from: id */
    WorkfileCardNoteBindingModelBuilder mo10377id(long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardNoteBindingModelBuilder mo10378id(long j, long j2);

    /* JADX INFO: renamed from: id */
    WorkfileCardNoteBindingModelBuilder mo10379id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    WorkfileCardNoteBindingModelBuilder mo10380id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardNoteBindingModelBuilder mo10381id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    WorkfileCardNoteBindingModelBuilder mo10382id(Number... numberArr);

    /* JADX INFO: renamed from: layout */
    WorkfileCardNoteBindingModelBuilder mo10383layout(int i);

    WorkfileCardNoteBindingModelBuilder note(NoteViewModel noteViewModel);

    WorkfileCardNoteBindingModelBuilder onBind(OnModelBoundListener<WorkfileCardNoteBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    WorkfileCardNoteBindingModelBuilder onUnbind(OnModelUnboundListener<WorkfileCardNoteBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    WorkfileCardNoteBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardNoteBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    WorkfileCardNoteBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardNoteBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    /* JADX INFO: renamed from: spanSizeOverride */
    WorkfileCardNoteBindingModelBuilder mo10384spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);
}
