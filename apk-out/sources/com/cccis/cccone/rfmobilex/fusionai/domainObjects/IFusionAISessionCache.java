package com.cccis.cccone.rfmobilex.fusionai.domainObjects;

import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: FusionAISessionCache.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H&J\b\u0010\n\u001a\u00020\bH&J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/IFusionAISessionCache;", "", "sessionState", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAISessionState;", "getSessionState", "()Lkotlinx/coroutines/flow/StateFlow;", "updateState", "", "newState", "clear", "addPredictionPhoto", "photoGuid", "", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IFusionAISessionCache {
    void addPredictionPhoto(String photoGuid);

    void clear();

    StateFlow<FusionAISessionState> getSessionState();

    void updateState(FusionAISessionState newState);
}
