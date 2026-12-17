package com.cccis.cccone.views.workFile.common;

import com.cccis.cccone.p002domainobjects.WorkFile;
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

/* JADX INFO: compiled from: WorkfileActivityBase.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.common.WorkfileActivityBase$onSaveInstanceState$1$1", f = "WorkfileActivityBase.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, nl = {41}, s = {}, v = 2)
final class WorkfileActivityBase$onSaveInstanceState$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ WorkFile $it;
    int label;
    final /* synthetic */ WorkfileActivityBase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkfileActivityBase$onSaveInstanceState$1$1(WorkfileActivityBase workfileActivityBase, WorkFile workFile, Continuation<? super WorkfileActivityBase$onSaveInstanceState$1$1> continuation) {
        super(2, continuation);
        this.this$0 = workfileActivityBase;
        this.$it = workFile;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkfileActivityBase$onSaveInstanceState$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkfileActivityBase$onSaveInstanceState$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (this.this$0.saveWorkfileToRepository(this.$it, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Tracer.traceInfo("Done saving workfile to repository", new Object[0]);
        } catch (Exception e) {
            Tracer.traceError(e, "Failed to save workfile to repo from saved instance state", new Object[0]);
        }
        return Unit.INSTANCE;
    }
}
