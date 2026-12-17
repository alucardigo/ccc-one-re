package com.cccis.cccone.rfmobilex.fusionai.services;

import com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAIArtifact;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: FusionAIService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/services/FusionAIService;", "Lcom/cccis/cccone/rfmobilex/fusionai/services/IFusionAIService;", "<init>", "()V", "uploadArtifact", "", "artifact", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifact;", "(Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifact;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getArtifactStatus", "", "artifactId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startFusionSession", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "endFusionSession", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FusionAIService implements IFusionAIService {
    @Override // com.cccis.cccone.rfmobilex.fusionai.services.IFusionAIService
    public Object uploadArtifact(FusionAIArtifact fusionAIArtifact, Continuation<? super Unit> continuation) {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.services.IFusionAIService
    public Object getArtifactStatus(String str, Continuation<? super String> continuation) {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.services.IFusionAIService
    public Object startFusionSession(Continuation<? super String> continuation) {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.services.IFusionAIService
    public Object endFusionSession(Continuation<? super Unit> continuation) {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }
}
