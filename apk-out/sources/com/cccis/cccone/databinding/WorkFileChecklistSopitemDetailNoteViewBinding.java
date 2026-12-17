package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkFileChecklistSopitemDetailNoteViewBinding implements ViewBinding {
    public final Button cancelButton;
    public final ConstraintLayout containerSaveCancel;
    public final EditText notesEdittext;
    public final TextView notesErrorMessage;
    private final ConstraintLayout rootView;
    public final Button saveButton;
    public final ConstraintLayout sopItemNoteDetail;

    private WorkFileChecklistSopitemDetailNoteViewBinding(ConstraintLayout constraintLayout, Button button, ConstraintLayout constraintLayout2, EditText editText, TextView textView, Button button2, ConstraintLayout constraintLayout3) {
        this.rootView = constraintLayout;
        this.cancelButton = button;
        this.containerSaveCancel = constraintLayout2;
        this.notesEdittext = editText;
        this.notesErrorMessage = textView;
        this.saveButton = button2;
        this.sopItemNoteDetail = constraintLayout3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static WorkFileChecklistSopitemDetailNoteViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WorkFileChecklistSopitemDetailNoteViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.work_file_checklist_sopitem_detail_note_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static WorkFileChecklistSopitemDetailNoteViewBinding bind(View view) {
        int i = R.id.cancelButton;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.container_save_cancel;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null) {
                i = R.id.notes_edittext;
                EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
                if (editText != null) {
                    i = R.id.notesErrorMessage;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.saveButton;
                        Button button2 = (Button) ViewBindings.findChildViewById(view, i);
                        if (button2 != null) {
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) view;
                            return new WorkFileChecklistSopitemDetailNoteViewBinding(constraintLayout2, button, constraintLayout, editText, textView, button2, constraintLayout2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
