package com.cccis.cccone.views.vinScan.selectWorkfile;

import com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewModelKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SelectWorkfileViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController$onVehicleSelected$2$1", f = "SelectWorkfileViewController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class SelectWorkfileViewController$onVehicleSelected$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SelectWorkfileViewController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SelectWorkfileViewController$onVehicleSelected$2$1(SelectWorkfileViewController selectWorkfileViewController, Continuation<? super SelectWorkfileViewController$onVehicleSelected$2$1> continuation) {
        super(2, continuation);
        this.this$0 = selectWorkfileViewController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SelectWorkfileViewController$onVehicleSelected$2$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SelectWorkfileViewController$onVehicleSelected$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.loadingVC.setTitle(BaseVinScanStepViewModelKt.createOpportunityMsg);
            if (!this.this$0.loadingVC.isShowing()) {
                this.this$0.loadingVC.show();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
