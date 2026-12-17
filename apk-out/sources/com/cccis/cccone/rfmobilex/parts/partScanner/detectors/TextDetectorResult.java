package com.cccis.cccone.rfmobilex.parts.partScanner.detectors;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextDetector.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/partScanner/detectors/TextDetectorResult;", "", "classificationType", "Lcom/cccis/cccone/rfmobilex/parts/partScanner/detectors/TextClassificationType;", "text", "", "<init>", "(Lcom/cccis/cccone/rfmobilex/parts/partScanner/detectors/TextClassificationType;Ljava/lang/String;)V", "getClassificationType", "()Lcom/cccis/cccone/rfmobilex/parts/partScanner/detectors/TextClassificationType;", "setClassificationType", "(Lcom/cccis/cccone/rfmobilex/parts/partScanner/detectors/TextClassificationType;)V", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TextDetectorResult {
    private TextClassificationType classificationType;
    private String text;

    public static /* synthetic */ TextDetectorResult copy$default(TextDetectorResult textDetectorResult, TextClassificationType textClassificationType, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            textClassificationType = textDetectorResult.classificationType;
        }
        if ((i & 2) != 0) {
            str = textDetectorResult.text;
        }
        return textDetectorResult.copy(textClassificationType, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextClassificationType getClassificationType() {
        return this.classificationType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final TextDetectorResult copy(TextClassificationType classificationType, String text) {
        Intrinsics.checkNotNullParameter(classificationType, "classificationType");
        Intrinsics.checkNotNullParameter(text, "text");
        return new TextDetectorResult(classificationType, text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextDetectorResult)) {
            return false;
        }
        TextDetectorResult textDetectorResult = (TextDetectorResult) other;
        return this.classificationType == textDetectorResult.classificationType && Intrinsics.areEqual(this.text, textDetectorResult.text);
    }

    public int hashCode() {
        return (this.classificationType.hashCode() * 31) + this.text.hashCode();
    }

    public String toString() {
        return "TextDetectorResult(classificationType=" + this.classificationType + ", text=" + this.text + ")";
    }

    public TextDetectorResult(TextClassificationType classificationType, String text) {
        Intrinsics.checkNotNullParameter(classificationType, "classificationType");
        Intrinsics.checkNotNullParameter(text, "text");
        this.classificationType = classificationType;
        this.text = text;
    }

    public final TextClassificationType getClassificationType() {
        return this.classificationType;
    }

    public final void setClassificationType(TextClassificationType textClassificationType) {
        Intrinsics.checkNotNullParameter(textClassificationType, "<set-?>");
        this.classificationType = textClassificationType;
    }

    public final String getText() {
        return this.text;
    }

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text = str;
    }
}
