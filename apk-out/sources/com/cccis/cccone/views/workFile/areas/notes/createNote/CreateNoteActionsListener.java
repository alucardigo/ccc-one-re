package com.cccis.cccone.views.workFile.areas.notes.createNote;

import android.view.View;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: CreateNoteFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0003H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/notes/createNote/CreateNoteActionsListener;", "", "onNoteTypeClick", "", "()Lkotlin/Unit;", "onCreateNoteClicked", "onNoteTextFocusChange", Promotion.ACTION_VIEW, "Landroid/view/View;", "hasFocus", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CreateNoteActionsListener {
    void onCreateNoteClicked();

    void onNoteTextFocusChange(View view, boolean hasFocus);

    Unit onNoteTypeClick();
}
