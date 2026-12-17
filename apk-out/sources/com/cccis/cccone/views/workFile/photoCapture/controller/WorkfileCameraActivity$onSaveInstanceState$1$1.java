package com.cccis.cccone.views.workFile.photoCapture.controller;

import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.framework.core.common.api.Tracer;
import external.sdk.pendo.io.mozilla.javascript.Token;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.NonCancellable;

/* JADX INFO: compiled from: WorkfileCameraActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraActivity$onSaveInstanceState$1$1", f = "WorkfileCameraActivity.kt", i = {}, l = {Token.TEMPLATE_CHARS}, m = "invokeSuspend", n = {}, nl = {174}, s = {}, v = 2)
final class WorkfileCameraActivity$onSaveInstanceState$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ WorkFile $it;
    int label;
    final /* synthetic */ WorkfileCameraActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkfileCameraActivity$onSaveInstanceState$1$1(WorkfileCameraActivity workfileCameraActivity, WorkFile workFile, Continuation<? super WorkfileCameraActivity$onSaveInstanceState$1$1> continuation) {
        super(2, continuation);
        this.this$0 = workfileCameraActivity;
        this.$it = workFile;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkfileCameraActivity$onSaveInstanceState$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkfileCameraActivity$onSaveInstanceState$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass1(this.this$0, this.$it, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e) {
            Tracer.traceError(e, "Failed to save workfile to repo from saved instance state", new Object[0]);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraActivity$onSaveInstanceState$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileCameraActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraActivity$onSaveInstanceState$1$1$1", f = "WorkfileCameraActivity.kt", i = {}, l = {Token.TEMPLATE_LITERAL_SUBST}, m = "invokeSuspend", n = {}, nl = {Token.TAGGED_TEMPLATE_LITERAL}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WorkFile $it;
        int label;
        final /* synthetic */ WorkfileCameraActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(WorkfileCameraActivity workfileCameraActivity, WorkFile workFile, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = workfileCameraActivity;
            this.$it = workFile;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$it, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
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
            return Unit.INSTANCE;
        }
    }
}
