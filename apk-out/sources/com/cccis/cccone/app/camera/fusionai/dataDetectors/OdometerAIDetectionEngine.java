package com.cccis.cccone.app.camera.fusionai.dataDetectors;

import com.cccis.cccone.rfmobilex.fusionai.dataDetector.DetectorKind;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.odometer.OdometerData;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OdometerAIDetectionEngine.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0014R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u0012X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u000eX\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/OdometerAIDetectionEngine;", "Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/OCRDetectionEngineBase;", "bboxPredictor", "Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/BBoxPredictor;", "paddlePredictor", "Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/PaddleTextPredictor;", "<init>", "(Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/BBoxPredictor;Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/PaddleTextPredictor;)V", "bboxClassIndices", "", "", "getBboxClassIndices", "()Ljava/util/Set;", "allowedCharset", "", "getAllowedCharset", "()Ljava/lang/String;", "detectorKind", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectorKind;", "getDetectorKind", "()Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectorKind;", "debugTag", "getDebugTag", "makeData", "", "ocrText", "prediction", "Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/BBoxPredictor$Prediction;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OdometerAIDetectionEngine extends OCRDetectionEngineBase {
    public static final int $stable = 8;
    private final String allowedCharset;
    private final Set<Integer> bboxClassIndices;
    private final String debugTag;
    private final DetectorKind detectorKind;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OdometerAIDetectionEngine(BBoxPredictor bboxPredictor, PaddleTextPredictor paddlePredictor) {
        super(bboxPredictor, paddlePredictor);
        Intrinsics.checkNotNullParameter(bboxPredictor, "bboxPredictor");
        Intrinsics.checkNotNullParameter(paddlePredictor, "paddlePredictor");
        this.bboxClassIndices = BBoxPredictor.INSTANCE.getOdoClassIndices();
        this.allowedCharset = "0123456789";
        this.detectorKind = DetectorKind.ODOMETER;
        this.debugTag = "OdometerAI";
    }

    @Override // com.cccis.cccone.app.camera.fusionai.dataDetectors.OCRDetectionEngineBase
    protected Set<Integer> getBboxClassIndices() {
        return this.bboxClassIndices;
    }

    @Override // com.cccis.cccone.app.camera.fusionai.dataDetectors.OCRDetectionEngineBase
    protected String getAllowedCharset() {
        return this.allowedCharset;
    }

    @Override // com.cccis.cccone.app.camera.fusionai.dataDetectors.OCRDetectionEngineBase
    protected DetectorKind getDetectorKind() {
        return this.detectorKind;
    }

    @Override // com.cccis.cccone.app.camera.fusionai.dataDetectors.OCRDetectionEngineBase
    protected String getDebugTag() {
        return this.debugTag;
    }

    @Override // com.cccis.cccone.app.camera.fusionai.dataDetectors.OCRDetectionEngineBase
    protected Object makeData(String ocrText, BBoxPredictor.Prediction prediction) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(ocrText, "ocrText");
        try {
            numValueOf = Integer.valueOf(Integer.parseInt(ocrText));
        } catch (NumberFormatException unused) {
            TracerKt.getTracerX().traceWarning(getDebugTag() + ": Failed to parse odometer value: '" + ocrText + "'");
            numValueOf = null;
        }
        return new OdometerData(numValueOf, ocrText);
    }
}
