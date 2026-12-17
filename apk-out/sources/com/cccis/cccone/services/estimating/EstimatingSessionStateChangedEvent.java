package com.cccis.cccone.services.estimating;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EstimatingSessionManager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/services/estimating/EstimatingSessionStateChangedEvent;", "", RemoteConfigConstants.ResponseFieldKey.STATE, "Lcom/cccis/cccone/services/estimating/EstimatingSessionState;", "<init>", "(Lcom/cccis/cccone/services/estimating/EstimatingSessionState;)V", "getState", "()Lcom/cccis/cccone/services/estimating/EstimatingSessionState;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EstimatingSessionStateChangedEvent {
    public static final int $stable = 0;
    private final EstimatingSessionState state;

    public EstimatingSessionStateChangedEvent(EstimatingSessionState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.state = state;
    }

    public final EstimatingSessionState getState() {
        return this.state;
    }
}
