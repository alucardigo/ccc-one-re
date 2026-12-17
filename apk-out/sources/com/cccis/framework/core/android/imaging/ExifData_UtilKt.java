package com.cccis.framework.core.android.imaging;

import android.content.Context;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExifData+Util.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"saveToFile", "", "Lcom/cccis/framework/core/android/imaging/ExifData;", "context", "Landroid/content/Context;", "file", "Ljava/io/File;", "FrameworkCore"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ExifData_UtilKt {
    public static final void saveToFile(ExifData exifData, Context context, File file) throws Throwable {
        Intrinsics.checkNotNullParameter(exifData, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(file, "file");
        ExifUtil.copyExifData(exifData, file.getAbsolutePath(), context.getContentResolver());
    }
}
