package com.cccis.cccone.app.camera.fusionai;

import com.cccis.cccone.rfmobilex.fusionai.domainObjects.PredictionTask;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmniTagModelProcessor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B?\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001`\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bR-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/OutputPlan;", "", "outputMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "taskBuffers", "", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PredictionTask;", "", "<init>", "(Ljava/util/HashMap;Ljava/util/Map;)V", "getOutputMap", "()Ljava/util/HashMap;", "getTaskBuffers", "()Ljava/util/Map;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class OutputPlan {
    private final HashMap<Integer, Object> outputMap;
    private final Map<PredictionTask, float[]> taskBuffers;

    public OutputPlan(HashMap<Integer, Object> outputMap, Map<PredictionTask, float[]> taskBuffers) {
        Intrinsics.checkNotNullParameter(outputMap, "outputMap");
        Intrinsics.checkNotNullParameter(taskBuffers, "taskBuffers");
        this.outputMap = outputMap;
        this.taskBuffers = taskBuffers;
    }

    public final HashMap<Integer, Object> getOutputMap() {
        return this.outputMap;
    }

    public final Map<PredictionTask, float[]> getTaskBuffers() {
        return this.taskBuffers;
    }
}
