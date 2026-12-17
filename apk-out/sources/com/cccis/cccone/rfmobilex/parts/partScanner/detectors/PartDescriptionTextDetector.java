package com.cccis.cccone.rfmobilex.parts.partScanner.detectors;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PartDescriptionTextDetector.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/partScanner/detectors/PartDescriptionTextDetector;", "Lcom/cccis/cccone/rfmobilex/parts/partScanner/detectors/ITextDetector;", "<init>", "()V", "detect", "Lcom/cccis/cccone/rfmobilex/parts/partScanner/detectors/TextDetectorResult;", "text", "", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PartDescriptionTextDetector implements ITextDetector {
    @Override // com.cccis.cccone.rfmobilex.parts.partScanner.detectors.ITextDetector
    public TextDetectorResult detect(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        int length = text.length();
        if (12 > length || length >= 101) {
            return null;
        }
        return new TextDetectorResult(TextClassificationType.PartDescription, text);
    }
}
