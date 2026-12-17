package com.cccis.framework.core.android.tools;

import android.graphics.Matrix;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;

/* JADX INFO: compiled from: MatrixUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\"\u0010\u0010\u0000\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0004"}, d2 = {"IDENTITY_MATRIX_VALUES", "", "IDENTITY_MATRIX", "Landroid/graphics/Matrix;", "FrameworkCore"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class MatrixUtilKt {
    public static final Matrix IDENTITY_MATRIX;
    public static final float[] IDENTITY_MATRIX_VALUES;

    static {
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        float[] floatArray = ArraysKt.toFloatArray(new Float[]{fValueOf, fValueOf2, fValueOf2, fValueOf2, fValueOf, fValueOf2, fValueOf2, fValueOf2, fValueOf});
        IDENTITY_MATRIX_VALUES = floatArray;
        Matrix matrix = new Matrix();
        matrix.setValues(floatArray);
        IDENTITY_MATRIX = matrix;
    }
}
