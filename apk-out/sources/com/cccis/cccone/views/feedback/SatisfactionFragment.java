package com.cccis.cccone.views.feedback;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.SatisfactionViewBinding;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SatisfactionFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J&\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0012\u0010 \u001a\u00020\u00102\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010!\u001a\u00020\u0010H\u0016J\b\u0010\"\u001a\u00020\u0010H\u0016R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00068B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/cccis/cccone/views/feedback/SatisfactionFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "_feedbackListener", "Ljava/lang/ref/WeakReference;", "Lcom/cccis/cccone/views/feedback/FeedbackListener;", "value", "feedbackListener", "getFeedbackListener", "()Lcom/cccis/cccone/views/feedback/FeedbackListener;", "setFeedbackListener", "(Lcom/cccis/cccone/views/feedback/FeedbackListener;)V", "viewModel", "Lcom/cccis/cccone/views/feedback/SubmitFeedbackViewModel;", "onAttach", "", "context", "Landroid/content/Context;", "_binding", "Lcom/cccis/cccone/databinding/SatisfactionViewBinding;", "binding", "getBinding", "()Lcom/cccis/cccone/databinding/SatisfactionViewBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityCreated", "onDetach", "onDestroyView", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SatisfactionFragment extends Fragment {
    public static final String TAG = "satisfaction_fragment";
    private SatisfactionViewBinding _binding;
    private WeakReference<FeedbackListener> _feedbackListener;
    private SubmitFeedbackViewModel viewModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: SatisfactionFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/feedback/SatisfactionFragment$Companion;", "", "<init>", "()V", "TAG", "", "newInstance", "Lcom/cccis/cccone/views/feedback/SatisfactionFragment;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SatisfactionFragment newInstance() {
            return new SatisfactionFragment();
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

    private final SatisfactionViewBinding getBinding() {
        SatisfactionViewBinding satisfactionViewBinding = this._binding;
        Intrinsics.checkNotNull(satisfactionViewBinding);
        return satisfactionViewBinding;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.satisfaction_view, container, false);
        this._binding = SatisfactionViewBinding.bind(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        FragmentActivity activity = getActivity();
        FeedbackActivity feedbackActivity = activity instanceof FeedbackActivity ? (FeedbackActivity) activity : null;
        this.viewModel = feedbackActivity != null ? feedbackActivity.getViewModel() : null;
        getBinding().satisfactionBtnSadFace.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.feedback.SatisfactionFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SatisfactionFragment.onActivityCreated$lambda$0(this.f$0, view);
            }
        });
        getBinding().satisfactionBtnNeutralFace.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.feedback.SatisfactionFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SatisfactionFragment.onActivityCreated$lambda$1(this.f$0, view);
            }
        });
        getBinding().satisfactionBtnHappyFace.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.feedback.SatisfactionFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SatisfactionFragment.onActivityCreated$lambda$2(this.f$0, view);
            }
        });
        getBinding().askLaterButton.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.feedback.SatisfactionFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SatisfactionFragment.onActivityCreated$lambda$3(this.f$0, view);
            }
        });
    }

    static final void onActivityCreated$lambda$0(SatisfactionFragment satisfactionFragment, View view) {
        SubmitFeedbackViewModel submitFeedbackViewModel = satisfactionFragment.viewModel;
        if (submitFeedbackViewModel != null) {
            submitFeedbackViewModel.trackDissatisfiedEvent();
        }
        FeedbackListener feedbackListener = satisfactionFragment.getFeedbackListener();
        if (feedbackListener != null) {
            feedbackListener.onDissatisfied();
        }
    }

    static final void onActivityCreated$lambda$1(SatisfactionFragment satisfactionFragment, View view) {
        SubmitFeedbackViewModel submitFeedbackViewModel = satisfactionFragment.viewModel;
        if (submitFeedbackViewModel != null) {
            submitFeedbackViewModel.trackNeutralEvent();
        }
        FeedbackListener feedbackListener = satisfactionFragment.getFeedbackListener();
        if (feedbackListener != null) {
            feedbackListener.onNeutral();
        }
    }

    static final void onActivityCreated$lambda$2(SatisfactionFragment satisfactionFragment, View view) {
        SubmitFeedbackViewModel submitFeedbackViewModel = satisfactionFragment.viewModel;
        if (submitFeedbackViewModel != null) {
            submitFeedbackViewModel.trackSatisfiedEvent();
        }
        FeedbackListener feedbackListener = satisfactionFragment.getFeedbackListener();
        if (feedbackListener != null) {
            feedbackListener.onSatisfied();
        }
    }

    static final void onActivityCreated$lambda$3(SatisfactionFragment satisfactionFragment, View view) {
        FeedbackListener feedbackListener = satisfactionFragment.getFeedbackListener();
        if (feedbackListener != null) {
            feedbackListener.onAskMeLater();
        }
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
