package com.cccis.cccone.rfmobilex.parts.partScanner.detectors;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchGroup;
import kotlin.text.MatchGroupCollection;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PartQuantityTextDetector.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\f\u0010\b\u001a\u00020\t*\u00020\u0007H\u0002J+\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/partScanner/detectors/PartQuantityTextDetector;", "Lcom/cccis/cccone/rfmobilex/parts/partScanner/detectors/ITextDetector;", "<init>", "()V", "detect", "Lcom/cccis/cccone/rfmobilex/parts/partScanner/detectors/TextDetectorResult;", "text", "", "hasDigits", "", "getNumberAfterLabel", "", "quantityLabel", "input", "maxQuantity", "(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/Integer;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PartQuantityTextDetector implements ITextDetector {
    @Override // com.cccis.cccone.rfmobilex.parts.partScanner.detectors.ITextDetector
    public TextDetectorResult detect(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (!hasDigits(text)) {
            return null;
        }
        Iterator it = CollectionsKt.listOf((Object[]) new String[]{"QTY:", "QTY", "Qty:", "Qty", "qty:", "qty"}).iterator();
        while (it.hasNext()) {
            PartQuantityTextDetector partQuantityTextDetector = this;
            String str = text;
            Integer numberAfterLabel$default = getNumberAfterLabel$default(partQuantityTextDetector, (String) it.next(), str, 0, 4, null);
            if (numberAfterLabel$default != null) {
                return new TextDetectorResult(TextClassificationType.Quantity, String.valueOf(numberAfterLabel$default.intValue()));
            }
            this = partQuantityTextDetector;
            text = str;
        }
        return null;
    }

    private final boolean hasDigits(String str) {
        String str2 = str;
        for (int i = 0; i < str2.length(); i++) {
            if (Character.isDigit(str2.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    static /* synthetic */ Integer getNumberAfterLabel$default(PartQuantityTextDetector partQuantityTextDetector, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "QTY:";
        }
        if ((i2 & 4) != 0) {
            i = 999;
        }
        return partQuantityTextDetector.getNumberAfterLabel(str, str2, i);
    }

    private final Integer getNumberAfterLabel(String quantityLabel, String input, int maxQuantity) {
        MatchGroupCollection groups;
        MatchGroup matchGroup;
        String value;
        MatchResult matchResultFind$default = Regex.find$default(new Regex(quantityLabel + "\\s*(\\d*)"), input, 0, 2, null);
        Integer intOrNull = (matchResultFind$default == null || (groups = matchResultFind$default.getGroups()) == null || (matchGroup = groups.get(1)) == null || (value = matchGroup.getValue()) == null) ? null : StringsKt.toIntOrNull(value);
        if (intOrNull == null || intOrNull.intValue() <= 0 || intOrNull.intValue() > maxQuantity) {
            return null;
        }
        return intOrNull;
    }
}
