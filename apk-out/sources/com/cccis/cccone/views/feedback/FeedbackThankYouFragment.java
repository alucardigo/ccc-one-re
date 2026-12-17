package com.cccis.cccone.views.feedback;

import android.content.Context;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.ThankYouFeedbackViewBinding;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.FuelReadingHold;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackThankYouFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u0000 <2\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J&\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u0012\u00100\u001a\u00020\u00182\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u0017\u00101\u001a\u00020\u00182\b\u00102\u001a\u0004\u0018\u000103H\u0002¢\u0006\u0002\u00104J\b\u00105\u001a\u00020\u0018H\u0002J\b\u00106\u001a\u00020\u0018H\u0002J\b\u00107\u001a\u00020\u0018H\u0002J\b\u00108\u001a\u00020\u0018H\u0016J\b\u00109\u001a\u00020\u0018H\u0016J\b\u0010:\u001a\u00020\u0018H\u0016J\b\u0010;\u001a\u00020\u0018H\u0016R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00068B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010(\u001a\u00020)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020-8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u0006="}, d2 = {"Lcom/cccis/cccone/views/feedback/FeedbackThankYouFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "_feedbackListener", "Ljava/lang/ref/WeakReference;", "Lcom/cccis/cccone/views/feedback/FeedbackListener;", "value", "feedbackListener", "getFeedbackListener", "()Lcom/cccis/cccone/views/feedback/FeedbackListener;", "setFeedbackListener", "(Lcom/cccis/cccone/views/feedback/FeedbackListener;)V", "millisToFinish", "", "shouldOpenPlayStore", "", "timer", "Landroid/os/CountDownTimer;", "getTimer", "()Landroid/os/CountDownTimer;", "timer$delegate", "Lkotlin/Lazy;", "onAttach", "", "context", "Landroid/content/Context;", "_binding", "Lcom/cccis/cccone/databinding/ThankYouFeedbackViewBinding;", "binding", "getBinding", "()Lcom/cccis/cccone/databinding/ThankYouFeedbackViewBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "btnLeaveFeedback", "Landroid/widget/Button;", "getBtnLeaveFeedback", "()Landroid/widget/Button;", "tvGratitudeMessage", "Landroid/widget/TextView;", "getTvGratitudeMessage", "()Landroid/widget/TextView;", "onActivityCreated", "updateLayout", "case", "", "(Ljava/lang/Integer;)V", "showRegular", "showFeedbackButton", "showSatisfied", "onResume", "onPause", "onDetach", "onDestroyView", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FeedbackThankYouFragment extends Fragment {
    public static final String TAG = "thank_you_feedback";
    private static final String THANK_YOU_BUNDLE_CASE = "thank_you_bundle_case";
    private ThankYouFeedbackViewBinding _binding;
    private WeakReference<FeedbackListener> _feedbackListener;
    private boolean shouldOpenPlayStore;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private long millisToFinish = FuelReadingHold.LOCK_WINDOW_MS;

    /* JADX INFO: renamed from: timer$delegate, reason: from kotlin metadata */
    private final Lazy timer = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.feedback.FeedbackThankYouFragment$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FeedbackThankYouFragment.timer_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: compiled from: FeedbackThankYouFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/views/feedback/FeedbackThankYouFragment$Companion;", "", "<init>", "()V", "TAG", "", "THANK_YOU_BUNDLE_CASE", "newInstance", "Lcom/cccis/cccone/views/feedback/FeedbackThankYouFragment;", "case", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FeedbackThankYouFragment newInstance(int i) {
            FeedbackThankYouFragment feedbackThankYouFragment = new FeedbackThankYouFragment();
            Bundle bundle = new Bundle();
            bundle.putInt(FeedbackThankYouFragment.THANK_YOU_BUNDLE_CASE, i);
            feedbackThankYouFragment.setArguments(bundle);
            return feedbackThankYouFragment;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FeedbackListener getFeedbackListener() {
        WeakReference<FeedbackListener> weakReference = this._feedbackListener;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    private final void setFeedbackListener(FeedbackListener feedbackListener) {
        this._feedbackListener = feedbackListener != null ? new WeakReference<>(feedbackListener) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CountDownTimer getTimer() {
        return (CountDownTimer) this.timer.getValue();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.cccis.cccone.views.feedback.FeedbackThankYouFragment$timer$2$1] */
    static final FeedbackThankYouFragment$timer$2$1 timer_delegate$lambda$0(final FeedbackThankYouFragment feedbackThankYouFragment) {
        final long j = feedbackThankYouFragment.millisToFinish;
        return new CountDownTimer(j) { // from class: com.cccis.cccone.views.feedback.FeedbackThankYouFragment$timer$2$1
            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                this.this$0.getTimer().cancel();
                FeedbackListener feedbackListener = this.this$0.getFeedbackListener();
                if (feedbackListener != null) {
                    FeedbackThankYouFragment feedbackThankYouFragment2 = this.this$0;
                    if (feedbackListener.getIsThankYouFinishing()) {
                        feedbackListener.setThankYouFinishing(false);
                        if (feedbackThankYouFragment2.shouldOpenPlayStore) {
                            FeedbackListener feedbackListener2 = feedbackThankYouFragment2.getFeedbackListener();
                            if (feedbackListener2 != null) {
                                feedbackListener2.launchGooglePlayReview();
                                return;
                            }
                            return;
                        }
                        FragmentActivity activity = feedbackThankYouFragment2.getActivity();
                        if (activity != null) {
                            activity.finishAfterTransition();
                        }
                    }
                }
            }
        };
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

    private final ThankYouFeedbackViewBinding getBinding() {
        ThankYouFeedbackViewBinding thankYouFeedbackViewBinding = this._binding;
        Intrinsics.checkNotNull(thankYouFeedbackViewBinding);
        return thankYouFeedbackViewBinding;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.thank_you_feedback_view, container, false);
        this._binding = ThankYouFeedbackViewBinding.bind(viewInflate);
        return viewInflate;
    }

    private final Button getBtnLeaveFeedback() {
        Button btnLeaveFeedback = getBinding().btnLeaveFeedback;
        Intrinsics.checkNotNullExpressionValue(btnLeaveFeedback, "btnLeaveFeedback");
        return btnLeaveFeedback;
    }

    private final TextView getTvGratitudeMessage() {
        TextView tvGratitudeMessage = getBinding().tvGratitudeMessage;
        Intrinsics.checkNotNullExpressionValue(tvGratitudeMessage, "tvGratitudeMessage");
        return tvGratitudeMessage;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        updateLayout(arguments != null ? Integer.valueOf(arguments.getInt(THANK_YOU_BUNDLE_CASE)) : null);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        FeedbackActivityKt.setBlueStatusBar(fragmentActivityRequireActivity);
        getBtnLeaveFeedback().setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.feedback.FeedbackThankYouFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedbackThankYouFragment.onActivityCreated$lambda$0(this.f$0, view);
            }
        });
    }

    static final void onActivityCreated$lambda$0(FeedbackThankYouFragment feedbackThankYouFragment, View view) {
        feedbackThankYouFragment.getTimer().cancel();
        FeedbackListener feedbackListener = feedbackThankYouFragment.getFeedbackListener();
        if (feedbackListener != null) {
            feedbackListener.onLeaveFeedback();
        }
    }

    private final void updateLayout(Integer num) {
        int iOrdinal = ThankYouCase.Feedback.ordinal();
        if (num != null && num.intValue() == iOrdinal) {
            showFeedbackButton();
            return;
        }
        int iOrdinal2 = ThankYouCase.Satisfied.ordinal();
        if (num != null && num.intValue() == iOrdinal2) {
            showSatisfied();
        } else {
            showRegular();
        }
    }

    private final void showRegular() {
        getTvGratitudeMessage().setVisibility(0);
        getBtnLeaveFeedback().setVisibility(4);
        FeedbackListener feedbackListener = getFeedbackListener();
        if (feedbackListener != null) {
            feedbackListener.setThankYouFinishing(true);
        }
        this.millisToFinish = FuelReadingHold.LOCK_WINDOW_MS;
        this.shouldOpenPlayStore = false;
    }

    private final void showFeedbackButton() {
        getTvGratitudeMessage().setVisibility(4);
        getBtnLeaveFeedback().setVisibility(0);
        FeedbackListener feedbackListener = getFeedbackListener();
        if (feedbackListener != null) {
            feedbackListener.setThankYouFinishing(true);
        }
        this.millisToFinish = 5000L;
        this.shouldOpenPlayStore = false;
    }

    private final void showSatisfied() {
        getTvGratitudeMessage().setVisibility(4);
        getBtnLeaveFeedback().setVisibility(4);
        FeedbackListener feedbackListener = getFeedbackListener();
        if (feedbackListener != null) {
            feedbackListener.setThankYouFinishing(true);
        }
        this.millisToFinish = FuelReadingHold.LOCK_WINDOW_MS;
        this.shouldOpenPlayStore = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getTimer().start();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        getTimer().cancel();
        super.onPause();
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
