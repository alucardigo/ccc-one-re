package com.cccis.cccone.views.feedback;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;
import com.cccis.cccone.R;
import com.cccis.cccone.app.BaseRFActivity;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertType;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.services.feedback.FeedbackError;
import com.cccis.cccone.services.feedback.SubmitFeedbackResult;
import com.cccis.cccone.services.workfile.GlobalErrors;
import com.cccis.cccone.views.AuthenticatedActivityComponent;
import com.cccis.cccone.views.feedback.analytics.FeedbackSource;
import com.cccis.cccone.views.feedback.analytics.TrackingKt;
import com.cccis.framework.core.android.objectModel.IDisposable;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.review.ReviewManager;
import com.google.android.play.core.review.ReviewManagerFactory;
import com.google.firebase.messaging.Constants;
import external.sdk.pendo.io.mozilla.javascript.ES6Iterator;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: FeedbackActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000m\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u001d\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u001f\u001a\u00020 H\u0002J\u001a\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u0014\u0010&\u001a\u0004\u0018\u00010%2\b\u0010'\u001a\u0004\u0018\u00010%H\u0016J\u0012\u0010(\u001a\u00020 2\b\u0010)\u001a\u0004\u0018\u00010*H\u0014J\u0010\u0010+\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u0007H\u0002J\b\u0010-\u001a\u00020 H\u0002J\b\u0010.\u001a\u00020 H\u0016J\u0010\u0010/\u001a\u00020 2\u0006\u00100\u001a\u00020\u0007H\u0016J\u0018\u00101\u001a\u0004\u0018\u00010\u000b2\u0006\u00100\u001a\u00020\u0007H\u0082@¢\u0006\u0002\u00102J\b\u00103\u001a\u00020 H\u0002J\b\u00104\u001a\u00020 H\u0002J\u0010\u00105\u001a\u00020 2\u0006\u00106\u001a\u000207H\u0002J\b\u00108\u001a\u00020 H\u0002J\b\u00109\u001a\u00020 H\u0016J\b\u0010:\u001a\u00020 H\u0016J\u0010\u0010;\u001a\u00020 2\u0006\u0010<\u001a\u00020=H\u0002J\b\u0010>\u001a\u00020 H\u0016J\b\u0010?\u001a\u00020 H\u0016J\b\u0010@\u001a\u00020 H\u0016J\b\u0010A\u001a\u00020 H\u0016J\b\u0010B\u001a\u00020 H\u0014J\u0010\u0010C\u001a\u00020 2\u0006\u0010D\u001a\u00020*H\u0014J\u0010\u0010E\u001a\u00020 2\u0006\u0010)\u001a\u00020*H\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0017\u001a\u00020\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u0019\u0010\u001aR\u0010\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001e¨\u0006F"}, d2 = {"Lcom/cccis/cccone/views/feedback/FeedbackActivity;", "Lcom/cccis/cccone/app/BaseRFActivity;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/cccis/cccone/views/feedback/FeedbackListener;", "<init>", "()V", "requestType", "", "feedbackSource", "Lcom/cccis/cccone/views/feedback/analytics/FeedbackSource;", "isThankYouFinishing", "", "()Z", "setThankYouFinishing", "(Z)V", FeedbackActivityKt.IS_APP_REVIEW_UI_DISPLAYING, "setAppReviewUIShowing", "vmFactory", "Lcom/cccis/cccone/views/feedback/SubmitFeedbackViewModelFactory;", "getVmFactory", "()Lcom/cccis/cccone/views/feedback/SubmitFeedbackViewModelFactory;", "vmFactory$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/cccis/cccone/views/feedback/SubmitFeedbackViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/feedback/SubmitFeedbackViewModel;", "viewModel$delegate", "backPressedCallback", "com/cccis/cccone/views/feedback/FeedbackActivity$backPressedCallback$1", "Lcom/cccis/cccone/views/feedback/FeedbackActivity$backPressedCallback$1;", "proceedWithDefaultBack", "", "inject", "instance", "", "component", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "createComponent", "parentComponent", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "loadByRequestType", "type", "showDiscardCommentDialog", "onCancel", "onSubmit", "feedback", "submitFeedback", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showSubmitFeedback", "showSatisfaction", "handleFeedbackError", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "showGratitude", "onLeaveFeedback", "onSatisfied", "showThankYou", "thankYouType", "Lcom/cccis/cccone/views/feedback/ThankYouCase;", "onDissatisfied", "onNeutral", "onAskMeLater", "launchGooglePlayReview", "onDestroy", "onSaveInstanceState", "outState", "onRestoreInstanceState", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FeedbackActivity extends BaseRFActivity implements CoroutineScope, FeedbackListener {
    public static final int $stable = 8;
    private FeedbackSource feedbackSource;
    private boolean isAppReviewUIShowing;
    private boolean isThankYouFinishing;
    private String requestType = "";

    /* JADX INFO: renamed from: vmFactory$delegate, reason: from kotlin metadata */
    private final Lazy vmFactory = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.feedback.FeedbackActivity$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FeedbackActivity.vmFactory_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.feedback.FeedbackActivity$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FeedbackActivity.viewModel_delegate$lambda$0(this.f$0);
        }
    });
    private final FeedbackActivity$backPressedCallback$1 backPressedCallback = new FeedbackActivity$backPressedCallback$1(this);

    /* JADX INFO: renamed from: com.cccis.cccone.views.feedback.FeedbackActivity$submitFeedback$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeedbackActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.feedback.FeedbackActivity", f = "FeedbackActivity.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {156}, m = "submitFeedback", n = {"feedback", "$this$letUsing$iv", "disposable$iv$iv", "loadingVC", "$i$f$letUsing", "$i$f$using", "$i$a$-letUsing-FeedbackActivity$submitFeedback$2"}, nl = {158}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2"}, v = 2)
    static final class C10661 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C10661(Continuation<? super C10661> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FeedbackActivity.this.submitFeedback(null, this);
        }
    }

    @Override // com.cccis.cccone.views.feedback.FeedbackListener
    /* JADX INFO: renamed from: isThankYouFinishing, reason: from getter */
    public boolean getIsThankYouFinishing() {
        return this.isThankYouFinishing;
    }

    @Override // com.cccis.cccone.views.feedback.FeedbackListener
    public void setThankYouFinishing(boolean z) {
        this.isThankYouFinishing = z;
    }

    @Override // com.cccis.cccone.views.feedback.FeedbackListener
    /* JADX INFO: renamed from: isAppReviewUIShowing, reason: from getter */
    public boolean getIsAppReviewUIShowing() {
        return this.isAppReviewUIShowing;
    }

    @Override // com.cccis.cccone.views.feedback.FeedbackListener
    public void setAppReviewUIShowing(boolean z) {
        this.isAppReviewUIShowing = z;
    }

    private final SubmitFeedbackViewModelFactory getVmFactory() {
        return (SubmitFeedbackViewModelFactory) this.vmFactory.getValue();
    }

    static final SubmitFeedbackViewModelFactory vmFactory_delegate$lambda$0() {
        return new SubmitFeedbackViewModelFactory();
    }

    static final SubmitFeedbackViewModel viewModel_delegate$lambda$0(FeedbackActivity feedbackActivity) {
        SubmitFeedbackViewModel submitFeedbackViewModel = (SubmitFeedbackViewModel) new ViewModelProvider(feedbackActivity, feedbackActivity.getVmFactory()).get(SubmitFeedbackViewModel.class);
        feedbackActivity.inject(submitFeedbackViewModel, feedbackActivity.getDaggerComponent());
        return submitFeedbackViewModel;
    }

    public final SubmitFeedbackViewModel getViewModel() {
        return (SubmitFeedbackViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void proceedWithDefaultBack() {
        this.backPressedCallback.setEnabled(false);
        getOnBackPressedDispatcher().onBackPressed();
        this.backPressedCallback.setEnabled(true);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, com.cccis.framework.core.common.dependencyInjection.IInjector
    public void inject(Object instance, IDaggerComponent component) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        super.inject(instance, component);
        if (component instanceof FeedbackComponent) {
            FeedbackComponent.INSTANCE.inject(instance, (FeedbackComponent) component);
        }
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, com.cccis.framework.core.common.dependencyInjection.IInjector
    public IDaggerComponent createComponent(IDaggerComponent parentComponent) {
        if (parentComponent instanceof AuthenticatedActivityComponent) {
            return ((AuthenticatedActivityComponent) parentComponent).getFeedbackComponentFactory().create();
        }
        return super.createComponent(parentComponent);
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getOnBackPressedDispatcher().addCallback(this, this.backPressedCallback);
        setContentView(R.layout.activity_comment_box);
        EdgeToEdgeUtil.INSTANCE.configureSystemBarsColor(this, R.color.white, false);
        Toolbar toolbar = getToolbar();
        if (toolbar != null) {
            toolbar.setVisibility(8);
        }
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        Object obj = extras.get(FeedbackActivityKt.FEEDBACK_TYPE_KEY);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        this.requestType = (String) obj;
        this.feedbackSource = TrackingKt.toFeedbackSource((Integer) extras.get(FeedbackActivityKt.FEEDBACK_SOURCE_KEY));
        if (savedInstanceState != null || loadByRequestType(this.requestType)) {
            return;
        }
        throw new IllegalStateException("unknown request type: " + this.requestType);
    }

    private final boolean loadByRequestType(String type) {
        if (Intrinsics.areEqual(type, FeedbackActivityKt.SATISFACTION_TYPE)) {
            showSatisfaction();
            return true;
        }
        if (!Intrinsics.areEqual(type, FeedbackActivityKt.SUBMIT_FEEDBACK_TYPE)) {
            return false;
        }
        showSubmitFeedback();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDiscardCommentDialog() {
        getAppDialog().displayNegativePositivePickerDialog(R.string.discard_feedback, (CharSequence) null, R.string.continueEditing, R.string.discardButton, new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.feedback.FeedbackActivity$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                FeedbackActivity.showDiscardCommentDialog$lambda$0(this.f$0, dialogInterface, i);
            }
        });
    }

    static final void showDiscardCommentDialog$lambda$0(FeedbackActivity feedbackActivity, DialogInterface dialogInterface, int i) {
        if (i != -1) {
            return;
        }
        dialogInterface.dismiss();
        feedbackActivity.proceedWithDefaultBack();
    }

    @Override // com.cccis.cccone.views.feedback.FeedbackListener
    public void onCancel() {
        this.backPressedCallback.handleOnBackPressed();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.feedback.FeedbackActivity$onSubmit$1, reason: invalid class name */
    /* JADX INFO: compiled from: FeedbackActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.feedback.FeedbackActivity$onSubmit$1", f = "FeedbackActivity.kt", i = {1}, l = {138, 145}, m = "invokeSuspend", n = {ES6Iterator.DONE_PROPERTY}, nl = {140, 146}, s = {"L$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $feedback;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$feedback = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FeedbackActivity.this.new AnonymousClass1(this.$feedback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0063, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(150, r5) == r0) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.lang.Throwable {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                java.lang.Object r0 = r5.L$0
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                kotlin.ResultKt.throwOnFailure(r6)
                goto L66
            L16:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1e:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L35
            L22:
                kotlin.ResultKt.throwOnFailure(r6)
                com.cccis.cccone.views.feedback.FeedbackActivity r6 = com.cccis.cccone.views.feedback.FeedbackActivity.this
                java.lang.String r1 = r5.$feedback
                r4 = r5
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r5.label = r3
                java.lang.Object r6 = com.cccis.cccone.views.feedback.FeedbackActivity.access$submitFeedback(r6, r1, r4)
                if (r6 != r0) goto L35
                goto L65
            L35:
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
                if (r1 == 0) goto L6b
                com.cccis.cccone.views.feedback.FeedbackActivity r1 = com.cccis.cccone.views.feedback.FeedbackActivity.this
                com.cccis.cccone.views.feedback.analytics.FeedbackSource r1 = com.cccis.cccone.views.feedback.FeedbackActivity.access$getFeedbackSource$p(r1)
                if (r1 == 0) goto L52
                com.cccis.cccone.views.feedback.FeedbackActivity r3 = com.cccis.cccone.views.feedback.FeedbackActivity.this
                com.cccis.cccone.views.feedback.SubmitFeedbackViewModel r3 = r3.getViewModel()
                r3.trackSubmitFeedbackEvent(r1)
            L52:
                r1 = r5
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r5.L$0 = r6
                r5.label = r2
                r2 = 150(0x96, double:7.4E-322)
                java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r2, r1)
                if (r6 != r0) goto L66
            L65:
                return r0
            L66:
                com.cccis.cccone.views.feedback.FeedbackActivity r5 = com.cccis.cccone.views.feedback.FeedbackActivity.this
                com.cccis.cccone.views.feedback.FeedbackActivity.access$showGratitude(r5)
            L6b:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.feedback.FeedbackActivity.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.cccis.cccone.views.feedback.FeedbackListener
    public void onSubmit(String feedback) {
        Intrinsics.checkNotNullParameter(feedback, "feedback");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(feedback, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x00a6 A[Catch: all -> 0x0043, Exception -> 0x0046, TRY_LEAVE, TryCatch #1 {all -> 0x0043, blocks: (B:12:0x003f, B:26:0x0096, B:28:0x00a6, B:31:0x00af, B:38:0x00c9), top: B:49:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00af A[Catch: all -> 0x0043, Exception -> 0x0046, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0043, blocks: (B:12:0x003f, B:26:0x0096, B:28:0x00a6, B:31:0x00af, B:38:0x00c9), top: B:49:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v1, types: [com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [com.cccis.framework.core.android.objectModel.IDisposable] */
    /* JADX WARN: Type inference failed for: r11v6, types: [com.cccis.framework.core.android.objectModel.IDisposable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.cccis.framework.core.android.objectModel.IDisposable] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.cccis.framework.core.android.objectModel.IDisposable] */
    public final Object submitFeedback(String str, Continuation<? super Boolean> continuation) throws Throwable {
        C10661 c10661;
        LoadingViewController loadingViewControllerCreate;
        ?? r1;
        Exception e;
        LoadingViewController loadingViewController;
        ?? r2;
        ?? r3;
        ?? r4;
        SubmitFeedbackResult submitFeedbackResult;
        if (continuation instanceof C10661) {
            c10661 = (C10661) continuation;
            if ((c10661.label & Integer.MIN_VALUE) != 0) {
                c10661.label -= Integer.MIN_VALUE;
            } else {
                c10661 = new C10661(continuation);
            }
        } else {
            c10661 = new C10661(continuation);
        }
        Object obj = c10661.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10661.label;
        Boolean bool = null;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    loadingViewControllerCreate = LoadingViewController.INSTANCE.create(this, "Submitting, please wait...");
                    try {
                        LoadingViewController loadingViewController2 = loadingViewControllerCreate;
                        loadingViewController2.show();
                        try {
                            CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                            FeedbackActivity$submitFeedback$2$result$1 feedbackActivity$submitFeedback$2$result$1 = new FeedbackActivity$submitFeedback$2$result$1(this, str, null);
                            c10661.L$0 = SpillingKt.nullOutSpilledVariable(str);
                            c10661.L$1 = SpillingKt.nullOutSpilledVariable(loadingViewControllerCreate);
                            c10661.L$2 = loadingViewControllerCreate;
                            c10661.L$3 = loadingViewController2;
                            c10661.I$0 = 0;
                            c10661.I$1 = 0;
                            c10661.I$2 = 0;
                            c10661.label = 1;
                            Object objWithContext = BuildersKt.withContext(coroutineDispatcher, feedbackActivity$submitFeedback$2$result$1, c10661);
                            if (objWithContext == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r2 = loadingViewControllerCreate;
                            obj = objWithContext;
                            loadingViewController = loadingViewController2;
                            submitFeedbackResult = (SubmitFeedbackResult) obj;
                            if (Intrinsics.areEqual(submitFeedbackResult.getResult(), Boxing.boxBoolean(true))) {
                                FeedbackError error = submitFeedbackResult.getError();
                                Intrinsics.checkNotNull(error, "null cannot be cast to non-null type kotlin.Throwable");
                                handleFeedbackError(error);
                                r3 = r2;
                                LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
                                r4 = r3;
                            } else {
                                Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                                LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
                                bool = boolBoxBoolean;
                                r4 = r2;
                            }
                        } catch (Exception e2) {
                            r1 = loadingViewControllerCreate;
                            e = e2;
                            loadingViewController = loadingViewController2;
                            handleFeedbackError(e);
                            r3 = r1;
                        } catch (Throwable th) {
                            th = th;
                            str = loadingViewController2;
                            LoadingViewController.hide$default(str, false, null, 3, null);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        loadingViewControllerCreate.dispose();
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i2 = c10661.I$2;
                    int i3 = c10661.I$1;
                    int i4 = c10661.I$0;
                    loadingViewController = (LoadingViewController) c10661.L$3;
                    r1 = (IDisposable) c10661.L$2;
                    try {
                        ResultKt.throwOnFailure(obj);
                        r2 = r1;
                        submitFeedbackResult = (SubmitFeedbackResult) obj;
                        if (Intrinsics.areEqual(submitFeedbackResult.getResult(), Boxing.boxBoolean(true))) {
                            FeedbackError error2 = submitFeedbackResult.getError();
                            Intrinsics.checkNotNull(error2, "null cannot be cast to non-null type kotlin.Throwable");
                            handleFeedbackError(error2);
                            r3 = r2;
                            LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
                            r4 = r3;
                        } else {
                            Boolean boolBoxBoolean2 = Boxing.boxBoolean(true);
                            LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
                            bool = boolBoxBoolean2;
                            r4 = r2;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        handleFeedbackError(e);
                        r3 = r1;
                    }
                }
                r4.dispose();
                return bool;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            loadingViewControllerCreate = coroutine_suspended;
        }
    }

    private final void showSubmitFeedback() {
        FeedbackActivityKt.setWhiteStatusBar(this);
        this.requestType = FeedbackActivityKt.SUBMIT_FEEDBACK_TYPE;
        getSupportFragmentManager().beginTransaction().add(R.id.container, FeedbackSubmitFragment.INSTANCE.newInstance(), FeedbackSubmitFragment.TAG).commit();
    }

    private final void showSatisfaction() {
        FeedbackActivityKt.setBlueStatusBar(this);
        this.requestType = FeedbackActivityKt.SATISFACTION_TYPE;
        getSupportFragmentManager().beginTransaction().add(R.id.container, SatisfactionFragment.INSTANCE.newInstance(), SatisfactionFragment.TAG).commit();
    }

    private final void handleFeedbackError(Throwable error) {
        boolean z = error instanceof FeedbackError;
        if (z && ((FeedbackError) error).getType() == GlobalErrors.NetworkError) {
            getAppDialog().displayAlertBar(FeedbackActivityKt.FEEDBACK_OFFLINE_ERROR_MESSAGE, ErrorAlertType.InternetConnection.toString());
            return;
        }
        if (z) {
            FeedbackError feedbackError = (FeedbackError) error;
            if (feedbackError.getThrowable() != null) {
                error = feedbackError.getThrowable();
            }
        }
        String message = error.getMessage();
        if (message == null) {
            message = error.toString();
        }
        getAppDialog().displayError(error, message, FeedbackActivityKt.FEEDBACK_SUBMIT_ERROR_TITLE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showGratitude() {
        FeedbackActivityKt.setBlueStatusBar(this);
        getSupportFragmentManager().beginTransaction().setCustomAnimations(com.cccis.framework.ui.R.anim.slide_in_right, com.cccis.framework.ui.R.anim.slide_out_left).replace(R.id.container, FeedbackThankYouFragment.INSTANCE.newInstance(ThankYouCase.Regular.ordinal()), FeedbackThankYouFragment.TAG).commit();
    }

    @Override // com.cccis.cccone.views.feedback.FeedbackListener
    public void onLeaveFeedback() {
        FeedbackActivityKt.setWhiteStatusBar(this);
        getSupportFragmentManager().beginTransaction().setCustomAnimations(com.cccis.framework.ui.R.anim.slide_in_right, com.cccis.framework.ui.R.anim.slide_out_left).replace(R.id.container, FeedbackSubmitFragment.INSTANCE.newInstance(), FeedbackSubmitFragment.TAG).commit();
    }

    @Override // com.cccis.cccone.views.feedback.FeedbackListener
    public void onSatisfied() {
        showThankYou(ThankYouCase.Satisfied);
    }

    private final void showThankYou(ThankYouCase thankYouType) {
        getViewModel().setFeedbackSuccessReviewDate();
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C10651(thankYouType, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.feedback.FeedbackActivity$showThankYou$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeedbackActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.feedback.FeedbackActivity$showThankYou$1", f = "FeedbackActivity.kt", i = {}, l = {226}, m = "invokeSuspend", n = {}, nl = {228}, s = {}, v = 2)
    static final class C10651 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ThankYouCase $thankYouType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10651(ThankYouCase thankYouCase, Continuation<? super C10651> continuation) {
            super(2, continuation);
            this.$thankYouType = thankYouCase;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FeedbackActivity.this.new C10651(this.$thankYouType, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10651) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(150L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            FeedbackActivity.this.getSupportFragmentManager().beginTransaction().setCustomAnimations(com.cccis.framework.ui.R.anim.slide_in_right, com.cccis.framework.ui.R.anim.slide_out_left).replace(R.id.container, FeedbackThankYouFragment.INSTANCE.newInstance(this.$thankYouType.ordinal()), FeedbackThankYouFragment.TAG).commit();
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.views.feedback.FeedbackListener
    public void onDissatisfied() {
        showThankYou(ThankYouCase.Feedback);
    }

    @Override // com.cccis.cccone.views.feedback.FeedbackListener
    public void onNeutral() {
        showThankYou(ThankYouCase.Feedback);
    }

    @Override // com.cccis.cccone.views.feedback.FeedbackListener
    public void onAskMeLater() {
        getViewModel().trackReviewPostponedEvent();
        getViewModel().setAskMeLaterReviewDate();
        finishAfterTransition();
    }

    @Override // com.cccis.cccone.views.feedback.FeedbackListener
    public void launchGooglePlayReview() {
        if (getIsAppReviewUIShowing()) {
            return;
        }
        try {
            Tracer.traceInfo("Launching Google play app review dialog...", new Object[0]);
            final ReviewManager reviewManagerCreate = ReviewManagerFactory.create(this);
            Intrinsics.checkNotNullExpressionValue(reviewManagerCreate, "create(...)");
            Task<ReviewInfo> taskRequestReviewFlow = reviewManagerCreate.requestReviewFlow();
            Intrinsics.checkNotNullExpressionValue(taskRequestReviewFlow, "requestReviewFlow(...)");
            setAppReviewUIShowing(true);
            Intrinsics.checkNotNull(taskRequestReviewFlow.addOnCompleteListener(new OnCompleteListener() { // from class: com.cccis.cccone.views.feedback.FeedbackActivity$$ExternalSyntheticLambda1
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    FeedbackActivity.launchGooglePlayReview$lambda$0(reviewManagerCreate, this, task);
                }
            }));
        } catch (Exception e) {
            Tracer.traceError(e, "There was a problem launching the Google in App Review UI", new Object[0]);
            finishAfterTransition();
            setAppReviewUIShowing(false);
        }
    }

    static final void launchGooglePlayReview$lambda$0(ReviewManager reviewManager, final FeedbackActivity feedbackActivity, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isSuccessful()) {
            Task<Void> taskLaunchReviewFlow = reviewManager.launchReviewFlow(feedbackActivity, (ReviewInfo) task.getResult());
            Intrinsics.checkNotNullExpressionValue(taskLaunchReviewFlow, "launchReviewFlow(...)");
            taskLaunchReviewFlow.addOnCompleteListener(new OnCompleteListener() { // from class: com.cccis.cccone.views.feedback.FeedbackActivity$$ExternalSyntheticLambda2
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task2) {
                    FeedbackActivity.launchGooglePlayReview$lambda$0$0(this.f$0, task2);
                }
            });
        } else {
            Tracer.traceWarning("There was some problem requesting the app review request info from Google play.", new Object[0]);
            feedbackActivity.finishAfterTransition();
            feedbackActivity.setAppReviewUIShowing(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchGooglePlayReview$lambda$0$0(FeedbackActivity feedbackActivity, Task task) {
        Intrinsics.checkNotNullParameter(task, "<unused var>");
        Tracer.traceInfo("User has completed the App Review with Google play", new Object[0]);
        feedbackActivity.finishAfterTransition();
        feedbackActivity.setAppReviewUIShowing(false);
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        JobKt__JobKt.cancel$default(getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        super.onDestroy();
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        if (!StringsKt.isBlank(getViewModel().getFeedback())) {
            outState.putString(FeedbackActivityKt.FEEDBACK_SAVED_STATE_KEY, getViewModel().getFeedback());
        }
        outState.putBoolean(FeedbackActivityKt.IS_APP_REVIEW_UI_DISPLAYING, getIsAppReviewUIShowing());
        outState.putString(FeedbackActivityKt.FEEDBACK_TYPE_KEY, this.requestType);
        FeedbackSource feedbackSource = this.feedbackSource;
        if (feedbackSource != null) {
            outState.putInt(FeedbackActivityKt.FEEDBACK_SOURCE_KEY, feedbackSource.ordinal());
        }
        outState.putBoolean(FeedbackActivityKt.IS_THANK_YOU_FINISHING_KEY, getIsThankYouFinishing());
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        SubmitFeedbackViewModel viewModel = getViewModel();
        String string = savedInstanceState.getString(FeedbackActivityKt.FEEDBACK_SAVED_STATE_KEY);
        if (string == null) {
            string = "";
        }
        viewModel.setFeedback(string);
        String string2 = savedInstanceState.getString(FeedbackActivityKt.FEEDBACK_TYPE_KEY, this.requestType);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.requestType = string2;
        setAppReviewUIShowing(savedInstanceState.getBoolean(FeedbackActivityKt.IS_APP_REVIEW_UI_DISPLAYING));
        this.feedbackSource = TrackingKt.toFeedbackSource((Integer) savedInstanceState.get(FeedbackActivityKt.FEEDBACK_SOURCE_KEY));
        Object obj = savedInstanceState.get(FeedbackActivityKt.IS_THANK_YOU_FINISHING_KEY);
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        setThankYouFinishing(bool != null ? bool.booleanValue() : false);
        if ((getIsThankYouFinishing() || !loadByRequestType(this.requestType)) && !getIsAppReviewUIShowing()) {
            finishAfterTransition();
        }
    }
}
