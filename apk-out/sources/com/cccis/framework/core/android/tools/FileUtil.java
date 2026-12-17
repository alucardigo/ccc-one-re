package com.cccis.framework.core.android.tools;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.cccis.framework.core.android.net.UriPair;
import com.cccis.framework.core.common.api.Tracer;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public final class FileUtil {
    public static String getPathFromURI(Uri uri, ContentResolver contentResolver) {
        if (uri.getScheme().equalsIgnoreCase("content")) {
            Cursor cursorQuery = contentResolver.query(uri, new String[]{"_data"}, null, null, null);
            if (cursorQuery == null) {
                return null;
            }
            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_data");
            cursorQuery.moveToFirst();
            String string = cursorQuery.getString(columnIndexOrThrow);
            cursorQuery.close();
            return string;
        }
        if (uri.getScheme().equalsIgnoreCase("file")) {
            return new File(uri.getPath()).getAbsolutePath();
        }
        return null;
    }

    public static Uri getExternalUri(File file, Context context, String str) {
        return FileProvider.getUriForFile(context, str, file);
    }

    public static boolean deleteFile(Uri uri) {
        return deleteFileInternal(new File(uri.getPath()));
    }

    public static boolean deleteFile(UriPair uriPair) {
        Uri externalUri;
        if (uriPair.getInternalUri() != null) {
            externalUri = uriPair.getInternalUri();
        } else {
            externalUri = uriPair.getExternalUri();
        }
        return deleteFile(externalUri);
    }

    private static boolean deleteFileInternal(File file) {
        if (file == null || !file.exists()) {
            return false;
        }
        boolean zDelete = file.delete();
        Tracer.traceDebug("%s at '%s'", zDelete ? "successfully deleted file" : "failed to delete file", file.getAbsolutePath());
        return zDelete;
    }

    public static boolean moveFile(File file, File file2) throws IOException {
        copyFile(file, file2);
        return deleteFile(Uri.fromFile(file));
    }

    public static void copyFile(File file, File file2) throws IOException {
        ContractUtils.requireNotNull(file);
        ContractUtils.requireNotNull(file2);
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i > 0) {
                            fileOutputStream.write(bArr, 0, i);
                        } else {
                            fileOutputStream.close();
                            fileInputStream.close();
                            return;
                        }
                        try {
                            fileInputStream.close();
                        } catch (Throwable th) {
                            th.addSuppressed(th);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                fileInputStream.close();
                throw th4;
            }
        } catch (Exception e) {
            Tracer.traceError(e, String.format("failed to copyFile from '%s' to '%s'", file.getAbsolutePath(), file2.getAbsolutePath()), new Object[0]);
        }
    }

    public static void saveBytesToDisk(Context context, Uri uri, byte[] bArr) throws IOException {
        OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri);
        if (outputStreamOpenOutputStream != null) {
            try {
                outputStreamOpenOutputStream.write(bArr);
            } catch (Throwable th) {
                if (outputStreamOpenOutputStream != null) {
                    try {
                        outputStreamOpenOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        if (outputStreamOpenOutputStream != null) {
            outputStreamOpenOutputStream.close();
        }
    }

    public static void ensureDirectoryExists(File file) {
        File parentFile = file.getParentFile();
        if (parentFile == null || parentFile.exists()) {
            return;
        }
        parentFile.mkdirs();
    }
}
