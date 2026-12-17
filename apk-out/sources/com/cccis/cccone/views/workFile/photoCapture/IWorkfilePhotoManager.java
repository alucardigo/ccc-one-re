package com.cccis.cccone.views.workFile.photoCapture;

import com.cccis.cccone.app.async.IResult;
import com.cccis.cccone.p002domainobjects.AttachmentBatchAddHeadersResponse;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotoMetaData;
import com.cccis.cccone.views.workFile.photoViewer.presenter.WorkfileAttachmentRemovedResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IWorkfilePhotoManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH&J\u0016\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u000eJ\"\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013H¦@¢\u0006\u0002\u0010\u0014J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00102\u0006\u0010\u0017\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0018J\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00102\u0006\u0010\u0017\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0018J\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u00102\u0006\u0010\u0017\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0018J\u001e\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010 R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006!À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/IWorkfilePhotoManager;", "", "primaryPhoto", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "getPrimaryPhoto", "()Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "canAddPhoto", "", "canAddPhotosFromLibrary", "librarySize", "", "createAttachmentAsync", "metaData", "Lcom/cccis/cccone/views/workFile/photoCapture/API/WorkfilePhotoMetaData;", "(Lcom/cccis/cccone/views/workFile/photoCapture/API/WorkfilePhotoMetaData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addAttachments", "Lcom/cccis/cccone/app/async/IResult;", "Lcom/cccis/cccone/domainobjects/AttachmentBatchAddHeadersResponse;", "attachments", "", "([Lcom/cccis/cccone/domainobjects/WorkFileAttachment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addAttachment", "", "attachment", "(Lcom/cccis/cccone/domainobjects/WorkFileAttachment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeAttachment", "Lcom/cccis/cccone/views/workFile/photoViewer/presenter/WorkfileAttachmentRemovedResult;", "storeAttachmentBackground", "replaceAttachment", "imageGuid", "", "newAttachment", "(Ljava/lang/String;Lcom/cccis/cccone/domainobjects/WorkFileAttachment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IWorkfilePhotoManager {
    Object addAttachment(WorkFileAttachment workFileAttachment, Continuation<? super IResult<Unit>> continuation);

    Object addAttachments(WorkFileAttachment[] workFileAttachmentArr, Continuation<? super IResult<AttachmentBatchAddHeadersResponse>> continuation);

    boolean canAddPhoto();

    boolean canAddPhotosFromLibrary(int librarySize);

    Object createAttachmentAsync(WorkfilePhotoMetaData workfilePhotoMetaData, Continuation<? super WorkFileAttachment> continuation);

    WorkFileAttachment getPrimaryPhoto();

    Object removeAttachment(WorkFileAttachment workFileAttachment, Continuation<? super IResult<WorkfileAttachmentRemovedResult>> continuation);

    Object replaceAttachment(String str, WorkFileAttachment workFileAttachment, Continuation<? super Unit> continuation);

    Object storeAttachmentBackground(WorkFileAttachment workFileAttachment, Continuation<? super IResult<Unit>> continuation);
}
