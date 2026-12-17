package com.cccis.cccone.services.estimating;

import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.common.api.Tracer;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.squareup.otto.Bus;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: EstimatingSessionManager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\bJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\bJ\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\bJ\u0016\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0011J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\bJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\f\u001a\u00020\bJ\u0006\u0010\u0017\u001a\u00020\u000bJ\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;", "", "eventBus", "Lcom/squareup/otto/Bus;", "<init>", "(Lcom/squareup/otto/Bus;)V", "sessions", "", "", "Lcom/cccis/cccone/services/estimating/EstimatingSessionState;", "onSessionOpened", "", "workfileId", "sessionId", "", "onSessionClosed", "isSessionStateDirty", "", "isSessionOpened", "setSessionStateIsDirty", "isDirty", "getState", "getSessionID", "clearAll", "fireOnStateChangedEvent", RemoteConfigConstants.ResponseFieldKey.STATE, "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EstimatingSessionManager {
    public static final int $stable = 8;
    private final Bus eventBus;
    private Map<Long, EstimatingSessionState> sessions;

    public EstimatingSessionManager(Bus eventBus) {
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        this.eventBus = eventBus;
        this.sessions = new LinkedHashMap();
    }

    public final void onSessionOpened(long workfileId, String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Tracer.traceDebugC("Eaas-Session", "EaaS Session OPENED [workfileId=" + workfileId + ", sessionId=" + sessionId + "]", new Object[0]);
        EstimatingSessionState estimatingSessionState = new EstimatingSessionState(workfileId, sessionId, true, false);
        this.sessions.put(Long.valueOf(workfileId), estimatingSessionState);
        fireOnStateChangedEvent(estimatingSessionState);
    }

    public final void onSessionClosed(long workfileId) {
        Tracer.traceDebugC("Eaas-Session", "EaaS Session CLOSED [workfileId=" + workfileId + "]", new Object[0]);
        EstimatingSessionState estimatingSessionState = this.sessions.get(Long.valueOf(workfileId));
        if (estimatingSessionState != null) {
            fireOnStateChangedEvent(EstimatingSessionState.copy$default(estimatingSessionState, 0L, null, false, false, 11, null));
        }
        this.sessions.remove(Long.valueOf(workfileId));
    }

    public final boolean isSessionStateDirty(long workfileId) {
        EstimatingSessionState estimatingSessionState = this.sessions.get(Long.valueOf(workfileId));
        return estimatingSessionState != null && estimatingSessionState.isDirty();
    }

    public final boolean isSessionOpened(long workfileId) {
        return this.sessions.containsKey(Long.valueOf(workfileId));
    }

    public final void setSessionStateIsDirty(long workfileId, boolean isDirty) {
        EstimatingSessionState estimatingSessionState = this.sessions.get(Long.valueOf(workfileId));
        if (estimatingSessionState != null) {
            this.sessions.put(Long.valueOf(workfileId), EstimatingSessionState.copy$default(estimatingSessionState, 0L, null, false, isDirty, 7, null));
        }
    }

    public final EstimatingSessionState getState(long workfileId) {
        return this.sessions.get(Long.valueOf(workfileId));
    }

    public final String getSessionID(long workfileId) {
        EstimatingSessionState estimatingSessionState = this.sessions.get(Long.valueOf(workfileId));
        if (estimatingSessionState != null) {
            return estimatingSessionState.getSessionId();
        }
        return null;
    }

    public final void clearAll() {
        this.sessions.clear();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.estimating.EstimatingSessionManager$fireOnStateChangedEvent$1, reason: invalid class name */
    /* JADX INFO: compiled from: EstimatingSessionManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.estimating.EstimatingSessionManager$fireOnStateChangedEvent$1", f = "EstimatingSessionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ EstimatingSessionState $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(EstimatingSessionState estimatingSessionState, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$state = estimatingSessionState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EstimatingSessionManager.this.new AnonymousClass1(this.$state, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                EstimatingSessionManager.this.eventBus.post(new EstimatingSessionStateChangedEvent(this.$state));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final void fireOnStateChangedEvent(EstimatingSessionState state) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new AnonymousClass1(state, null), 3, null);
    }
}
