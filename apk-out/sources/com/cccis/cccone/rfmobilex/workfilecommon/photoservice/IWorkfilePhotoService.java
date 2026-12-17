package com.cccis.cccone.rfmobilex.workfilecommon.photoservice;

import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.cccis.cccone.rfmobilex.workfilecommon.photouploader.DeletePhotoResult;
import com.cccis.cccone.rfmobilex.workfilecommon.photouploader.PhotoUploadResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: IWorkfilePhotoService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001Jn\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\tH¦@¢\u0006\u0002\u0010\u0011J<\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00132\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000bH¦@¢\u0006\u0002\u0010\u0014Jf\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\tH¦@¢\u0006\u0002\u0010\u0019Jd\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000bH¦@¢\u0006\u0002\u0010\u001eJ\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\tH¦@¢\u0006\u0002\u0010\"¨\u0006#À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/photoservice/IWorkfilePhotoService;", "", "processAndUploadPhoto", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/PhotoUploadResult;", "imageBuffer", "", "classificationType", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "label", "", "isPrimary", "", "shouldTimeStamp", "shouldSaveToGallery", "parts", "", "internalAttachmentTypeCode", "([BLcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processPhoto", "Lkotlin/Pair;", "([BLjava/lang/Boolean;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadPhoto", "guid", "fullSizeImageBuffer", "thumbnailImageBuffer", "(Ljava/lang/String;[B[BLcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "replacePhoto", "existingPhotoGuid", "createDateTime", "Lkotlinx/datetime/LocalDateTime;", "(Ljava/lang/String;[BLcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;Ljava/lang/String;ZLkotlinx/datetime/LocalDateTime;Ljava/lang/Boolean;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deletePhoto", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/DeletePhotoResult;", "photoGuid", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IWorkfilePhotoService {
    Object deletePhoto(String str, Continuation<? super DeletePhotoResult> continuation);

    Object processAndUploadPhoto(byte[] bArr, AttachmentClassificationType attachmentClassificationType, String str, Boolean bool, Boolean bool2, Boolean bool3, List<String> list, String str2, Continuation<? super PhotoUploadResult> continuation);

    Object processPhoto(byte[] bArr, Boolean bool, Boolean bool2, Continuation<? super Pair<byte[], byte[]>> continuation);

    Object replacePhoto(String str, byte[] bArr, AttachmentClassificationType attachmentClassificationType, String str2, boolean z, LocalDateTime localDateTime, Boolean bool, Boolean bool2, Continuation<? super PhotoUploadResult> continuation);

    Object uploadPhoto(String str, byte[] bArr, byte[] bArr2, AttachmentClassificationType attachmentClassificationType, String str2, boolean z, List<String> list, String str3, Continuation<? super PhotoUploadResult> continuation);

    /* JADX INFO: compiled from: IWorkfilePhotoService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object processAndUploadPhoto$default(IWorkfilePhotoService iWorkfilePhotoService, byte[] bArr, AttachmentClassificationType attachmentClassificationType, String str, Boolean bool, Boolean bool2, Boolean bool3, List list, String str2, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: processAndUploadPhoto");
        }
        if ((i & 2) != 0) {
            attachmentClassificationType = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            bool = null;
        }
        if ((i & 16) != 0) {
            bool2 = null;
        }
        if ((i & 32) != 0) {
            bool3 = null;
        }
        if ((i & 64) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i & 128) != 0) {
            str2 = null;
        }
        return iWorkfilePhotoService.processAndUploadPhoto(bArr, attachmentClassificationType, str, bool, bool2, bool3, list, str2, continuation);
    }

    static /* synthetic */ Object processPhoto$default(IWorkfilePhotoService iWorkfilePhotoService, byte[] bArr, Boolean bool, Boolean bool2, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: processPhoto");
        }
        if ((i & 2) != 0) {
            bool = null;
        }
        if ((i & 4) != 0) {
            bool2 = null;
        }
        return iWorkfilePhotoService.processPhoto(bArr, bool, bool2, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object uploadPhoto$default(IWorkfilePhotoService iWorkfilePhotoService, String str, byte[] bArr, byte[] bArr2, AttachmentClassificationType attachmentClassificationType, String str2, boolean z, List list, String str3, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: uploadPhoto");
        }
        if ((i & 8) != 0) {
            attachmentClassificationType = null;
        }
        if ((i & 16) != 0) {
            str2 = null;
        }
        if ((i & 32) != 0) {
            z = false;
        }
        if ((i & 64) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i & 128) != 0) {
            str3 = null;
        }
        return iWorkfilePhotoService.uploadPhoto(str, bArr, bArr2, attachmentClassificationType, str2, z, list, str3, continuation);
    }

    static /* synthetic */ Object replacePhoto$default(IWorkfilePhotoService iWorkfilePhotoService, String str, byte[] bArr, AttachmentClassificationType attachmentClassificationType, String str2, boolean z, LocalDateTime localDateTime, Boolean bool, Boolean bool2, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: replacePhoto");
        }
        if ((i & 4) != 0) {
            attachmentClassificationType = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            z = false;
        }
        if ((i & 32) != 0) {
            localDateTime = null;
        }
        if ((i & 64) != 0) {
            bool = null;
        }
        if ((i & 128) != 0) {
            bool2 = null;
        }
        return iWorkfilePhotoService.replacePhoto(str, bArr, attachmentClassificationType, str2, z, localDateTime, bool, bool2, continuation);
    }
}
