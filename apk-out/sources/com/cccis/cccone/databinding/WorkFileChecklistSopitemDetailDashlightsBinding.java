package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;
import com.cccis.framework.ui.CloudImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkFileChecklistSopitemDetailDashlightsBinding implements ViewBinding {
    public final CloudImageView cloudImageView;
    public final Button completeBtn;
    public final TextView descriptionTextview;
    public final View divider;
    public final GridView gridView;
    public final EditText notesEdittext;
    public final TextView notesErrorMessage;
    public final NestedScrollView nsvDash;
    public final TextView photoRequired;
    private final NestedScrollView rootView;
    public final ConstraintLayout scrollInnerContent;

    private WorkFileChecklistSopitemDetailDashlightsBinding(NestedScrollView nestedScrollView, CloudImageView cloudImageView, Button button, TextView textView, View view, GridView gridView, EditText editText, TextView textView2, NestedScrollView nestedScrollView2, TextView textView3, ConstraintLayout constraintLayout) {
        this.rootView = nestedScrollView;
        this.cloudImageView = cloudImageView;
        this.completeBtn = button;
        this.descriptionTextview = textView;
        this.divider = view;
        this.gridView = gridView;
        this.notesEdittext = editText;
        this.notesErrorMessage = textView2;
        this.nsvDash = nestedScrollView2;
        this.photoRequired = textView3;
        this.scrollInnerContent = constraintLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static WorkFileChecklistSopitemDetailDashlightsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WorkFileChecklistSopitemDetailDashlightsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.work_file_checklist_sopitem_detail_dashlights, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static WorkFileChecklistSopitemDetailDashlightsBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.cloudImageView;
        CloudImageView cloudImageView = (CloudImageView) ViewBindings.findChildViewById(view, i);
        if (cloudImageView != null) {
            i = R.id.completeBtn;
            Button button = (Button) ViewBindings.findChildViewById(view, i);
            if (button != null) {
                i = R.id.description_textview;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.divider))) != null) {
                    i = R.id.gridView;
                    GridView gridView = (GridView) ViewBindings.findChildViewById(view, i);
                    if (gridView != null) {
                        i = R.id.notes_edittext;
                        EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
                        if (editText != null) {
                            i = R.id.notesErrorMessage;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                NestedScrollView nestedScrollView = (NestedScrollView) view;
                                i = R.id.photoRequired;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView3 != null) {
                                    i = R.id.scrollInnerContent;
                                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                    if (constraintLayout != null) {
                                        return new WorkFileChecklistSopitemDetailDashlightsBinding(nestedScrollView, cloudImageView, button, textView, viewFindChildViewById, gridView, editText, textView2, nestedScrollView, textView3, constraintLayout);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
