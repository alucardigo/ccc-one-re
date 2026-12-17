package com.cccis.framework.camera;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.webkit.MimeTypeMap;
import com.cccis.framework.core.android.imaging.ExifData;
import com.cccis.framework.core.android.provider.MediaStoreUtil;
import com.cccis.framework.core.android.tools.FileUtil;
import com.cccis.framework.core.common.api.Tracer;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Comparator;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: CameraStorageUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/framework/camera/CameraStorageUtil;", "", "<init>", "()V", "Companion", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CameraStorageUtil {
    private static final String CameraFolder = "Camera";
    private static final String GalleryRelativePath = "CCC ONE";
    private static final String JpegSuffix = ".jpg";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String jpegMimeType = MimeTypeMap.getSingleton().getMimeTypeFromExtension("jpg");

    /* JADX INFO: compiled from: CameraStorageUtil.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\u0005H\u0002J\u0010\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rJ\"\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\"\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/cccis/framework/camera/CameraStorageUtil$Companion;", "", "<init>", "()V", "GalleryRelativePath", "", "CameraFolder", "JpegSuffix", "jpegMimeType", "createDefaultFileName", "createOutputImageFile", "Ljava/io/File;", "context", "Landroid/content/Context;", "saveBitmapToMediaStore", "Landroid/net/Uri;", "bitmap", "Landroid/graphics/Bitmap;", "exifData", "Lcom/cccis/framework/core/android/imaging/ExifData;", "createOutputGalleryImageFile", "relativePath", "writeImageToGallery", "getMostRecentOutputImageFile", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final String createDefaultFileName() {
            return "JPEG_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date()) + "_";
        }

        public final File createOutputImageFile(Context context) throws IOException {
            Intrinsics.checkNotNullParameter(context, "context");
            File file = new File(context.getExternalFilesDir(Environment.DIRECTORY_DCIM), CameraStorageUtil.CameraFolder);
            if (!file.exists()) {
                file.mkdirs();
            }
            File fileCreateTempFile = File.createTempFile(createDefaultFileName(), CameraStorageUtil.JpegSuffix, file);
            if (fileCreateTempFile.exists()) {
                return fileCreateTempFile;
            }
            return null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v7, types: [T, android.net.Uri] */
        public final Uri saveBitmapToMediaStore(Context context, Bitmap bitmap, ExifData exifData) throws Throwable {
            String pathFromURI;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            ContentResolver contentResolver = context.getContentResolver();
            String strCreateDefaultFileName = createDefaultFileName();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (Build.VERSION.SDK_INT > 28) {
                MediaStoreUtil.Companion companion = MediaStoreUtil.INSTANCE;
                Intrinsics.checkNotNull(contentResolver);
                objectRef.element = companion.insertImage(contentResolver, bitmap, Environment.DIRECTORY_PICTURES + "/CCC ONE", strCreateDefaultFileName);
            } else {
                File fileWriteImageToGallery = writeImageToGallery(context, bitmap, CameraStorageUtil.GalleryRelativePath);
                T externalUri = 0;
                if (fileWriteImageToGallery != null) {
                    MediaScannerConnection.scanFile(context, new String[]{fileWriteImageToGallery.getAbsolutePath()}, new String[]{CameraStorageUtil.jpegMimeType}, null);
                    externalUri = FileUtil.getExternalUri(fileWriteImageToGallery, context, context.getPackageName());
                } else {
                    MediaStoreUtil.Companion companion2 = MediaStoreUtil.INSTANCE;
                    Intrinsics.checkNotNull(contentResolver);
                    Uri uriInsertImage = companion2.insertImage(contentResolver, bitmap, strCreateDefaultFileName, exifData);
                    if (uriInsertImage != null) {
                        try {
                            pathFromURI = FileUtil.getPathFromURI(uriInsertImage, contentResolver);
                        } catch (IllegalArgumentException e) {
                            Tracer.traceError(e, "Failed to get actual path from Uri: " + uriInsertImage, new Object[0]);
                            pathFromURI = null;
                        }
                        if (pathFromURI != null) {
                            MediaScannerConnection.scanFile(context, new String[]{pathFromURI}, new String[]{CameraStorageUtil.jpegMimeType}, null);
                        }
                        externalUri = uriInsertImage;
                    }
                }
                objectRef.element = externalUri;
            }
            return (Uri) objectRef.element;
        }

        private final File createOutputGalleryImageFile(String relativePath) throws IOException {
            File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), relativePath);
            if (!file.exists()) {
                file.mkdirs();
            }
            File fileCreateTempFile = File.createTempFile(createDefaultFileName(), CameraStorageUtil.JpegSuffix, file);
            if (fileCreateTempFile.exists()) {
                return fileCreateTempFile;
            }
            return null;
        }

        private final File writeImageToGallery(Context context, Bitmap bitmap, String relativePath) throws IOException {
            File fileCreateOutputGalleryImageFile = createOutputGalleryImageFile(relativePath);
            if (fileCreateOutputGalleryImageFile == null) {
                return null;
            }
            Uri externalUri = FileUtil.getExternalUri(fileCreateOutputGalleryImageFile, context, context.getPackageName());
            Intrinsics.checkNotNullExpressionValue(externalUri, "getExternalUri(...)");
            OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(externalUri);
            if (outputStreamOpenOutputStream == null) {
                return fileCreateOutputGalleryImageFile;
            }
            OutputStream outputStream = outputStreamOpenOutputStream;
            try {
                Boolean.valueOf(bitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStreamOpenOutputStream));
                CloseableKt.closeFinally(outputStream, null);
                return fileCreateOutputGalleryImageFile;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(outputStream, th);
                    throw th2;
                }
            }
        }

        public final File getMostRecentOutputImageFile(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                File file = new File(context.getExternalFilesDir(Environment.DIRECTORY_DCIM), CameraStorageUtil.CameraFolder);
                if (!file.exists()) {
                    file.mkdirs();
                }
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length > 1) {
                    ArraysKt.sortWith(fileArrListFiles, new Comparator() { // from class: com.cccis.framework.camera.CameraStorageUtil$Companion$getMostRecentOutputImageFile$$inlined$sortByDescending$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(Long.valueOf(((File) t2).lastModified()), Long.valueOf(((File) t).lastModified()));
                        }
                    });
                }
                if (fileArrListFiles != null) {
                    return (File) ArraysKt.firstOrNull(fileArrListFiles);
                }
                return null;
            } catch (Exception e) {
                Tracer.traceError(e, "Failed to get most recently created image taken file for camera.", new Object[0]);
                return null;
            }
        }
    }
}
