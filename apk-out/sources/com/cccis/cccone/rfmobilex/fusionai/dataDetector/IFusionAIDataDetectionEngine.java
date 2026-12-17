package com.cccis.cccone.rfmobilex.fusionai.dataDetector;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PlatformDataDetectionStrategyRegistry.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/IFusionAIDataDetectionEngine;", "", "detect", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DataDetectorResult;", "context", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectionContext;", "(Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectionContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IFusionAIDataDetectionEngine {
    Object detect(DetectionContext detectionContext, Continuation<? super DataDetectorResult> continuation);
}
