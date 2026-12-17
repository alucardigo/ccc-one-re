package com.cccis.cccone.app.camera.fusionai;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import androidx.camera.core.ImageProxy;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: FusionAICameraFrameHandler.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a/\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0002\u0010\u0007\u001a\u001e\u0010\b\u001a\u0004\u0018\u00010\t*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u001a\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002\u001aH\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002\"\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u001a\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"toFusionAIFrame", "Lcom/cccis/cccone/app/camera/fusionai/FusionAICameraPreviewFrame;", "Landroidx/camera/core/ImageProxy;", "reqWidth", "", "reqHeight", "jpegQuality", "(Landroidx/camera/core/ImageProxy;IILjava/lang/Integer;)Lcom/cccis/cccone/app/camera/fusionai/FusionAICameraPreviewFrame;", "toSampledRgbBitmap", "Landroid/graphics/Bitmap;", "frameScratch", "Ljava/lang/ThreadLocal;", "Lcom/cccis/cccone/app/camera/fusionai/FrameScratch;", "clampColor", "value", "samplePlaneBilinear", "array", "", "length", "rowStride", "pixelStride", "width", "height", "x", "", "y", "FRAME_BITMAP_TARGET_SIZE", "FRAME_JPEG_QUALITY", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FusionAICameraFrameHandlerKt {
    private static final int FRAME_BITMAP_TARGET_SIZE = 256;
    private static final int FRAME_JPEG_QUALITY = 78;
    private static final ThreadLocal<FrameScratch> frameScratch = new ThreadLocal<>();

    public static /* synthetic */ FusionAICameraPreviewFrame toFusionAIFrame$default(ImageProxy imageProxy, int i, int i2, Integer num, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        return toFusionAIFrame(imageProxy, i, i2, num);
    }

    public static final FusionAICameraPreviewFrame toFusionAIFrame(ImageProxy imageProxy, int i, int i2, Integer num) {
        Intrinsics.checkNotNullParameter(imageProxy, "<this>");
        Bitmap sampledRgbBitmap = toSampledRgbBitmap(imageProxy, i, i2);
        if (sampledRgbBitmap == null) {
            return null;
        }
        int rotationDegrees = imageProxy.getImageInfo().getRotationDegrees();
        if (rotationDegrees != 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(rotationDegrees);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(sampledRgbBitmap, 0, 0, sampledRgbBitmap.getWidth(), sampledRgbBitmap.getHeight(), matrix, true);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            if (bitmapCreateBitmap != sampledRgbBitmap) {
                FusionAICameraViewKt.safeRecycle(sampledRgbBitmap);
            }
            sampledRgbBitmap = bitmapCreateBitmap;
        }
        return new FusionAICameraPreviewFrame(sampledRgbBitmap, num != null ? FusionAICameraViewKt.toJpegByteArray(sampledRgbBitmap, num.intValue()) : null);
    }

    private static final Bitmap toSampledRgbBitmap(ImageProxy imageProxy, int i, int i2) {
        if (imageProxy.getFormat() != 35) {
            return null;
        }
        ImageProxy.PlaneProxy[] planes = imageProxy.getPlanes();
        Intrinsics.checkNotNullExpressionValue(planes, "getPlanes(...)");
        ImageProxy.PlaneProxy planeProxy = (ImageProxy.PlaneProxy) ArraysKt.getOrNull(planes, 0);
        if (planeProxy == null) {
            return null;
        }
        ImageProxy.PlaneProxy[] planes2 = imageProxy.getPlanes();
        Intrinsics.checkNotNullExpressionValue(planes2, "getPlanes(...)");
        ImageProxy.PlaneProxy planeProxy2 = (ImageProxy.PlaneProxy) ArraysKt.getOrNull(planes2, 1);
        if (planeProxy2 == null) {
            return null;
        }
        ImageProxy.PlaneProxy[] planes3 = imageProxy.getPlanes();
        Intrinsics.checkNotNullExpressionValue(planes3, "getPlanes(...)");
        ImageProxy.PlaneProxy planeProxy3 = (ImageProxy.PlaneProxy) ArraysKt.getOrNull(planes3, 2);
        if (planeProxy3 == null) {
            return null;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(Math.min(imageProxy.getWidth(), i), 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(Math.min(imageProxy.getHeight(), i2), 1);
        float width = iCoerceAtLeast > 1 ? (imageProxy.getWidth() - 1) / (iCoerceAtLeast - 1) : 0.0f;
        float height = iCoerceAtLeast2 > 1 ? (imageProxy.getHeight() - 1) / (iCoerceAtLeast2 - 1) : 0.0f;
        ThreadLocal<FrameScratch> threadLocal = frameScratch;
        FrameScratch frameScratch2 = threadLocal.get();
        if (frameScratch2 == null) {
            frameScratch2 = new FrameScratch();
            threadLocal.set(frameScratch2);
        }
        ByteBuffer byteBufferDuplicate = planeProxy.getBuffer().duplicate();
        byteBufferDuplicate.rewind();
        ByteBuffer byteBufferDuplicate2 = planeProxy2.getBuffer().duplicate();
        byteBufferDuplicate2.rewind();
        ByteBuffer byteBufferDuplicate3 = planeProxy3.getBuffer().duplicate();
        byteBufferDuplicate3.rewind();
        int iRemaining = byteBufferDuplicate.remaining();
        int iRemaining2 = byteBufferDuplicate2.remaining();
        int iRemaining3 = byteBufferDuplicate3.remaining();
        byte[] bArrYBytes = frameScratch2.yBytes(iRemaining);
        byteBufferDuplicate.get(bArrYBytes, 0, iRemaining);
        byte[] bArrUBytes = frameScratch2.uBytes(iRemaining2);
        byteBufferDuplicate2.get(bArrUBytes, 0, iRemaining2);
        byte[] bArrVBytes = frameScratch2.vBytes(iRemaining3);
        byteBufferDuplicate3.get(bArrVBytes, 0, iRemaining3);
        int rowStride = planeProxy.getRowStride();
        int pixelStride = planeProxy.getPixelStride();
        int rowStride2 = planeProxy2.getRowStride();
        int pixelStride2 = planeProxy2.getPixelStride();
        int rowStride3 = planeProxy3.getRowStride();
        int pixelStride3 = planeProxy3.getPixelStride();
        int width2 = (imageProxy.getWidth() + 1) / 2;
        int height2 = (imageProxy.getHeight() + 1) / 2;
        int[] iArrPixels = frameScratch2.pixels(iCoerceAtLeast * iCoerceAtLeast2);
        int i3 = 0;
        int i4 = 0;
        while (i3 < iCoerceAtLeast2) {
            int i5 = pixelStride;
            float f = i3 * height;
            int i6 = i4;
            int i7 = 0;
            while (i7 < iCoerceAtLeast) {
                int i8 = iRemaining3;
                float f2 = i7 * width;
                int i9 = i5;
                int i10 = iRemaining2;
                byte[] bArr = bArrYBytes;
                int iSamplePlaneBilinear = samplePlaneBilinear(bArr, iRemaining, rowStride, i9, imageProxy.getWidth(), imageProxy.getHeight(), f2, f);
                int i11 = rowStride;
                float f3 = f;
                float f4 = f2 / 2.0f;
                float f5 = f3 / 2.0f;
                byte[] bArr2 = bArrUBytes;
                int i12 = rowStride2;
                int i13 = width2;
                int i14 = height2;
                int iSamplePlaneBilinear2 = samplePlaneBilinear(bArr2, i10, i12, pixelStride2, i13, i14, f4, f5);
                int i15 = pixelStride3;
                byte[] bArr3 = bArrVBytes;
                int i16 = rowStride3;
                int iSamplePlaneBilinear3 = samplePlaneBilinear(bArr3, i8, i16, i15, i13, i14, f4, f5);
                float fCoerceAtLeast = RangesKt.coerceAtLeast(iSamplePlaneBilinear - 16, 0) * 1.164f;
                float f6 = iSamplePlaneBilinear3 - 128;
                float f7 = iSamplePlaneBilinear2 - 128;
                iArrPixels[i6] = (clampColor((int) (fCoerceAtLeast + (1.596f * f6))) << 16) | (-16777216) | (clampColor((int) ((fCoerceAtLeast - (0.392f * f7)) - (f6 * 0.813f))) << 8) | clampColor((int) (fCoerceAtLeast + (f7 * 2.017f)));
                i7++;
                i6++;
                rowStride2 = i12;
                bArrYBytes = bArr;
                iRemaining3 = i8;
                rowStride3 = i16;
                width2 = i13;
                height2 = i14;
                i5 = i9;
                f = f3;
                iRemaining2 = i10;
                bArrUBytes = bArr2;
                pixelStride2 = pixelStride2;
                bArrVBytes = bArr3;
                pixelStride3 = i15;
                rowStride = i11;
            }
            i3++;
            pixelStride = i5;
            i4 = i6;
            iRemaining2 = iRemaining2;
            bArrUBytes = bArrUBytes;
            pixelStride2 = pixelStride2;
            bArrVBytes = bArrVBytes;
            pixelStride3 = pixelStride3;
            rowStride = rowStride;
        }
        return Bitmap.createBitmap(iArrPixels, iCoerceAtLeast, iCoerceAtLeast2, Bitmap.Config.ARGB_8888);
    }

    private static final int clampColor(int i) {
        return RangesKt.coerceIn(i, 0, 255);
    }

    private static final int samplePlaneBilinear(byte[] bArr, int i, int i2, int i3, int i4, int i5, float f, float f2) {
        if (i4 <= 0 || i5 <= 0) {
            return 0;
        }
        int i6 = i4 - 1;
        float fCoerceIn = RangesKt.coerceIn(f, 0.0f, i6);
        int i7 = i5 - 1;
        float fCoerceIn2 = RangesKt.coerceIn(f2, 0.0f, i7);
        int iFloor = (int) Math.floor(fCoerceIn);
        int iFloor2 = (int) Math.floor(fCoerceIn2);
        int iCoerceAtMost = RangesKt.coerceAtMost(iFloor + 1, i6);
        int iCoerceAtMost2 = RangesKt.coerceAtMost(iFloor2 + 1, i7);
        float f3 = fCoerceIn - iFloor;
        float f4 = fCoerceIn2 - iFloor2;
        float f5 = 1.0f - f3;
        return (int) ((((samplePlaneBilinear$valueAt(i2, i3, i, bArr, iFloor, iFloor2) * f5) + (samplePlaneBilinear$valueAt(i2, i3, i, bArr, iCoerceAtMost, iFloor2) * f3)) * (1.0f - f4)) + (((samplePlaneBilinear$valueAt(i2, i3, i, bArr, iFloor, iCoerceAtMost2) * f5) + (samplePlaneBilinear$valueAt(i2, i3, i, bArr, iCoerceAtMost, iCoerceAtMost2) * f3)) * f4));
    }

    private static final float samplePlaneBilinear$valueAt(int i, int i2, int i3, byte[] bArr, int i4, int i5) {
        int i6 = (i5 * i) + (i4 * i2);
        if (i6 < 0 || i6 >= i3) {
            return 0.0f;
        }
        return bArr[i6] & 255;
    }
}
