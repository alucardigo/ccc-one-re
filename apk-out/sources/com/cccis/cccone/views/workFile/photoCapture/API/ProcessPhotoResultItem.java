package com.cccis.cccone.views.workFile.photoCapture.API;

import com.cccis.framework.core.android.imaging.ExifData;
import com.cccis.framework.core.common.objectmodel.Size;
import io.ktor.http.ContentDisposition;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttachmentProcessor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/API/ProcessPhotoResultItem;", "", "imageBuffer", "", ContentDisposition.Parameters.Size, "Lcom/cccis/framework/core/common/objectmodel/Size;", "exifData", "Lcom/cccis/framework/core/android/imaging/ExifData;", "<init>", "([BLcom/cccis/framework/core/common/objectmodel/Size;Lcom/cccis/framework/core/android/imaging/ExifData;)V", "getImageBuffer", "()[B", "getSize", "()Lcom/cccis/framework/core/common/objectmodel/Size;", "getExifData", "()Lcom/cccis/framework/core/android/imaging/ExifData;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ProcessPhotoResultItem {
    public static final int $stable = 8;
    private final ExifData exifData;
    private final byte[] imageBuffer;
    private final Size size;

    public ProcessPhotoResultItem(byte[] imageBuffer, Size size, ExifData exifData) {
        Intrinsics.checkNotNullParameter(imageBuffer, "imageBuffer");
        Intrinsics.checkNotNullParameter(size, "size");
        this.imageBuffer = imageBuffer;
        this.size = size;
        this.exifData = exifData;
    }

    public /* synthetic */ ProcessPhotoResultItem(byte[] bArr, Size size, ExifData exifData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, size, (i & 4) != 0 ? null : exifData);
    }

    public final byte[] getImageBuffer() {
        return this.imageBuffer;
    }

    public final Size getSize() {
        return this.size;
    }

    public final ExifData getExifData() {
        return this.exifData;
    }
}
