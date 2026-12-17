package com.cccis.framework.core.android.provider;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.cccis.cccone.services.attachment.tasks.AttachmentImportBackgroundTaskProcessor;
import com.cccis.framework.core.android.imaging.ExifData;
import com.cccis.framework.core.android.imaging.ExifUtil;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.exceptions.CCCIOException;
import io.ktor.http.ContentType;
import java.io.File;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaStoreUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/framework/core/android/provider/MediaStoreUtil;", "", "<init>", "()V", "Companion", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MediaStoreUtil {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MediaStoreUtil.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0007J,\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¨\u0006\u0011"}, d2 = {"Lcom/cccis/framework/core/android/provider/MediaStoreUtil$Companion;", "", "<init>", "()V", "insertImage", "Landroid/net/Uri;", "resolver", "Landroid/content/ContentResolver;", ContentType.Image.TYPE, "Landroid/graphics/Bitmap;", "relativePath", "", "displayName", "contentResolver", "source", "exifData", "Lcom/cccis/framework/core/android/imaging/ExifData;", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Uri insertImage(ContentResolver resolver, Bitmap image, String relativePath, String displayName) throws Throwable {
            Intrinsics.checkNotNullParameter(resolver, "resolver");
            Intrinsics.checkNotNullParameter(image, "image");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            if (Build.VERSION.SDK_INT < 29) {
                throw new UnsupportedOperationException("SDK Version must be Build.VERSION_CODES.Q or greater to use this function");
            }
            String str = relativePath + File.pathSeparator + displayName;
            Tracer.traceDebug("Inserting image into the Scoped Storage MediaStore at path " + str, new Object[0]);
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", displayName);
            contentValues.put("mime_type", AttachmentImportBackgroundTaskProcessor.MIME_TYPE);
            if (relativePath != null) {
                contentValues.put("relative_path", relativePath);
            }
            contentValues.put("is_pending", (Integer) 1);
            Uri uriInsert = resolver.insert(MediaStore.Images.Media.getContentUri("external_primary"), contentValues);
            OutputStream outputStream = null;
            if (uriInsert == null) {
                throw new CCCException("Failed to create external content URI to path [" + str + "]", null, 2, null);
            }
            try {
                try {
                    OutputStream outputStreamOpenOutputStream = resolver.openOutputStream(uriInsert);
                    try {
                        if (outputStreamOpenOutputStream == null) {
                            throw new CCCException("Output stream is null when trying to create media store image", null, 2, null);
                        }
                        Tracer.traceDebug("%s compressed image to stream", image.compress(Bitmap.CompressFormat.JPEG, 100, outputStreamOpenOutputStream) ? "Successfully" : "Failed to");
                        outputStreamOpenOutputStream.flush();
                        outputStreamOpenOutputStream.close();
                        contentValues.clear();
                        contentValues.put("is_pending", (Integer) 0);
                        resolver.update(uriInsert, contentValues, null, null);
                        return uriInsert;
                    } catch (Exception e) {
                        e = e;
                        outputStream = outputStreamOpenOutputStream;
                        throw new CCCIOException(str, "An error occurred while compressing image to stream", e);
                    } catch (Throwable th) {
                        th = th;
                        outputStream = outputStreamOpenOutputStream;
                        if (outputStream != null) {
                            outputStream.flush();
                        }
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        public final Uri insertImage(ContentResolver contentResolver, Bitmap source, String displayName, ExifData exifData) throws Throwable {
            Uri uriInsert;
            Long createDate;
            Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", displayName);
            contentValues.put("mime_type", AttachmentImportBackgroundTaskProcessor.MIME_TYPE);
            contentValues.put("_data", AttachmentImportBackgroundTaskProcessor.MIME_TYPE);
            if (exifData != null && (createDate = exifData.getCreateDate()) != null) {
                long jLongValue = createDate.longValue();
                try {
                    contentValues.put("date_added", Long.valueOf(jLongValue / 1000));
                    contentValues.put("datetaken", Long.valueOf(jLongValue));
                } catch (Exception e) {
                    Tracer.traceError(e, "Failed to parse ExifData createDate", new Object[0]);
                }
            }
            try {
                uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                try {
                    if (source != null && uriInsert != null) {
                        OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                        if (outputStreamOpenOutputStream != null) {
                            OutputStream outputStream = outputStreamOpenOutputStream;
                            try {
                                Boolean.valueOf(source.compress(Bitmap.CompressFormat.JPEG, 100, outputStreamOpenOutputStream));
                                CloseableKt.closeFinally(outputStream, null);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    CloseableKt.closeFinally(outputStream, th);
                                    throw th2;
                                }
                            }
                        }
                        if (exifData != null) {
                            try {
                                ExifUtil.copyExifData(exifData, uriInsert, contentResolver);
                            } catch (Exception e2) {
                                Tracer.traceError(e2, "Unable to copy exif data while inserting image to gallery", new Object[0]);
                            }
                        }
                        MediaStore.Images.Thumbnails.getThumbnail(contentResolver, ContentUris.parseId(uriInsert), 1, null);
                    } else {
                        Tracer.traceError(new CCCException("Failed to create thumbnail, removing original", null, 2, null), "Source bitmap is null", new Object[0]);
                        if (uriInsert == null) {
                            return null;
                        }
                        contentResolver.delete(uriInsert, null, null);
                        return null;
                    }
                } catch (Exception e3) {
                    e = e3;
                    Tracer.traceError(e, "Failed to insert image", new Object[0]);
                    if (uriInsert != null) {
                        contentResolver.delete(uriInsert, null, null);
                        return null;
                    }
                }
            } catch (Exception e4) {
                e = e4;
                uriInsert = null;
            }
            return uriInsert;
        }
    }
}
