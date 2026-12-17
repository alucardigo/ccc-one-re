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
public final class WorkFileChecklistSopitemDetailPassfailBinding implements ViewBinding {
    public final CloudImageView cloudImageView;
    public final ConstraintLayout containerPassFail;
    public final TextView descriptionTextview;
    public final Button failBtn;
    public final EditText notesEdittext;
    public final TextView notesErrorMessage;
    public final Button passBtn;
    public final TextView photoRequired;
    private final NestedScrollView rootView;
    public final ConstraintLayout scrollInnerContent;

    private WorkFileChecklistSopitemDetailPassfailBinding(NestedScrollView nestedScrollView, CloudImageView cloudImageView, ConstraintLayout constraintLayout, TextView textView, Button button, EditText editText, TextView textView2, Button button2, TextView textView3, ConstraintLayout constraintLayout2) {
        this.rootView = nestedScrollView;
        this.cloudImageView = cloudImageView;
        this.containerPassFail = constraintLayout;
        this.descriptionTextview = textView;
        this.failBtn = button;
        this.notesEdittext = editText;
        this.notesErrorMessage = textView2;
        this.passBtn = button2;
        this.photoRequired = textView3;
        this.scrollInnerContent = constraintLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static WorkFileChecklistSopitemDetailPassfailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WorkFileChecklistSopitemDetailPassfailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.work_file_checklist_sopitem_detail_passfail, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static WorkFileChecklistSopitemDetailPassfailBinding bind(View view) {
        int i = R.id.cloudImageView;
        CloudImageView cloudImageView = (CloudImageView) ViewBindings.findChildViewById(view, i);
        if (cloudImageView != null) {
            i = R.id.container_pass_fail;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null) {
                i = R.id.description_textview;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.failBtn;
                    Button button = (Button) ViewBindings.findChildViewById(view, i);
                    if (button != null) {
                        i = R.id.notes_edittext;
                        EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
                        if (editText != null) {
                            i = R.id.notesErrorMessage;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                i = R.id.passBtn;
                                Button button2 = (Button) ViewBindings.findChildViewById(view, i);
                                if (button2 != null) {
                                    i = R.id.photoRequired;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView3 != null) {
                                        i = R.id.scrollInnerContent;
                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                        if (constraintLayout2 != null) {
                                            return new WorkFileChecklistSopitemDetailPassfailBinding((NestedScrollView) view, cloudImageView, constraintLayout, textView, button, editText, textView2, button2, textView3, constraintLayout2);
                                        }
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
