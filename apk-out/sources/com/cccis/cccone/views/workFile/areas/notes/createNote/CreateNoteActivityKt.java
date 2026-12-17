package com.cccis.cccone.views.workFile.areas.notes.createNote;

import android.app.Activity;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CreateNoteActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\"\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"startNewNoteActivity", "", "Landroid/app/Activity;", "workfileId", "", "originText", "", "REQUEST_NEW_NOTE", "", "NOTE_RESULT_KEY", "NOTE_SAVED_STATE_KEY", "NOTE_CREATE_ORIGIN_KEY", "NOTES_WORKFILE_ID_KEY", "NOTE_SAVE_ERROR_TITLE", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CreateNoteActivityKt {
    public static final String NOTES_WORKFILE_ID_KEY = "notes_workfile_id_key";
    public static final String NOTE_CREATE_ORIGIN_KEY = "notes_create_origin_key";
    public static final String NOTE_RESULT_KEY = "note_result_key";
    public static final String NOTE_SAVED_STATE_KEY = "notes_saved_state";
    public static final String NOTE_SAVE_ERROR_TITLE = "Unable to save note";
    public static final int REQUEST_NEW_NOTE = 37590;

    public static final void startNewNoteActivity(Activity activity, long j, String originText) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(originText, "originText");
        Intent intent = new Intent(activity, (Class<?>) CreateNoteActivity.class);
        intent.addFlags(67108864);
        intent.putExtra(NOTES_WORKFILE_ID_KEY, j);
        intent.putExtra(NOTE_CREATE_ORIGIN_KEY, originText);
        activity.startActivityForResult(intent, REQUEST_NEW_NOTE);
    }
}
