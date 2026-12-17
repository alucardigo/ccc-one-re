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
public final class SubmitFeedbackViewBinding implements ViewBinding {
    public final Button cancelButton;
    public final EditText commentsEdittext;
    public final TextView commentsErrorMessage;
    public final ConstraintLayout containerSubmitCancel;
    private final ConstraintLayout rootView;
    public final Button submitButton;
    public final TextView title;

    private SubmitFeedbackViewBinding(ConstraintLayout constraintLayout, Button button, EditText editText, TextView textView, ConstraintLayout constraintLayout2, Button button2, TextView textView2) {
        this.rootView = constraintLayout;
        this.cancelButton = button;
        this.commentsEdittext = editText;
        this.commentsErrorMessage = textView;
        this.containerSubmitCancel = constraintLayout2;
        this.submitButton = button2;
        this.title = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static SubmitFeedbackViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SubmitFeedbackViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.submit_feedback_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static SubmitFeedbackViewBinding bind(View view) {
        int i = R.id.cancelButton;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.comments_edittext;
            EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
            if (editText != null) {
                i = R.id.commentsErrorMessage;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.container_submit_cancel;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                    if (constraintLayout != null) {
                        i = R.id.submitButton;
                        Button button2 = (Button) ViewBindings.findChildViewById(view, i);
                        if (button2 != null) {
                            i = R.id.title;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                return new SubmitFeedbackViewBinding((ConstraintLayout) view, button, editText, textView, constraintLayout, button2, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
