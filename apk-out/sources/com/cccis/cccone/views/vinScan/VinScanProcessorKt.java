package com.cccis.cccone.views.vinScan;

import com.cccis.framework.core.common.tools.ExceptionUtilKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: VinScanProcessor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u0001*\u00060\u0002j\u0002`\u0003H\u0000\u001a\u0010\u0010\u0004\u001a\u00020\u0001*\u00060\u0002j\u0002`\u0003H\u0000¨\u0006\u0005"}, d2 = {"isAssignmentConversionFailed", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "isConvertedAssignmentWorkfileLoadFailed", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class VinScanProcessorKt {
    public static final boolean isAssignmentConversionFailed(Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "<this>");
        return ExceptionUtilKt.INSTANCE.unwrappedExceptionIsType(exc, Reflection.getOrCreateKotlinClass(VinScanProcessorError.AssignmentConversionFailed.class));
    }

    public static final boolean isConvertedAssignmentWorkfileLoadFailed(Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "<this>");
        return ExceptionUtilKt.INSTANCE.unwrappedExceptionIsType(exc, Reflection.getOrCreateKotlinClass(VinScanProcessorError.ConvertedAssignmentWorkfileLoadFailed.class));
    }
}
