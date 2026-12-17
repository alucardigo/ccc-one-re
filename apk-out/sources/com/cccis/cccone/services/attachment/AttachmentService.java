package com.cccis.cccone.services.attachment;

import android.graphics.Bitmap;
import com.cccis.cccone.p002domainobjects.AttachmentBatchAddHeadersResponse;
import com.cccis.cccone.p002domainobjects.AttachmentRequests;
import com.cccis.cccone.p002domainobjects.AttachmentUploadRequest;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.framework.core.android.imaging.ExifData;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import com.cccis.framework.core.common.objectmodel.Function;
import com.cccis.framework.core.common.objectmodel.Size;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.Deferred;

/* JADX INFO: compiled from: AttachmentService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0007J\u001e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0007J\u0018\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0007J:\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H¦@¢\u0006\u0002\u0010\u0013J0\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH¦@¢\u0006\u0002\u0010\u0014J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH&J6\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH¦@¢\u0006\u0002\u0010\u001aJ.\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH¦@¢\u0006\u0002\u0010\u001bJ$\u0010\u001c\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH&J2\u0010\u001c\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060 2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH&J \u0010!\u001a\u00020\"2\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\"H&J\u0018\u0010&\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH&J \u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004H¦@¢\u0006\u0002\u0010+J\u0016\u0010,\u001a\u00020\u00172\u0006\u0010)\u001a\u00020*H¦@¢\u0006\u0002\u0010-J\u001c\u0010.\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u00101\u001a\u000202H¦@¢\u0006\u0002\u00103J\u0016\u00104\u001a\u00020\u00172\u0006\u00105\u001a\u00020*H¦@¢\u0006\u0002\u0010-J\u0016\u00106\u001a\u00020\u000f2\u0006\u00101\u001a\u000207H¦@¢\u0006\u0002\u00108J \u00109\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010:\u001a\u0004\u0018\u00010\u0006H¦@¢\u0006\u0002\u0010;J&\u0010<\u001a\u00020\u00172\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u00062\u0006\u0010@\u001a\u00020*H¦@¢\u0006\u0002\u0010AJ\b\u0010B\u001a\u00020\u0017H&¨\u0006CÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/attachment/AttachmentService;", "", "downloadBitmapAsync", "Lkotlinx/coroutines/Deferred;", "Landroid/graphics/Bitmap;", "guid", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadThumbnailBitmapAsync", "downloadPDFDocument", "", "cacheJpegImageBufferAsync", "Ljava/io/File;", "imageBuffer", "isThumbnail", "", "isPrivate", "exifData", "Lcom/cccis/framework/core/android/imaging/ExifData;", "([BLjava/lang/String;ZZLcom/cccis/framework/core/android/imaging/ExifData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "([BLjava/lang/String;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCachedJpegImageBuffer", "cacheBitmapAsync", "", "bitmap", "useDiskCache", "(Landroid/graphics/Bitmap;Ljava/lang/String;ZZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Landroid/graphics/Bitmap;Ljava/lang/String;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCachedBitmap", "targetSize", "Lcom/cccis/framework/core/common/objectmodel/Size;", "cacheKeyBuilder", "Lcom/cccis/framework/core/common/objectmodel/Function;", "getCachedCompressedBitmapSize", "", "compressFormat", "Landroid/graphics/Bitmap$CompressFormat;", "quality", "removeCachedBitmap", "addAttachmentAsync", "Lcom/cccis/cccone/domainobjects/WorkFile;", "workFileAttachment", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "(Lcom/cccis/cccone/domainobjects/WorkFileAttachment;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queueAttachmentAsync", "(Lcom/cccis/cccone/domainobjects/WorkFileAttachment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "importPhotosAsync", "Lcom/cccis/framework/core/common/objectmodel/ApiResult;", "Lcom/cccis/cccone/domainobjects/AttachmentBatchAddHeadersResponse;", "request", "Lcom/cccis/cccone/domainobjects/AttachmentRequests;", "(Lcom/cccis/cccone/domainobjects/AttachmentRequests;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "importPhotoAsync", "attachment", "uploadAttachmentAsync", "Lcom/cccis/cccone/domainobjects/AttachmentUploadRequest;", "(Lcom/cccis/cccone/domainobjects/AttachmentUploadRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deletePhotoAsync", "primaryAttachmentId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retakePhotoAsync", "workFileID", "", "attachmentID", "existingAttachment", "(JLjava/lang/String;Lcom/cccis/cccone/domainobjects/WorkFileAttachment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearInMemoryBitmapCache", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AttachmentService {
    Object addAttachmentAsync(WorkFileAttachment workFileAttachment, Bitmap bitmap, Continuation<? super WorkFile> continuation);

    Object cacheBitmapAsync(Bitmap bitmap, String str, boolean z, boolean z2, Continuation<? super Unit> continuation);

    Object cacheBitmapAsync(Bitmap bitmap, String str, boolean z, boolean z2, boolean z3, Continuation<? super Unit> continuation);

    Object cacheJpegImageBufferAsync(byte[] bArr, String str, boolean z, boolean z2, ExifData exifData, Continuation<? super File> continuation);

    Object cacheJpegImageBufferAsync(byte[] bArr, String str, boolean z, boolean z2, Continuation<? super File> continuation);

    void clearInMemoryBitmapCache();

    Object deletePhotoAsync(String str, String str2, Continuation<? super Unit> continuation);

    Object downloadBitmapAsync(String str, Continuation<? super Deferred<Bitmap>> continuation);

    Object downloadPDFDocument(String str, Continuation<? super byte[]> continuation);

    Object downloadThumbnailBitmapAsync(String str, Continuation<? super Deferred<Bitmap>> continuation);

    Bitmap getCachedBitmap(String guid, boolean isThumbnail, Function<String> cacheKeyBuilder, Size targetSize);

    Bitmap getCachedBitmap(String guid, boolean isThumbnail, Size targetSize);

    int getCachedCompressedBitmapSize(Bitmap bitmap, Bitmap.CompressFormat compressFormat, int quality);

    byte[] getCachedJpegImageBuffer(String guid, boolean isThumbnail);

    Object importPhotoAsync(WorkFileAttachment workFileAttachment, Continuation<? super Unit> continuation);

    Object importPhotosAsync(AttachmentRequests attachmentRequests, Continuation<? super ApiResult<AttachmentBatchAddHeadersResponse>> continuation);

    Object queueAttachmentAsync(WorkFileAttachment workFileAttachment, Continuation<? super Unit> continuation);

    boolean removeCachedBitmap(String guid, boolean isThumbnail);

    Object retakePhotoAsync(long j, String str, WorkFileAttachment workFileAttachment, Continuation<? super Unit> continuation);

    Object uploadAttachmentAsync(AttachmentUploadRequest attachmentUploadRequest, Continuation<? super Boolean> continuation);
}
