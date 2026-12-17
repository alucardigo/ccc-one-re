package com.cccis.cccone.views.feedback;

import com.cccis.cccone.services.feedback.SubmitFeedbackResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FeedbackActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/services/feedback/SubmitFeedbackResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.feedback.FeedbackActivity$submitFeedback$2$result$1", f = "FeedbackActivity.kt", i = {}, l = {156}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
final class FeedbackActivity$submitFeedback$2$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SubmitFeedbackResult>, Object> {
    final /* synthetic */ String $feedback;
    int label;
    final /* synthetic */ FeedbackActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FeedbackActivity$submitFeedback$2$result$1(FeedbackActivity feedbackActivity, String str, Continuation<? super FeedbackActivity$submitFeedback$2$result$1> continuation) {
        super(2, continuation);
        this.this$0 = feedbackActivity;
        this.$feedback = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedbackActivity$submitFeedback$2$result$1(this.this$0, this.$feedback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SubmitFeedbackResult> continuation) {
        return ((FeedbackActivity$submitFeedback$2$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        this.label = 1;
        Object objSubmitFeedbackAsync = this.this$0.getViewModel().submitFeedbackAsync(this.$feedback, this);
        return objSubmitFeedbackAsync == coroutine_suspended ? coroutine_suspended : objSubmitFeedbackAsync;
    }
}
