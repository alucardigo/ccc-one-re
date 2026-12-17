package com.cccis.framework.core.android.imaging;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.cccis.framework.core.android.tools.FileUtil;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCIOException;
import com.cccis.framework.core.common.objectmodel.Size;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public final class ExifUtil {
    public static void copyExifData(ExifData exifData, Uri uri, ContentResolver contentResolver) throws Throwable {
        String path = uri.getPath();
        try {
            CCCExifInterface cCCExifInterface = new CCCExifInterface(path);
            cCCExifInterface.setAttributes(exifData.getAttributes());
            cCCExifInterface.saveAttributes();
            Tracer.traceDebug("Successfully transferred ExifData to '%s'", path);
        } catch (IOException e) {
            throw new CCCIOException(path, "Failed to copy Exif data to destination.", e);
        }
    }

    public static void copyExifData(ExifData exifData, String str, ContentResolver contentResolver) throws Throwable {
        try {
            CCCExifInterface cCCExifInterface = new CCCExifInterface(str);
            cCCExifInterface.setAttributes(exifData.getAttributes());
            cCCExifInterface.setAttribute("PixelXDimension", exifData.getWidth().toString());
            cCCExifInterface.setAttribute("PixelYDimension", exifData.getHeight().toString());
            cCCExifInterface.setAttribute("MeteringMode", exifData.getMeteringMode());
            cCCExifInterface.setAttribute("ResolutionUnit", exifData.getResolutionUnit());
            cCCExifInterface.setAttribute("Compression", exifData.getCompression());
            cCCExifInterface.saveAttributes();
            Tracer.traceDebug("Successfully transferred ExifData to '%s'", str);
        } catch (IOException e) {
            throw new CCCIOException(str, "Failed to copy Exif data to destination.", e);
        }
    }

    public static ExifData readAllAttributes(Context context, InputStream inputStream) throws IOException {
        return new ExifData(new CCCExifInterface(inputStream).getAllAttributes());
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0053 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static CCCExifInterface getExifInterface(Context context, Uri uri) throws Throwable {
        InputStream inputStreamOpenInputStream;
        InputStream inputStream = null;
        if (!isExifInterfacable(uri)) {
            return null;
        }
        try {
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            try {
                try {
                    CCCExifInterface cCCExifInterface = new CCCExifInterface(inputStreamOpenInputStream);
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                            return cCCExifInterface;
                        } catch (IOException e) {
                            Tracer.traceError(e, "Failed to close inputStream for ExifInterface", new Object[0]);
                        }
                    }
                    return cCCExifInterface;
                } catch (Exception e2) {
                    e = e2;
                    Tracer.traceError(e, "getImageSize, uri " + uri.getPath(), new Object[0]);
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (IOException e3) {
                            Tracer.traceError(e3, "Failed to close inputStream for ExifInterface", new Object[0]);
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpenInputStream;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e4) {
                        Tracer.traceError(e4, "Failed to close inputStream for ExifInterface", new Object[0]);
                    }
                }
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            inputStreamOpenInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (inputStream != null) {
                inputStream.close();
            }
            throw th;
        }
    }

    public static void setOrientation(Context context, Uri uri, int i) {
        if (isExifInterfacable(uri)) {
            InputStream inputStreamOpenInputStream = null;
            try {
                try {
                    inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                    ExifInterface exifInterface = new ExifInterface(inputStreamOpenInputStream);
                    exifInterface.setAttribute("Orientation", Integer.toString(i));
                    exifInterface.saveAttributes();
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (IOException e) {
                            Tracer.traceError(e, "Failed to close inputStream for ExifInterface", new Object[0]);
                        }
                    }
                } catch (IOException e2) {
                    Tracer.traceError(e2, "resetOrientation, uri " + uri.getPath(), new Object[0]);
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (IOException e3) {
                            Tracer.traceError(e3, "Failed to close inputStream for ExifInterface", new Object[0]);
                        }
                    }
                }
            } catch (Throwable th) {
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException e4) {
                        Tracer.traceError(e4, "Failed to close inputStream for ExifInterface", new Object[0]);
                    }
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public static int getOrientation(Context context, Uri uri) {
        int i;
        int i2 = 0;
        if (isExifInterfacable(uri)) {
            ?? OpenInputStream = 0;
            OpenInputStream = 0;
            try {
                try {
                    OpenInputStream = context.getContentResolver().openInputStream(uri);
                    int attributeInt = new ExifInterface((InputStream) OpenInputStream).getAttributeInt("Orientation", 1);
                    if (attributeInt == 3) {
                        i = external.sdk.pendo.io.mozilla.javascript.Context.VERSION_1_8;
                    } else if (attributeInt != 6) {
                        i = attributeInt != 8 ? 0 : 270;
                    } else {
                        i = 90;
                    }
                    if (OpenInputStream != 0) {
                        try {
                            OpenInputStream.close();
                        } catch (IOException e) {
                            OpenInputStream = new Object[0];
                            Tracer.traceError(e, "Failed to close inputStream for ExifInterface", OpenInputStream);
                        }
                    }
                    i2 = i;
                    OpenInputStream = OpenInputStream;
                } catch (Throwable th) {
                    if (OpenInputStream != 0) {
                        try {
                            OpenInputStream.close();
                        } catch (IOException e2) {
                            Tracer.traceError(e2, "Failed to close inputStream for ExifInterface", new Object[i2]);
                        }
                    }
                    throw th;
                }
            } catch (Exception e3) {
                Tracer.traceError(e3, "getOrientation", new Object[0]);
                OpenInputStream = OpenInputStream;
                if (OpenInputStream != 0) {
                    try {
                        OpenInputStream.close();
                        OpenInputStream = OpenInputStream;
                    } catch (IOException e4) {
                        Tracer.traceError(e4, "Failed to close inputStream for ExifInterface", new Object[0]);
                        OpenInputStream = OpenInputStream;
                    }
                }
            }
        }
        return i2;
    }

    public static Size getImageSize(Context context, Uri uri) {
        int attributeInt;
        int attributeInt2;
        int i = 0;
        if (isExifInterfacable(uri)) {
            InputStream inputStreamOpenInputStream = null;
            try {
                try {
                    inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                    ExifInterface exifInterface = new ExifInterface(inputStreamOpenInputStream);
                    attributeInt2 = exifInterface.getAttributeInt("ImageWidth", 0);
                    try {
                        attributeInt = exifInterface.getAttributeInt("ImageLength", 0);
                        if (inputStreamOpenInputStream != null) {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException e) {
                                Tracer.traceError(e, "Failed to close inputStream for ExifInterface", new Object[0]);
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        Tracer.traceError(e, "getImageSize, uri " + uri.getPath(), new Object[0]);
                        if (inputStreamOpenInputStream != null) {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException e3) {
                                Tracer.traceError(e3, "Failed to close inputStream for ExifInterface", new Object[0]);
                            }
                        }
                        attributeInt = 0;
                    }
                } catch (Throwable th) {
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (IOException e4) {
                            Tracer.traceError(e4, "Failed to close inputStream for ExifInterface", new Object[i]);
                        }
                    }
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
                attributeInt2 = 0;
            }
            i = attributeInt2;
        } else {
            attributeInt = 0;
        }
        return new Size(i, attributeInt);
    }

    public static int getTagIntValue(Context context, Uri uri, String str, int i) {
        try {
            String pathFromURI = FileUtil.getPathFromURI(uri, context.getContentResolver());
            if (TextUtils.isEmpty(pathFromURI)) {
                pathFromURI = new File(uri.getPath()).getAbsolutePath();
            }
            return new ExifInterface(pathFromURI).getAttributeInt(str, i);
        } catch (Exception e) {
            Tracer.traceError(e, "getTagIntValue, uri('%s'), exifTag('%s')", uri.getPath(), str);
            return 0;
        }
    }

    public static String getTagStringValue(Context context, Uri uri, String str) {
        try {
            String pathFromURI = FileUtil.getPathFromURI(uri, context.getContentResolver());
            if (TextUtils.isEmpty(pathFromURI)) {
                pathFromURI = new File(uri.getPath()).getAbsolutePath();
            }
            return new ExifInterface(pathFromURI).getAttribute(str);
        } catch (Exception e) {
            Tracer.traceError(e, "getTagStringValue, uri('%s'), exifTag('%s')", uri.getPath(), str);
            return null;
        }
    }

    private static boolean isExifInterfacable(Uri uri) {
        return uri.getScheme().equalsIgnoreCase("content") || uri.getScheme().equalsIgnoreCase("file");
    }
}
