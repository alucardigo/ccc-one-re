package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common;

import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: SopItemBaseModels.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseModel$onSopItemUpdated$1$1", f = "SopItemBaseModels.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, nl = {109}, s = {}, v = 2)
final class SopItemDetailBaseModel$onSopItemUpdated$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SopItemUpdateResult $result;
    final /* synthetic */ WorkFile $workfile;
    int label;
    final /* synthetic */ SopItemDetailBaseModel<VM, F> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SopItemDetailBaseModel$onSopItemUpdated$1$1(SopItemDetailBaseModel<VM, F> sopItemDetailBaseModel, SopItemUpdateResult sopItemUpdateResult, WorkFile workFile, Continuation<? super SopItemDetailBaseModel$onSopItemUpdated$1$1> continuation) {
        super(2, continuation);
        this.this$0 = sopItemDetailBaseModel;
        this.$result = sopItemUpdateResult;
        this.$workfile = workFile;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SopItemDetailBaseModel$onSopItemUpdated$1$1(this.this$0, this.$result, this.$workfile, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SopItemDetailBaseModel$onSopItemUpdated$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(300L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        SopItemDetailBaseFragment fragment = this.this$0.getFragment();
        if (fragment != null) {
            int sopItemID = this.this$0.getSopItemID();
            WorkFileAttachment attachment = this.$result.getAttachment();
            fragment.endActivity(sopItemID, attachment != null ? attachment.guid : null, this.this$0.onWorkfileSave(this.$result, this.$workfile));
        }
        return Unit.INSTANCE;
    }
}
