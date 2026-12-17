package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.input.VisualTransformation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CCCPhoneNumberVisualTransformation.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/app/ui/compose/component/PhoneNumberVisualTransformation;", "Landroidx/compose/ui/text/input/VisualTransformation;", "<init>", "()V", "filter", "Landroidx/compose/ui/text/input/TransformedText;", "text", "Landroidx/compose/ui/text/AnnotatedString;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhoneNumberVisualTransformation implements VisualTransformation {
    public static final int $stable = 0;

    @Override // androidx.compose.ui.text.input.VisualTransformation
    public TransformedText filter(AnnotatedString text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String text2 = text.getText();
        String str = text.length() > 0 ? "(" : "";
        int length = text2.length();
        for (int i = 0; i < length; i++) {
            if (i == 10) {
                str = str + " x";
            }
            str = str + text2.charAt(i);
            if (i == 2) {
                str = str + ") ";
            } else if (i == 5) {
                str = str + "-";
            }
        }
        return new TransformedText(new AnnotatedString(str, null, 2, null), new OffsetMapping() { // from class: com.cccis.cccone.app.ui.compose.component.PhoneNumberVisualTransformation$filter$mapping$1
            @Override // androidx.compose.ui.text.input.OffsetMapping
            public int originalToTransformed(int offset) {
                if (offset == 0) {
                    return 0;
                }
                if (offset <= 2) {
                    return offset + 1;
                }
                if (offset <= 5) {
                    return offset + 3;
                }
                if (offset <= 10) {
                    return offset + 4;
                }
                return offset <= 18 ? offset + 6 : offset;
            }

            @Override // androidx.compose.ui.text.input.OffsetMapping
            public int transformedToOriginal(int offset) {
                if (offset == 0) {
                    return 0;
                }
                if (offset <= 3) {
                    return offset - 1;
                }
                if (offset <= 8) {
                    return offset - 3;
                }
                if (offset <= 14) {
                    return offset - 4;
                }
                return offset <= 24 ? offset - 6 : offset;
            }
        });
    }
}
