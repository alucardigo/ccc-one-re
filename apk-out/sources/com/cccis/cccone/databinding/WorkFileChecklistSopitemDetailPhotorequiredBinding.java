package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;
import com.cccis.framework.ui.CloudImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkFileChecklistSopitemDetailPhotorequiredBinding implements ViewBinding {
    public final CloudImageView cloudImageView;
    public final Button completeBtn;
    public final TextView descriptionTextview;
    public final EditText notesEdittext;
    public final TextView photoRequired;
    private final NestedScrollView rootView;
    public final ConstraintLayout scrollInnerContent;

    private WorkFileChecklistSopitemDetailPhotorequiredBinding(NestedScrollView nestedScrollView, CloudImageView cloudImageView, Button button, TextView textView, EditText editText, TextView textView2, ConstraintLayout constraintLayout) {
        this.rootView = nestedScrollView;
        this.cloudImageView = cloudImageView;
        this.completeBtn = button;
        this.descriptionTextview = textView;
        this.notesEdittext = editText;
        this.photoRequired = textView2;
        this.scrollInnerContent = constraintLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static WorkFileChecklistSopitemDetailPhotorequiredBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WorkFileChecklistSopitemDetailPhotorequiredBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.work_file_checklist_sopitem_detail_photorequired, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static WorkFileChecklistSopitemDetailPhotorequiredBinding bind(View view) {
        int i = R.id.cloudImageView;
        CloudImageView cloudImageView = (CloudImageView) ViewBindings.findChildViewById(view, i);
        if (cloudImageView != null) {
            i = R.id.completeBtn;
            Button button = (Button) ViewBindings.findChildViewById(view, i);
            if (button != null) {
                i = R.id.description_textview;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.notes_edittext;
                    EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
                    if (editText != null) {
                        i = R.id.photoRequired;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.scrollInnerContent;
                            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                            if (constraintLayout != null) {
                                return new WorkFileChecklistSopitemDetailPhotorequiredBinding((NestedScrollView) view, cloudImageView, button, textView, editText, textView2, constraintLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
