package com.cccis.cccone.rfmobilex.fusionai.domainObjects;

import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: FusionAISessionCache.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006H\u0016J\b\u0010\u000e\u001a\u00020\fH\u0016J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAISessionCache;", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/IFusionAISessionCache;", "<init>", "()V", "_sessionState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAISessionState;", "sessionState", "Lkotlinx/coroutines/flow/StateFlow;", "getSessionState", "()Lkotlinx/coroutines/flow/StateFlow;", "updateState", "", "newState", "clear", "addPredictionPhoto", "photoGuid", "", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FusionAISessionCache implements IFusionAISessionCache {
    private final MutableStateFlow<FusionAISessionState> _sessionState;
    private final StateFlow<FusionAISessionState> sessionState;

    public FusionAISessionCache() {
        MutableStateFlow<FusionAISessionState> MutableStateFlow = StateFlowKt.MutableStateFlow(new FusionAISessionState(false, false, false, false, (List) null, 31, (DefaultConstructorMarker) null));
        this._sessionState = MutableStateFlow;
        this.sessionState = FlowKt.asStateFlow(MutableStateFlow);
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.domainObjects.IFusionAISessionCache
    public StateFlow<FusionAISessionState> getSessionState() {
        return this.sessionState;
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.domainObjects.IFusionAISessionCache
    public void updateState(FusionAISessionState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        this._sessionState.setValue(newState);
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.domainObjects.IFusionAISessionCache
    public void clear() {
        this._sessionState.setValue(new FusionAISessionState(false, false, false, false, (List) null, 31, (DefaultConstructorMarker) null));
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.domainObjects.IFusionAISessionCache
    public void addPredictionPhoto(String photoGuid) {
        Intrinsics.checkNotNullParameter(photoGuid, "photoGuid");
        FusionAISessionState value = this._sessionState.getValue();
        this._sessionState.setValue(FusionAISessionState.copy$default(value, false, false, false, false, CollectionsKt.plus((Collection<? extends String>) value.getPredictedPhotoGuids(), photoGuid), 15, null));
    }
}
