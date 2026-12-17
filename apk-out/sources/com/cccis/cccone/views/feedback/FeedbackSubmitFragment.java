package com.cccis.cccone.views.feedback;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.SubmitFeedbackViewBinding;
import com.cccis.framework.core.android.tools.ColorResCache;
import com.cccis.framework.core.android.tools.KeyboardManager;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FeedbackSubmitFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 52\u00020\u0001:\u00015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J&\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0012\u0010.\u001a\u00020\u00102\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010/\u001a\u00020\u0010H\u0016J\b\u00100\u001a\u00020\u0010H\u0002J\u0006\u00101\u001a\u000202J\b\u00103\u001a\u00020\u0010H\u0016J\b\u00104\u001a\u00020\u0010H\u0016R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00068B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010 \u001a\u00020!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010+¨\u00066"}, d2 = {"Lcom/cccis/cccone/views/feedback/FeedbackSubmitFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "_feedbackListener", "Ljava/lang/ref/WeakReference;", "Lcom/cccis/cccone/views/feedback/FeedbackListener;", "value", "feedbackListener", "getFeedbackListener", "()Lcom/cccis/cccone/views/feedback/FeedbackListener;", "setFeedbackListener", "(Lcom/cccis/cccone/views/feedback/FeedbackListener;)V", "viewModel", "Lcom/cccis/cccone/views/feedback/SubmitFeedbackViewModel;", "onAttach", "", "context", "Landroid/content/Context;", "_binding", "Lcom/cccis/cccone/databinding/SubmitFeedbackViewBinding;", "binding", "getBinding", "()Lcom/cccis/cccone/databinding/SubmitFeedbackViewBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "commentsEditText", "Landroid/widget/EditText;", "getCommentsEditText", "()Landroid/widget/EditText;", "commentsErrorMessage", "Landroid/widget/TextView;", "getCommentsErrorMessage", "()Landroid/widget/TextView;", "cancelButton", "Landroid/widget/Button;", "getCancelButton", "()Landroid/widget/Button;", "submitButton", "getSubmitButton", "onActivityCreated", "onResume", "showCommentRequiredError", "hasComments", "", "onDetach", "onDestroyView", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FeedbackSubmitFragment extends Fragment {
    public static final String TAG = "submit_feedback";
    private SubmitFeedbackViewBinding _binding;
    private WeakReference<FeedbackListener> _feedbackListener;
    private SubmitFeedbackViewModel viewModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: FeedbackSubmitFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/feedback/FeedbackSubmitFragment$Companion;", "", "<init>", "()V", "TAG", "", "newInstance", "Lcom/cccis/cccone/views/feedback/FeedbackSubmitFragment;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FeedbackSubmitFragment newInstance() {
            return new FeedbackSubmitFragment();
        }
    }

    private final FeedbackListener getFeedbackListener() {
        WeakReference<FeedbackListener> weakReference = this._feedbackListener;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    private final void setFeedbackListener(FeedbackListener feedbackListener) {
        this._feedbackListener = feedbackListener != null ? new WeakReference<>(feedbackListener) : null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof FeedbackListener) {
            setFeedbackListener((FeedbackListener) context);
            return;
        }
        throw new IllegalArgumentException(context + " must implement FeedbackListener");
    }

    private final SubmitFeedbackViewBinding getBinding() {
        SubmitFeedbackViewBinding submitFeedbackViewBinding = this._binding;
        Intrinsics.checkNotNull(submitFeedbackViewBinding);
        return submitFeedbackViewBinding;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.submit_feedback_view, container, false);
        this._binding = SubmitFeedbackViewBinding.bind(viewInflate);
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EditText getCommentsEditText() {
        EditText commentsEdittext = getBinding().commentsEdittext;
        Intrinsics.checkNotNullExpressionValue(commentsEdittext, "commentsEdittext");
        return commentsEdittext;
    }

    private final TextView getCommentsErrorMessage() {
        TextView commentsErrorMessage = getBinding().commentsErrorMessage;
        Intrinsics.checkNotNullExpressionValue(commentsErrorMessage, "commentsErrorMessage");
        return commentsErrorMessage;
    }

    private final Button getCancelButton() {
        Button cancelButton = getBinding().cancelButton;
        Intrinsics.checkNotNullExpressionValue(cancelButton, "cancelButton");
        return cancelButton;
    }

    private final Button getSubmitButton() {
        Button submitButton = getBinding().submitButton;
        Intrinsics.checkNotNullExpressionValue(submitButton, "submitButton");
        return submitButton;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        FragmentActivity activity = getActivity();
        FeedbackActivity feedbackActivity = activity instanceof FeedbackActivity ? (FeedbackActivity) activity : null;
        this.viewModel = feedbackActivity != null ? feedbackActivity.getViewModel() : null;
        EditText editText = getBinding().commentsEdittext;
        final EditText commentsEditText = getCommentsEditText();
        final TextView commentsErrorMessage = getCommentsErrorMessage();
        final FragmentActivity activity2 = getActivity();
        if (commentsEditText != null && commentsErrorMessage != null && activity2 != null) {
            commentsEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.cccis.cccone.views.feedback.FeedbackSubmitFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    FeedbackSubmitFragment.onActivityCreated$lambda$0$0(commentsErrorMessage, commentsEditText, activity2, view, z);
                }
            });
        }
        getCancelButton().setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.feedback.FeedbackSubmitFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedbackSubmitFragment.onActivityCreated$lambda$1(this.f$0, view);
            }
        });
        getSubmitButton().setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.feedback.FeedbackSubmitFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedbackSubmitFragment.onActivityCreated$lambda$2(this.f$0, view);
            }
        });
        getCommentsEditText().addTextChangedListener(new TextWatcher() { // from class: com.cccis.cccone.views.feedback.FeedbackSubmitFragment$onActivityCreated$$inlined$doOnTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
                SubmitFeedbackViewModel submitFeedbackViewModel = this.this$0.viewModel;
                if (submitFeedbackViewModel != null) {
                    submitFeedbackViewModel.setFeedback(this.this$0.getCommentsEditText().getText().toString());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$0$0(TextView textView, EditText editText, FragmentActivity fragmentActivity, View view, boolean z) {
        if (((EditText) view) != null) {
            textView.setVisibility(4);
            FragmentActivity fragmentActivity2 = fragmentActivity;
            editText.setBackground(ContextCompat.getDrawable(fragmentActivity2, com.cccis.framework.ui.R.drawable.bkgd_comment));
            editText.setHintTextColor(ColorResCache.INSTANCE.getOrResolve(fragmentActivity2, R.color.grey68));
            if (textView.getVisibility() == 0) {
                editText.setHintTextColor(ColorResCache.INSTANCE.getOrResolve(fragmentActivity2, R.color.indicator_red));
            }
            if (editText.isFocused()) {
                editText.setHintTextColor(ColorResCache.INSTANCE.getOrResolve(fragmentActivity2, R.color.primaryBlue));
            }
        }
    }

    static final void onActivityCreated$lambda$1(FeedbackSubmitFragment feedbackSubmitFragment, View view) {
        if (feedbackSubmitFragment.hasComments()) {
            FeedbackListener feedbackListener = feedbackSubmitFragment.getFeedbackListener();
            if (feedbackListener != null) {
                feedbackListener.onCancel();
                return;
            }
            return;
        }
        FragmentActivity activity = feedbackSubmitFragment.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    static final void onActivityCreated$lambda$2(FeedbackSubmitFragment feedbackSubmitFragment, View view) {
        if (!feedbackSubmitFragment.hasComments()) {
            feedbackSubmitFragment.showCommentRequiredError();
            return;
        }
        FeedbackListener feedbackListener = feedbackSubmitFragment.getFeedbackListener();
        if (feedbackListener != null) {
            feedbackListener.onSubmit(StringsKt.trim((CharSequence) feedbackSubmitFragment.getCommentsEditText().getText().toString()).toString());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        KeyboardManager keyboardManager;
        super.onResume();
        EditText commentsEditText = getCommentsEditText();
        SubmitFeedbackViewModel submitFeedbackViewModel = this.viewModel;
        commentsEditText.setText(submitFeedbackViewModel != null ? submitFeedbackViewModel.getFeedback() : null);
        FragmentActivity activity = getActivity();
        FeedbackActivity feedbackActivity = activity instanceof FeedbackActivity ? (FeedbackActivity) activity : null;
        if (feedbackActivity == null || (keyboardManager = feedbackActivity.getKeyboardManager()) == null) {
            return;
        }
        keyboardManager.showKeyboard(getCommentsEditText());
    }

    private final void showCommentRequiredError() {
        EditText commentsEditText = getCommentsEditText();
        TextView commentsErrorMessage = getCommentsErrorMessage();
        FragmentActivity activity = getActivity();
        if (commentsEditText == null || commentsErrorMessage == null || activity == null) {
            return;
        }
        FragmentActivity fragmentActivity = activity;
        commentsEditText.setBackground(ContextCompat.getDrawable(fragmentActivity, com.cccis.framework.ui.R.drawable.bkgd_error_create_note));
        commentsEditText.setHintTextColor(ColorResCache.INSTANCE.getOrResolve(fragmentActivity, R.color.indicator_red));
        commentsErrorMessage.setVisibility(0);
    }

    public final boolean hasComments() {
        return !StringsKt.isBlank(StringsKt.trim((CharSequence) getCommentsEditText().getText().toString()).toString());
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        setFeedbackListener(null);
        super.onDetach();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }
}
