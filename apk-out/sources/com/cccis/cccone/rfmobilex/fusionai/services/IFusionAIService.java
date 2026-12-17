package com.cccis.cccone.rfmobilex.fusionai.services;

import com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAIArtifact;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: FusionAIService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH¦@¢\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\u00020\bH¦@¢\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\f¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/services/IFusionAIService;", "", "uploadArtifact", "", "artifact", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifact;", "(Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifact;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getArtifactStatus", "", "artifactId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startFusionSession", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "endFusionSession", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IFusionAIService {
    Object endFusionSession(Continuation<? super Unit> continuation);

    Object getArtifactStatus(String str, Continuation<? super String> continuation);

    Object startFusionSession(Continuation<? super String> continuation);

    Object uploadArtifact(FusionAIArtifact fusionAIArtifact, Continuation<? super Unit> continuation);
}
