package com.google.accompanist.insets;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Insets.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u0014\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¨\u0006\b"}, d2 = {"coerceEachDimensionAtLeast", "Lcom/google/accompanist/insets/Insets;", "minimumValue", "updateFrom", "", "Lcom/google/accompanist/insets/MutableInsets;", "insets", "Landroidx/core/graphics/Insets;", "insets_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class InsetsKt {
    public static final void updateFrom(MutableInsets mutableInsets, androidx.core.graphics.Insets insets) {
        Intrinsics.checkNotNullParameter(mutableInsets, "<this>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        mutableInsets.setLeft(insets.left);
        mutableInsets.setTop(insets.top);
        mutableInsets.setRight(insets.right);
        mutableInsets.setBottom(insets.bottom);
    }

    public static final Insets coerceEachDimensionAtLeast(Insets insets, Insets minimumValue) {
        Intrinsics.checkNotNullParameter(insets, "<this>");
        Intrinsics.checkNotNullParameter(minimumValue, "minimumValue");
        Insets insets2 = (insets.getLeft() < minimumValue.getLeft() || insets.getTop() < minimumValue.getTop() || insets.getRight() < minimumValue.getRight() || insets.getBottom() < minimumValue.getBottom()) ? null : insets;
        return insets2 == null ? new MutableInsets(RangesKt.coerceAtLeast(insets.getLeft(), minimumValue.getLeft()), RangesKt.coerceAtLeast(insets.getTop(), minimumValue.getTop()), RangesKt.coerceAtLeast(insets.getRight(), minimumValue.getRight()), RangesKt.coerceAtLeast(insets.getBottom(), minimumValue.getBottom())) : insets2;
    }
}
