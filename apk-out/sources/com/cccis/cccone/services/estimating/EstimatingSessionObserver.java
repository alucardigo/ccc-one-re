package com.cccis.cccone.services.estimating;

import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: EstimatingSessionObserver.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/services/estimating/EstimatingSessionObserver;", "", "workfileId", "", "eventBus", "Lcom/squareup/otto/Bus;", "estimatingSessionManager", "Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;", "<init>", "(JLcom/squareup/otto/Bus;Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;)V", "_sessionStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/cccis/cccone/services/estimating/EstimatingSessionState;", "sessionStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getSessionStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "setSessionStateFlow", "(Lkotlinx/coroutines/flow/StateFlow;)V", "onSessionStateChanged", "", "event", "Lcom/cccis/cccone/services/estimating/EstimatingSessionStateChangedEvent;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EstimatingSessionObserver {
    public static final int $stable = 8;
    private final MutableStateFlow<EstimatingSessionState> _sessionStateFlow;
    private StateFlow<EstimatingSessionState> sessionStateFlow;
    private final long workfileId;

    public EstimatingSessionObserver(long j, Bus eventBus, EstimatingSessionManager estimatingSessionManager) {
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(estimatingSessionManager, "estimatingSessionManager");
        this.workfileId = j;
        MutableStateFlow<EstimatingSessionState> MutableStateFlow = StateFlowKt.MutableStateFlow(estimatingSessionManager.getState(j));
        this._sessionStateFlow = MutableStateFlow;
        this.sessionStateFlow = FlowKt.asStateFlow(MutableStateFlow);
        eventBus.register(this);
    }

    public final StateFlow<EstimatingSessionState> getSessionStateFlow() {
        return this.sessionStateFlow;
    }

    public final void setSessionStateFlow(StateFlow<EstimatingSessionState> stateFlow) {
        Intrinsics.checkNotNullParameter(stateFlow, "<set-?>");
        this.sessionStateFlow = stateFlow;
    }

    @Subscribe
    public final void onSessionStateChanged(EstimatingSessionStateChangedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.workfileId == event.getState().getWorkfileId()) {
            this._sessionStateFlow.tryEmit(event.getState());
        }
    }
}
