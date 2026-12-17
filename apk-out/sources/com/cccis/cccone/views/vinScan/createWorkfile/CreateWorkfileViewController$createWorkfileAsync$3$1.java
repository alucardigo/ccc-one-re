package com.cccis.cccone.views.vinScan.createWorkfile;

import com.cccis.cccone.p002domainobjects.WorkFile;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CreateWorkfileViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController$createWorkfileAsync$3$1", f = "CreateWorkfileViewController.kt", i = {}, l = {285}, m = "invokeSuspend", n = {}, nl = {286}, s = {}, v = 2)
final class CreateWorkfileViewController$createWorkfileAsync$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ WorkFile $workfile;
    int label;
    final /* synthetic */ CreateWorkfileViewController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CreateWorkfileViewController$createWorkfileAsync$3$1(CreateWorkfileViewController createWorkfileViewController, WorkFile workFile, Continuation<? super CreateWorkfileViewController$createWorkfileAsync$3$1> continuation) {
        super(2, continuation);
        this.this$0 = createWorkfileViewController;
        this.$workfile = workFile;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CreateWorkfileViewController$createWorkfileAsync$3$1(this.this$0, this.$workfile, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CreateWorkfileViewController$createWorkfileAsync$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (this.this$0.launchWorkfileAsync(this.$workfile, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.this$0.getSharedPref().newWorkFileCreated();
        return Unit.INSTANCE;
    }
}
