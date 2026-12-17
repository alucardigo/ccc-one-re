package com.cccis.cccone.views.main;

import com.cccis.cccone.xrfmobile.core.pendo.PendoSessionData;
import com.cccis.framework.core.common.api.Tracer;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/xrfmobile/core/pendo/PendoSessionData;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.main.ApplicationLoader$startPendoSessionTask$1", f = "ApplicationLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class ApplicationLoader$startPendoSessionTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PendoSessionData>, Object> {
    final /* synthetic */ boolean $pendoIsEnabled;
    int label;
    final /* synthetic */ ApplicationLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ApplicationLoader$startPendoSessionTask$1(boolean z, ApplicationLoader applicationLoader, Continuation<? super ApplicationLoader$startPendoSessionTask$1> continuation) {
        super(2, continuation);
        this.$pendoIsEnabled = z;
        this.this$0 = applicationLoader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ApplicationLoader$startPendoSessionTask$1(this.$pendoIsEnabled, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PendoSessionData> continuation) {
        return ((ApplicationLoader$startPendoSessionTask$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (!this.$pendoIsEnabled) {
            return null;
        }
        try {
            return this.this$0.pendoService.startPendoSession();
        } catch (Exception e) {
            Tracer.traceError(e, "failed to get Pendo session data and start the session", new Object[0]);
            return null;
        }
    }
}
