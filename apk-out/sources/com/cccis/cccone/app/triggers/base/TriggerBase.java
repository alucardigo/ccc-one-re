package com.cccis.cccone.app.triggers.base;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: TriggerBase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\rR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/app/triggers/base/TriggerBase;", "Lcom/cccis/cccone/app/triggers/base/ITrigger;", "<init>", "()V", "_triggered", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "triggered", "Lkotlinx/coroutines/flow/Flow;", "getTriggered", "()Lkotlinx/coroutines/flow/Flow;", "trigger", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class TriggerBase implements ITrigger {
    public static final int $stable = 8;
    private final MutableStateFlow<Boolean> _triggered = StateFlowKt.MutableStateFlow(false);

    @Override // com.cccis.cccone.app.triggers.base.ITrigger
    public Flow<Boolean> getTriggered() {
        return FlowKt.asStateFlow(this._triggered);
    }

    public final Object trigger(Continuation<? super Unit> continuation) {
        if (!this._triggered.getValue().booleanValue()) {
            Object objEmit = this._triggered.emit(Boxing.boxBoolean(true), continuation);
            return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
