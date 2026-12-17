package com.cccis.cccone.rfmobilex.fusionai.domainObjects;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: PhotoPredictionClassification.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"nonVehiclePredictionClassificationTypes", "", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;", "getNonVehiclePredictionClassificationTypes", "()Ljava/util/List;", "fusionai"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PhotoPredictionClassificationKt {
    private static final List<PhotoPredictionClassification> nonVehiclePredictionClassificationTypes = CollectionsKt.listOf((Object[]) new PhotoPredictionClassification[]{PhotoPredictionClassification.Zoom, PhotoPredictionClassification.VeryZoom, PhotoPredictionClassification.FullView, PhotoPredictionClassification.Document, PhotoPredictionClassification.OffVehiclePart, PhotoPredictionClassification.Other});

    public static final List<PhotoPredictionClassification> getNonVehiclePredictionClassificationTypes() {
        return nonVehiclePredictionClassificationTypes;
    }
}
