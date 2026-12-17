package com.cccis.cccone.views.workFile.areas.estimate;

import com.cccis.cccone.p002domainobjects.WorkFile;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Workfile+Estimate.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"estimateExists", "", "Lcom/cccis/cccone/domainobjects/WorkFile;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class Workfile_EstimateKt {
    public static final boolean estimateExists(WorkFile workFile) {
        Intrinsics.checkNotNullParameter(workFile, "<this>");
        String str = workFile.estimateSupplementNumber;
        if (str != null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return !Intrinsics.areEqual(lowerCase, "e01") || workFile.linesExist;
        }
        return workFile.linesExist;
    }
}
