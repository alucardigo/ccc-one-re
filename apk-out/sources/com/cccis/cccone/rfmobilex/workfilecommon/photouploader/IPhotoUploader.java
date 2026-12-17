package com.cccis.cccone.rfmobilex.workfilecommon.photouploader;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IPhotoUploader.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH¦@¢\u0006\u0002\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/IPhotoUploader;", "", "uploadPhotoAsync", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/PhotoUploadResult;", "request", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/PhotoUploadRequest;", "(Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/PhotoUploadRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "replacePhotoAsync", "existingPhotoGuid", "", "(Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/PhotoUploadRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deletePhotoAsync", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/DeletePhotoResult;", "photoGuid", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IPhotoUploader {
    Object deletePhotoAsync(String str, Continuation<? super DeletePhotoResult> continuation);

    Object replacePhotoAsync(String str, PhotoUploadRequest photoUploadRequest, Continuation<? super PhotoUploadResult> continuation);

    Object uploadPhotoAsync(PhotoUploadRequest photoUploadRequest, Continuation<? super PhotoUploadResult> continuation);
}
