package com.cccis.cccone.app.camera.fusionai;

import android.graphics.Bitmap;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagPredictionResult;
import kotlin.Metadata;

/* JADX INFO: compiled from: OmniTagModelProcessor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/IOmniTagModelProcessor;", "", "classify", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagPredictionResult;", "bitmap", "Landroid/graphics/Bitmap;", "warmUp", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IOmniTagModelProcessor {
    OmniTagPredictionResult classify(Bitmap bitmap);

    void warmUp();
}
