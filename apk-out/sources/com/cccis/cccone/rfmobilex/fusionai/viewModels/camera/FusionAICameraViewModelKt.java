package com.cccis.cccone.rfmobilex.fusionai.viewModels.camera;

import com.cccis.cccone.rfmobilex.fusionai.domainObjects.PhotoPredictionClassification;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: FusionAICameraViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0014\u0010\u000e\u001a\u00020\u000f*\u00020\b2\u0006\u0010\u0010\u001a\u00020\nH\u0002\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0004\"\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"poiClassifications", "", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;", "getPoiClassifications", "()Ljava/util/List;", "zoomClassifications", "getZoomClassifications", "hudDebounceDurationMs", "", "CLASSIFICATION_STREAK_THRESHOLD", "", "DETECTOR_HINT_LINGER_MS", "CLEAR_GRACE_FRAMES", "LOCATION_CLEAR_GRACE_FRAMES", "padStart", "", "padding", "fusionai"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FusionAICameraViewModelKt {
    private static final int CLASSIFICATION_STREAK_THRESHOLD = 3;
    private static final int CLEAR_GRACE_FRAMES = 2;
    private static final long DETECTOR_HINT_LINGER_MS = 2000;
    private static final int LOCATION_CLEAR_GRACE_FRAMES = 6;
    private static final long hudDebounceDurationMs = 250;
    private static final List<PhotoPredictionClassification> poiClassifications = CollectionsKt.listOf((Object[]) new PhotoPredictionClassification[]{PhotoPredictionClassification.Front, PhotoPredictionClassification.LeftFront, PhotoPredictionClassification.LeftFender, PhotoPredictionClassification.Left, PhotoPredictionClassification.LeftQuarterPanel, PhotoPredictionClassification.LeftRear, PhotoPredictionClassification.RightRear, PhotoPredictionClassification.RightQuarterPanel, PhotoPredictionClassification.Rear, PhotoPredictionClassification.Right, PhotoPredictionClassification.RightFender, PhotoPredictionClassification.RightFront});
    private static final List<PhotoPredictionClassification> zoomClassifications = CollectionsKt.listOf((Object[]) new PhotoPredictionClassification[]{PhotoPredictionClassification.Zoom, PhotoPredictionClassification.VeryZoom});

    public static final List<PhotoPredictionClassification> getPoiClassifications() {
        return poiClassifications;
    }

    public static final List<PhotoPredictionClassification> getZoomClassifications() {
        return zoomClassifications;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String padStart(long j, int i) {
        if (j >= 10) {
            return String.valueOf(j);
        }
        return "0" + j;
    }
}
