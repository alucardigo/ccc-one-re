package com.google.android.gms.internal.firebase_ml;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import android.provider.MediaStore;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.GmsLogger;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzsd {
    private static final GmsLogger zzbin = new GmsLogger("MLKitImageUtils", "");
    private static zzsd zzbsi = new zzsd();

    private zzsd() {
    }

    public static zzsd zzqq() {
        return zzbsi;
    }

    public static Bitmap zza(ContentResolver contentResolver, Uri uri) throws IOException {
        Bitmap bitmapCreateBitmap;
        try {
            Bitmap bitmap = MediaStore.Images.Media.getBitmap(contentResolver, uri);
            int iZzb = zzb(contentResolver, uri);
            Matrix matrix = new Matrix();
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            switch (iZzb) {
                case 2:
                    matrix = new Matrix();
                    matrix.postScale(-1.0f, 1.0f);
                    break;
                case 3:
                    matrix.postRotate(180.0f);
                    break;
                case 4:
                    matrix.postScale(1.0f, -1.0f);
                    break;
                case 5:
                    matrix.postRotate(90.0f);
                    matrix.postScale(-1.0f, 1.0f);
                    break;
                case 6:
                    matrix.postRotate(90.0f);
                    break;
                case 7:
                    matrix.postRotate(-90.0f);
                    matrix.postScale(-1.0f, 1.0f);
                    break;
                case 8:
                    matrix.postRotate(-90.0f);
                    break;
                default:
                    matrix = null;
                    break;
            }
            Matrix matrix2 = matrix;
            if (matrix2 == null || bitmap == (bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix2, true))) {
                return bitmap;
            }
            bitmap.recycle();
            return bitmapCreateBitmap;
        } catch (FileNotFoundException e) {
            GmsLogger gmsLogger = zzbin;
            String strValueOf = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 21);
            sb.append("Could not open file: ");
            sb.append(strValueOf);
            gmsLogger.e("MLKitImageUtils", sb.toString(), e);
            throw e;
        }
    }

    private static int zzb(ContentResolver contentResolver, Uri uri) {
        if (!"content".equals(uri.getScheme()) && !"file".equals(uri.getScheme())) {
            return 0;
        }
        ExifInterface exifInterface = null;
        try {
            InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            try {
                ExifInterface exifInterface2 = new ExifInterface(inputStreamOpenInputStream);
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException e) {
                        e = e;
                        exifInterface = exifInterface2;
                        GmsLogger gmsLogger = zzbin;
                        String strValueOf = String.valueOf(uri);
                        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 48);
                        sb.append("failed to open file to read rotation meta data: ");
                        sb.append(strValueOf);
                        gmsLogger.e("MLKitImageUtils", sb.toString(), e);
                        exifInterface2 = exifInterface;
                    }
                }
                if (exifInterface2 == null) {
                    return 0;
                }
                return exifInterface2.getAttributeInt("Orientation", 1);
            } catch (Throwable th) {
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (Throwable th2) {
                        zzne.zza(th, th2);
                    }
                }
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
        }
    }
}
