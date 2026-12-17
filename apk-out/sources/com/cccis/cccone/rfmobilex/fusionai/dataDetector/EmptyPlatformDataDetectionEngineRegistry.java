package com.cccis.cccone.rfmobilex.fusionai.dataDetector;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PlatformDataDetectionStrategyRegistry.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/EmptyPlatformDataDetectionEngineRegistry;", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/PlatformDataDetectionEngineRegistry;", "<init>", "()V", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EmptyPlatformDataDetectionEngineRegistry implements PlatformDataDetectionEngineRegistry {
    public static final EmptyPlatformDataDetectionEngineRegistry INSTANCE = new EmptyPlatformDataDetectionEngineRegistry();

    private EmptyPlatformDataDetectionEngineRegistry() {
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.dataDetector.PlatformDataDetectionEngineRegistry
    public /* bridge */ IFusionAIDataDetectionEngine aiEngine(DetectorKind detectorKind) {
        return super.aiEngine(detectorKind);
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.dataDetector.PlatformDataDetectionEngineRegistry
    public /* bridge */ Object buildEngines(Continuation<? super Boolean> continuation) {
        return super.buildEngines(continuation);
    }
}
