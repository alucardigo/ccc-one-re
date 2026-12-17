package com.cccis.cccone.rfmobilex.fusionai.dataDetector;

import com.google.firebase.messaging.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DataDetectorResult.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0001\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003JQ\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\u0014\u0010&\u001a\u00020\u001d2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020)HÖ\u0081\u0004J\n\u0010*\u001a\u00020+HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001e¨\u0006,"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DataDetectorResult;", "", "kind", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectorKind;", "confidence", "", "boundingBox", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectedBoundingBox;", "overlayText", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/OverlayText;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "characterConfidences", "", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/CharacterConfidence;", "<init>", "(Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectorKind;FLcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectedBoundingBox;Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/OverlayText;Ljava/lang/Object;Ljava/util/List;)V", "getKind", "()Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectorKind;", "getConfidence", "()F", "getBoundingBox", "()Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectedBoundingBox;", "getOverlayText", "()Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/OverlayText;", "getData", "()Ljava/lang/Object;", "getCharacterConfidences", "()Ljava/util/List;", "isUnread", "", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DataDetectorResult {
    private final DetectedBoundingBox boundingBox;
    private final List<CharacterConfidence> characterConfidences;
    private final float confidence;
    private final Object data;
    private final DetectorKind kind;
    private final OverlayText overlayText;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DataDetectorResult copy$default(DataDetectorResult dataDetectorResult, DetectorKind detectorKind, float f, DetectedBoundingBox detectedBoundingBox, OverlayText overlayText, Object obj, List list, int i, Object obj2) {
        if ((i & 1) != 0) {
            detectorKind = dataDetectorResult.kind;
        }
        if ((i & 2) != 0) {
            f = dataDetectorResult.confidence;
        }
        if ((i & 4) != 0) {
            detectedBoundingBox = dataDetectorResult.boundingBox;
        }
        if ((i & 8) != 0) {
            overlayText = dataDetectorResult.overlayText;
        }
        if ((i & 16) != 0) {
            obj = dataDetectorResult.data;
        }
        if ((i & 32) != 0) {
            list = dataDetectorResult.characterConfidences;
        }
        Object obj3 = obj;
        List list2 = list;
        return dataDetectorResult.copy(detectorKind, f, detectedBoundingBox, overlayText, obj3, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DetectorKind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getConfidence() {
        return this.confidence;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DetectedBoundingBox getBoundingBox() {
        return this.boundingBox;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OverlayText getOverlayText() {
        return this.overlayText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Object getData() {
        return this.data;
    }

    public final List<CharacterConfidence> component6() {
        return this.characterConfidences;
    }

    public final DataDetectorResult copy(DetectorKind kind, float confidence, DetectedBoundingBox boundingBox, OverlayText overlayText, Object data, List<CharacterConfidence> characterConfidences) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(characterConfidences, "characterConfidences");
        return new DataDetectorResult(kind, confidence, boundingBox, overlayText, data, characterConfidences);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataDetectorResult)) {
            return false;
        }
        DataDetectorResult dataDetectorResult = (DataDetectorResult) other;
        return this.kind == dataDetectorResult.kind && Float.compare(this.confidence, dataDetectorResult.confidence) == 0 && Intrinsics.areEqual(this.boundingBox, dataDetectorResult.boundingBox) && Intrinsics.areEqual(this.overlayText, dataDetectorResult.overlayText) && Intrinsics.areEqual(this.data, dataDetectorResult.data) && Intrinsics.areEqual(this.characterConfidences, dataDetectorResult.characterConfidences);
    }

    public int hashCode() {
        int iHashCode = ((this.kind.hashCode() * 31) + Float.hashCode(this.confidence)) * 31;
        DetectedBoundingBox detectedBoundingBox = this.boundingBox;
        int iHashCode2 = (iHashCode + (detectedBoundingBox == null ? 0 : detectedBoundingBox.hashCode())) * 31;
        OverlayText overlayText = this.overlayText;
        int iHashCode3 = (iHashCode2 + (overlayText == null ? 0 : overlayText.hashCode())) * 31;
        Object obj = this.data;
        return ((iHashCode3 + (obj != null ? obj.hashCode() : 0)) * 31) + this.characterConfidences.hashCode();
    }

    public String toString() {
        return "DataDetectorResult(kind=" + this.kind + ", confidence=" + this.confidence + ", boundingBox=" + this.boundingBox + ", overlayText=" + this.overlayText + ", data=" + this.data + ", characterConfidences=" + this.characterConfidences + ")";
    }

    public DataDetectorResult(DetectorKind kind, float f, DetectedBoundingBox detectedBoundingBox, OverlayText overlayText, Object obj, List<CharacterConfidence> characterConfidences) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(characterConfidences, "characterConfidences");
        this.kind = kind;
        this.confidence = f;
        this.boundingBox = detectedBoundingBox;
        this.overlayText = overlayText;
        this.data = obj;
        this.characterConfidences = characterConfidences;
    }

    public final DetectorKind getKind() {
        return this.kind;
    }

    public final float getConfidence() {
        return this.confidence;
    }

    public final DetectedBoundingBox getBoundingBox() {
        return this.boundingBox;
    }

    public final OverlayText getOverlayText() {
        return this.overlayText;
    }

    public final Object getData() {
        return this.data;
    }

    public /* synthetic */ DataDetectorResult(DetectorKind detectorKind, float f, DetectedBoundingBox detectedBoundingBox, OverlayText overlayText, Object obj, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(detectorKind, f, (i & 4) != 0 ? null : detectedBoundingBox, (i & 8) != 0 ? null : overlayText, (i & 16) != 0 ? null : obj, (i & 32) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<CharacterConfidence> getCharacterConfidences() {
        return this.characterConfidences;
    }

    public final boolean isUnread() {
        return this.data == null && this.overlayText == null;
    }
}
