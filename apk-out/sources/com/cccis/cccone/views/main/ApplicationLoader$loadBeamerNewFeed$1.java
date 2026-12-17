package com.cccis.cccone.views.main;

import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.services.beamer.BeamerFeedResponse;
import com.cccis.framework.core.common.api.Tracer;
import external.sdk.pendo.io.mozilla.javascript.Context;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ApplicationLoader.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/services/beamer/BeamerFeedResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.main.ApplicationLoader$loadBeamerNewFeed$1", f = "ApplicationLoader.kt", i = {}, l = {Context.VERSION_1_8}, m = "invokeSuspend", n = {}, nl = {181}, s = {}, v = 2)
final class ApplicationLoader$loadBeamerNewFeed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BeamerFeedResponse>, Object> {
    int label;
    final /* synthetic */ ApplicationLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ApplicationLoader$loadBeamerNewFeed$1(ApplicationLoader applicationLoader, Continuation<? super ApplicationLoader$loadBeamerNewFeed$1> continuation) {
        super(2, continuation);
        this.this$0 = applicationLoader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ApplicationLoader$loadBeamerNewFeed$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BeamerFeedResponse> continuation) {
        return ((ApplicationLoader$loadBeamerNewFeed$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = this.this$0.beamerFeedViewModel.getNotificationFeedInfo(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (BeamerFeedResponse) obj;
        } catch (Exception e) {
            String localizedMessage = e.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = e.getMessage();
            }
            Tracer.traceWarning("failed to get beamer unread count info: " + localizedMessage, new Object[0]);
            this.this$0.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_HOME, EventNames.EVENT_NAME_BEAMER_API_ERROR, null);
            return null;
        }
    }
}
