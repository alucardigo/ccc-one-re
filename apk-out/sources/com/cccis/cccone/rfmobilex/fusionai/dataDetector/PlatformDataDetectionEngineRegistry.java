package com.cccis.cccone.rfmobilex.fusionai.dataDetector;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlatformDataDetectionStrategyRegistry.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u000e\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/PlatformDataDetectionEngineRegistry;", "", "aiEngine", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/IFusionAIDataDetectionEngine;", "kind", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectorKind;", "buildEngines", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PlatformDataDetectionEngineRegistry {
    default IFusionAIDataDetectionEngine aiEngine(DetectorKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        return null;
    }

    default Object buildEngines(Continuation<? super Boolean> continuation) {
        return buildEngines$suspendImpl(this, continuation);
    }

    /* JADX INFO: compiled from: PlatformDataDetectionStrategyRegistry.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static IFusionAIDataDetectionEngine aiEngine(PlatformDataDetectionEngineRegistry platformDataDetectionEngineRegistry, DetectorKind kind) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            return PlatformDataDetectionEngineRegistry.super.aiEngine(kind);
        }

        @Deprecated
        public static Object buildEngines(PlatformDataDetectionEngineRegistry platformDataDetectionEngineRegistry, Continuation<? super Boolean> continuation) {
            return PlatformDataDetectionEngineRegistry.super.buildEngines(continuation);
        }
    }

    static /* synthetic */ Object buildEngines$suspendImpl(PlatformDataDetectionEngineRegistry platformDataDetectionEngineRegistry, Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(false);
    }
}
