package com.cccis.cccone.rfmobilex.fusionai.domainObjects;

import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmniTagThresholds.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagThresholds;", "", "<init>", "()V", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OmniTagThresholds {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final float FAMILY_DOMINANCE_RATIO = 1.5f;
    public static final float FUEL_MASS_THRESHOLD = 0.2f;
    public static final float TEXT_MASS_THRESHOLD = 0.2f;
    public static final float VehicleInfoMinimumProbability = 0.4f;
    public static final float defaultFloor = 0.5f;
    public static final float naFloor = 0.8f;
    private static final Map<PredictionTask, Float> taskFloors;

    /* JADX INFO: compiled from: OmniTagThresholds.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagThresholds$Companion;", "", "<init>", "()V", "VehicleInfoMinimumProbability", "", "FUEL_MASS_THRESHOLD", "TEXT_MASS_THRESHOLD", "FAMILY_DOMINANCE_RATIO", "naFloor", "defaultFloor", "taskFloors", "", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PredictionTask;", "getTaskFloors", "()Ljava/util/Map;", "floor", "task", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Map<PredictionTask, Float> getTaskFloors() {
            return OmniTagThresholds.taskFloors;
        }

        public final float floor(PredictionTask task) {
            Intrinsics.checkNotNullParameter(task, "task");
            Float f = getTaskFloors().get(task);
            if (f != null) {
                return f.floatValue();
            }
            return 0.5f;
        }
    }

    static {
        PredictionTask predictionTask = PredictionTask.InteriorPanel;
        Float fValueOf = Float.valueOf(0.8f);
        taskFloors = MapsKt.mapOf(TuplesKt.to(PredictionTask.Location, Float.valueOf(0.45f)), TuplesKt.to(PredictionTask.VehicleInfo, Float.valueOf(0.5f)), TuplesKt.to(PredictionTask.ZoomLevel, Float.valueOf(0.65f)), TuplesKt.to(predictionTask, fValueOf), TuplesKt.to(PredictionTask.OtherExteriorPanel, fValueOf));
    }
}
