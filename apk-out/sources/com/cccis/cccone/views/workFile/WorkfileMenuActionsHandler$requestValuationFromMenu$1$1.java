package com.cccis.cccone.views.workFile;

import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkfileMenuActionsHandler.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.WorkfileMenuActionsHandler$requestValuationFromMenu$1$1", f = "WorkfileMenuActionsHandler.kt", i = {0, 1, 1, 2, 3}, l = {265, 267, 277, 292}, m = "invokeSuspend", n = {"sharedWorkfileVM", "sharedWorkfileVM", "model", "ex", "ex"}, nl = {267, 269, 278, 294}, s = {"L$0", "L$0", "L$1", "L$0", "L$0"}, v = 2)
final class WorkfileMenuActionsHandler$requestValuationFromMenu$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LoadingViewController $dialog;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ WorkfileMenuActionsHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkfileMenuActionsHandler$requestValuationFromMenu$1$1(WorkfileMenuActionsHandler workfileMenuActionsHandler, LoadingViewController loadingViewController, Continuation<? super WorkfileMenuActionsHandler$requestValuationFromMenu$1$1> continuation) {
        super(2, continuation);
        this.this$0 = workfileMenuActionsHandler;
        this.$dialog = loadingViewController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkfileMenuActionsHandler$requestValuationFromMenu$1$1(this.this$0, this.$dialog, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkfileMenuActionsHandler$requestValuationFromMenu$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0132, code lost:
    
        if (r11.$dialog.hideAsync(r11) == r0) goto L41;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.WorkfileMenuActionsHandler$requestValuationFromMenu$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
