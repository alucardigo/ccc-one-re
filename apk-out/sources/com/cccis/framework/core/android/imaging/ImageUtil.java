package com.cccis.framework.core.android.imaging;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import androidx.core.os.EnvironmentCompat;
import com.cccis.framework.core.android.tools.ContractUtils;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.objectmodel.Size;
import com.cccis.framework.core.common.tools.HiResTimer;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public final class ImageUtil {
    private static final String LOG_CATEGORY = "Imaging";
    private static final Object syncRoot = new Object();

    public static Bitmap decodeByteArray(byte[] bArr) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        return BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
    }

    public static Bitmap adjustContrastAndBrightness(Bitmap bitmap, float f, float f2) {
        ColorMatrix colorMatrix = new ColorMatrix(new float[]{f, 0.0f, 0.0f, 0.0f, f2, 0.0f, f, 0.0f, 0.0f, f2, 0.0f, 0.0f, f, 0.0f, f2, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }

    public static Bitmap convertYUVPixelsToBitmap(byte[] bArr, int i, int i2) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th;
        YuvImage yuvImage = new YuvImage(bArr, 17, i, i2, null);
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                yuvImage.compressToJpeg(new Rect(0, 0, i, i2), 100, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
                try {
                    byteArrayOutputStream.close();
                } catch (IOException unused) {
                }
                return bitmapDecodeByteArray;
            } catch (Throwable th2) {
                th = th2;
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                        throw th;
                    } catch (IOException unused2) {
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            byteArrayOutputStream = null;
            th = th3;
        }
    }

    public static int getBufferSizeForYUVColorSpace(int i, int i2) {
        return (i * i2) + (((i + 1) / 2) * ((i2 + 1) / 2) * 2);
    }

    public static Size scaleDimensionsAgainstMax(int i, int i2, int i3, int i4) {
        double d;
        double d2;
        if (i3 - i > i4 - i2) {
            d = ((double) i3) + 0.0d;
            d2 = i;
        } else {
            d = ((double) i4) + 0.0d;
            d2 = i2;
        }
        double d3 = d / d2;
        return new Size((int) (((double) i2) * d3), (int) (((double) i) * d3));
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0275 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x0270 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:13:0x0041  */
    /* JADX WARN: Code duplicated, block: B:143:0x017e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x01d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x004c A[Catch: all -> 0x003e, TRY_ENTER, TRY_LEAVE, TryCatch #18 {all -> 0x003e, blocks: (B:8:0x0038, B:16:0x004c), top: B:153:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0056  */
    /* JADX WARN: Code duplicated, block: B:21:0x0063  */
    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX WARN: Code duplicated, block: B:24:0x0068 A[Catch: all -> 0x02a1, TryCatch #2 {all -> 0x02a1, blocks: (B:19:0x0057, B:24:0x0068, B:26:0x0073, B:28:0x00ff, B:31:0x0106, B:33:0x014a, B:34:0x0159, B:36:0x017e, B:40:0x01af, B:42:0x01b6, B:87:0x0293, B:88:0x02a0, B:39:0x01a7, B:32:0x011d, B:25:0x006e), top: B:124:0x0057 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x006e A[Catch: all -> 0x02a1, TryCatch #2 {all -> 0x02a1, blocks: (B:19:0x0057, B:24:0x0068, B:26:0x0073, B:28:0x00ff, B:31:0x0106, B:33:0x014a, B:34:0x0159, B:36:0x017e, B:40:0x01af, B:42:0x01b6, B:87:0x0293, B:88:0x02a0, B:39:0x01a7, B:32:0x011d, B:25:0x006e), top: B:124:0x0057 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x011d A[Catch: all -> 0x02a1, TryCatch #2 {all -> 0x02a1, blocks: (B:19:0x0057, B:24:0x0068, B:26:0x0073, B:28:0x00ff, B:31:0x0106, B:33:0x014a, B:34:0x0159, B:36:0x017e, B:40:0x01af, B:42:0x01b6, B:87:0x0293, B:88:0x02a0, B:39:0x01a7, B:32:0x011d, B:25:0x006e), top: B:124:0x0057 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x01b6 A[Catch: all -> 0x02a1, TRY_LEAVE, TryCatch #2 {all -> 0x02a1, blocks: (B:19:0x0057, B:24:0x0068, B:26:0x0073, B:28:0x00ff, B:31:0x0106, B:33:0x014a, B:34:0x0159, B:36:0x017e, B:40:0x01af, B:42:0x01b6, B:87:0x0293, B:88:0x02a0, B:39:0x01a7, B:32:0x011d, B:25:0x006e), top: B:124:0x0057 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x01e1 A[Catch: all -> 0x01ec, TRY_ENTER, TRY_LEAVE, TryCatch #11 {all -> 0x01ec, blocks: (B:57:0x01e1, B:63:0x01ef, B:64:0x01fc), top: B:141:0x01df }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01ef A[Catch: all -> 0x01ec, TRY_ENTER, TryCatch #11 {all -> 0x01ec, blocks: (B:57:0x01e1, B:63:0x01ef, B:64:0x01fc), top: B:141:0x01df }] */
    /* JADX WARN: Code duplicated, block: B:65:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:67:0x0201 A[Catch: all -> 0x0269, TRY_ENTER, TryCatch #9 {all -> 0x0269, blocks: (B:67:0x0201, B:69:0x0224, B:70:0x022a, B:72:0x0234, B:74:0x023e, B:76:0x0265, B:85:0x0279, B:86:0x0292, B:59:0x01e7), top: B:137:0x01e7 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0224 A[Catch: all -> 0x0269, TryCatch #9 {all -> 0x0269, blocks: (B:67:0x0201, B:69:0x0224, B:70:0x022a, B:72:0x0234, B:74:0x023e, B:76:0x0265, B:85:0x0279, B:86:0x0292, B:59:0x01e7), top: B:137:0x01e7 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x023e A[Catch: all -> 0x0269, TryCatch #9 {all -> 0x0269, blocks: (B:67:0x0201, B:69:0x0224, B:70:0x022a, B:72:0x0234, B:74:0x023e, B:76:0x0265, B:85:0x0279, B:86:0x0292, B:59:0x01e7), top: B:137:0x01e7 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0265 A[Catch: all -> 0x0269, TRY_LEAVE, TryCatch #9 {all -> 0x0269, blocks: (B:67:0x0201, B:69:0x0224, B:70:0x022a, B:72:0x0234, B:74:0x023e, B:76:0x0265, B:85:0x0279, B:86:0x0292, B:59:0x01e7), top: B:137:0x01e7 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0279 A[Catch: all -> 0x0269, TRY_ENTER, TryCatch #9 {all -> 0x0269, blocks: (B:67:0x0201, B:69:0x0224, B:70:0x022a, B:72:0x0234, B:74:0x023e, B:76:0x0265, B:85:0x0279, B:86:0x0292, B:59:0x01e7), top: B:137:0x01e7 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0293 A[Catch: all -> 0x02a1, TRY_ENTER, TryCatch #2 {all -> 0x02a1, blocks: (B:19:0x0057, B:24:0x0068, B:26:0x0073, B:28:0x00ff, B:31:0x0106, B:33:0x014a, B:34:0x0159, B:36:0x017e, B:40:0x01af, B:42:0x01b6, B:87:0x0293, B:88:0x02a0, B:39:0x01a7, B:32:0x011d, B:25:0x006e), top: B:124:0x0057 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:85:0x0279, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public static Bitmap loadSampledDownImage(Context context, Uri uri, int i, int i2) throws CCCException {
        BufferedInputStream bufferedInputStream;
        InputStream inputStreamOpenInputStream;
        boolean z;
        int orientation;
        Size imageSize;
        Size size;
        int i3;
        Size size2;
        Size resizedImageSize;
        ReusableBitmap pooledBitmap;
        ReusableBitmap reusableBitmap;
        BufferedInputStream bufferedInputStream2;
        Bitmap bitmapDecodeStream;
        InputStream inputStreamOpenInputStream2;
        BufferedInputStream bufferedInputStream3;
        Tracer.traceDebugC(LOG_CATEGORY, "loadSampledDownImage from uri '%s'", uri.getPath());
        BitmapFactory.Options optionsCreateBitmapFactoryOptions = createBitmapFactoryOptions();
        ContentResolver contentResolver = context.getContentResolver();
        Size size3 = 0;
        size3 = 0;
        try {
            inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                try {
                    bufferedInputStream = null;
                    try {
                        throw new CCCException(uriInputStreamErrorMessage(uri, null, optionsCreateBitmapFactoryOptions.inSampleSize, optionsCreateBitmapFactoryOptions.inPreferredConfig));
                    } catch (Throwable th) {
                        th = th;
                        size3 = bufferedInputStream;
                        throw wrapDownsamplingException(th, uri, size3, optionsCreateBitmapFactoryOptions.inSampleSize, optionsCreateBitmapFactoryOptions.inPreferredConfig);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedInputStream = null;
                }
            } else {
                try {
                    bufferedInputStream = new BufferedInputStream(inputStreamOpenInputStream);
                    try {
                        BitmapFactory.decodeStream(bufferedInputStream, null, optionsCreateBitmapFactoryOptions);
                        bufferedInputStream.close();
                        optionsCreateBitmapFactoryOptions.inJustDecodeBounds = false;
                        if (optionsCreateBitmapFactoryOptions.outHeight > 0) {
                            try {
                                if (optionsCreateBitmapFactoryOptions.outWidth > 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                orientation = ExifUtil.getOrientation(context, uri);
                                imageSize = ExifUtil.getImageSize(context, uri);
                                if (z) {
                                    size = new Size(optionsCreateBitmapFactoryOptions.outWidth, optionsCreateBitmapFactoryOptions.outHeight);
                                } else {
                                    size = imageSize;
                                }
                                try {
                                    if (size.getHeight() > size.getWidth()) {
                                        i3 = 90;
                                    } else {
                                        i3 = 0;
                                    }
                                    if (i3 == 90) {
                                        size2 = new Size(i2, i);
                                    } else {
                                        size2 = new Size(i, i2);
                                    }
                                    resizedImageSize = getResizedImageSize(size, size2, Integer.valueOf(orientation));
                                    Tracer.traceDebugC(LOG_CATEGORY, "original image exif orientation: %d", Integer.valueOf(orientation));
                                    Tracer.traceDebugC(LOG_CATEGORY, "original image orientation: %d", Integer.valueOf(i3));
                                    Tracer.traceDebugC(LOG_CATEGORY, "exif image size:(%d,%d)", Integer.valueOf(imageSize.getWidth()), Integer.valueOf(imageSize.getHeight()));
                                    Tracer.traceDebugC(LOG_CATEGORY, "original image size:(%d,%d)", Integer.valueOf(size.getWidth()), Integer.valueOf(size.getHeight()));
                                    Tracer.traceDebugC(LOG_CATEGORY, "desired image size:(%d,%d)", Integer.valueOf(size2.getWidth()), Integer.valueOf(size2.getHeight()));
                                    Tracer.traceDebugC(LOG_CATEGORY, "calculated image size:(%d,%d)", Integer.valueOf(resizedImageSize.getWidth()), Integer.valueOf(resizedImageSize.getHeight()));
                                    if (size.getWidth() > 0 || size.getHeight() <= 0) {
                                        optionsCreateBitmapFactoryOptions.inSampleSize = 2;
                                        Tracer.traceError(new CCCException(String.format("Cannot load down sampled photo uri('%s') because the size ('%d,%d') is invalid.  Using default inSampleSize for decoding instead of most optimized inSampleSize", uri.getPath(), Integer.valueOf(size.getWidth()), Integer.valueOf(size.getHeight()))), "loadSampledDownImage", new Object[0]);
                                    } else {
                                        optionsCreateBitmapFactoryOptions.inSampleSize = calculateInSampleSize(size.getWidth(), size.getHeight(), resizedImageSize.getWidth(), resizedImageSize.getHeight());
                                    }
                                    Tracer.traceDebugC(LOG_CATEGORY, "inSampleSize: %d", Integer.valueOf(optionsCreateBitmapFactoryOptions.inSampleSize));
                                    try {
                                        Tracer.traceDebugC(LOG_CATEGORY, "trying to get a Pooled bitmap size ('%d,%d'), config: %s", Integer.valueOf(resizedImageSize.getWidth()), Integer.valueOf(resizedImageSize.getHeight()), optionsCreateBitmapFactoryOptions.inPreferredConfig);
                                        pooledBitmap = BitmapPool.getInstance().getPooledBitmap(optionsCreateBitmapFactoryOptions);
                                        if (pooledBitmap != null) {
                                            try {
                                                Tracer.traceDebugC(LOG_CATEGORY, "Pooled bitmap was found for size ('%d,%d'), config: %s, totalBytes: %d", Integer.valueOf(resizedImageSize.getWidth()), Integer.valueOf(resizedImageSize.getHeight()), optionsCreateBitmapFactoryOptions.inPreferredConfig, Integer.valueOf(pooledBitmap.totalAllocationByteCount));
                                                optionsCreateBitmapFactoryOptions.inBitmap = pooledBitmap.getBitmap();
                                            } catch (Exception unused) {
                                                Tracer.traceWarning("could not load pooled bitmap", new Object[0]);
                                            }
                                        }
                                    } catch (Exception unused2) {
                                        pooledBitmap = null;
                                    }
                                    reusableBitmap = pooledBitmap;
                                    inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                                    if (inputStreamOpenInputStream != null) {
                                        throw new CCCException(uriInputStreamErrorMessage(uri, size, optionsCreateBitmapFactoryOptions.inSampleSize, optionsCreateBitmapFactoryOptions.inPreferredConfig));
                                    }
                                    bufferedInputStream2 = new BufferedInputStream(inputStreamOpenInputStream);
                                    try {
                                        try {
                                            bitmapDecodeStream = BitmapFactory.decodeStream(bufferedInputStream2, null, optionsCreateBitmapFactoryOptions);
                                        } catch (Throwable th3) {
                                            th = th3;
                                            bufferedInputStream = bufferedInputStream2;
                                            size3 = size;
                                            throw wrapDownsamplingException(th, uri, size3, optionsCreateBitmapFactoryOptions.inSampleSize, optionsCreateBitmapFactoryOptions.inPreferredConfig);
                                        }
                                    } catch (IllegalArgumentException e) {
                                        if ("Problem decoding into existing bitmap".equalsIgnoreCase(e.getMessage())) {
                                            optionsCreateBitmapFactoryOptions.inBitmap = null;
                                        }
                                        bitmapDecodeStream = null;
                                    }
                                    if (bitmapDecodeStream == null) {
                                        try {
                                            bufferedInputStream2.close();
                                        } catch (IOException unused3) {
                                        }
                                        inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
                                        try {
                                            if (inputStreamOpenInputStream2 != null) {
                                                throw new CCCException(uriInputStreamErrorMessage(uri, size, optionsCreateBitmapFactoryOptions.inSampleSize, optionsCreateBitmapFactoryOptions.inPreferredConfig));
                                            }
                                            bufferedInputStream3 = new BufferedInputStream(inputStreamOpenInputStream2);
                                            try {
                                                bitmapDecodeStream = BitmapFactory.decodeStream(bufferedInputStream3, null, optionsCreateBitmapFactoryOptions);
                                            } catch (Throwable th4) {
                                                th = th4;
                                                bufferedInputStream = bufferedInputStream3;
                                                size3 = size;
                                                inputStreamOpenInputStream = inputStreamOpenInputStream2;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            inputStreamOpenInputStream = inputStreamOpenInputStream2;
                                            bufferedInputStream = bufferedInputStream2;
                                            size3 = size;
                                            throw wrapDownsamplingException(th, uri, size3, optionsCreateBitmapFactoryOptions.inSampleSize, optionsCreateBitmapFactoryOptions.inPreferredConfig);
                                        }
                                    } else {
                                        inputStreamOpenInputStream2 = inputStreamOpenInputStream;
                                        bufferedInputStream3 = bufferedInputStream2;
                                    }
                                    if (bitmapDecodeStream != null) {
                                        Tracer.traceDebugC(LOG_CATEGORY, "decoded bitmap stats: totalSize=(%d)bytes, resolution=(%dx%d)", Integer.valueOf(bitmapDecodeStream.getByteCount()), Integer.valueOf(bitmapDecodeStream.getWidth()), Integer.valueOf(bitmapDecodeStream.getHeight()));
                                        if (orientation != 0) {
                                            bitmapDecodeStream = createRotatedBitmap(bitmapDecodeStream, orientation, false);
                                        }
                                        if (bitmapDecodeStream.getHeight() <= resizedImageSize.getHeight() || bitmapDecodeStream.getWidth() > resizedImageSize.getWidth()) {
                                            Tracer.traceDebugC(LOG_CATEGORY, "resizing image after decode", new Object[0]);
                                            bitmapDecodeStream = resizeImage(bitmapDecodeStream, resizedImageSize);
                                            Tracer.traceDebugC(LOG_CATEGORY, "resized image : resolution (%d,%d)", Integer.valueOf(bitmapDecodeStream.getWidth()), Integer.valueOf(bitmapDecodeStream.getHeight()));
                                        }
                                    }
                                    if (reusableBitmap != null) {
                                        reusableBitmap.dispose();
                                    }
                                    if (bitmapDecodeStream != null) {
                                        throw new IllegalStateException("both decode attempts failed for " + imageAttributesErrorString(uri, resizedImageSize, optionsCreateBitmapFactoryOptions.inSampleSize, optionsCreateBitmapFactoryOptions.inPreferredConfig));
                                    }
                                    try {
                                        bufferedInputStream3.close();
                                    } catch (IOException unused4) {
                                    }
                                    if (inputStreamOpenInputStream2 != null) {
                                        try {
                                            inputStreamOpenInputStream2.close();
                                        } catch (IOException unused5) {
                                        }
                                    }
                                    return bitmapDecodeStream;
                                } catch (Throwable th6) {
                                    th = th6;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                            }
                        } else {
                            z = false;
                            orientation = ExifUtil.getOrientation(context, uri);
                            imageSize = ExifUtil.getImageSize(context, uri);
                            if (z) {
                                size = new Size(optionsCreateBitmapFactoryOptions.outWidth, optionsCreateBitmapFactoryOptions.outHeight);
                            } else {
                                size = imageSize;
                            }
                            if (size.getHeight() > size.getWidth()) {
                                i3 = 90;
                            } else {
                                i3 = 0;
                            }
                            if (i3 == 90) {
                                size2 = new Size(i2, i);
                            } else {
                                size2 = new Size(i, i2);
                            }
                            resizedImageSize = getResizedImageSize(size, size2, Integer.valueOf(orientation));
                            Tracer.traceDebugC(LOG_CATEGORY, "original image exif orientation: %d", Integer.valueOf(orientation));
                            Tracer.traceDebugC(LOG_CATEGORY, "original image orientation: %d", Integer.valueOf(i3));
                            Tracer.traceDebugC(LOG_CATEGORY, "exif image size:(%d,%d)", Integer.valueOf(imageSize.getWidth()), Integer.valueOf(imageSize.getHeight()));
                            Tracer.traceDebugC(LOG_CATEGORY, "original image size:(%d,%d)", Integer.valueOf(size.getWidth()), Integer.valueOf(size.getHeight()));
                            Tracer.traceDebugC(LOG_CATEGORY, "desired image size:(%d,%d)", Integer.valueOf(size2.getWidth()), Integer.valueOf(size2.getHeight()));
                            Tracer.traceDebugC(LOG_CATEGORY, "calculated image size:(%d,%d)", Integer.valueOf(resizedImageSize.getWidth()), Integer.valueOf(resizedImageSize.getHeight()));
                            if (size.getWidth() > 0) {
                                optionsCreateBitmapFactoryOptions.inSampleSize = 2;
                                Tracer.traceError(new CCCException(String.format("Cannot load down sampled photo uri('%s') because the size ('%d,%d') is invalid.  Using default inSampleSize for decoding instead of most optimized inSampleSize", uri.getPath(), Integer.valueOf(size.getWidth()), Integer.valueOf(size.getHeight()))), "loadSampledDownImage", new Object[0]);
                            } else {
                                optionsCreateBitmapFactoryOptions.inSampleSize = 2;
                                Tracer.traceError(new CCCException(String.format("Cannot load down sampled photo uri('%s') because the size ('%d,%d') is invalid.  Using default inSampleSize for decoding instead of most optimized inSampleSize", uri.getPath(), Integer.valueOf(size.getWidth()), Integer.valueOf(size.getHeight()))), "loadSampledDownImage", new Object[0]);
                            }
                            Tracer.traceDebugC(LOG_CATEGORY, "inSampleSize: %d", Integer.valueOf(optionsCreateBitmapFactoryOptions.inSampleSize));
                            Tracer.traceDebugC(LOG_CATEGORY, "trying to get a Pooled bitmap size ('%d,%d'), config: %s", Integer.valueOf(resizedImageSize.getWidth()), Integer.valueOf(resizedImageSize.getHeight()), optionsCreateBitmapFactoryOptions.inPreferredConfig);
                            pooledBitmap = BitmapPool.getInstance().getPooledBitmap(optionsCreateBitmapFactoryOptions);
                            if (pooledBitmap != null) {
                                Tracer.traceDebugC(LOG_CATEGORY, "Pooled bitmap was found for size ('%d,%d'), config: %s, totalBytes: %d", Integer.valueOf(resizedImageSize.getWidth()), Integer.valueOf(resizedImageSize.getHeight()), optionsCreateBitmapFactoryOptions.inPreferredConfig, Integer.valueOf(pooledBitmap.totalAllocationByteCount));
                                optionsCreateBitmapFactoryOptions.inBitmap = pooledBitmap.getBitmap();
                            }
                            reusableBitmap = pooledBitmap;
                            inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                            if (inputStreamOpenInputStream != null) {
                                throw new CCCException(uriInputStreamErrorMessage(uri, size, optionsCreateBitmapFactoryOptions.inSampleSize, optionsCreateBitmapFactoryOptions.inPreferredConfig));
                            }
                            bufferedInputStream2 = new BufferedInputStream(inputStreamOpenInputStream);
                            bitmapDecodeStream = BitmapFactory.decodeStream(bufferedInputStream2, null, optionsCreateBitmapFactoryOptions);
                            if (bitmapDecodeStream == null) {
                                bufferedInputStream2.close();
                                inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
                                if (inputStreamOpenInputStream2 != null) {
                                    throw new CCCException(uriInputStreamErrorMessage(uri, size, optionsCreateBitmapFactoryOptions.inSampleSize, optionsCreateBitmapFactoryOptions.inPreferredConfig));
                                }
                                bufferedInputStream3 = new BufferedInputStream(inputStreamOpenInputStream2);
                                bitmapDecodeStream = BitmapFactory.decodeStream(bufferedInputStream3, null, optionsCreateBitmapFactoryOptions);
                            } else {
                                inputStreamOpenInputStream2 = inputStreamOpenInputStream;
                                bufferedInputStream3 = bufferedInputStream2;
                            }
                            if (bitmapDecodeStream != null) {
                                Tracer.traceDebugC(LOG_CATEGORY, "decoded bitmap stats: totalSize=(%d)bytes, resolution=(%dx%d)", Integer.valueOf(bitmapDecodeStream.getByteCount()), Integer.valueOf(bitmapDecodeStream.getWidth()), Integer.valueOf(bitmapDecodeStream.getHeight()));
                                if (orientation != 0) {
                                    bitmapDecodeStream = createRotatedBitmap(bitmapDecodeStream, orientation, false);
                                }
                                if (bitmapDecodeStream.getHeight() <= resizedImageSize.getHeight()) {
                                    Tracer.traceDebugC(LOG_CATEGORY, "resizing image after decode", new Object[0]);
                                    bitmapDecodeStream = resizeImage(bitmapDecodeStream, resizedImageSize);
                                    Tracer.traceDebugC(LOG_CATEGORY, "resized image : resolution (%d,%d)", Integer.valueOf(bitmapDecodeStream.getWidth()), Integer.valueOf(bitmapDecodeStream.getHeight()));
                                } else {
                                    Tracer.traceDebugC(LOG_CATEGORY, "resizing image after decode", new Object[0]);
                                    bitmapDecodeStream = resizeImage(bitmapDecodeStream, resizedImageSize);
                                    Tracer.traceDebugC(LOG_CATEGORY, "resized image : resolution (%d,%d)", Integer.valueOf(bitmapDecodeStream.getWidth()), Integer.valueOf(bitmapDecodeStream.getHeight()));
                                }
                            }
                            if (reusableBitmap != null) {
                                reusableBitmap.dispose();
                            }
                            if (bitmapDecodeStream != null) {
                                throw new IllegalStateException("both decode attempts failed for " + imageAttributesErrorString(uri, resizedImageSize, optionsCreateBitmapFactoryOptions.inSampleSize, optionsCreateBitmapFactoryOptions.inPreferredConfig));
                            }
                            bufferedInputStream3.close();
                            if (inputStreamOpenInputStream2 != null) {
                                inputStreamOpenInputStream2.close();
                            }
                            return bitmapDecodeStream;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        size3 = 0;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    size3 = 0;
                    bufferedInputStream = null;
                }
            }
        } catch (Throwable th10) {
            th = th10;
            bufferedInputStream = null;
            inputStreamOpenInputStream = null;
        }
        try {
            throw wrapDownsamplingException(th, uri, size3, optionsCreateBitmapFactoryOptions.inSampleSize, optionsCreateBitmapFactoryOptions.inPreferredConfig);
        } catch (Throwable th11) {
            if (bufferedInputStream != null) {
                try {
                    bufferedInputStream.close();
                } catch (IOException unused6) {
                }
            }
            if (inputStreamOpenInputStream != null) {
                try {
                    inputStreamOpenInputStream.close();
                    throw th11;
                } catch (IOException unused7) {
                    throw th11;
                }
            }
            throw th11;
        }
    }

    public static Bitmap optimizeImageQuality(Bitmap bitmap) {
        HiResTimer hiResTimer = new HiResTimer();
        try {
            try {
                hiResTimer.start();
                bitmap = adjustContrastAndBrightness(bitmap, 1.1f, 0.8415f);
            } catch (Exception e) {
                Tracer.traceError(e, "Failed to post process image", new Object[0]);
            }
            hiResTimer.stop();
            Tracer.traceDebugC(LOG_CATEGORY, "Took %d ms to post process image", Long.valueOf(hiResTimer.elapsedMillis()));
            return bitmap;
        } catch (Throwable th) {
            hiResTimer.stop();
            throw th;
        }
    }

    private static String uriInputStreamErrorMessage(Uri uri, Size size, int i, Bitmap.Config config) {
        return "could not open input-steam for " + imageAttributesErrorString(uri, size, i, config);
    }

    private static CCCException wrapDownsamplingException(Throwable th, Uri uri, Size size, int i, Bitmap.Config config) {
        if (th instanceof CCCException) {
            return (CCCException) th;
        }
        if (th instanceof FileNotFoundException) {
            return new CCCException("Due to FileNotFoundException, failed to create downsampled bitmap from " + imageAttributesErrorString(uri, size, i, config), th);
        }
        if (th instanceof IOException) {
            return new CCCException("Due to IOException, failed to create downsampled bitmap from " + imageAttributesErrorString(uri, size, i, config), th);
        }
        if (th instanceof OutOfMemoryError) {
            return new CCCException("Due to OutOfMemoryError, failed to create downsampled bitmap from " + imageAttributesErrorString(uri, size, i, config), th);
        }
        return new CCCException(th.getLocalizedMessage() + ", failed to create downsampled bitmap from " + imageAttributesErrorString(uri, size, i, config), th);
    }

    private static String imageAttributesErrorString(Uri uri, Size size, int i, Bitmap.Config config) {
        return uriString(uri) + "," + imageSizeString(size) + ",inSampleSize=" + i + ",inPreferredConfig=" + configString(config);
    }

    private static String uriString(Uri uri) {
        return "uri( " + uri + ")";
    }

    private static String imageSizeString(Size size) {
        if (size != null) {
            return "size(" + size.getWidth() + "," + size.getHeight() + ")";
        }
        return "size(unknown)";
    }

    /* JADX INFO: renamed from: com.cccis.framework.core.android.imaging.ImageUtil$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$android$graphics$Bitmap$Config;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            $SwitchMap$android$graphics$Bitmap$Config = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$android$graphics$Bitmap$Config[Bitmap.Config.HARDWARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$android$graphics$Bitmap$Config[Bitmap.Config.RGBA_F16.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$android$graphics$Bitmap$Config[Bitmap.Config.ARGB_4444.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$android$graphics$Bitmap$Config[Bitmap.Config.RGB_565.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$android$graphics$Bitmap$Config[Bitmap.Config.ALPHA_8.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private static String configString(Bitmap.Config config) {
        if (config != null) {
            switch (AnonymousClass1.$SwitchMap$android$graphics$Bitmap$Config[config.ordinal()]) {
                case 1:
                    return "ARGB_8888";
                case 2:
                    return "HARDWARE";
                case 3:
                    return "RGBA_F16";
                case 4:
                    return "ARGB_4444";
                case 5:
                    return "RGB_565";
                case 6:
                    return "ALPHA_8";
                default:
                    return EnvironmentCompat.MEDIA_UNKNOWN;
            }
        }
        return EnvironmentCompat.MEDIA_UNKNOWN;
    }

    public static Bitmap loadSampledDownImage(Context context, int i, int i2, int i3) {
        Bitmap bitmapDecodeResource;
        synchronized (syncRoot) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            options.inMutable = true;
            options.inTempStorage = new byte[16384];
            options.inScaled = false;
            options.inPreferQualityOverSpeed = true;
            BitmapFactory.decodeResource(context.getResources(), i, options);
            options.inJustDecodeBounds = false;
            options.inSampleSize = calculateInSampleSize(options.outWidth, options.outHeight, i2, i3);
            bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), i, options);
        }
        return bitmapDecodeResource;
    }

    public static byte[] resizeImageWithCompressionToByteArray(Bitmap bitmap, Size size, Bitmap.CompressFormat compressFormat, int i, int i2, int i3) {
        return compressToByteArray(resizeImage(bitmap, size), compressFormat, i, i2, i3);
    }

    public static Bitmap resizeImageWithCompression(Bitmap bitmap, Size size, Bitmap.CompressFormat compressFormat, int i, int i2, int i3) {
        return compressImage(resizeImage(bitmap, size), compressFormat, i, i2, i3);
    }

    public static Bitmap compressImage(Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i, int i2, int i3) {
        byte[] bArrCompressToByteArray = compressToByteArray(bitmap, compressFormat, i, i2, i3);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inMutable = true;
        return BitmapFactory.decodeByteArray(bArrCompressToByteArray, 0, bArrCompressToByteArray.length, options);
    }

    public static Bitmap resizeImage(Bitmap bitmap, Size size) {
        Size resizedImageSize = getResizedImageSize(new Size(bitmap.getWidth(), bitmap.getHeight()), size, null);
        Tracer.traceDebugC(LOG_CATEGORY, "before resize: bitmap stats: totalSize=(%d)bytes, resolution=(%dx%d)", Integer.valueOf(bitmap.getByteCount()), Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()));
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, resizedImageSize.getWidth(), resizedImageSize.getHeight(), true);
        Tracer.traceDebugC(LOG_CATEGORY, "after resize: bitmap stats: totalSize=(%d)bytes, resolution=(%dx%d)", Integer.valueOf(bitmapCreateScaledBitmap.getByteCount()), Integer.valueOf(bitmapCreateScaledBitmap.getWidth()), Integer.valueOf(bitmapCreateScaledBitmap.getHeight()));
        return bitmapCreateScaledBitmap;
    }

    public static Bitmap scaleDown(Bitmap bitmap, float f) {
        float fMin = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
        return Bitmap.createScaledBitmap(bitmap, Math.round(bitmap.getWidth() * fMin), Math.round(fMin * bitmap.getHeight()), true);
    }

    public static byte[] compressToByteArray(Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i, int i2, int i3) {
        Tracer.traceDebugC(LOG_CATEGORY, "compressToByteArray startQuality: %d, maxTotalBytes=%d", Integer.valueOf(i), Integer.valueOf(i3));
        byte[] bArrCompressToByteArray = compressToByteArray(bitmap, compressFormat, i);
        while (bArrCompressToByteArray.length > i3 && i >= i2) {
            i--;
            bArrCompressToByteArray = compressToByteArray(bitmap, compressFormat, i);
            Tracer.traceDebugC(LOG_CATEGORY, "last jpeg compression quality : %d", Integer.valueOf(i));
            Tracer.traceDebugC(LOG_CATEGORY, "bytes : %d", Integer.valueOf(bArrCompressToByteArray.length));
        }
        Tracer.traceDebugC(LOG_CATEGORY, "final compressed bitmap stats: totalSize=(%d)bytes, maxTotal=(%d)bytes, resolution=(%dx%d), quality=%d", Integer.valueOf(bArrCompressToByteArray.length), Integer.valueOf(i3), Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), Integer.valueOf(i));
        if (bArrCompressToByteArray.length <= i3) {
            Tracer.traceDebugC(LOG_CATEGORY, ";) compressed bitmap is within the MaxTotal bytes", new Object[0]);
            return bArrCompressToByteArray;
        }
        Tracer.traceDebugC(LOG_CATEGORY, "***** compressed bitmap is NOT within the MaxTotal bytes!!!!!", new Object[0]);
        return bArrCompressToByteArray;
    }

    public static byte[] compressToByteArray(Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i) {
        Tracer.traceDebugC(LOG_CATEGORY, "compressToByteArray: bitmap resolution (%d,%d), totalBytes: (%d)bytes, density: %d", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), Integer.valueOf(bitmap.getByteCount()), Integer.valueOf(bitmap.getDensity()));
        ContractUtils.requireNotNull(bitmap, "bitmap is null");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(compressFormat, i, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException e) {
            Tracer.traceError(e, "compressToByteArray error closing stream", new Object[0]);
        }
        Tracer.traceDebugC(LOG_CATEGORY, "compressToByteArray: bitmap stats: totalSize=(%d)bytes, resolution=(%dx%d), quality=(%d)", Integer.valueOf(byteArray.length), Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), Integer.valueOf(i));
        return byteArray;
    }

    public static int calculateInSampleSize(int i, int i2, int i3, int i4) {
        int i5 = 1;
        if (i2 <= i4 && i <= i3) {
            return 1;
        }
        int i6 = i2 / 2;
        int i7 = i / 2;
        while (i6 / i5 > i4 && i7 / i5 > i3) {
            i5 *= 2;
        }
        return i5;
    }

    public static Bitmap generateThumbnail(Bitmap bitmap, int i, int i2) {
        return ThumbnailUtils.extractThumbnail(bitmap, i, i2);
    }

    public static Bitmap createRotatedBitmap(Bitmap bitmap, float f, boolean z) {
        Matrix matrix = new Matrix();
        matrix.postRotate(f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        if (z) {
            try {
                if (!bitmap.isRecycled()) {
                    bitmap.recycle();
                    return bitmapCreateBitmap;
                }
            } catch (Exception e) {
                Tracer.traceError(e, "recycle scaled bitmap", new Object[0]);
            }
        }
        return bitmapCreateBitmap;
    }

    public static Bitmap blurBitmap(Bitmap bitmap, float f, boolean z, Context context) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_4444);
        RenderScript renderScriptCreate = RenderScript.create(context);
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap);
        Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
        scriptIntrinsicBlurCreate.setRadius(f);
        scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
        scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
        allocationCreateFromBitmap2.copyTo(bitmapCreateBitmap);
        if (z && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        renderScriptCreate.destroy();
        return bitmapCreateBitmap;
    }

    public static Size getResizedImageSize(Size size, Size size2, Integer num) {
        Size size3 = new Size(0, 0);
        if (!size.isEmpty()) {
            float width = size.getWidth();
            float height = size.getHeight();
            float width2 = size2.getWidth();
            float height2 = size2.getHeight();
            if (width < width2 || height < height2) {
                return size;
            }
            float f = (height / width) * width2;
            if (f < height2) {
                width2 = height2 * (width / height);
            } else {
                height2 = f;
            }
            size3.setWidth((int) width2);
            size3.setHeight((int) height2);
            if (num != null && (num.intValue() == 90 || num.intValue() == 270)) {
                int height3 = size3.getHeight();
                size3.setHeight(size3.getWidth());
                size3.setWidth(height3);
            }
        }
        return size3;
    }

    public static boolean isLandscape(Bitmap bitmap) {
        return bitmap.getWidth() > bitmap.getHeight();
    }

    public static void timeStampImage(Bitmap bitmap, String str) {
        Canvas canvas = bitmap.isMutable() ? new Canvas(bitmap) : new Canvas(bitmap.copy(Bitmap.Config.ARGB_8888, true));
        Paint paint = new Paint(5);
        paint.setTextSize(14.0f);
        Rect rect = new Rect();
        Size size = new Size(bitmap.getWidth(), bitmap.getHeight());
        paint.getTextBounds(str, 0, str.length(), rect);
        Rect rect2 = new Rect((size.getWidth() - rect.width()) - 40, (size.getHeight() - rect.height()) - 40, size.getWidth(), size.getHeight() - 40);
        Rect rect3 = new Rect(rect2);
        rect3.inset(-15, -15);
        rect3.offset(0, -rect.height());
        paint.setColor(-1);
        paint.setAlpha(46);
        canvas.drawRect(rect3, paint);
        paint.setAlpha(255);
        paint.setColor(-16777216);
        canvas.drawText(str, rect2.left, rect2.top, paint);
        paint.setAlpha(255);
        paint.setColor(-1);
        canvas.drawText(str, rect2.left - 1.0f, rect2.top - 1.0f, paint);
    }

    public static void disposeDrawable(Drawable drawable) {
        Bitmap bitmap;
        if (drawable == null) {
            return;
        }
        BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
        if (bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null || bitmap.isRecycled()) {
            return;
        }
        bitmap.recycle();
        Tracer.traceDebugC(LOG_CATEGORY, "recycled a bitmap with '%s (bytes)'", Integer.valueOf(bitmap.getByteCount()));
    }

    public static int getBytesAllocationCount(Size size, Bitmap.Config config) {
        int i;
        if (config == Bitmap.Config.ARGB_8888) {
            i = 4;
        } else if (config == Bitmap.Config.RGB_565 || config == Bitmap.Config.ARGB_4444) {
            i = 2;
        } else {
            Bitmap.Config config2 = Bitmap.Config.ALPHA_8;
            i = 1;
        }
        return size.getWidth() * size.getHeight() * i;
    }

    public static long getDateTakenMillis(Uri uri, Context context) {
        Uri uri2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Cursor cursorQuery = null;
        try {
            try {
                if ("content".equals(uri.getScheme())) {
                    uri2 = uri;
                    try {
                        cursorQuery = context.getContentResolver().query(uri2, null, null, null, null);
                        if (cursorQuery != null && cursorQuery.moveToFirst()) {
                            jCurrentTimeMillis = cursorQuery.getLong(cursorQuery.getColumnIndex("datetaken"));
                        }
                    } catch (Exception e) {
                        e = e;
                        Tracer.traceError(e, "failed to getDateTakenMillis for uri " + uri2.getPath(), new Object[0]);
                        return jCurrentTimeMillis;
                    }
                }
                return jCurrentTimeMillis;
            } catch (Exception e2) {
                e = e2;
                uri2 = uri;
            }
        } finally {
            if (0 != 0) {
                cursorQuery.close();
            }
        }
    }

    public static BitmapFactory.Options createBitmapFactoryOptions() {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inInputShareable = true;
        options.inPurgeable = true;
        options.inMutable = true;
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        options.inTempStorage = new byte[16384];
        options.inScaled = false;
        return options;
    }
}
