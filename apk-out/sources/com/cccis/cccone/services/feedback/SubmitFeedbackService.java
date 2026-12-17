package com.cccis.cccone.services.feedback;

import com.cccis.cccone.services.workfile.GlobalErrors;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubmitFeedbackService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/services/feedback/SubmitFeedbackService;", "Lcom/cccis/cccone/services/feedback/ISubmitFeedbackService;", "submitFeedbackApi", "Lcom/cccis/cccone/services/feedback/SubmitFeedbackApi;", "userID", "", "<init>", "(Lcom/cccis/cccone/services/feedback/SubmitFeedbackApi;J)V", "submitFeedbackAsync", "Lcom/cccis/cccone/services/feedback/SubmitFeedbackResult;", "feedback", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "interpretException", "Lcom/cccis/cccone/services/feedback/FeedbackError;", "throwable", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SubmitFeedbackService implements ISubmitFeedbackService {
    public static final int $stable = 8;
    private final SubmitFeedbackApi submitFeedbackApi;
    private final long userID;

    /* JADX INFO: renamed from: com.cccis.cccone.services.feedback.SubmitFeedbackService$submitFeedbackAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: SubmitFeedbackService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.feedback.SubmitFeedbackService", f = "SubmitFeedbackService.kt", i = {0}, l = {36}, m = "submitFeedbackAsync", n = {"feedback"}, nl = {35}, s = {"L$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SubmitFeedbackService.this.submitFeedbackAsync(null, this);
        }
    }

    @Inject
    public SubmitFeedbackService(SubmitFeedbackApi submitFeedbackApi, long j) {
        Intrinsics.checkNotNullParameter(submitFeedbackApi, "submitFeedbackApi");
        this.submitFeedbackApi = submitFeedbackApi;
        this.userID = j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.services.feedback.ISubmitFeedbackService
    public Object submitFeedbackAsync(String str, Continuation<? super SubmitFeedbackResult> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objSubmitFeedbackAsync = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objSubmitFeedbackAsync);
                SubmitFeedbackApi submitFeedbackApi = this.submitFeedbackApi;
                SubmitFeedbackRequest submitFeedbackRequest = new SubmitFeedbackRequest(str, (int) this.userID, null);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                anonymousClass1.label = 1;
                objSubmitFeedbackAsync = submitFeedbackApi.submitFeedbackAsync(submitFeedbackRequest, anonymousClass1);
                if (objSubmitFeedbackAsync == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objSubmitFeedbackAsync);
            }
            ApiResult apiResult = (ApiResult) objSubmitFeedbackAsync;
            if (apiResult.hasError()) {
                return new SubmitFeedbackResult(null, new FeedbackError(FeedbackErrorType.Generic, new CCCBusinessLogicException(apiResult.errorMessage, apiResult.getErrorCode()), "submit-feedback-api failed on generic error."), 1, null);
            }
            return new SubmitFeedbackResult(Boxing.boxBoolean(true), null, 2, null);
        } catch (Throwable th) {
            return new SubmitFeedbackResult(null, interpretException(th), 1, null);
        }
    }

    private final FeedbackError interpretException(Throwable throwable) {
        if (ExceptionUtilExtensions.INSTANCE.isDeviceOfflineNetworkError(throwable)) {
            return new FeedbackError(GlobalErrors.NetworkError, throwable, null, 4, null);
        }
        return ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(throwable) ? new FeedbackError(GlobalErrors.Unauthed, throwable, null, 4, null) : new FeedbackError(FeedbackErrorType.Generic, throwable, null, 4, null);
    }
}
